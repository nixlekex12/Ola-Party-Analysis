package com.yy.mediaframework.opengles;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import com.yy.mediaframework.CameraUtils;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.VideoSizeUtils;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import com.yy.mediaframework.watermark.WaterMarkTexture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes9.dex */
public class YMFPreviewView extends GLSurfaceView implements GLSurfaceView.Renderer, IMediaFilter, SurfaceHolder.Callback, VideoLiveFilterContext.waterMarkUpdate {
    private long feedCurrentTime;
    private long feedFrameCounter;
    private long lastRenderTime;
    private int mCameraFacing;
    private int mClipHeight;
    private int mClipWidth;
    private AtomicBoolean mDataArrive;
    private AtomicBoolean mDrawBlockFrame;
    private boolean mEncodeMirror;
    private VideoLiveFilterContext mFilterContext;
    private boolean mFirstFrameRenderd;
    private int mImageYuvFormat;
    private AtomicBoolean mInited;
    private boolean mPreviewMirror;
    private IRender mRender;
    private ReentrantLock mRenderLock;
    private Constant.ScaleMode mScaleMode;
    private VideoSizeUtils.Size mSize;
    private boolean mSurfaceCreated;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private YMFImageBuffer mVideoFrame;
    private int mVideoHeight;
    private int mVideoWidth;
    private YMFTexture mWaterMarkInputTexture;
    private WaterMarkTexture mWaterMarkTexture;

    private static class ConfigChooser implements GLSurfaceView.EGLConfigChooser {
        private int EGL_OPENGL_ES2_BIT;
        private int mAlphaSize;
        private int mBlueSize;
        private int[] mConfigAttr;
        private int[] mDefaultValue;
        private int mDepthSize;
        private int mGreenSize;
        private int mRedSize;
        private int mStencilSize;

        private ConfigChooser(int r6, int r7, int r8, int r9, int r10, int r11) {
            this.EGL_OPENGL_ES2_BIT = 4;
            this.mDefaultValue = new int[1];
            this.mConfigAttr = new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
            this.mRedSize = r6;
            this.mGreenSize = r7;
            this.mBlueSize = r8;
            this.mAlphaSize = r9;
            this.mDepthSize = r10;
            this.mStencilSize = r11;
        }

        /* synthetic */ ConfigChooser(int r1, int r2, int r3, int r4, int r5, int r6, AnonymousClass1 r7) {
            this(r1, r2, r3, r4, r5, r6);
        }

        private EGLConfig chooseConfig(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
            int r0 = r15.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L18;
            EGLConfig r8 = r15[r1];
            int r9 = findConfigAttrib(r13, r14, r8, 12325, 0);
            int r2 = findConfigAttrib(r13, r14, r8, 12326, 0);
            if (r9 < this.mDepthSize) goto L17;
            if (r2 < this.mStencilSize) goto L17;
            int r10 = findConfigAttrib(r13, r14, r8, 12324, 0);
            int r11 = findConfigAttrib(r13, r14, r8, 12323, 0);
            int r12 = findConfigAttrib(r13, r14, r8, 12322, 0);
            int r3 = findConfigAttrib(r13, r14, r8, 12321, 0);
            if (r10 != this.mRedSize) goto L17;
            if (r11 != this.mGreenSize) goto L17;
            if (r12 != this.mBlueSize) goto L17;
            if (r3 != this.mAlphaSize) goto L17;
            return r8;
        L17:
            r1 = r1 + 1;
            goto L3
        L18:
            return null;
        }

        private int findConfigAttrib(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
            if (r2.eglGetConfigAttrib(r3, r4, r5, this.mDefaultValue) == true) goto L5;
            return r6;
        L5:
            return this.mDefaultValue[0];
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 r9, EGLDisplay r10) {
            int[] r0 = new int[1];
            r9.eglChooseConfig(r10, this.mConfigAttr, null, 0, r0);
            int r5 = r0[0];
            if (r5 <= 0) goto L6;
            EGLConfig[] r7 = new EGLConfig[r5];
            r9.eglChooseConfig(r10, this.mConfigAttr, r7, r5, r0);
            return chooseConfig(r9, r10, r7);
        L6:
            return null;
        }
    }

    public YMFPreviewView(Context r3) {
        super(r3);
        this.mEncodeMirror = true;
        this.mSize = new VideoSizeUtils.Size();
        this.mRenderLock = new ReentrantLock(true);
        this.mInited = new AtomicBoolean(false);
        this.mDataArrive = new AtomicBoolean(false);
        this.mScaleMode = Constant.ScaleMode.AspectFit;
        this.mFirstFrameRenderd = false;
        this.mDrawBlockFrame = new AtomicBoolean(false);
        this.mCameraFacing = -1;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastRenderTime = 0;
        init();
    }

