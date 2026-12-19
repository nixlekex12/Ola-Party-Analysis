package com.yy.mediaframework.encoder;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.view.WindowManager;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.GlManager;
import com.yy.mediaframework.VideoRenderPosition;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.Drawable2d;
import com.yy.mediaframework.gles.FullFrameRect;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gles.IEglCore;
import com.yy.mediaframework.gles.IWindowSurface;
import com.yy.mediaframework.gles.Texture2dProgram;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.GLUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class AbstractTextureMoiveEncoder {
    protected static AtomicLong sEncodeIds;
    private int mClipHeight;
    private int mClipWidth;
    protected IEglCore mEglCore;
    private int mEncodeHeight;
    private int mEncodeWidth;
    protected VideoLiveFilterContext mFilterContext;
    protected FullFrameRect mFullScreen;
    GlManager mGlManager;
    protected HardEncodeListner mHardEncoderListener;
    private int mInputHeight;
    private Constant.EncoderInputMode mInputMode;
    private int mInputWidth;
    protected IWindowSurface mInputWindowSurface;
    private RectF mLastScreenCropArea;
    private int mScreenHeight;
    private int mScreenWidth;
    VideoEncoderConfig mVideoEncoderConfig;
    protected HardSurfaceEncoder mVideoEncoderImpl;

    static {
        sEncodeIds = new AtomicLong(1);
    }

    public AbstractTextureMoiveEncoder(VideoLiveFilterContext r2, GlManager r3, HardEncodeListner r4) {
        this.mLastScreenCropArea = new RectF();
        this.mFilterContext = r2;
        this.mGlManager = r3;
        this.mEglCore = r3.getEglCore();
        this.mHardEncoderListener = r4;
        Context r5 = this.mFilterContext.getAndroidContext();
        this.mFilterContext.getAndroidContext();
        WindowManager r6 = (WindowManager) r5.getSystemService("window");
        Point r7 = new Point();
        r6.getDefaultDisplay().getRealSize(r7);
        this.mScreenWidth = r7.x;
        this.mScreenHeight = r7.y;
    }

    private boolean checkClipRatioChanged(int r3, int r4, int r5, int r6) {
        if (this.mInputWidth == r3) goto L5;
    L12:
        YMFLog.info(this, "[Encoder ]", "inputWidth:" + r3 + " inputHeight:" + r4 + " clipWidth:" + r5 + " clipHeight:" + r6);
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

    private void drawPeripherals(YYMediaSample r20) {
        FloatBuffer r2 = this.mFilterContext.mPeripheralsPosition.getPositionBuffer(false);
        FloatBuffer r4 = GlUtil.setFlipY(this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer());
        VideoRenderPosition r5 = this.mFilterContext.mPeripheralsPosition;
        if (r5.fillMode != 1) goto L5;
        r2 = r5.convertPositionBuffer(r20.mEncodeWidth, r20.mEncodeHeight, r5.srcWidth, r5.srcHeight);
        r4 = this.mFilterContext.mPeripheralsPosition.getDefaultTextureBuffer();
    L5:
        FullFrameRect r8 = this.mFullScreen;
        int r9 = this.mFilterContext.getBackgroundTextureId();
        float[] r10 = r20.mMainTransformer;
        int r11 = this.mFilterContext.getWatermarkTextureID();
        int r12 = this.mFilterContext.getDynamicTextureID();
        int r13 = r20.mSlaveTextureId;
        float[] r14 = r20.mSlaveTransformer;
        r8.drawFrame(r9, r10, r11, r12, r13, r14, r2, r4);
        if (this.mFilterContext.mPeripheralsOrientation == 1) goto L8;
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        this.mFullScreen.drawFrame(this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.mCameraPostion.getDefaultVertexBuffer(), this.mFilterContext.mCameraPostion.getDefaultTextureBuffer(), r20.mMainTransformer, -1, -1, -1, null, null, null);
        GLES20.glDisable(3042);
    L8:
        FloatBuffer r3 = this.mFilterContext.mCameraPostion.getDefaultTextureBuffer();
        VideoRenderPosition r6 = this.mFilterContext.mCameraPostion;
        if (r6.fillMode != 2) goto L18;
        int r7 = r6.dstWidth;
        if (r7 == 0) goto L15;
        int r15 = r6.dstHeight;
        if (r15 == 0) goto L15;
    L16:
        r3 = GlUtil.setFlipY(r6.convertTextureBuffer(r7, r15, r6.srcWidth, r6.srcHeight));
    L15:
        r7 = 1;
        r15 = 1;
    L18:
        if (r20.mCameraFacing == 1) goto L20;
    L22:
        FloatBuffer r16 = r3;
        this.mFullScreen.drawFrame(r20.mMasterTextureId, this.mFilterContext.mCameraPostion.getPositionBuffer(false), r16, r20.mMainTransformer, -1, -1, -1, null, null, null);
        return;
    L20:
        if (r20.mIsMirrorEnable == true) goto L22;
        r3 = GlUtil.setFlipX(r3);
        goto L22
    }

    private void setEncoderFlipY() {
        if (this.mFullScreen == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "encoder setEncoderFlipY");
        this.mFullScreen.setTextureFlipY(0);
        this.mFullScreen.setTextureFlipY(1);
        this.mFullScreen.setTextureFlipY(2);
        return;
    }

    public void adjustBitRate(int r2) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.adjustBitRate(r2);
        return;
    }

    public void createGlElementEnv() {
        if (this.mInputMode == Constant.EncoderInputMode.SURFACE) goto L8;
        String r0 = "createGlElementEnv nothing  buffer encoder ";
    L5:
        YMFLog.info(this, "[Encoder ]", r0);
        return;
    L8:
        if (this.mFilterContext.isUseYuvCapture() == false) goto L10;
        r0 = "createGlElementEnv nothing  yuv  capture ";
        goto L5
    L10:
        long r1 = System.currentTimeMillis();
        Texture2dProgram r4 = new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_2D_WITH_EXTRA_TXT_2);
        Drawable2d.Prefab r5 = Drawable2d.Prefab.FULL_RECTANGLE;
        float[] r6 = Drawable2d.FULL_RECTANGLE_TEX_COORDS;
        this.mFullScreen = new FullFrameRect(r4, r5, GlUtil.createFloatBuffer(r6), GlUtil.createFloatBuffer(r6));
        setEncoderFlipY();
        this.mInputWindowSurface = this.mEglCore.createWindowSurface(this.mVideoEncoderImpl.getInputSurface(), true);
        r0 = "createGlElementEnv success, cost time:" + (System.currentTimeMillis() - r1);
        goto L5
    }

    public void destoryGlElementEnvOnly() {
        YMFLog.info(this, "[Encoder ]", "destoryGlElementEnvOnly  begin");
        final CountDownLatch r1 = new CountDownLatch(1);
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L23;
        this.mFilterContext.getGLManager().getHandler().post(new AnonymousClass1(this, r1));
        r1.await();     // Catch: InterruptedException -> L7
    L19:
        YMFLog.info(this, "[Encoder ]", "destoryGlElementEnvOnly success");
        return;
    L7:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "destoryGlElementEnvOnly  .barrier.await exception:";
    L18:
        r2.append(r3);
        r2.append(e.toString());
        YMFLog.error(this, "[Encoder ]", r2.toString());
        goto L19
    L23:
    L16:
        e = e;
        r2 = new StringBuilder();
        r3 = "releaseEncoderAsync exception:";
        goto L18
    L10:
        if (this.mInputWindowSurface == null) goto L12;
        this.mGlManager.resetContext();     // Catch: Exception -> L16
        this.mInputWindowSurface.release();     // Catch: Exception -> L16
        this.mInputWindowSurface = null;     // Catch: Exception -> L16
    L12:
        FullFrameRect r4 = this.mFullScreen;     // Catch: Exception -> L16
        if (r4 == null) goto L19;
        r4.release(true);     // Catch: Exception -> L16
        this.mFullScreen = null;     // Catch: Exception -> L16
        goto L19
    }

    public void encodeFrame(YYMediaSample r3) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.feedEncoder(r3);
        onEncodedFrameFinished(r3.mYYPtsMillions);
        return;
    }

    @TargetApi(8)
    public void encodeFrame(YYMediaSample r7, int r8, int r9) {
        encodeFrame(r7, r8, r9, -1, null);
    }

    @TargetApi(8)
    public void encodeFrame(YYMediaSample r10, int r11, int r12, int r13, FloatBuffer r14) {
        YMFLiveStatisticManager.getInstance().beginEncode(r10.mStreamId, r10.mYYPtsMillions);
        if (this.mFilterContext != null) goto L44;
    L42:
        onEncodedFrameFinished(r10.mYYPtsMillions);
        return;
    L44:
        this.mInputWindowSurface.makeCurrent();     // Catch: Throwable -> L40
        GLES20.glViewport(0, 0, this.mVideoEncoderConfig.getEncodeWidth(), this.mVideoEncoderConfig.getEncodeHeight());     // Catch: Throwable -> L40
        GLES20.glClear(16640);     // Catch: Throwable -> L40
        RectF r0 = r10.mScreenCropArea;     // Catch: Throwable -> L40
        if (r0 == null) goto L15;
        if (r0.equals(this.mLastScreenCropArea) == true) goto L15;
        YMFLog.info(this, "[Encoder ]", "hard-ScreenLiveSession sample.mScreenCropArea:" + r10.mScreenCropArea);     // Catch: Throwable -> L40
        this.mLastScreenCropArea.set(r10.mScreenCropArea);     // Catch: Throwable -> L40
        if (this.mEncodeWidth != r10.mEncodeWidth) goto L11;
    L13:
        YMFLog.warn(this, "[Encoder ]", "hard-screen clip ratio and encode ratio not change at the same time...");     // Catch: Throwable -> L40
    L22:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L25;
        flip(r10);     // Catch: Throwable -> L40
        GLUtil.updateVertexBuffer(r14, r10.mPictureInPictureDisplayInfo);     // Catch: Throwable -> L40
        this.mFullScreen.drawFrame(r10.mMasterTextureId, r10.mMainTransformer, this.mFilterContext.getWatermarkTextureID(), this.mFilterContext.getDynamicTextureID(), r10.mSlaveTextureId, r10.mSlaveTransformer, r14, GlUtil.adjustDualCameraSlaveTexture(r10, this.mFilterContext.mCameraPreviewConfig.getWidth(), this.mFilterContext.mCameraPreviewConfig.getHeight()));     // Catch: Throwable -> L40
    L38:
        this.mInputWindowSurface.setPresentationTime((r10.mYYPtsMillions * 1000) * 1000);     // Catch: Throwable -> L40
        this.mInputWindowSurface.swapBuffers();     // Catch: Throwable -> L40
        goto L42
    L25:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_NORMAL) goto L27;
    L34:
        flip(r10);     // Catch: Throwable -> L40
        if (r10.mUseExternalVideoFrame == false) goto L37;
        this.mFullScreen.adjustVertex(r10.mWidth, r10.mHeight, r10.mClipWidth, r10.mClipHeight, r10.mExternalFrameScaleMode);     // Catch: Throwable -> L40
    L37:
        this.mFullScreen.drawFrame(r10.mMasterTextureId, r10.mMainTransformer, r11, r12, -1, null, null);     // Catch: Throwable -> L40
        goto L38
    L27:
        if (this.mFilterContext.getLiveMode() == LiveSessionType.LIVE_MODE_SCREEN_RECORD) goto L34;
        if (this.mFilterContext.getLiveMode() == LiveSessionType.LIVE_MODE_EXTERNAL) goto L34;
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_PERIPHERALS) goto L38;
        drawPeripherals(r10);     // Catch: Throwable -> L40
        goto L38
    L11:
        if (this.mEncodeHeight == r10.mEncodeHeight) goto L13;
        YMFLog.info(this, "[Encoder ]", "hard-ScreenLiveSession adjustTextureArea...");     // Catch: Throwable -> L40
        this.mFullScreen.adjustTextureArea(r10.mScreenCropArea, this.mScreenWidth, this.mScreenHeight, false);     // Catch: Throwable -> L40
    L15:
        if (r10.mScreenCropArea != null) goto L22;
        if (r10.mUseExternalVideoFrame == true) goto L22;
        if (checkClipRatioChanged(r10.mWidth, r10.mHeight, r10.mClipWidth, r10.mClipHeight) == false) goto L22;
        YMFLog.info(this, "[Encoder ]", "hard-VideoLiveSession adjustTexture...");     // Catch: Throwable -> L40
        this.mFullScreen.adjustTexture(r10.mWidth, r10.mHeight, r10.mClipWidth, r10.mClipHeight);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        YMFLog.error(this, "[Encoder ]", "encodeFrame exception:" + th.getMessage());
        goto L42
    }

    public void flip(YYMediaSample r4) {
        resetFlip();
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_DUALCAMERA) goto L37;
        int r0 = r4.mCameraFacing;
        if (r0 != 1) goto L21;
        if (r4.mOrientation != 2) goto L14;
        int r1 = r4.mOrginalCameraFacing;
        boolean r5 = r4.mIsMirrorEnable;
        if (r1 != r0) goto L12;
        if (r5 == true) goto L42;
    L40:
        flipXMasterPicture();
        return;
    L42:
        return;
    L12:
        if (r5 == false) goto L35;
    L28:
        flipXScreen();
        return;
    L35:
        flipXSlavePicture();
        return;
    L14:
        int r2 = r4.mOrginalCameraFacing;
        boolean r6 = r4.mIsMirrorEnable;
        if (r2 == r0) goto L18;
        if (r6 == true) goto L33;
        flipYScreenXMaster();
        return;
    L33:
        flipYScreen();
        return;
    L18:
        if (r6 == false) goto L40;
        return;
    L21:
        if (r4.mOrientation != 2) goto L29;
        int r3 = r4.mOrginalCameraFacing;
        boolean r7 = r4.mIsMirrorEnable;
        if (r3 != r0) goto L26;
        if (r7 == false) goto L35;
        return;
    L26:
        if (r7 == true) goto L28;
    L29:
        int r8 = r4.mOrginalCameraFacing;
        boolean r9 = r4.mIsMirrorEnable;
        if (r8 == r0) goto L34;
        if (r9 == true) goto L33;
        flipYScreenXSlave();
        return;
    L34:
        if (r9 == false) goto L35;
        return;
    L37:
        if (r4.mCameraFacing == 1) goto L39;
        return;
    L39:
        if (r4.mIsMirrorEnable == false) goto L40;
    }

    public void flipXMasterPicture() {
        this.mFullScreen.flipXMasterPicture();
    }

    public void flipXScreen() {
        this.mFullScreen.flipXScreen();
    }

    public void flipXSlavePicture() {
        this.mFullScreen.flipXSlavePicture();
    }

    public void flipYScreen() {
        this.mFullScreen.flipYScreen();
    }

    public void flipYScreenXMaster() {
        this.mFullScreen.flipYScreenXMaster();
    }

    public void flipYScreenXSlave() {
        this.mFullScreen.flipYScreenXSlave();
    }

    public boolean getCacheEncodedData() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 != null) goto L5;
        YMFLog.info(this, "[Encoder ]", "getCacheEncodedData mVideoEncoderImpl == null!");
        return false;
    L5:
        return r0.getCacheEncodedData();
    }

    public String getMediaFormat() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getFormat();
    }

    public void onEncodedFrameFinished(long r3) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.drainEncoder(r3, false);
        return;
    }

    public void recoverCachedPtsList(long r2) {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.recoverCachedPtsList(r2);
        return;
    }

    public void releaseEncoder() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.drainEncoder(0, true);
        this.mVideoEncoderImpl.deInit();
        this.mVideoEncoderImpl = null;
    L6:
        if (this.mInputWindowSurface == null) goto L8;
        this.mGlManager.resetContext();
        this.mInputWindowSurface.release();
        this.mInputWindowSurface = null;
    L8:
        FullFrameRect r1 = this.mFullScreen;
        if (r1 == null) goto L11;
        r1.release(true);
        this.mFullScreen = null;
    L11:
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
    }

    public void releaseEncoderAsync() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L5;
        r0.deInit();
        this.mVideoEncoderImpl = null;
    L5:
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        YMFLog.info(this, "[Encoder ]", "releaseEncoderAsync done");
    }

    public void requestSyncFrame() {
        HardSurfaceEncoder r0 = this.mVideoEncoderImpl;
        if (r0 == null) goto L6;
        r0.requestSyncFrame();
        return;
    }

    public void resetFlip() {
        this.mFullScreen.resetFlip();
    }

    public void setEncoderFlipX(int r2) {
        if (this.mFullScreen == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "encoder setEncoderFlipX");
        this.mFullScreen.setTextureFlipX(0);
        return;
    }

    public void setEncoderInputMode(Constant.EncoderInputMode r1) {
        this.mInputMode = r1;
    }

    public long startEncode(VideoEncoderConfig r10) {
        long r1 = sEncodeIds.incrementAndGet();
        this.mVideoEncoderConfig = r10;
    L17:
        th = move-exception;
        releaseEncoder();
        YMFLog.error(this, "[Encoder ]", "start video encoder fail, exception: " + th.getMessage());
        return -1;
    L4:
        if (r10.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L7;
        HardSurfaceEncoder r5 = new H264SurfaceEncoder(r1);     // Catch: Throwable -> L17
    L6:
        this.mVideoEncoderImpl = r5;     // Catch: Throwable -> L17
        if (this.mVideoEncoderImpl.init(r10, this.mHardEncoderListener, this.mInputMode) == true) goto L11;
        YMFLog.error(this, "[Encoder ]", "videocodec init fail");     // Catch: Throwable -> L17
        releaseEncoder();     // Catch: Throwable -> L17
        return -1;
    L11:
        if (this.mInputMode != Constant.EncoderInputMode.SURFACE) goto L13;
        Texture2dProgram r6 = new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_2D_WITH_EXTRA_TXT_2);     // Catch: Throwable -> L17
        Drawable2d.Prefab r7 = Drawable2d.Prefab.FULL_RECTANGLE;     // Catch: Throwable -> L17
        float[] r8 = Drawable2d.FULL_RECTANGLE_TEX_COORDS;     // Catch: Throwable -> L17
        this.mFullScreen = new FullFrameRect(r6, r7, GlUtil.createFloatBuffer(r8), GlUtil.createFloatBuffer(r8));     // Catch: Throwable -> L17
        setEncoderFlipY();     // Catch: Throwable -> L17
        this.mInputWindowSurface = this.mEglCore.createWindowSurface(this.mVideoEncoderImpl.getInputSurface(), true);     // Catch: Throwable -> L17
    L13:
        YMFLog.info(this, "[Encoder ]", "start video encoder success");     // Catch: Throwable -> L17
        return r1;
    L7:
        r5 = new H265SurfaceEncoder(r1);     // Catch: Throwable -> L17
        goto L6
    }

    public long startEncoerAsync(VideoEncoderConfig r9) {
        long r1 = sEncodeIds.incrementAndGet();
        this.mVideoEncoderConfig = r9;
    L13:
        th = move-exception;
        releaseEncoderAsync();
        YMFLog.error(this, "[Encoder ]", "start video encoder exception:" + th.getMessage());
        return -1;
    L4:
        if (r9.mEncodeType != VideoEncoderType.HARD_ENCODER_H264) goto L7;
        HardSurfaceEncoder r5 = new H264SurfaceEncoder(r1);     // Catch: Throwable -> L13
    L6:
        this.mVideoEncoderImpl = r5;     // Catch: Throwable -> L13
        if (this.mVideoEncoderImpl.init(r9, this.mHardEncoderListener, this.mInputMode) == false) goto L11;
        return r1;
    L11:
        YMFLog.error(this, "[Encoder ]", "videocodec init fail");     // Catch: Throwable -> L13
        releaseEncoderAsync();     // Catch: Throwable -> L13
        return -1;
    L7:
        r5 = new H265SurfaceEncoder(r1);     // Catch: Throwable -> L13
        goto L6
    }

    public void stopEncoder() {
    }
}
