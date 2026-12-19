package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.VideoRenderPosition;
import com.yy.mediaframework.gles.Drawable2d;
import com.yy.mediaframework.gles.EglFactory;
import com.yy.mediaframework.gles.FullFrameRect;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gles.IWindowSurface;
import com.yy.mediaframework.gles.Texture2dProgram;
import com.yy.mediaframework.model.AbstractSurfaceInfo;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.GLUtil;
import com.yy.mediaframework.utils.VideoEntities;
import com.yy.mediaframework.utils.VideoSizeUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class PreviewFilter extends AbstractYYMediaFilter {
    private long feedCurrentTime;
    private long feedFrameCounter;
    private boolean hasCatchException;
    private long lastRenderTime;
    private int mClearCount;
    private int mClipHeight;
    private int mClipWidth;
    private boolean mCurrentDrawBlack;
    private AtomicBoolean mDrawBlackScreen;
    private VideoLiveFilterContext mFilterContext;
    private boolean mFirstFrameRenderd;
    private AtomicBoolean mInited;
    private int mInputHeight;
    private int mInputWidth;
    private boolean mLastMirrorFlag;
    private FullFrameRect mPreviewScreen;
    private IWindowSurface mPreviewWindowSurface;
    private YYMediaSample mSample;
    private Constant.ScaleMode mScaleMode;
    private ScreenShotFilter mScreenShotFilter;
    private AbstractSurfaceInfo mSurfaceInfo;
    private boolean mVideoPreviewStatusFlag;
    private VideoEntities.VideoSizes mVideoSizes;
    private int mViewPortH;
    private int mViewPortW;
    private int mViewPortX;
    private int mViewPortY;

    public PreviewFilter(VideoLiveFilterContext r5) {
        this.mInited = new AtomicBoolean(false);
        this.mLastMirrorFlag = true;
        this.mFirstFrameRenderd = false;
        this.mSurfaceInfo = null;
        this.mScaleMode = Constant.ScaleMode.AspectFill;
        this.mPreviewWindowSurface = null;
        this.mPreviewScreen = null;
        this.mVideoSizes = new VideoEntities.VideoSizes();
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mViewPortW = 0;
        this.mViewPortH = 0;
        this.mClearCount = 0;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastRenderTime = 0;
        this.hasCatchException = false;
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        this.mSample = new YYMediaSample();
        this.mDrawBlackScreen = new AtomicBoolean(false);
        this.mCurrentDrawBlack = true;
        this.mVideoPreviewStatusFlag = true;
        this.mFilterContext = r5;
        this.mScreenShotFilter = new ScreenShotFilter(r5);
    }

    static /* synthetic */ void access$000(PreviewFilter r0) {
        r0.handleDrawBlackScreen();
    }

    static /* synthetic */ void access$100(PreviewFilter r0, AbstractSurfaceInfo r1) {
        r0.handleSurfaceChanged(r1);
    }

    static /* synthetic */ void access$200(PreviewFilter r0) {
        r0.handleSurfaceDestroy();
    }

    private boolean checkClipRatioChanged(int r3, int r4, int r5, int r6) {
        if (this.mInputWidth == r3) goto L5;
    L12:
        YMFLog.info(this, "[Preview ]", "checkClipRatioChanged inputWidth:" + r3 + " inputHeight:" + r4 + " clipWidth:" + r5 + " clipHeight:" + r6);
        this.mInputWidth = r3;
        this.mInputHeight = r4;
        this.mClipWidth = r5;
        this.mClipHeight = r6;
        return true;
    L5:
        if (this.mInputHeight != r4) goto L12;
        if (this.mClipWidth != r5) goto L12;
        if (this.mClipHeight != r6) goto L12;
        return false;
    }

    private void checkVideoSize() {
        int r0 = this.mImageWidth;
        VideoEntities.VideoSizes r1 = this.mVideoSizes;
        if (r0 == r1.mVideoWidth) goto L5;
    L6:
        r1.mVideoHeight = this.mImageHeight;
        r1.mVideoWidth = r0;
        updateVideoPosition();
        return;
    L5:
        if (this.mImageHeight != r1.mVideoHeight) goto L6;
    }

    private void drawPeripherals(YYMediaSample r18) {
        FloatBuffer r2 = this.mFilterContext.mPeripheralsPosition.getPositionBuffer(false);
        FloatBuffer r4 = GlUtil.setFlipY(this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer());
        VideoRenderPosition r5 = this.mFilterContext.mPeripheralsPosition;
        int r7 = 1;
        if (r5.fillMode != 1) goto L5;
        r2 = r5.convertPositionBuffer(r18.mEncodeWidth, r18.mEncodeHeight, r5.srcWidth, r5.srcHeight);
        r4 = this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer();
    L5:
        FullFrameRect r8 = this.mPreviewScreen;
        int r9 = this.mFilterContext.getBackgroundTextureId();
        float[] r10 = r18.mMainTransformer;
        int r12 = this.mFilterContext.getDynamicTextureID();
        int r13 = r18.mSlaveTextureId;
        float[] r14 = r18.mSlaveTransformer;
        r8.drawFrame(r9, r10, -1, r12, r13, r14, r2, r4);
        FloatBuffer r3 = this.mFilterContext.mCameraPostion.getDefaultTextureBuffer();
        VideoRenderPosition r6 = this.mFilterContext.mCameraPostion;
        if (r6.fillMode != 2) goto L14;
        int r11 = r6.dstWidth;
        if (r11 == 0) goto L12;
        int r15 = r6.dstHeight;
        if (r15 == 0) goto L12;
        r7 = r11;
    L13:
        r3 = GlUtil.setFlipY(r6.convertTextureBuffer(r7, r15, r6.srcWidth, r6.srcHeight));
    L12:
        r15 = 1;
    L14:
        FloatBuffer r16 = r3;
        this.mPreviewScreen.drawFrame(r18.mMasterTextureId, this.mFilterContext.mCameraPostion.getPositionBuffer(false), r16, r18.mMainTransformer, -1, -1, -1, null, null, null, false);
    }

    private void handleDrawBlackScreen() {
        if (this.mDrawBlackScreen.get() == false) goto L22;
        this.mFilterContext.mSurfaceDestoryStateLock.lock();
        if (this.mPreviewWindowSurface != null) goto L7;
    L18:
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        this.mVideoPreviewStatusFlag = true;
        return;
    L7:
        if (this.mFilterContext.mSurfaceDestoryState.get() == true) goto L18;
        this.mPreviewWindowSurface.makeCurrent();     // Catch: Throwable -> L15
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L12;
        VideoEntities.VideoSizes r0 = this.mVideoSizes;     // Catch: Throwable -> L15
        int r2 = r0.mViewX;     // Catch: Throwable -> L15
        int r3 = r0.mViewY;     // Catch: Throwable -> L15
        int r4 = r0.mVideoSurfaceWidth;     // Catch: Throwable -> L15
        int r1 = r0.mVideoSurfaceHeight;     // Catch: Throwable -> L15
    L11:
        GLES20.glViewport(r2, r3, r4, r1);     // Catch: Throwable -> L15
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L15
        GLES20.glClear(16640);     // Catch: Throwable -> L15
        this.mPreviewWindowSurface.swapBuffers();     // Catch: Throwable -> L15
        this.mCurrentDrawBlack = true;     // Catch: Throwable -> L15
        goto L18
    L12:
        VideoEntities.VideoSizes r5 = this.mVideoSizes;     // Catch: Throwable -> L15
        r2 = r5.mViewX;     // Catch: Throwable -> L15
        r3 = r5.mViewY;     // Catch: Throwable -> L15
        r4 = r5.mViewWidth;     // Catch: Throwable -> L15
        r1 = r5.mViewHeight;     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        YMFLog.error(this, "[Preview ]", "handleDrawBlackScreen:" + th.getMessage());
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        releasePreviewStaffs();
        return;
    }

    private void handleSurfaceChanged(AbstractSurfaceInfo r5) {
        releasePreviewStaffs();     // Catch: Throwable -> L5
        this.mSurfaceInfo = r5;     // Catch: Throwable -> L5
        this.mPreviewWindowSurface = EglFactory.newWindowSurface(this.mFilterContext.getGlManager().getEglCore(), this.mSurfaceInfo, false);     // Catch: Throwable -> L5
        VideoEntities.VideoSizes r1 = this.mVideoSizes;     // Catch: Throwable -> L5
        r1.mVideoSurfaceWidth = r5.mWidth;     // Catch: Throwable -> L5
        r1.mVideoSurfaceHeight = r5.mHeight;     // Catch: Throwable -> L5
        YMFLog.info(this, "[Preview ]", "create preview window surface!!");     // Catch: Throwable -> L5
        updateVideoPosition();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        YMFLog.error(this, "[Preview ]", "handleSurfaceChanged exception:" + th.getMessage());
    }

    private void handleSurfaceDestroy() {
        releasePreviewStaffs();
        this.mSurfaceInfo = null;
    }

    private void releasePreviewStaffs() {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L9;
        r0.mSurfaceDestoryStateLock.lock();
        if (this.mPreviewWindowSurface == null) goto L7;
        this.mFilterContext.getGlManager().resetContext();
        this.mPreviewWindowSurface.release();
        this.mPreviewWindowSurface = null;
        YMFLog.info(this, "[Preview ]", "release prview window surface!!");
    L7:
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        return;
    }

    private void setPreviewFlipY() {
        if (this.mPreviewScreen == null) goto L6;
        YMFLog.info("PreviewFilter", "[Preview ]", "preview setPreviewFlipY");
        this.mPreviewScreen.setTextureFlipY(0);
        this.mPreviewScreen.setTextureFlipY(1);
        this.mPreviewScreen.setTextureFlipY(2);
        return;
    }

    private void updateVideoPosition() {
        VideoEntities.VideoSizes r0 = this.mVideoSizes;
        VideoSizeUtils.Size r1 = VideoSizeUtils.CalcFitSize(r0.mVideoWidth, r0.mVideoHeight, r0.mVideoSurfaceWidth, r0.mVideoSurfaceHeight, this.mScaleMode);
        VideoEntities.VideoSizes r2 = this.mVideoSizes;
        r2.mViewX = r1.x;
        r2.mViewY = r1.y;
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L5;
        this.mVideoSizes.mViewY = 0;
    L5:
        VideoEntities.VideoSizes r3 = this.mVideoSizes;
        r3.mViewWidth = r1.width;
        r3.mViewHeight = r1.height;
        YMFLog.info(this, "[Preview ]", "updateVideoPosition surfaceWidth:" + this.mVideoSizes.mVideoSurfaceWidth + " surfaceHeight:" + this.mVideoSizes.mVideoSurfaceHeight);
        YMFLog.info(this, "[Preview ]", "updateVideoPosition, View.x:" + this.mVideoSizes.mViewX + " View.y:" + this.mVideoSizes.mViewY + " ViewWidth:" + this.mVideoSizes.mViewWidth + " ViewHeight:" + this.mVideoSizes.mViewHeight);
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.getAndSet(false) == true) goto L6;
        YMFLog.info(this, "[Preview ]", "DeInit PreviewFilter: no Initialied state now, so return");
        return;
    L6:
        YMFLog.info(this, "[Preview ]", "DeInit PreviewFilter");
        releasePreviewStaffs();
        FullFrameRect r0 = this.mPreviewScreen;
        if (r0 == null) goto L9;
        r0.release(true);
        this.mPreviewScreen = null;
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
    L9:
        ScreenShotFilter r1 = this.mScreenShotFilter;
        if (r1 == null) goto L13;
        r1.deInit();
        return;
    }

    public void drawBlackScreen(boolean r5) {
        YMFLog.info(this, "[Preview ]", "drawBlackScreen " + r5);
        this.mDrawBlackScreen.set(r5);
        if (Thread.currentThread().getId() != this.mFilterContext.getGlManager().getThreadId()) goto L5;
        handleDrawBlackScreen();
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
    }

    public void drawVideo(YYMediaSample r12, boolean r13) {
        if (r13 == true) goto L4;
        GLES20.glViewport(0, 0, r12.mClipWidth, r12.mClipHeight);
    L9:
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        if (checkClipRatioChanged(r12.mWidth, r12.mHeight, r12.mClipWidth, r12.mClipHeight) == false) goto L12;
        YMFLog.info(this, "[Preview ]", "VideoSize X:" + this.mVideoSizes.mViewX + " Y:" + this.mVideoSizes.mViewY + " width:" + this.mVideoSizes.mViewWidth + " height:" + this.mVideoSizes.mViewHeight);
        YMFLog.info(this, "[Preview ]", "sample width:" + r12.mWidth + " height:" + r12.mHeight + " clip width:" + r12.mClipWidth + " clip height:" + r12.mClipHeight);
        YMFLog.warn(this, "[Preview ]", "adjustTexture preview..");
        this.mPreviewScreen.adjustTexture((float) r12.mWidth, (float) r12.mHeight, (float) r12.mClipWidth, (float) r12.mClipHeight);
    L12:
        this.mPreviewScreen.resetFlip();
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L16;
        GLUtil.updateVertexBuffer(this.mSlaveVertexBuffer, r12.mPictureInPictureDisplayInfo);
        flip(r12, r13);
        this.mPreviewScreen.drawFrame(r12.mMasterTextureId, r12.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), r12.mSlaveTextureId, r12.mSlaveTransformer, this.mSlaveVertexBuffer, GlUtil.adjustDualCameraSlaveTexture(r12, this.mFilterContext.mCameraPreviewConfig.getWidth(), this.mFilterContext.mCameraPreviewConfig.getHeight()));
        return;
    L16:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L18;
        drawPeripherals(r12);
        return;
    L18:
        flip(r12, r13);
        this.mPreviewScreen.drawFrame(r12.mMasterTextureId, r12.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), r12.mSlaveTextureId, null, null, !r13);
        return;
    L4:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L6;
        VideoEntities.VideoSizes r0 = this.mVideoSizes;
        int r1 = r0.mViewX;
        int r2 = r0.mViewY;
        int r3 = r0.mVideoSurfaceWidth;
        int r4 = r0.mVideoSurfaceHeight;
    L7:
        GLES20.glViewport(r1, r2, r3, r4);
        goto L9
    L6:
        VideoEntities.VideoSizes r5 = this.mVideoSizes;
        r1 = r5.mViewX;
        r2 = r5.mViewY;
        r3 = r5.mViewWidth;
        r4 = r5.mViewHeight;
        goto L7
    }

    public void flip(YYMediaSample r4) {
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L19;
        this.mPreviewScreen.resetFlip();
        int r0 = r4.mCameraFacing;
        if (r0 != 1) goto L12;
        int r2 = r4.mOrientation;
        int r5 = r4.mOrginalCameraFacing;
        if (r2 != 2) goto L10;
        if (r5 == r0) goto L25;
    L15:
        this.mPreviewScreen.flipXScreen();
        return;
    L25:
        return;
    L10:
        if (r5 == r0) goto L26;
    L17:
        this.mPreviewScreen.flipYScreen();
        return;
    L26:
        return;
    L12:
        int r3 = r4.mOrientation;
        int r6 = r4.mOrginalCameraFacing;
        if (r3 != 2) goto L16;
        if (r6 != r0) goto L15;
        return;
    L16:
        if (r6 != r0) goto L17;
        return;
    L19:
        if (r4.mCameraFacing == 1) goto L21;
        this.mPreviewScreen.resetFlip();
        return;
    L21:
        if (r4.mIsPreviewMirrorEnable == true) goto L31;
        this.mPreviewScreen.flipXMasterPicture();
        return;
    }

    public void flip(YYMediaSample r4, boolean r5) {
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L17;
        this.mPreviewScreen.resetFlip();
        int r6 = r4.mCameraFacing;
        int r1 = r4.mOrientation;
        int r7 = r4.mOrginalCameraFacing;
        if (r6 != 1) goto L11;
        if (r1 != 2) goto L9;
        if (r7 == r6) goto L30;
    L13:
        this.mPreviewScreen.flipXScreen();
        return;
    L30:
        return;
    L9:
        if (r7 == r6) goto L31;
    L15:
        this.mPreviewScreen.flipYScreen();
        return;
    L31:
        return;
    L11:
        if (r1 != 2) goto L14;
        if (r7 != r6) goto L13;
        return;
    L14:
        if (r7 != r6) goto L15;
        return;
    L17:
        if (r4.mCameraFacing == 1) goto L19;
        this.mPreviewScreen.resetFlip();
        if (r5 == true) goto L39;
        this.mPreviewScreen.flipYScreen(false);
        return;
    L39:
        return;
    L19:
        if (r4.mIsPreviewMirrorEnable == true) goto L21;
        this.mPreviewScreen.flipXMasterPicture();
    L21:
        if (r5 == false) goto L23;
        return;
    L23:
        if (r4.mIsPreviewMirrorEnable == true) goto L25;
        this.mPreviewScreen.flipXYScreen(false);
        return;
    L25:
        this.mPreviewScreen.flipYScreen(true);
    }

    public void init(int r7, int r8) {
        if (this.mInited.get() == false) goto L7;
        String r9 = "Init previewFilter: intialized state now, so return";
    L5:
        YMFLog.info(this, "[Preview ]", r9);
        return;
    L7:
        YMFLog.info(this, "[Preview ]", "Init PreviewFilter begin.");
        Texture2dProgram r2 = new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_2D_WITH_EXTRA_TXT_2);
        Drawable2d.Prefab r3 = Drawable2d.Prefab.FULL_RECTANGLE;
        float[] r4 = Drawable2d.FULL_RECTANGLE_TEX_COORDS;
        this.mPreviewScreen = new FullFrameRect(r2, r3, GlUtil.createFloatBuffer(r4), GlUtil.createFloatBuffer(r4));
        setPreviewFlipY();
        setOutputSize(r7, r8);
        this.mInited.set(true);
        r9 = "Init PreviewFilter done.";
        goto L5
    }

    public void onSurfaceChanged(final AbstractSurfaceInfo r6) {
        YMFLog.info(this, "[Preview ]", "onSurfaceChanged change, width:" + r6.mWidth + " height:" + r6.mHeight);
        if (Thread.currentThread().getId() != this.mFilterContext.getGlManager().getThreadId()) goto L5;
        handleSurfaceChanged(r6);
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this, r6));
    }

    public void onSurfaceDestroy() {
        YMFLog.info(this, "[Preview ]", "onSurfaceDestroy...");
        if (Thread.currentThread().getId() != this.mFilterContext.getGlManager().getThreadId()) goto L5;
        handleSurfaceDestroy();
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass3(this));
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.mInited.get() == true) goto L5;
        return false;
    L5:
        this.mSample.assigne(r6);
        r6.addRef();
        if (checkImageSizeUpdated(r6.mClipWidth, r6.mClipHeight, true) == false) goto L8;
        checkVideoSize();
    L8:
        ScreenShotFilter r8 = this.mScreenShotFilter;
        if (r8 == null) goto L12;
        r8.init(r6.mClipWidth, r6.mClipHeight);
    L12:
        if (this.mFilterContext != null) goto L14;
    L41:
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        addDownStream(this.mScreenShotFilter);
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_EXTERNAL) goto L45;
        r6.decRef();
        return false;
    L45:
        deliverToDownStream(r6);
    L18:
        r6.decRef();
        return false;
    L14:
        if (this.mCurrentDrawBlack == true) goto L16;
    L20:
        this.mFilterContext.mSurfaceDestoryStateLock.lock();
        if (this.mPreviewWindowSurface != null) goto L23;
    L40:
        this.mFilterContext.mViewState = 4;
        goto L41
    L23:
        if (this.mFilterContext.mSurfaceDestoryState.get() == true) goto L40;
        this.mFilterContext.mViewState = 0;     // Catch: Throwable -> L38
        this.mPreviewWindowSurface.makeCurrent();     // Catch: Throwable -> L38
        drawVideo(r6, true);     // Catch: Throwable -> L38
        if (this.mFirstFrameRenderd == true) goto L27;
        YMFLiveUsrBehaviorStat.getInstance().notifyFirstFrameRendered();     // Catch: Throwable -> L38
        this.mFirstFrameRenderd = true;     // Catch: Throwable -> L38
    L27:
        IYMFDeliverCallback r9 = this.mFilterContext.mDeliverCallback;     // Catch: Throwable -> L38
        if (r9 != null) goto L30;
    L32:
        this.mPreviewWindowSurface.swapBuffers();     // Catch: Throwable -> L38
        this.mCurrentDrawBlack = false;     // Catch: Throwable -> L38
        if (this.hasCatchException == true) goto L41;
        this.feedFrameCounter++;
        long r1 = System.currentTimeMillis();
        this.feedCurrentTime = r1;
        if ((r1 - this.lastRenderTime) < 1000) goto L41;
        VideoDataStat.getInstance().setPreviewFrameRate(this.feedFrameCounter);
        this.lastRenderTime = this.feedCurrentTime;
        this.feedFrameCounter = 0;
        goto L41
    L30:
        if (this.mVideoPreviewStatusFlag == false) goto L32;
        r9.onRenderFirstFrame();     // Catch: Throwable -> L38
        this.mVideoPreviewStatusFlag = false;     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        YMFLog.error(this, "[Preview ]", "processMediaSample exception:" + th.getMessage());
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        this.hasCatchException = true;
        releasePreviewStaffs();
        goto L18
    L16:
        if (this.mDrawBlackScreen.get() == false) goto L20;
        r6.decRef();
        goto L18
    }

    public void reSetPreviewState() {
        this.mFirstFrameRenderd = false;
    }

    public void setScaleMode(Constant.ScaleMode r3) {
        this.mScaleMode = r3;
        YMFLog.info(this, "[Preview ]", "PreviewFilter setScaleMode:" + r3);
        updateVideoPosition();
    }

    public void setSurfaceChanged(int r13, int r14) {
        VideoEntities.VideoSizes r2 = this.mVideoSizes;
        r2.mVideoSurfaceWidth = r13;
        r2.mVideoSurfaceHeight = r14;
        updateVideoPosition();
        VideoLiveFilterContext r15 = this.mFilterContext;
        if (r15 == null) goto L35;
        r15.mSurfaceDestoryStateLock.lock();
        int r16 = 0;
    L6:
        if (r16 >= 2) goto L26;
        GLES20.glClear(16640);
        if (this.mPreviewWindowSurface == null) goto L25;
        if (this.mFilterContext.mSurfaceDestoryState.get() == true) goto L25;
        this.mPreviewWindowSurface.makeCurrent();     // Catch: Throwable -> L23
        VideoEntities.VideoSizes r3 = this.mVideoSizes;     // Catch: Throwable -> L23
        GLES20.glViewport(r3.mViewX, r3.mViewY, r3.mVideoSurfaceWidth, r3.mVideoSurfaceHeight);     // Catch: Throwable -> L23
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L23
        GLES20.glClear(16640);     // Catch: Throwable -> L23
        YYMediaSample r17 = this.mSample;     // Catch: Throwable -> L23
        if (checkClipRatioChanged(r17.mWidth, r17.mHeight, r17.mClipWidth, r17.mClipHeight) == false) goto L14;
        YMFLog.warn(this, "[Preview ]", "setSurfaceChanged adjustTexture preview..");     // Catch: Throwable -> L23
        FullFrameRect r18 = this.mPreviewScreen;     // Catch: Throwable -> L23
        YYMediaSample r4 = this.mSample;     // Catch: Throwable -> L23
        r18.adjustTexture(r4.mWidth, r4.mHeight, r4.mClipWidth, r4.mClipHeight);     // Catch: Throwable -> L23
    L14:
        YMFLog.info(this, "[Preview ]", "setSurfaceChanged VideoSize X:" + this.mVideoSizes.mViewX + " Y:" + this.mVideoSizes.mViewY + " width:" + this.mVideoSizes.mVideoSurfaceWidth + " height:" + this.mVideoSizes.mVideoSurfaceHeight);     // Catch: Throwable -> L23
        YMFLog.info(this, "[Preview ]", "setSurfaceChanged sample width:" + this.mSample.mWidth + " height:" + this.mSample.mHeight + " clip width:" + this.mSample.mClipWidth + " clip height:" + this.mSample.mClipHeight);     // Catch: Throwable -> L23
        this.mPreviewScreen.resetFlip();     // Catch: Throwable -> L23
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L18;
        GLUtil.updateVertexBuffer(this.mSlaveVertexBuffer, this.mSample.mPictureInPictureDisplayInfo);     // Catch: Throwable -> L23
        flip(this.mSample);     // Catch: Throwable -> L23
        FullFrameRect r5 = this.mPreviewScreen;     // Catch: Throwable -> L23
        YYMediaSample r19 = this.mSample;     // Catch: Throwable -> L23
        int r6 = r19.mMasterTextureId;     // Catch: Throwable -> L23
        float[] r7 = r19.mMainTransformer;     // Catch: Throwable -> L23
        int r8 = this.mFilterContext.getWatermarkTextureID();     // Catch: Throwable -> L23
        int r9 = this.mFilterContext.getDynamicTextureID();     // Catch: Throwable -> L23
        YYMediaSample r110 = this.mSample;     // Catch: Throwable -> L23
        r5.drawFrame(r6, r7, r8, r9, r110.mSlaveTextureId, r110.mSlaveTransformer, this.mSlaveVertexBuffer, GlUtil.adjustDualCameraSlaveTexture(r110, this.mFilterContext.mCameraPreviewConfig.getWidth(), this.mFilterContext.mCameraPreviewConfig.getHeight()));     // Catch: Throwable -> L23
    L21:
        this.mPreviewWindowSurface.swapBuffers();     // Catch: Throwable -> L23
        YMFLog.info(this, "[Preview ]", "setSurfaceChanged preview draw frame OK just in arena model");     // Catch: Throwable -> L23
        goto L25
    L18:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L20;
        drawPeripherals(this.mSample);     // Catch: Throwable -> L23
        goto L21
    L20:
        FullFrameRect r10 = this.mPreviewScreen;     // Catch: Throwable -> L23
        YYMediaSample r111 = this.mSample;     // Catch: Throwable -> L23
        r10.drawFrame(r111.mMasterTextureId, r111.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), this.mSample.mSlaveTextureId, null, null);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        YMFLog.error(this, "[Preview ]", "setSurfaceChanged exception:" + th.toString());
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        releasePreviewStaffs();
    L25:
        r16 = r16 + 1;
        goto L6
    L26:
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
        return;
    }
}
