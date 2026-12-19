package com.yy.mediaframework;

import android.content.Context;
import android.graphics.Bitmap;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.base.YYUserLiveConfig;
import com.yy.mediaframework.facedetection.CameraPreviewCallbackHost;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.filters.CameraCaptureFilter;
import com.yy.mediaframework.filters.ClipFilter;
import com.yy.mediaframework.filters.ExternalDecoderFilter;
import com.yy.mediaframework.filters.GPUPreprocessFilter;
import com.yy.mediaframework.filters.LiveSessionType;
import com.yy.mediaframework.filters.PeripheralsDecoderFilter;
import com.yy.mediaframework.filters.PreviewFilter;
import com.yy.mediaframework.filters.VideoEncoderGroupFilter;
import com.yy.mediaframework.filters.VideoEndPointFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.AbstractSurfaceInfo;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.screenshot.ScreenShot;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class VideoLiveSession implements IYYVideoSurfaceInfoListener, IEncoderListener, ILiveSession {
    public CameraCaptureFilter mCaptureFilter;
    public ClipFilter mCliperFilter;
    public VideoEncoderGroupFilter mEncoderGroupFilter;
    private WeakReference<IEncoderListener> mEncoderListener;
    public VideoEndPointFilter mEndPointFilter;
    public ExternalDecoderFilter mExternalDecoderFilter;
    public VideoLiveFilterContext mFilterContext;
    private AtomicBoolean mHardwareEncoderAvailable;
    private long mLastCountTime;
    public PeripheralsDecoderFilter mPeripheralsDecoderFilter;
    public GPUPreprocessFilter mPreprocessFilter;
    private CameraPreviewCallbackHost mPreviewCallbackHost;
    public PreviewFilter mPreviewFilter;
    private RotationVectorSensor mRotationVectorSensor;
    private ScreenShot mScreenShot;

    public VideoLiveSession(Context r4) {
        this.mEncoderListener = new WeakReference(null);
        this.mHardwareEncoderAvailable = new AtomicBoolean(true);
        this.mRotationVectorSensor = null;
        this.mLastCountTime = 0;
        this.mPreviewCallbackHost = new CameraPreviewCallbackHost();
        VideoLiveFilterContext r0 = new VideoLiveFilterContext(r4, Constant.VideoStreamType.Camera);
        this.mFilterContext = r0;
        r0.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        this.mFilterContext.setAndroidContext(r4);
        RotationVectorSensor r1 = new RotationVectorSensor(r4);
        this.mRotationVectorSensor = r1;
        this.mFilterContext.setRvSensor(r1);
        this.mPeripheralsDecoderFilter = new PeripheralsDecoderFilter(this.mFilterContext);
        this.mExternalDecoderFilter = new ExternalDecoderFilter(this.mFilterContext);
        this.mCaptureFilter = new CameraCaptureFilter(this.mFilterContext);
        this.mPreprocessFilter = new GPUPreprocessFilter(this.mFilterContext);
        this.mCliperFilter = new ClipFilter();
        ScreenShot r2 = new ScreenShot(r4, this.mFilterContext);
        this.mScreenShot = r2;
        this.mFilterContext.setScreenShot(r2);
        this.mPreviewFilter = new PreviewFilter(this.mFilterContext);
        this.mEncoderGroupFilter = new VideoEncoderGroupFilter(this.mFilterContext, this);
        this.mEndPointFilter = new VideoEndPointFilter(this.mFilterContext);
        this.mEncoderGroupFilter.setEncoderListener(this);
        this.mPeripheralsDecoderFilter.addDownStream(this.mPreprocessFilter);
        this.mExternalDecoderFilter.addDownStream(this.mPreprocessFilter);
        this.mCaptureFilter.addDownStream(this.mPreprocessFilter.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter).addDownStream(this.mPreviewFilter)).addDownStream(this.mEndPointFilter));
        this.mFilterContext.getGlManager().registerFilter(this.mPeripheralsDecoderFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mExternalDecoderFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mCaptureFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mPreprocessFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mCliperFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mPreviewFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEndPointFilter);
        YMFLog.info(this, "[Procedur]", "videoLiveSession callbackbuffer screencatpure #### previewFilter clear color buffer");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void adjustEncoderBitrate(int r3) {
        if (this.mEncoderGroupFilter == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "adjustEncoderBitrate:" + r3);
        this.mEncoderGroupFilter.adjustBitRate((r3 + 999) / 1000);
        return;
    }

    public void enableColorChartLive(final boolean r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass20(this, r3));
    }

    public void enableMirror(final boolean r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass21(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public boolean isHardwareEncoderAvailable() {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable get status:" + this.mHardwareEncoderAvailable.get());
        return this.mHardwareEncoderAvailable.get();
    }

    public void onCameraExposureAreaChanged(Rect r1) {
    }

    public void onCameraFocusAreaChanged(Rect r1) {
    }

    public void onDualOpen(boolean r2) {
        this.mFilterContext.setPictureInPictureFlag(r2);
    }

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
        YMFLog.info(this, "[Encoder ]", "encoder switch in VideoLiveSession");
        this.mFilterContext.getGLManager().post(new AnonymousClass17(this));
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r2, int r3, VideoEncoderConfig r4) {
        IEncoderListener r0 = this.mEncoderListener.get();
        if (r0 == null) goto L6;
        r0.onEncoderTypeChanged(r2, r3, r4);
        return;
    }

    public void onExternalVideoEnd() {
        YMFLog.info(this, "[Decoder ]", "onPeripheralsVideoEnd");
        this.mExternalDecoderFilter.handleExternalVideoEnd();
        this.mExternalDecoderFilter.deInit();
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        this.mEncoderGroupFilter.onExternalVideoEnd();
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
    public void onOutdoorVideoConfigReceived(DecodeVideoConfig r2) {
        ExternalDecoderFilter r0 = this.mExternalDecoderFilter;
        r0.handleOutdoorVideoConfig(r2, r0);
    }

    public void onOutdoorVideoDataReceived(DecodeVideoSample r2) {
        this.mExternalDecoderFilter.handleOutdoorVideoData(r2);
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
    public void onPeripheralsVideoConfigReceived(DecodeVideoConfig r2) {
        PeripheralsDecoderFilter r0 = this.mPeripheralsDecoderFilter;
        r0.handlePeripheralsVideoConfig(r2, r0);
    }

    public void onPeripheralsVideoDataReceived(DecodeVideoSample r2) {
        this.mPeripheralsDecoderFilter.handlePeripheralsVideoData(r2);
    }

    public void onPeripheralsVideoEnd() {
        YMFLog.info(this, "[Decoder ]", "onPeripheralsVideoEnd");
        this.mPeripheralsDecoderFilter.handlePerpheralsVideoEnd();
        this.mPeripheralsDecoderFilter.deInit();
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        this.mPreprocessFilter.onPeripheralsVideoEnd();
    }

    @Override // com.yy.mediaframework.IYYVideoSurfaceInfoListener
    public void onSurfaceInfoEvent(int r4, final AbstractSurfaceInfo r5) {
        if (r5 == null) goto L5;
        StringBuilder r2 = new StringBuilder();
        r2.append("onSurfaceInfoEvent evtType:");
        r2.append(r4);
        r2.append("width:");
        r2.append(r5.mWidth);
        r2.append(" height:");
        r2.append(r5.mHeight);
    L6:
        YMFLog.info(this, "[Preview ]", r2.toString());
        if (r4 != 1) goto L9;
    L14:
        this.mFilterContext.getGLManager().post(new AnonymousClass5(this, r5));
        return;
    L9:
        if (r4 == 2) goto L14;
        if (r4 != 3) goto L17;
        this.mFilterContext.getGLManager().post(new AnonymousClass6(this));
        return;
    L17:
        return;
    L5:
        r2 = new StringBuilder();
        r2.append("onSurfaceInfoEvent evtType:");
        r2.append(r4);
        goto L6
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r1, int r2) {
    }

    public void registerPreviewCallback(PreviewFrameCallback r2) {
        CameraPreviewCallbackHost r0 = this.mPreviewCallbackHost;
        if (r0 == null) goto L6;
        r0.registerCallback(r2);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void requestIFrame() {
        YMFLog.info(this, "[Encoder ]", "requestIFrame");
        this.mFilterContext.getGLManager().post(new AnonymousClass18(this));
    }

    public void setBackground(final Background r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setBackground, background ==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Beauty  ]", r0.toString());
        this.mFilterContext.getGLManager().post(new AnonymousClass10(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    public void setDeltaYYPtsMillions(final long r3) {
        YMFLog.info(this, "[Encoder ]", "setDeltaYYPtsMillions:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass24(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setDynamicTexture(final IDynamicTexture r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass11(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderConfig(final VideoEncoderConfig r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass14(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setEncoderListener(IEncoderListener r2) {
        this.mEncoderListener = new WeakReference(r2);
        if (r2 == null) goto L6;
        r2.onEncodeEncParam(this.mFilterContext.getEncodeParamTipsMgr().getParam());
        return;
    }

    public void setExternalCameraDataCallback(ExternalInterface.IExternalCameraData r3) {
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

    public void setFilterInfo(final FilterType r3, final Map<String, String> r4) {
        this.mFilterContext.getGlManager().post(new AnonymousClass7(this, r3, r4));
    }

    public void setFilterType(final FilterType r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass8(this, r3));
    }

    public void setGLManagerRunnable(Runnable r2) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L6;
        r0.getGLManager().post(r2);
        return;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r2) {
        GPUPreprocessFilter r0 = this.mPreprocessFilter;
        if (r0 == null) goto L5;
        r0.setGPUImageBeautyFilter(r2);
        return;
    L5:
        YMFLog.error(this, "[Beauty  ]", "setGPUImageBeautyFilter null");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setHardwareEncoderAvailable(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "HardwareEncoderAvailable set status:" + r3);
        this.mHardwareEncoderAvailable.set(r3);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowDelayMode(final boolean r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass16(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setLowStreamEncoderConfigs(final List<YMFLowStreamEncoderConfig> r3, final boolean r4) {
        this.mFilterContext.getGLManager().post(new AnonymousClass15(this, r3, r4));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setNetworkBitrateSuggest(final int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3);
        this.mFilterContext.getGLManager().post(new AnonymousClass12(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setResolutionModifyConfigs(final List<ResolutionModifyConfig> r3, final int r4) {
        this.mFilterContext.getGlManager().post(new AnonymousClass13(this, r3, r4));
    }

    public void setScreenShot(ScreenShot r2) {
        this.mFilterContext.setScreenShot(r2);
    }

    public void setSessionLiveMode(LiveSessionType r2) {
        this.mFilterContext.setLiveMode(r2);
    }

    public void setSurfaceChanged(final int r3, final int r4) {
        if (this.mPreviewFilter != null) goto L5;
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass22(this, r3, r4));
    }

    public void setUserLiveConfig(final YYUserLiveConfig r3) {
        this.mFilterContext.getGLManager().post(new AnonymousClass19(this, r3));
    }

    public void setVideoRenderPostion(final VideoRenderPosition r3) {
        this.mFilterContext.getGlManager().post(new AnonymousClass23(this, r3));
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setWaterMark(Bitmap r1, int r2, int r3) {
    }

    public void setWaterMark(final WaterMark r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setWaterMark, waterMark==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Beauty  ]", r0.toString());
        this.mFilterContext.getGLManager().post(new AnonymousClass9(this, r3));
        return;
    L5:
        r1 = "n";
        goto L6
    }

    public void startEncodeExternalData(YYMediaSample r3) {
        VideoEncoderGroupFilter r0 = this.mEncoderGroupFilter;
        if (r0 == null) goto L6;
        r0.setIsExternalEncode(true);
        this.mEncoderGroupFilter.processMediaSample(r3, null);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void startEncoder() {
        YMFLog.info(this, "[Encoder ]", "VideoLiveSession startEncoder ");
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this));
    }

    public void startPreview(final int r9, final int r10, final int r11, final CameraInterface.CameraResolutionMode r12) {
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this, r9, r10, r11, r12));
    }

    public void startRvSensor() {
        YMFLog.info(this, "[Preview ]", "startRvSensor");
        RotationVectorSensor r0 = this.mRotationVectorSensor;
        if (r0 == null) goto L6;
        r0.registerSensor();
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease begin");
        this.mFilterContext.getGLManager().getHandler().removeCallbacksAndMessages(null);
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this));
        stopRvSensor();
        this.mRotationVectorSensor = null;
        YMFLog.info(this, "[Procedur]", "VideoLiveSession stopAndRelease done");
        VideoDataStatUtil.clearPtsTimes(1001);
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void stopEncoder() {
        YMFLog.info(this, "[Encoder ]", "VideoLiveSession stopEncoder");
        this.mFilterContext.getGLManager().post(new AnonymousClass4(this));
    }

    public void stopRvSensor() {
        YMFLog.info(this, "[Preview ]", "stopRvSensor");
        RotationVectorSensor r0 = this.mRotationVectorSensor;
        if (r0 == null) goto L6;
        r0.unregisterSensor();
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void takeScreenShot(ScreenShotCallback r2) {
        ScreenShot r0 = this.mScreenShot;
        if (r0 == null) goto L6;
        r0.setCallback(r2);
        return;
    }

    public void unregisterPreviewCallback(PreviewFrameCallback r2) {
        CameraPreviewCallbackHost r0 = this.mPreviewCallbackHost;
        if (r0 == null) goto L6;
        r0.unregisterCallback(r2);
        return;
    }
}