    public YMFPreviewView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mEncodeMirror = true;
        this.mSize = new VideoSizeUtils.Size();
        this.mRenderLock = new ReentrantLock(true);
        this.mInited = new AtomicBoolean(false);
        this.mDataArrive = new AtomicBoolean(false);
        this.mScaleMode = Constant.ScaleMode.AspectFit;
        this.mFirstFrameRenderd = false;
        this.mDrawBlockFrame = new AtomicBoolean(false);
        this.mCameraFacing = -1;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastRenderTime = 0;
        init();
    }

    static /* synthetic */ void access$100(YMFPreviewView r0) {
        r0.releaseRender();
    }

    static /* synthetic */ boolean access$1000(YMFPreviewView r0) {
        return r0.mSurfaceCreated;
    }

    static /* synthetic */ boolean access$1100(YMFPreviewView r0, int r1, int r2, int r3, boolean r4, boolean r5) {
        return r0.createRender(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ IRender access$1200(YMFPreviewView r0) {
        return r0.mRender;
    }

    static /* synthetic */ boolean access$1300(YMFPreviewView r0) {
        return r0.mPreviewMirror;
    }

    static /* synthetic */ void access$1400(YMFPreviewView r0, boolean r1) {
        r0.setFlipHorizontal(r1);
    }

    static /* synthetic */ void access$1500(YMFPreviewView r0) {
        r0.updateDrawPositionByClip();
    }

    static /* synthetic */ void access$200(YMFPreviewView r0) {
        r0.destroyWaterMark();
    }

    static /* synthetic */ WaterMarkTexture access$300(YMFPreviewView r0) {
        return r0.mWaterMarkTexture;
    }

    static /* synthetic */ WaterMarkTexture access$302(YMFPreviewView r0, WaterMarkTexture r1) {
        r0.mWaterMarkTexture = r1;
        return r1;
    }

    static /* synthetic */ YMFTexture access$402(YMFPreviewView r0, YMFTexture r1) {
        r0.mWaterMarkInputTexture = r1;
        return r1;
    }

    static /* synthetic */ int access$500(YMFPreviewView r0) {
        return r0.mVideoWidth;
    }

    static /* synthetic */ int access$600(YMFPreviewView r0) {
        return r0.mVideoHeight;
    }

    static /* synthetic */ int access$700(YMFPreviewView r0) {
        return r0.mImageYuvFormat;
    }

    static /* synthetic */ void access$800(YMFPreviewView r0, int r1, int r2, int r3) {
        r0.prepareVideoFrame(r1, r2, r3);
    }

    static /* synthetic */ AtomicBoolean access$900(YMFPreviewView r0) {
        return r0.mInited;
    }

    private boolean checkFromat(int r3) {
        if (r3 != 1) goto L5;
        return true;
    L5:
        if (r3 == 2) goto L15;
        if (r3 != 0) goto L8;
        return true;
    L8:
        if (r3 != 3) goto L10;
        return true;
    L10:
        if (r3 == 36) goto L18;
        return false;
    L18:
        return true;
    L15:
        return true;
    }

    private boolean checkMirrorUpdate(YYMediaSample r4) {
        if (r4.mIsMirrorEnable != this.mEncodeMirror) goto L11;
        if (r4.mIsPreviewMirrorEnable != this.mPreviewMirror) goto L11;
        if (this.mCameraFacing != r4.mCameraFacing) goto L11;
        return false;
    L11:
        if (r4.mCameraFacing != CameraUtils.CameraFacing.FacingFront.ordinal()) goto L13;
        this.mEncodeMirror = r4.mIsMirrorEnable;
        this.mPreviewMirror = r4.mIsPreviewMirrorEnable;
    L14:
        this.mCameraFacing = r4.mCameraFacing;
        return true;
    L13:
        this.mEncodeMirror = false;
        this.mPreviewMirror = false;
        goto L14
    }

    private boolean checkRenderUpdate(int r2, int r3, int r4) {
        if (this.mInited.get() == true) goto L5;
    L16:
        return true;
    L5:
        if (this.mRender == null) goto L16;
        if (this.mVideoFrame == null) goto L16;
        if (r4 != this.mImageYuvFormat) goto L16;
        if (this.mVideoWidth != r2) goto L16;
        if (this.mVideoHeight != r3) goto L16;
        return false;
    }

    private boolean createRender(int r4, int r5, int r6, boolean r7, boolean r8) {
        if (r4 <= 0) goto L12;
        if (r5 <= 0) goto L12;
        this.mRender = new YMFRender(YMFRender.imageFormatToProgramType(r6));
        if (r8 == false) goto L9;
        setFlipHorizontal(r7);
    L10:
        YMFLog.info(this, "[Preview ]", "initRender width:" + r4 + " height:" + r5 + " format:" + ImageUtil.getImageFormatName(r6) + " mirror:" + r7);
        return true;
    L9:
        setFlipHorizontal(false);
    L12:
        return false;
    }

    private void destroyWaterMark() {
        WaterMarkTexture r0 = this.mWaterMarkTexture;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mWaterMarkTexture = null;
    L5:
        YMFTexture r1 = this.mWaterMarkInputTexture;
        if (r1 == null) goto L9;
        r1.release();
        this.mWaterMarkInputTexture = null;
        return;
    }

    private void init() {
        setEGLContextClientVersion(2);
        setEGLConfigChooser(new ConfigChooser(5, 6, 5, 0, 0, 0, null));
        setRenderer(this);
        setRenderMode(0);
        getHolder().addCallback(this);
        YMFLog.info(this, "[Preview ]", "init finish.");
    }

    private void prepareVideoFrame(int r3, int r4, int r5) {
        this.mVideoWidth = r3;
        this.mVideoHeight = r4;
        this.mImageYuvFormat = r5;
        this.mVideoFrame = new YMFImageBuffer(this.mVideoWidth, this.mVideoHeight, r5, true);
        this.mDataArrive.set(false);
        updateDrawPosition();
    }

    private void prepareWaterMark() {
        YMFTexture r0 = this.mWaterMarkInputTexture;
        if (r0 == null) goto L5;
        this.mRender.prepareWaterTexture(r0);
        return;
    L5:
        this.mRender.prepareWaterTexture(null);
    }

    private void releaseRender() {
        IRender r0 = this.mRender;
        if (r0 == null) goto L5;
        r0.release();
        this.mRender = null;
    L5:
        this.mInited.set(false);
        YMFLog.info(this, "[Preview ]", "releaseRender.");
    }

    private void setFlipHorizontal(boolean r2) {
        IRender r0 = this.mRender;
        if (r0 == null) goto L8;
        r0.flipReset();
        this.mRender.flipResetWater();
        this.mRender.flipVertical();
        this.mRender.flipVerticalWater();
        if (r2 == false) goto L9;
        this.mRender.flipHorizontal();
        return;
    L9:
        return;
    }

    private void updateClipInfo(YYMediaSample r4) {
        int r0 = this.mClipWidth;
        final int r1 = r4.mClipWidth;
        if (r0 == r1) goto L5;
    L6:
        this.mClipWidth = r1;
        final int r5 = r4.mClipHeight;
        this.mClipHeight = r5;
        postToGlThread(new AnonymousClass4(this, r1, r5));
        return;
    L5:
        if (this.mClipHeight != r4.mClipHeight) goto L6;
    }

    private void updateDrawPosition() {
        this.mSize = VideoSizeUtils.CalcFitSize(this.mVideoWidth, this.mVideoHeight, this.mSurfaceWidth, this.mSurfaceHeight, this.mScaleMode);
    }

    private void updateDrawPositionByClip() {
        this.mSize = VideoSizeUtils.CalcFitSize(this.mClipWidth, this.mClipHeight, this.mSurfaceWidth, this.mSurfaceHeight, this.mScaleMode);
    }

    private void updateRender(YYMediaSample r10, final int r11, final int r12, final int r13) {
        final boolean r2 = checkRenderUpdate(r11, r12, r13);
        final boolean r8 = checkMirrorUpdate(r10);
        if (r10.mIsPreviewMirrorEnable == r10.mDataMirror) goto L5;
        boolean r0 = true;
    L6:
        int r14 = r10.mCameraFacing;
        if (r14 != 1) goto L9;
        final boolean r7 = true;
    L10:
        if (r8 == false) goto L13;
        if (r14 != 0) goto L13;
        final boolean r6 = false;
    L14:
        if (r2 == true) goto L16;
        if (r8 == true) goto L16;
        return;
    L16:
        postToGlThread(new AnonymousClass3(this, r2, r11, r12, r13, r6, r7, r8));
        return;
    L13:
        r6 = r0;
        goto L14
    L9:
        r7 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public void drawBlackScreen(boolean r3) {
        this.mDrawBlockFrame.set(r3);
        YMFLog.info(this, "YMFPreviewView", " drawBlackScreen " + r3);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 r5) {
        this.mRenderLock.lock();
        GlUtil.checkGlError(" onDrawFrame enter ");
        if (this.mInited.get() == true) goto L5;
    L28:
        GlUtil.checkGlError(" onDrawFrame out ");
    L15:
        this.mRenderLock.unlock();
        return;
    L5:
        if (this.mVideoFrame == null) goto L28;
        if (this.mRender == null) goto L28;
        if (this.mDataArrive.get() == false) goto L28;
        VideoSizeUtils.Size r0 = this.mSize;
        r5.glViewport(r0.x, r0.y, r0.width, r0.height);
        if (this.mScaleMode.compareTo(Constant.ScaleMode.AspectFit) != 0) goto L14;
        r5.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        r5.glClear(16384);
    L14:
        if (this.mDrawBlockFrame.get() == true) goto L15;
        if (this.mRender.prepareInputImageData(this.mVideoFrame) == false) goto L27;
        prepareWaterMark();
        this.mRender.render();
        IYMFDeliverCallback r6 = this.mFilterContext.mDeliverCallback;
        if (r6 != null) goto L22;
    L24:
        this.feedFrameCounter++;
        long r1 = System.currentTimeMillis();
        this.feedCurrentTime = r1;
        if ((r1 - this.lastRenderTime) < 1000) goto L27;
        VideoDataStat.getInstance().setPreviewFrameRate(this.feedFrameCounter);
        this.lastRenderTime = this.feedCurrentTime;
        this.feedFrameCounter = 0;
        goto L27
    L22:
        if (this.mFirstFrameRenderd == true) goto L24;
        r6.onRenderFirstFrame();
        this.mFirstFrameRenderd = true;
    L27:
        this.mDataArrive.set(false);
        goto L28
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 r2, int r3, int r4) {
        this.mRenderLock.lock();
        this.mSurfaceCreated = true;
        if (this.mSurfaceWidth == r3) goto L5;
    L6:
        this.mSurfaceWidth = r3;
        this.mSurfaceHeight = r4;
        updateDrawPosition();
    L7:
        YMFLog.info(this, "[Preview ]", "onSurfaceChanged width:" + r3 + " height:" + r4);
        this.mRenderLock.unlock();
        return;
    L5:
        if (this.mSurfaceHeight == r4) goto L7;
        goto L6
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 r1, EGLConfig r2) {
        YMFLog.info(this, "[Preview ]", "onSurfaceCreated .");
    }

    @Override // com.yy.mediaframework.filters.VideoLiveFilterContext.waterMarkUpdate
    public void onWaterMarkUpdate(final WaterMark r2) {
        postToGlThread(new AnonymousClass2(this, r2));
    }

    public void postToGlThread(Runnable r1) {
        queueEvent(r1);
    }

    @Override // com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        VideoLiveFilterContext r6 = this.mFilterContext;
        r6.mViewState = getVisibility();
        if (this.mSurfaceCreated == true) goto L5;
        return false;
    L5:
        if (r4 != null) goto L7;
    L30:
        YMFLog.error(this, "[Preview ]", "Invalid sample.");
        return false;
    L7:
        if (checkFromat(r4.mImageFormat) == false) goto L30;
        YMFImageBuffer r7 = selectDataSource(r4);
        if (r7 != null) goto L12;
    L29:
        return false;
    L12:
        if (r7.mData == null) goto L29;
        updateRender(r4, r7.mWidth, r7.mHeight, r7.mFormat);
        if (r4.mCliped == false) goto L17;
    L19:
        this.mRenderLock.lock();
        this.mFilterContext.getScreenShot().takeScreenShot(r4);
        YMFImageBuffer r8 = this.mVideoFrame;
        if (r8 == null) goto L25;
        if (r8.mData == null) goto L25;
        this.mDataArrive.set(r8.deepCopy(r7));
    L25:
        if (this.mDataArrive.get() == false) goto L27;
        requestRender();
    L27:
        this.mRenderLock.unlock();
        return true;
    L17:
        if (r4.mUseGPUBeauty == false) goto L19;
        updateClipInfo(r4);
        goto L19
    }

    public void reSetPreviewState() {
        this.mFirstFrameRenderd = false;
    }

    public YMFImageBuffer selectDataSource(YYMediaSample r3) {
        int r0 = r3.mImageFormat;
        if (r0 == 0) goto L18;
        if (r0 == 1) goto L23;
        if (r0 == 2) goto L22;
        if (r0 == 3) goto L21;
        if (r0 == 36) goto L20;
        return null;
    L20:
        return r3.mRGBA;
    L21:
        return r3.mYV12;
    L22:
        return r3.mI420;
    L23:
        return r3.mNV12;
    L18:
        return r3.mNV21;
    }

    public void setScaleMode(Constant.ScaleMode r1) {
        this.mScaleMode = r1;
        updateDrawPosition();
    }

    public void setVideoFilterContext(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r3) {
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed start.");
        this.mRenderLock.lock();
        this.mSurfaceCreated = false;
        this.mRenderLock.unlock();
        postToGlThread(new AnonymousClass1(this));
        super.surfaceDestroyed(r3);
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed done.");
    }
}
