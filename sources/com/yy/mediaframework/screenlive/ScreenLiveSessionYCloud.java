package com.yy.mediaframework.screenlive;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.util.DisplayMetrics;
import android.view.Surface;
import android.view.WindowManager;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IEncoderListener;
import com.yy.mediaframework.ILiveSession;
import com.yy.mediaframework.YYVideoSDK;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.filters.ClipFilter;
import com.yy.mediaframework.filters.GPUPreprocessFilter;
import com.yy.mediaframework.filters.GlLoadImageFilter;
import com.yy.mediaframework.filters.ImageCaptureFilter;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.ScreenCaptureFilter;
import com.yy.mediaframework.filters.VideoEncoderGroupFilter;
import com.yy.mediaframework.filters.VideoEndPointFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.filters.YMFCaptureReplaceImageFilter;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.screenshot.ScreenShot;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
@TargetApi(21)
public class ScreenLiveSessionYCloud implements IEncoderListener, ILiveSession, ScreenSurfaceCallback {
    private YMFCaptureReplaceImageFilter mCaptureReplaceImageFilter;
    private ClipFilter mCliperFilter;
    private VideoEncoderGroupFilter mEncoderGroupFilter;
    private WeakReference<IEncoderListener> mEncoderListener;
    private VideoEndPointFilter mEndPointFilter;
    private VideoLiveFilterContext mFilterContext;
    private GlLoadImageFilter mGlLoadImageFilter;
    private AtomicBoolean mHardwareEncoderAvailable;
    private ImageCaptureFilter mImageCaptureFilter;
    private long mLastCountTime;
    private MediaProjection mMediaProjection;
    private GPUPreprocessFilter mPreprocessFilter;
    private ScreenCaptureFilter mScreenCaptureFilter;
    private Surface mSurface;
    private VideoEncoderConfig mVideoEncoderConfig;
    private VirtualDisplay mVirtualDisplay;
    private float mWaterMakeH;
    private float mWaterMakeW;
    private float mWaterMakeX;
    private float mWaterMakeY;
    private Bitmap mWaterMarkBitmap;

