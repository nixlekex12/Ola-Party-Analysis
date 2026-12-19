package com.yy.mediaframework;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.base.YYUserLiveConfig;
import com.yy.mediaframework.facedetection.CameraPreviewCallbackHost;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.filters.AbstractYYMediaFilter;
import com.yy.mediaframework.filters.CameraCaptureFilter;
import com.yy.mediaframework.filters.ClipFilter;
import com.yy.mediaframework.filters.ExternalDecoderFilter;
import com.yy.mediaframework.filters.GPUPreprocessFilter;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.OriginDataEntryFilter;
import com.yy.mediaframework.filters.PeripheralsDecoderFilter;
import com.yy.mediaframework.filters.PreviewFilter;
import com.yy.mediaframework.filters.VideoEncoderGroupFilter;
import com.yy.mediaframework.filters.VideoEndPointFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.filters.YMFCaptureReplaceImageFilter;
import com.yy.mediaframework.filters.YMFNV21ToTextureFilter;
import com.yy.mediaframework.filters.YMFProcessGroupFilter;
import com.yy.mediaframework.gles.EglFactory;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.AbstractSurfaceInfo;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.ExternalDecodeInfo;
import com.yy.mediaframework.model.ExternalYYMediaSample;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.YMFPreviewView;
import com.yy.mediaframework.screenshot.ScreenShot;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class VideoLiveSessionYCloud implements IYYVideoSurfaceInfoListener, IEncoderListener, ILiveSession, SurfaceHolder.Callback, CameraListener, IMediaCodecUpload, GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo, GetAnchorStatInfoInterface.IGetImageFilterInfo {
    private float mBeautyIntensity;
    private WeakReference<CameraListener> mCameraListener;
    private SurfaceView mCameraSurfaceView;
    public CameraCaptureFilter mCaptureFilter;
    public YMFCaptureReplaceImageFilter mCaptureReplaceImageFilter;
    public ClipFilter mCliperFilter;
    private IDynamicTexture mDynamicTexture;
    public VideoEncoderGroupFilter mEncoderGroupFilter;
    private WeakReference<IEncoderListener> mEncoderListener;
    public VideoEndPointFilter mEndPointFilter;
    public ExternalDecoderFilter mExternalDecoderFilter;
    public VideoLiveFilterContext mFilterContext;
    private FilterType mFilterType;
    private AtomicBoolean mHardwareEncoderAvailable;
    private YMFNV21ToTextureFilter mNv21ToTextureFilter;
    private OriginDataEntryFilter mOriginDataFilter;
    public PeripheralsDecoderFilter mPeripheralsDecoderFilter;
    public GPUPreprocessFilter mPreprocessFilter;
    private CameraPreviewCallbackHost mPreviewCallbackHost;
    public PreviewFilter mPreviewFilter;
    public YMFProcessGroupFilter mProcessGroupFilter;
    private RotationVectorSensor mRotationVectorSensor;
    private ScreenShot mScreenShot;
    private int mSurfaceHeight;
    private Object mSurfaceSync;
    private int mSurfaceWidth;
    public VideoEncoderConfig mTmpAssignVideoEncoderConfig;
    public VideoEncoderConfig mTmpVideoEncoderConfig;
    private VideoEncoderConfig mVideoEncoderConfig;
    private float mWaterMakeH;
    private float mWaterMakeW;
    private float mWaterMakeX;
    private float mWaterMakeY;
    private Bitmap mWaterMarkBitmap;

    public VideoLiveSessionYCloud(Context r5, Constant.VideoStreamType r6) {
        this.mEncoderListener = new WeakReference(null);
        this.mCameraListener = new WeakReference(null);
        this.mHardwareEncoderAvailable = new AtomicBoolean(true);
        this.mRotationVectorSensor = null;
        this.mCameraSurfaceView = null;
        this.mScreenShot = null;
        this.mFilterType = FilterType.Normal;
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        this.mDynamicTexture = null;
        this.mSurfaceSync = new Object();
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mWaterMakeW = 0.0f;
        this.mWaterMakeH = 0.0f;
        this.mWaterMakeX = 0.0f;
        this.mWaterMakeY = 0.0f;
        this.mPreviewCallbackHost = new CameraPreviewCallbackHost();
        this.mOriginDataFilter = null;
        this.mTmpVideoEncoderConfig = null;
        this.mTmpAssignVideoEncoderConfig = null;
        Object r0 = this.mSurfaceSync;
        monitor-enter(r0);
        VideoLiveFilterContext r1 = new VideoLiveFilterContext(r5, r6);     // Catch: Throwable -> L34
        this.mFilterContext = r1;     // Catch: Throwable -> L34
        r1.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);     // Catch: Throwable -> L34
        this.mFilterContext.setAndroidContext(r5);     // Catch: Throwable -> L34
        RotationVectorSensor r7 = new RotationVectorSensor(r5);     // Catch: Throwable -> L34
        this.mRotationVectorSensor = r7;     // Catch: Throwable -> L34
        this.mFilterContext.setRvSensor(r7);     // Catch: Throwable -> L34
        ScreenShot r8 = new ScreenShot(r5, this.mFilterContext);     // Catch: Throwable -> L34
        this.mScreenShot = r8;     // Catch: Throwable -> L34
        this.mFilterContext.setScreenShot(r8);     // Catch: Throwable -> L34
        this.mCaptureFilter = new CameraCaptureFilter(this.mFilterContext);     // Catch: Throwable -> L34
        this.mCliperFilter = new ClipFilter();     // Catch: Throwable -> L34
        this.mCaptureReplaceImageFilter = new YMFCaptureReplaceImageFilter(this.mFilterContext);     // Catch: Throwable -> L34
        if (this.mFilterContext.isYuvTextureMode() == false) goto L9;
        this.mNv21ToTextureFilter = new YMFNV21ToTextureFilter(this.mFilterContext);     // Catch: Throwable -> L34
        this.mPreprocessFilter = new GPUPreprocessFilter(this.mFilterContext);     // Catch: Throwable -> L34
        PreviewFilter r9 = new PreviewFilter(this.mFilterContext);     // Catch: Throwable -> L34
    L7:
        this.mPreviewFilter = r9;     // Catch: Throwable -> L34
    L12:
        this.mEncoderGroupFilter = new VideoEncoderGroupFilter(this.mFilterContext, this);     // Catch: Throwable -> L34
        this.mEndPointFilter = new VideoEndPointFilter(this.mFilterContext);     // Catch: Throwable -> L34
        this.mEncoderGroupFilter.setEncoderListener(this);     // Catch: Throwable -> L34
        monitor-exit(r0);     // Catch: Throwable -> L34
        if (this.mFilterContext.isYuvTextureMode() == false) goto L19;
        YMFLog.info(this, "[Procedur]", "mFilterContext.isYuvTextureMode:true ");
        CameraCaptureFilter r10 = this.mCaptureFilter;
        AbstractYYMediaFilter r11 = this.mNv21ToTextureFilter;
        AbstractYYMediaFilter r2 = this.mPreprocessFilter.addDownStream(this.mCaptureReplaceImageFilter.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter).addDownStream(this.mPreviewFilter))).addDownStream(this.mEndPointFilter);
    L17:
        r10.addDownStream(r11.addDownStream(r2));
        this.mFilterContext.getGlManager().registerFilter(this.mPeripheralsDecoderFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mExternalDecoderFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mCaptureFilter);
        if (this.mFilterContext.isYuvTextureMode() == false) goto L29;
        this.mFilterContext.getGlManager().registerFilter(this.mNv21ToTextureFilter);
    L26:
        this.mFilterContext.getGlManager().registerFilter(this.mPreviewFilter);
        GlManager r12 = this.mFilterContext.getGlManager();
        AbstractYYMediaFilter r13 = this.mPreprocessFilter;
    L27:
        r12.registerFilter(r13);
        this.mFilterContext.getGlManager().registerFilter(this.mCliperFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEndPointFilter);
        this.mFilterContext.getGLManager().registerFilter(this.mCaptureReplaceImageFilter);
        UploadStatManager.getInstance().setIGetCurrentCameraStatInfo(this);
        UploadStatManager.getInstance().setIGetImageFilterInfo(this);
        YMFLog.info(this, "[Procedur]", "videoLiveSession #### use " + this.mFilterContext.getVideoFlowInfomation() + " isEmulator:" + YYVideoSDK.getInstance().mIsEmulator);
        return;
    L29:
        if (this.mFilterContext.isUseYuvCapture() == false) goto L26;
        r12 = this.mFilterContext.getGlManager();
        r13 = this.mProcessGroupFilter;
        goto L27
    L19:
        if (this.mFilterContext.isUseYuvCapture() == true) goto L21;
        YMFLog.info(this, "[Procedur]", "mFilterContext.isYuvTextureMode:false,YuvCapture:false ");
        r10 = this.mCaptureFilter;
        AbstractYYMediaFilter r14 = this.mPreprocessFilter;
        AbstractYYMediaFilter r3 = this.mCaptureReplaceImageFilter;
        AbstractYYMediaFilter r4 = this.mCliperFilter.addDownStream(this.mEncoderGroupFilter);
        IMediaFilter r15 = this.mPreviewFilter;
    L22:
        r11 = r14.addDownStream(r3.addDownStream(r4.addDownStream(r15)));
        r2 = this.mEndPointFilter;
        goto L17
    L21:
        YMFLog.info(this, "[Procedur]", "mFilterContext.isYuvTextureMode:false,YuvCapture:true");
        r10 = this.mCaptureFilter;
        r14 = this.mCaptureReplaceImageFilter;
        r3 = this.mCliperFilter;
        r4 = this.mProcessGroupFilter;
        r15 = this.mEncoderGroupFilter;
        goto L22
    L9:
        if (this.mFilterContext.isUseYuvCapture() == true) goto L11;
        this.mPreprocessFilter = new GPUPreprocessFilter(this.mFilterContext);     // Catch: Throwable -> L34
        r9 = new PreviewFilter(this.mFilterContext);     // Catch: Throwable -> L34
        goto L7
    L11:
        this.mProcessGroupFilter = new YMFProcessGroupFilter(this.mFilterContext);     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ CameraPreviewCallbackHost access$000(VideoLiveSessionYCloud r0) {
        return r0.mPreviewCallbackHost;
    }

    static /* synthetic */ int access$102(VideoLiveSessionYCloud r0, int r1) {
        r0.mSurfaceWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$202(VideoLiveSessionYCloud r0, int r1) {
        r0.mSurfaceHeight = r1;
        return r1;
    }

    static /* synthetic */ SurfaceView access$300(VideoLiveSessionYCloud r0) {
        return r0.mCameraSurfaceView;
    }

    static /* synthetic */ WeakReference access$402(VideoLiveSessionYCloud r0, WeakReference r1) {
        r0.mEncoderListener = r1;
        return r1;
    }

    static /* synthetic */ VideoEncoderConfig access$500(VideoLiveSessionYCloud r0) {
        return r0.mVideoEncoderConfig;
    }

    private boolean isUse(float r2) {
        if (r2 <= 1.0E-5f) goto L5;
        return true;
    L5:
        return false;
    }

    private void startPreview(final int r9, final int r10, final int r11, final CameraInterface.CameraResolutionMode r12) {
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this, r9, r10, r11, r12));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void adjustEncoderBitrate(int r3) {
        if (this.mEncoderGroupFilter == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mEncoderGroupFilter.adjustBitRate((r3 + 999) / 1000);
        return;
    }

    public void assignEncoderConfig(VideoEncoderConfig r3) {
        YMFLog.info(this, "[Encoder ]", "assignEncoderConfig:" + r3.toString());
        this.mVideoEncoderConfig = r3;
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L6;
        VideoEncoderConfig r4 = this.mVideoEncoderConfig;
        r4.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r4.mEncodeParameter = "";
    L6:
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L8;
        this.mFilterContext.getGLManager().post(new AnonymousClass19(this));
        return;
    L8:
        this.mFilterContext.getVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        if (this.mFilterContext.mChangeEncoderFlag.get() == true) goto L11;
        return;
    L11:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L16;
        this.mEncoderGroupFilter.stopEncode();
        this.mEncoderGroupFilter.startEncode(this.mVideoEncoderConfig);
        return;
    }

    public void enableColorChartLive(final boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableColorChartLive:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass25(this, r3));
    }

    public void enableMirror(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableEncodeMirror:" + r3);
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setMirrorFlag(r3);
        return;
    }

    public void enablePreviewMirror(boolean r3) {
        YMFLog.info(this, "[Preview ]", "enablePreviewMirror:" + r3);
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setPreviewMirrorFlag(r3);
        return;
    }

    public int getCurrentCameraFps() {
        CameraCaptureFilter r0 = this.mCaptureFilter;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getCurrentCameraFps();
    }

    public FilterType getFilterType() {
        return this.mFilterType;
    }

    public int getVideoPreviewMode() {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 != null) goto L5;
    L9:
        VideoLiveFilterContext r1 = this.mFilterContext;
        if (r1 != null) goto L12;
    L14:
        Constant.PreviewMode r2 = Constant.PreviewMode.TextureMode;
    L8:
        return r2.ordinal();
    L12:
        if (r1.isUseCanvasSurfaceView() == false) goto L14;
        r2 = Constant.PreviewMode.CanvasMode;
        goto L8
    L5:
        if (r0.isUseGLSurfaceView() == false) goto L9;
        r2 = Constant.PreviewMode.GlSurfaceMode;
        goto L8
    }

    public boolean getVideoProcessMode() {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isUseYuvCapture();
    }

    public boolean getYuvTextureMode() {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.isYuvTextureMode();
    }

    public void initOriginDataFilter() {
        if (this.mOriginDataFilter != null) goto L5;
        OriginDataEntryFilter r0 = new OriginDataEntryFilter(this.mFilterContext);
        this.mOriginDataFilter = r0;
        r0.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter).addDownStream(this.mPreviewFilter)).addDownStream(this.mEndPointFilter);
        String r1 = "initOriginDataFilter success!";
    L6:
        YMFLog.error(this, "[Encoder ]", r1);
        return;
    L5:
        r1 = "initOriginDataFilter is not null";
        goto L6
    }

    @Override // com.yy.mediaframework.ILiveSession
    public boolean isHardwareEncoderAvailable() {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable get status:" + this.mHardwareEncoderAvailable.get());
        return this.mHardwareEncoderAvailable.get();
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraOpenFail(String r1) {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraOpenSuccess() {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraPreviewParameter(int r3, int r4, int r5, CameraInterface.CameraResolutionMode r6) {
        YMFLog.info(this, "[Preview ]", "notifyCameraPreviewParameter, width:" + r3 + " height:" + r4 + " facing:" + r5);
        startPreview(r3, r4, r5, r6);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraExposureAreaChanged(Rect r2) {
        CameraListener r0 = this.mCameraListener.get();
        if (r0 == null) goto L6;
        r0.onCameraExposureAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraFocusAreaChanged(Rect r2) {
        CameraListener r0 = this.mCameraListener.get();
        if (r0 == null) goto L6;
        r0.onCameraFocusAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualOpen(boolean r2) {
        this.mFilterContext.setPictureInPictureFlag(r2);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualPictureSwitch() {
        this.mFilterContext.setSwitchPicture();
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
    public void onEncodeFrameData(YMFVideoEncodeFrame r2) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncodeFrameData(r2);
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

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onExternalVideoEnd() {
        YMFLog.info(this, "[Decoder ]", "onPeripheralsVideoEnd");
        this.mExternalDecoderFilter.handleExternalVideoEnd();
        this.mExternalDecoderFilter.deInit();
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        this.mEncoderGroupFilter.onExternalVideoEnd();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public int onGetAnchorCurrentBitRate() {
        VideoEncoderConfig r0 = this.mVideoEncoderConfig;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getBitRate();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public String onGetAnchorCurrentDIPRate() {
        VideoEncoderConfig r0 = this.mVideoEncoderConfig;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getRealDPI();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public int onGetAnchorCurrentFrameRate() {
        VideoEncoderConfig r0 = this.mVideoEncoderConfig;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getFrameRate();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public float onGetBeautyLevel() {
        return this.mBeautyIntensity;
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public float onGetFaceLiftLevel() {
        return 0.0f;
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public boolean onGetHasBeauty() {
        return isUse(this.mBeautyIntensity);
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public boolean onGetHasDynamicSticker() {
        if (this.mDynamicTexture == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public boolean onGetHasFaceLift() {
        return false;
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public boolean onGetHasSticker() {
        return false;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onHardEncoderError();
        return;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoConfigReceived(DecodeVideoConfig r2) {
        PeripheralsDecoderFilter r0 = this.mPeripheralsDecoderFilter;
        r0.handlePeripheralsVideoConfig(r2, r0);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoDataReceived(DecodeVideoSample r2) {
        this.mPeripheralsDecoderFilter.handlePeripheralsVideoData(r2);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoEnd() {
        YMFLog.info(this, "[Decoder ]", "onPeripheralsVideoEnd");
        this.mPeripheralsDecoderFilter.handlePerpheralsVideoEnd();
        this.mPeripheralsDecoderFilter.deInit();
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        this.mPreprocessFilter.onPeripheralsVideoEnd();
    }

    @Override // com.yy.mediaframework.IYYVideoSurfaceInfoListener
    public void onSurfaceInfoEvent(int r4, final AbstractSurfaceInfo r5) {
        if (this.mFilterContext.isUseYuvCapture() == true) goto L28;
        if (r5 == null) goto L7;
        StringBuilder r1 = new StringBuilder();
        r1.append("onSurfaceInfoEvent evtType:");
        r1.append(r4);
        r1.append(" width:");
        r1.append(r5.mWidth);
        r1.append(" height:");
        r1.append(r5.mHeight);
    L8:
        YMFLog.info(this, "[Preview ]", r1.toString());
        if (r4 != 1) goto L11;
    L19:
        Object r6 = this.mSurfaceSync;
        monitor-enter(r6);
        this.mFilterContext.getGLManager().post(new AnonymousClass9(this, r5));     // Catch: Throwable -> L24
        monitor-exit(r6);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    L11:
        if (r4 == 2) goto L19;
        if (r4 == 3) goto L16;
        return;
    L16:
        if (this.mPreviewFilter == null) goto L18;
        this.mFilterContext.mSurfaceDestoryStateLock.lock();
        this.mFilterContext.mSurfaceDestoryState.set(true);
        this.mFilterContext.mSurfaceDestoryStateLock.unlock();
    L18:
        this.mFilterContext.getGLManager().post(new AnonymousClass10(this));
        return;
    L7:
        r1 = new StringBuilder();
        r1.append("onSurfaceInfoEvent evtType:");
        r1.append(r4);
        goto L8
    L28:
        if (this.mFilterContext.isUseCanvasSurfaceView() == false) goto L43;
        Object r7 = this.mSurfaceSync;
        monitor-enter(r7);
        this.mFilterContext.getGLManager().post(new AnonymousClass11(this, r5));     // Catch: Throwable -> L34
        monitor-exit(r7);     // Catch: Throwable -> L34
        return;
    L34:
        th = move-exception;
        throw th;
    }

    public void onTouch(MotionEvent r2) {
        YYCamera.getInstance().handleFocusMetering(r2);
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

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushEncodeExternalData(ExternalYYMediaSample r6) {
        Object r0 = r6.mSample;
        if ((r0 instanceof YYMediaSample) == false) goto L5;
        YYMediaSample r1 = (YYMediaSample) r0;
        r1.mMasterTextureId = r6.mMasterTextureId;
        r1.mYYPtsMillions = r6.mPts;
    L6:
        VideoEncoderGroupFilter r7 = this.mEncoderGroupFilter;
        if (r7 == null) goto L10;
        r7.setIsExternalEncode(true);
        this.mEncoderGroupFilter.processMediaSample(r1, null);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushExternalVideoDecodeInfo(ExternalDecodeInfo r4) {
        ExternalDecoderFilter r0 = this.mExternalDecoderFilter;
        if (r0 == null) goto L8;
        if (r4 == null) goto L8;
        r0.handleOutdoorVideoConfig(r4.convertToConfig(), this.mExternalDecoderFilter);
        this.mExternalDecoderFilter.handleOutdoorVideoData(r4.convertToStreamInfo());
        return;
    L8:
        YMFLog.error(this, "[Decoder ]", "invalid VideoLiveSession or sample is null");
    }

    @Override // com.yy.mediaframework.CameraListener
    public void reSetEncodingState() {
        this.mFilterContext.getGlManager().postDelayed(new AnonymousClass4(this), 300);
    }

    public void reSetPreviewState() {
        YMFLog.info(this, "[Preview ]", "reSetPreviewState...");
        PreviewFilter r0 = this.mPreviewFilter;
        if (r0 == null) goto L6;
        r0.reSetPreviewState();
    L6:
        if (this.mProcessGroupFilter == null) goto L9;
        this.mFilterContext.getGLManager().post(new AnonymousClass5(this));
        return;
    }

    public void registerCallback(PreviewFrameCallback r2) {
        CameraPreviewCallbackHost r0 = this.mPreviewCallbackHost;
        if (r0 == null) goto L6;
        r0.registerCallback(r2);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void requestIFrame() {
        YMFLog.info(this, "[Encoder ]", "requestIFrame");
        this.mFilterContext.getGLManager().post(new AnonymousClass23(this));
    }

    public void setAbroadNetWorkStrategy(boolean r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setAbroadNetWorkStrategy(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setBackground(final Background r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setBackground, background ==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Preview ]", r0.toString());
        this.mFilterContext.getGLManager().post(new AnonymousClass14(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    public void setCameraListener(CameraListener r2) {
        this.mCameraListener = new WeakReference(r2);
    }

    public void setCaptureReplaceImage(final Bitmap r3) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(new AnonymousClass28(this, r3));
        return;
    }

    public void setDeliverCallback(IYMFDeliverCallback r2) {
        this.mFilterContext.setDeliverCallback(r2);
    }

    public void setDeltaYYPtsMillions(final long r3) {
        YMFLog.info(this, "[Encoder ]", "setDeltaYYPtsMillions:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass3(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setDynamicTexture(final IDynamicTexture r3) {
        this.mDynamicTexture = r3;
        this.mFilterContext.getGLManager().post(new AnonymousClass15(this, r3));
    }

    public void setEnableUnderflowStrategy(boolean r3) {
        YMFLog.error(this, "[Encoder ]", "setEnableUnderflowStrategy:" + r3);
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.setEnableUnderflowStrategy(r3);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderConfig(final VideoEncoderConfig r4) {
        YMFLog.info(this, "[Encoder ]", "setEncoderconfig:" + r4.toString());
        this.mVideoEncoderConfig = r4;
        if (YYVideoSDK.getInstance().mIsEmulator == false) goto L6;
        VideoEncoderConfig r0 = this.mVideoEncoderConfig;
        r0.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r0.mEncodeParameter = "";
    L6:
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L8;
        this.mFilterContext.getGLManager().post(new AnonymousClass20(this, r4));
        return;
    L8:
        this.mFilterContext.getVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        YMFLog.info(this, "[Encoder ]", "setEncoderConfig:" + this.mFilterContext.getVideoEncoderConfig().toString());
        this.mFilterContext.getDefaultVideoEncoderConfig().assign(this.mVideoEncoderConfig);
        if (this.mFilterContext.isUseYuvCapture() == true) goto L12;
        this.mPreprocessFilter.init(this.mVideoEncoderConfig.getEncodeWidth(), this.mVideoEncoderConfig.getEncodeHeight());
        this.mPreviewFilter.init(r4.getEncodeWidth(), r4.getEncodeHeight());
    L12:
        if (this.mFilterContext.mChangeEncoderFlag.get() == true) goto L14;
    L16:
        this.mEncoderGroupFilter.init();
        UploadStatManager.getInstance().putSettingBitRate(r4.getBitRate());
        UploadStatManager.getInstance().putSettingDPI(r4.getRealDPI());
        UploadStatManager.getInstance().putSettingFrameRate(r4.getFrameRate());
        return;
    L14:
        if (this.mEncoderGroupFilter.isEnable() == false) goto L16;
        this.mEncoderGroupFilter.stopEncode();
        this.mEncoderGroupFilter.startEncode(this.mVideoEncoderConfig);
        goto L16
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderListener(final IEncoderListener r3) {
        if (r3 != null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setEncoderlistener:" + r3);
        this.mEncoderListener = new WeakReference(r3);
        if (r3 == null) goto L8;
        r3.onEncodeEncParam(this.mFilterContext.getEncodeParamTipsMgr().getParam());
        return;
    L8:
        return;
    L6:
        this.mFilterContext.getGLManager().post(new AnonymousClass18(this, r3));
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalDecodeInterface(ExternalInterface.IExternalDecode r3) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        if (r3 == null) goto L6;
        r0.setLiveMode(LiveSessionType.LIVE_MODE_EXTERNAL);
    L6:
        VideoEncoderGroupFilter r1 = this.mEncoderGroupFilter;
        if (r1 == null) goto L10;
        r1.setExternalDecodeCallback(r3);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalVideoInterface(ExternalInterface.IExternalCameraData r3) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        if (r3 == null) goto L6;
        r0.setLiveMode(LiveSessionType.LIVE_MODE_EXTERNAL);
    L6:
        VideoEncoderGroupFilter r1 = this.mEncoderGroupFilter;
        if (r1 == null) goto L10;
        r1.setExternalCameraDataCallback(r3);
        return;
    }

    public void setFilterInfo(final FilterType r3, final Map<String, String> r4) {
        this.mFilterContext.getGlManager().post(new AnonymousClass12(this, r3, r4));
    }

    public void setFilterType(final FilterType r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass13(this, r3));
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setGLManagerRunnable(Runnable r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(r2);
        return;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r3) {
        if (this.mFilterContext.isDisableBeauty() == false) goto L9;
        if (this.mFilterContext.isUseYuvCapture() == false) goto L9;
        YMFLog.error(this, "[Beauty  ]", "YUV mode unsupport beauty!!!");
        return;
    L9:
        if (this.mFilterContext.isUseYuvCapture() == false) goto L13;
        YMFProcessGroupFilter r0 = this.mProcessGroupFilter;
        if (r0 == null) goto L18;
        r0.setGpuProcess(r3);
        return;
    L18:
        return;
    L13:
        GPUPreprocessFilter r1 = this.mPreprocessFilter;
        if (r1 == null) goto L16;
        r1.setGPUImageBeautyFilter(r3);
        return;
    L16:
        YMFLog.error(this, "[Beauty  ]", "setGPUImageBeautyFilter failedmPreprocessFilter == null ");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setHardwareEncoderAvailable(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable set status:" + r3);
        this.mHardwareEncoderAvailable.set(r3);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowDelayMode(final boolean r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass22(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowStreamEncoderConfigs(final List<YMFLowStreamEncoderConfig> r3, final boolean r4) {
        this.mFilterContext.getGLManager().post(new AnonymousClass21(this, r3, r4));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setNetworkBitrateSuggest(final int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mFilterContext.getGLManager().post(new AnonymousClass16(this, r3));
    }

    public void setOriginFrameToEncode(byte[] r13, int r14, int r15, int r16, int r17, long r18) {
        if (this.mOriginDataFilter != null) goto L5;
        YMFLog.error(this, "[Encoder ]", "OriginDataFilter not init!");
        return;
    L5:
        if (r18 != 0) goto L7;
        long r9 = TimeUtil.getTickCountLong();
    L8:
        this.mOriginDataFilter.setOriginFrameToEncode(r13, r14, r15, r16, r17, r9, 1);
        return;
    L7:
        r9 = r18;
        goto L8
    }

    public void setPreviewSurfaceView(SurfaceView r5) {
        YMFLog.info(this, "[Preview ]", "setPreviewSurfaceView:" + r5);
        boolean r0 = true;
        YMFLiveUsrBehaviorStat r3 = YMFLiveUsrBehaviorStat.getInstance();
        if (r5 == null) goto L5;
        r3.notifyVideoPreviewViewState(true);
    L7:
        if (this.mFilterContext.isUseYuvCapture() == false) goto L11;
        YMFProcessGroupFilter r4 = this.mProcessGroupFilter;
        if (r4 == null) goto L11;
        r4.setPreviewView(r5);
    L11:
        PreviewFilter r6 = this.mPreviewFilter;
        if (r6 == null) goto L17;
        if (r5 == null) goto L16;
        r0 = false;
    L16:
        r6.drawBlackScreen(r0);
    L23:
        if (r5 != null) goto L25;
        return;
    L25:
        if ((r5 instanceof YMFPreviewView) == true) goto L39;
        SurfaceView r1 = this.mCameraSurfaceView;     // Catch: Exception -> L32
        if (r1 == null) goto L34;
        if (r1 == r5) goto L34;
        r1.getHolder().removeCallback(this);     // Catch: Exception -> L32
        this.mCameraSurfaceView = null;     // Catch: Exception -> L32
    L34:
        this.mCameraSurfaceView = r5;
        r5.getHolder().addCallback(this);
        updateSurfaceViewInfo();
        return;
    L32:
        e = move-exception;
        YMFLog.warn(this, "[Preview ]", "old mCameraSurfaceView remove exception:" + e.toString());
        goto L34
    L39:
        return;
    L17:
        YMFProcessGroupFilter r7 = this.mProcessGroupFilter;
        if (r7 == null) goto L23;
        if (r5 == null) goto L22;
        r0 = false;
    L22:
        r7.drawBlackScreen(r0);
        goto L23
    L5:
        r3.notifyVideoPreviewViewState(false);
        goto L7
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setResolutionModifyConfigs(final List<ResolutionModifyConfig> r3, final int r4) {
        this.mFilterContext.getGlManager().post(new AnonymousClass17(this, r3, r4));
    }

    public void setScaleMode(Constant.ScaleMode r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 != null) goto L5;
    L9:
        YMFProcessGroupFilter r1 = this.mProcessGroupFilter;
        if (r1 == null) goto L15;
        r1.setScaleMode(r2);
        return;
    L15:
        return;
    L5:
        if (r0.isUseYuvCapture() == true) goto L9;
        PreviewFilter r3 = this.mPreviewFilter;
        if (r3 == null) goto L13;
        r3.setScaleMode(r2);
        return;
    }

    public void setTextureListener(final ITextureListener r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass27(this, r3));
    }

    public void setUserLiveConfig(final YYUserLiveConfig r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass24(this, r3));
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setVideoRenderPosition(final VideoRenderPosition r3) {
        if (r3 != null) goto L5;
        YMFLog.error(this, "[Decoder ]", "invalid VideoRenderPositon, return");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass26(this, r3));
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
        YMFLog.error(this, "[Beauty  ]", "setWaterMark error:" + r19.getWidth() + "(bitmapWigth)+" + r20 + "(offestX)>" + this.mVideoEncoderConfig.mEncodeWidth + "(encodeWidth) OR " + r19.getHeight() + "(bitmapHeight)+" + r21 + "(offsetY)>" + this.mVideoEncoderConfig.mEncodeHeight + "(encodeHeight)");
        setWaterMark(null);
        return;
    L8:
        r5 = "n";
        goto L9
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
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

    @Override // com.yy.mediaframework.ILiveSession
    public void startEncoder() {
        this.mFilterContext.getGLManager().post(new AnonymousClass7(this));
    }

    public void startRvSensor() {
        YMFLog.info(this, "[Preview ]", "RotationVectorSensor startRvSensor");
        RotationVectorSensor r0 = this.mRotationVectorSensor;
        if (r0 == null) goto L6;
        r0.registerSensor();
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease begin");
        UploadStatManager.getInstance().setIGetCurrentCameraStatInfo(null);
        UploadStatManager.getInstance().setIGetImageFilterInfo(null);
        final CountDownLatch r1 = new CountDownLatch(1);
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this, r1));
        r1.await(1500, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L5
    L7:
        stopRvSensor();
        this.mCameraSurfaceView = null;
        this.mRotationVectorSensor = null;
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease done");
        VideoDataStatUtil.clearPtsTimes(1001);
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "stopAndRelease timeout exception:" + e.toString());
        goto L7
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopEncoder() {
        this.mFilterContext.getGLManager().post(new AnonymousClass8(this));
    }

    public void stopRvSensor() {
        YMFLog.info(this, "[Preview ]", "RotationVectorSensor stopRvSensor");
        RotationVectorSensor r0 = this.mRotationVectorSensor;
        if (r0 == null) goto L6;
        r0.unregisterSensor();
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r2, int r3, int r4, int r5) {
        YMFLog.info(this, "[Preview ]", "surfaceChanged...");
        YMFLiveUsrBehaviorStat.getInstance().notifyPreviewViewOnSurfaceState(true, r4, r5);
        onSurfaceInfoEvent(2, EglFactory.newSurfaceInfo(r2, r4, r5));
        CameraInterface.getInstance().setSurfaceViewSize(r4, r5);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        YMFLog.info(this, "[Preview ]", "surfaceCreated...");
        onSurfaceInfoEvent(1, EglFactory.newSurfaceInfo(r3, 0, 0));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed...");
        YMFLiveUsrBehaviorStat.getInstance().notifyPreviewViewOnSurfaceState(false, 0, 0);
        onSurfaceInfoEvent(3, null);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void takeScreenShot(ScreenShotCallback r2) {
        this.mScreenShot.setCallback(r2);
    }

    public void unregisterCallback(PreviewFrameCallback r2) {
        CameraPreviewCallbackHost r0 = this.mPreviewCallbackHost;
        if (r0 == null) goto L6;
        r0.unregisterCallback(r2);
        return;
    }

    public void updateSurfaceViewInfo() {
        if (this.mCameraSurfaceView == null) goto L10;
        YMFLog.info(this, "[Preview ]", "updateSurfaceViewInfo:" + this.mCameraSurfaceView.getWidth() + "x" + this.mCameraSurfaceView.getHeight() + ":" + Boolean.valueOf(this.mCameraSurfaceView.isAttachedToWindow()));
        if (this.mCameraSurfaceView.getWidth() == 0) goto L7;
    L8:
        YMFLiveUsrBehaviorStat.getInstance().notifyPreviewViewOnSurfaceState(true, this.mCameraSurfaceView.getWidth(), this.mCameraSurfaceView.getHeight());
        onSurfaceInfoEvent(2, EglFactory.newSurfaceInfo(this.mCameraSurfaceView.getHolder(), this.mCameraSurfaceView.getWidth(), this.mCameraSurfaceView.getHeight()));
        return;
    L7:
        if (this.mCameraSurfaceView.getHeight() != 0) goto L8;
        return;
    }
}