    public ScreenLiveSessionYCloud(Context r4, Constant.VideoStreamType r5) {
        this.mEncoderListener = new WeakReference(null);
        this.mHardwareEncoderAvailable = new AtomicBoolean(true);
        this.mLastCountTime = 0;
        this.mWaterMakeW = 0.0f;
        this.mWaterMakeH = 0.0f;
        this.mWaterMakeX = 0.0f;
        this.mWaterMakeY = 0.0f;
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        YMFLog.info(this, "[Procedur]", "ScreenLiveSessionYCloud construct begin");
        VideoLiveFilterContext r1 = new VideoLiveFilterContext(r4, r5);
        this.mFilterContext = r1;
        r1.setLiveMode(LiveSessionType.LIVE_MODE_SCREEN_RECORD);
        this.mFilterContext.setAndroidContext(r4);
        this.mPreprocessFilter = new GPUPreprocessFilter(this.mFilterContext);
        VideoEncoderGroupFilter r6 = new VideoEncoderGroupFilter(this.mFilterContext, this);
        this.mEncoderGroupFilter = r6;
        r6.setEncoderListener(this);
        getScreenBaseInfo(r4);
        VideoLiveFilterContext r7 = this.mFilterContext;
        r7.setScreenShot(new ScreenShot(r4, r7));
        ScreenCaptureFilter r8 = new ScreenCaptureFilter(this.mFilterContext, r4.getApplicationContext());
        this.mScreenCaptureFilter = r8;
        r8.addScreenSurfaceCallback(this);
        this.mCliperFilter = new ClipFilter();
        this.mGlLoadImageFilter = new GlLoadImageFilter();
        this.mImageCaptureFilter = new ImageCaptureFilter(this.mFilterContext, 3);
        this.mEndPointFilter = new VideoEndPointFilter(this.mFilterContext);
        YMFCaptureReplaceImageFilter r9 = new YMFCaptureReplaceImageFilter(this.mFilterContext);
        this.mCaptureReplaceImageFilter = r9;
        this.mPreprocessFilter.addDownStream(r9.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter)));
        this.mScreenCaptureFilter.addDownStream(this.mPreprocessFilter).addDownStream(this.mEndPointFilter);
        this.mImageCaptureFilter.addDownStream(this.mGlLoadImageFilter.addDownStream(this.mCliperFilter));
        this.mFilterContext.getGlManager().registerFilter(this.mPreprocessFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mScreenCaptureFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mImageCaptureFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mGlLoadImageFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mPreprocessFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mCliperFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEndPointFilter);
        this.mFilterContext.getGLManager().registerFilter(this.mCaptureReplaceImageFilter);
        YMFLog.info(this, "[Procedur]", "ScreenLiveSessionYCloud construct done");
    }

    static /* synthetic */ VideoLiveFilterContext access$000(ScreenLiveSessionYCloud r0) {
        return r0.mFilterContext;
    }

    static /* synthetic */ VideoEncoderGroupFilter access$100(ScreenLiveSessionYCloud r0) {
        return r0.mEncoderGroupFilter;
    }

    static /* synthetic */ VideoEncoderConfig access$200(ScreenLiveSessionYCloud r0) {
        return r0.mVideoEncoderConfig;
    }

    static /* synthetic */ GPUPreprocessFilter access$300(ScreenLiveSessionYCloud r0) {
        return r0.mPreprocessFilter;
    }

    static /* synthetic */ WeakReference access$402(ScreenLiveSessionYCloud r0, WeakReference r1) {
        r0.mEncoderListener = r1;
        return r1;
    }

    static /* synthetic */ ScreenCaptureFilter access$500(ScreenLiveSessionYCloud r0) {
        return r0.mScreenCaptureFilter;
    }

    static /* synthetic */ ImageCaptureFilter access$600(ScreenLiveSessionYCloud r0) {
        return r0.mImageCaptureFilter;
    }

    static /* synthetic */ YMFCaptureReplaceImageFilter access$700(ScreenLiveSessionYCloud r0) {
        return r0.mCaptureReplaceImageFilter;
    }

    private void getScreenBaseInfo(Context r3) {
        DisplayMetrics r0 = new DisplayMetrics();
        ((WindowManager) r3.getSystemService("window")).getDefaultDisplay().getMetrics(r0);
        VideoLiveFilterContext r4 = this.mFilterContext;
        r4.mScreenWidth = r0.widthPixels;
        r4.mScreenHeight = r0.heightPixels;
        r4.mScreenDensityDpi = r0.densityDpi;
        YMFLog.info(this, "[SCapture]", "getScreenBaseInfo, mScreenWidth:" + this.mFilterContext.mScreenWidth + " ,mScreenHeight:" + this.mFilterContext.mScreenHeight + " ,mScreenDensityDpi:" + this.mFilterContext.mScreenDensityDpi);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void adjustEncoderBitrate(int r3) {
        if (this.mEncoderGroupFilter == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mEncoderGroupFilter.adjustBitRate((r3 + 999) / 1000);
        return;
    }

    @Override // com.yy.mediaframework.screenlive.ScreenSurfaceCallback
    public void attachSurface(Surface r2) {
        this.mVirtualDisplay.setSurface(r2);
    }

    public void changeScreenLiveMode(final boolean r3, final Bitmap r4) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 != null) goto L6;
        YMFLog.warn(this, "[SCapture]", "changeScreenLiveMode, normal:" + r3 + " mFilterContext == null");
        return;
    L6:
        r0.getGlManager().post(new AnonymousClass17(this, r3, r4));
    }

    @Override // com.yy.mediaframework.screenlive.ScreenSurfaceCallback
    public void detachSurface() {
        this.mVirtualDisplay.setSurface(null);
    }

    public void imageFrameAvailable(ByteBuffer r2, int r3, int r4, int r5) {
        if (this.mImageCaptureFilter == null) goto L6;
        r2.position(0);
        this.mImageCaptureFilter.onImageAvailable(r2, r3, r4, r5);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public boolean isHardwareEncoderAvailable() {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable get status:" + this.mHardwareEncoderAvailable.get());
        return this.mHardwareEncoderAvailable.get();
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeEncParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFirstFrame() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeFirstFrame();
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r7) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if ((System.currentTimeMillis() - this.mLastCountTime) < 6000) goto L5;
        this.mLastCountTime = System.currentTimeMillis();
        YMFLog.info(this, "[Encoder ]", "onEncodeFrameData, listener:" + r0);
    L5:
        if (r0 == null) goto L8;
        r0.onEncodeFrameData(r7);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeResolution(int r2, int r3, int r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeResolution(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeStat(YMFEncoderStatisticInfo r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeStat(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderSwitch() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r2, int r3, VideoEncoderConfig r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncoderTypeChanged(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L5;
        r0.onHardEncoderError();
    L5:
        YMFLog.info(this, "[Encoder ]", "onHardEncoderError in ScreenLiveSessionYCloud");
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r13, int r14) {
        YMFLog.info(this, "[Beauty  ]", "onWaterMarkSizeChange w:" + r13 + " h:" + r14 + "(" + this.mWaterMakeX + "," + this.mWaterMakeY + "," + this.mWaterMakeW + "," + this.mWaterMakeH + ")");
        float r0 = this.mWaterMakeH;
        if (r0 == 0.0d) goto L11;
        float r1 = this.mWaterMakeW;
        if (r1 == 0.0d) goto L12;
        Bitmap r2 = this.mWaterMarkBitmap;
        if (r2 == null) goto L13;
        float r3 = r13;
        int r9 = (int) (this.mWaterMakeX * r3);
        float r4 = r14;
        int r10 = (int) (this.mWaterMakeY * r4);
        float r5 = ((int) (r3 * r1)) / r2.getWidth();
        float r6 = ((int) (r4 * r0)) / this.mWaterMarkBitmap.getHeight();
        Matrix r7 = new Matrix();
        r7.postScale(r5, r6);
        Bitmap r8 = this.mWaterMarkBitmap;
        setWaterMark(new WaterMark(Bitmap.createBitmap(r8, 0, 0, r8.getWidth(), this.mWaterMarkBitmap.getHeight(), r7, false), r13, r14, r9, r10, WaterMark.Align.LeftTop));
        return;
    L13:
        return;
    L12:
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void requestIFrame() {
        YMFLog.info(this, "[Encoder ]", "requestIFrame");
        this.mFilterContext.getGLManager().post(new AnonymousClass9(this));
    }

    public void setAbroadNetWorkStrategy(boolean r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setAbroadNetWorkStrategy(r2);
        return;
    }

    public void setCaptureReplaceImage(final Bitmap r3) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(new AnonymousClass18(this, r3));
        return;
    }

    public void setCaptureResolution(final int r3, final int r4) {
        YMFLog.info(this, "[SCapture]", " setCaptureResolution, width:" + r3 + " ,height:" + r4);
        this.mFilterContext.getGlManager().post(new AnonymousClass15(this, r3, r4));
    }

    public void setDeltaYYPtsMillions(final long r3) {
        YMFLog.info(this, "[Encoder ]", "setDeltaYYPtsMillions:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass16(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setDynamicTexture(final IDynamicTexture r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass7(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderConfig(VideoEncoderConfig r2) {
        this.mVideoEncoderConfig = r2;
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L5;
        VideoEncoderConfig r3 = this.mVideoEncoderConfig;
        r3.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        this.mFilterContext.mVideoEncoderConfig.mEncodeParameter = "";
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderListener(final IEncoderListener r3) {
        if (r3 != null) goto L6;
        YMFLog.info(this, "[Encoder ]", "set encodelistener:" + r3);
        this.mEncoderListener = new WeakReference(r3);
        if (r3 == null) goto L8;
        r3.onEncodeEncParam(this.mFilterContext.getEncodeParamTipsMgr().getParam());
        return;
    L8:
        return;
    L6:
        this.mFilterContext.getGLManager().post(new AnonymousClass5(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setHardwareEncoderAvailable(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable set status:" + r3);
        this.mHardwareEncoderAvailable.set(r3);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowDelayMode(final boolean r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass10(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowStreamEncoderConfigs(final List<YMFLowStreamEncoderConfig> r3, final boolean r4) {
        this.mFilterContext.getGLManager().post(new AnonymousClass4(this, r3, r4));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setNetworkBitrateSuggest(final int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mFilterContext.getGLManager().post(new AnonymousClass8(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setResolutionModifyConfigs(final List<ResolutionModifyConfig> r3, final int r4) {
        this.mFilterContext.getGlManager().post(new AnonymousClass11(this, r3, r4));
    }

    public void setScreenCropArea(RectF r3) {
        YMFLog.info(this, "[SCapture]", "setScreenCropArea...rectF:" + r3 + " ,mScreenCaptureFilter:" + this.mScreenCaptureFilter);
        ScreenCaptureFilter r0 = this.mScreenCaptureFilter;
        if (r0 == null) goto L6;
        r0.setScreenCropArea(r3);
        return;
    }

    public void setSelfMode(boolean r3) {
        YMFLog.info(this, "[SCapture]", "setSelfMode,isSelfMode:" + r3);
        if (r3 == true) goto L5;
        this.mScreenCaptureFilter.startCapture();
        return;
    L5:
        this.mScreenCaptureFilter.stopCapture();
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setWaterMark(Bitmap r19, int r20, int r21) {
        if (this.mVideoEncoderConfig != null) goto L5;
        return;
    L5:
        StringBuilder r4 = new StringBuilder();
        r4.append("setWaterMark, bitmap==null? ");
        if (r19 != null) goto L8;
        String r5 = "y";
    L9:
        r4.append(r5);
        r4.append("<");
        r4.append(r20);
        r4.append(".");
        r4.append(r21);
        r4.append(">");
        YMFLog.info(this, "[Beauty  ]", r4.toString());
        this.mWaterMarkBitmap = r19;
        if (r19 != null) goto L14;
        setWaterMark(null);
        return;
    L14:
        if ((r19.getWidth() + r20) > this.mVideoEncoderConfig.mEncodeWidth) goto L20;
        int r6 = r19.getHeight() + r21;
        VideoEncoderConfig r7 = this.mVideoEncoderConfig;
        int r8 = r7.mEncodeHeight;
        if (r6 > r8) goto L20;
        this.mWaterMakeX = r20 / r7.mEncodeWidth;
        this.mWaterMakeY = r21 / r8;
        this.mWaterMakeW = r19.getWidth() / this.mVideoEncoderConfig.mEncodeWidth;
        float r1 = r19.getHeight();
        VideoEncoderConfig r2 = this.mVideoEncoderConfig;
        int r3 = r2.mEncodeHeight;
        float r9 = r1 / r3;
        this.mWaterMakeH = r9;
        int r10 = r2.mEncodeWidth;
        int r11 = (int) (r10 * this.mWaterMakeX);
        int r12 = (int) (r3 * this.mWaterMakeY);
        float r13 = ((int) (r10 * this.mWaterMakeW)) / this.mWaterMarkBitmap.getWidth();
        float r14 = ((int) (r3 * r9)) / this.mWaterMarkBitmap.getHeight();
        Matrix r15 = new Matrix();
        r15.postScale(r13, r14);
        Bitmap r16 = this.mWaterMarkBitmap;
        Bitmap r17 = Bitmap.createBitmap(r16, 0, 0, r16.getWidth(), this.mWaterMarkBitmap.getHeight(), r15, false);
        VideoEncoderConfig r18 = this.mVideoEncoderConfig;
        setWaterMark(new WaterMark(r17, r18.mEncodeWidth, r18.mEncodeHeight, r11, r12, WaterMark.Align.LeftTop));
        return;
    L20:
        YMFLog.error(this, "[Encoder ]", "setWaterMark error:" + r19.getWidth() + "+" + r20 + ">" + this.mVideoEncoderConfig.mEncodeWidth + " OR " + r19.getHeight() + "+" + r21 + ">" + this.mVideoEncoderConfig.mEncodeHeight);
        setWaterMark(null);
        return;
    L8:
        r5 = "n";
        goto L9
    }

    public void setWaterMark(final WaterMark r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setWaterMark, waterMark==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Beauty  ]", r0.toString());
        this.mFilterContext.getGLManager().post(new AnonymousClass6(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    public void startCapture(MediaProjection r3) {
        YMFLog.info(this, "[SCapture]", "startCapture...");
        this.mMediaProjection = r3;
        this.mFilterContext.getGLManager().post(new AnonymousClass12(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void startEncoder() {
        YMFLog.info(this, "[Encoder ]", "startEncoder...");
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        YMFLog.info(this, "[SCapture]", "ScreenLiveSessionYCloud stopAndRelease begin");
        this.mScreenCaptureFilter.stopCapture();
        this.mFilterContext.getGLManager().getHandler().removeCallbacksAndMessages(null);
        this.mFilterContext.getGLManager().post(new AnonymousClass14(this));
        YMFLog.info(this, "[SCapture]", "ScreenLiveSessionYCloud stopAndRelease done");
    }

    public void stopCapture() {
        this.mMediaProjection = null;
        YMFLog.info(this, "[SCapture]", "stopCapture...");
        this.mFilterContext.getGLManager().post(new AnonymousClass13(this));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopEncoder() {
        YMFLog.info(this, "[Encoder ]", "stopEncoder...");
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this));
    }

    @Override // com.yy.mediaframework.screenlive.ScreenSurfaceCallback
    public void surfaceChange(Surface r4) {
        VirtualDisplay r5 = this.mVirtualDisplay;
        VideoLiveFilterContext r0 = this.mFilterContext;
        r5.resize(r0.mVirtualDisplayWidth, r0.mVirtualDisplayHeight, r0.mScreenDensityDpi);
        YMFLog.info(this, "[Preview ]", "surfaceChange,resize width:" + this.mFilterContext.mVirtualDisplayWidth + " , height:" + this.mFilterContext.mVirtualDisplayHeight);
        YMFLiveStatisticManager.getInstance().setCaptureRealResolutionWidth(0, this.mFilterContext.mVirtualDisplayWidth);
        YMFLiveStatisticManager.getInstance().setCaptureRealResolutionHeight(0, this.mFilterContext.mVirtualDisplayHeight);
    }

    @Override // com.yy.mediaframework.screenlive.ScreenSurfaceCallback
    public void surfaceCreated(Surface r11) {
        YMFLog.info(this, "[Preview ]", "surfaceCreated");
        this.mSurface = r11;
        if (this.mVirtualDisplay != null) goto L6;
        YMFLog.info(this, "[Preview ]", "createVirtualDisplay, width:" + this.mFilterContext.mVirtualDisplayWidth + " , height:" + this.mFilterContext.mVirtualDisplayHeight);
        MediaProjection r1 = this.mMediaProjection;
        String r2 = getClass().getName();
        VideoLiveFilterContext r12 = this.mFilterContext;
        this.mVirtualDisplay = r1.createVirtualDisplay(r2, r12.mVirtualDisplayWidth, r12.mVirtualDisplayHeight, r12.mScreenDensityDpi, 16, this.mSurface, null, null);
        return;
    }

    @Override // com.yy.mediaframework.screenlive.ScreenSurfaceCallback
    public void surfaceDestroyed(Surface r2) {
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed");
        VirtualDisplay r3 = this.mVirtualDisplay;
        if (r3 == null) goto L6;
        r3.release();
        VideoLiveFilterContext r4 = this.mFilterContext;
        r4.mVirtualDisplayWidth = 0;
        r4.mVirtualDisplayHeight = 0;
        this.mVirtualDisplay = null;
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void takeScreenShot(ScreenShotCallback r2) {
        this.mFilterContext.getScreenShot().setCallback(r2);
    }
}
