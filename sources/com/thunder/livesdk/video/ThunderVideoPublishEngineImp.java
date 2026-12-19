package com.thunder.livesdk.video;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Handler;
import android.os.Looper;
import com.inmobi.commons.core.configs.CrashConfig;
import com.thunder.livesdk.ThunderDefaultCamera;
import com.thunder.livesdk.ThunderEngine;
import com.thunder.livesdk.ThunderExternalVideoFrame;
import com.thunder.livesdk.ThunderPreviewConfig;
import com.thunder.livesdk.ThunderScreenCapture;
import com.thunder.livesdk.ThunderVideoCapture;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.thunder.livesdk.video.serviceConfig.VideoConfigManager;
import com.yy.mediaframework.BuildConfig;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.CameraListener;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IPublishListener;
import com.yy.mediaframework.ITextureListener;
import com.yy.mediaframework.YMFExternalFrame;
import com.yy.mediaframework.YMFLiveAPI;
import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.VideoPublisheParam;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.stat.IYMFBehaviorEventListener;
import com.yy.mediaframework.stat.IYMFExceptionListener;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveExceptionStat;
import com.yy.mediaframework.stat.YMFLiveExceptionType;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoPublishEngineImp implements ITextureListener, IPublishListener, IYMFBehaviorEventListener, IYMFExceptionListener, CameraListener {
    public static final /* synthetic */ int a = 0;
    private static long mCallBackPtr;
    private static float sDrtCodecRateRatio;
    private static int sDrtPlayEnabled;
    private static int sDrtPublishEnabled;
    private static int sDrtUpgradeEnabled;
    private boolean bStartCameraCapture;
    private boolean bStartEncode;
    private boolean bUserCallEncode;
    private int mCameraState;
    private ThunderVideoCapture mCapture;
    private int mCaptureType;
    private float mCurZoomFactor;
    private YMFLiveAPI mPublisher;
    private Handler mUiHandler;
    private d mVideoPubHiidoUtil;

    /* JADX INFO: renamed from: com.thunder.livesdk.video.ThunderVideoPublishEngineImp$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = null;

        static {
            int[] r0 = new int[VideoEncoderType.values().length];
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = r0;
            r0[VideoEncoderType.SOFT_ENCODER_X264.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H264.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.SOFT_ENCODER_H265.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H265.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.DEFAULT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.ERROR.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    public class VideoPublishLowStreamConfig {
        public int codecid;
        public int encodeCodeRate;
        public int encodeFrameRate;
        public String encoderParam;
        public int maxCodeRate;
        public int minCodeRate;
        public int resolutionHeight;
        public int resolutionWidth;
        final /* synthetic */ ThunderVideoPublishEngineImp this$0;
        public int transcoding;
        public int type;

        public VideoPublishLowStreamConfig(ThunderVideoPublishEngineImp r1) {
            this.this$0 = r1;
        }
    }

    public class VideoPublishParams {
        public boolean bCustomCfg;
        public boolean bCustomVideoCfg;
        public boolean bEnableLocalDualStreamMode;
        public int bFrameNum;
        public boolean bLowLatency;
        public boolean bWebSdkCompatibility;
        public int cameraCaptureStrategy;
        public int captureFrameRate;
        public int captureResolutionHeight;
        public int captureResolutionWidth;
        public int codecid;
        public int degradationStrategy;
        public int enableAutoPreset;
        public int encodeBitrate;
        public int encodeFrameRate;
        public int encodeMaxBitrate;
        public int encodeMinBitrate;
        public int encodeResolutionHeight;
        public int encodeResolutionWidth;
        public String encoderParam;
        public float h264h265CodeRateRatio;
        public List<VideoPublishLowStreamConfig> lowStreamCfgs;
        public int screenOrientation;
        final /* synthetic */ ThunderVideoPublishEngineImp this$0;
        public List<VideoPublishWeakNetParam> weakNetCfgs;
        public int weakNetConfigsIntervalSecs;

        public VideoPublishParams(ThunderVideoPublishEngineImp r1) {
            this.this$0 = r1;
            this.weakNetCfgs = new ArrayList();
            this.lowStreamCfgs = new ArrayList();
        }
    }

    public class VideoPublishWeakNetParam {
        public int codecid;
        public String encoderParam;
        public int maxCodeRate;
        public int maxFrameRate;
        public int minCodeRate;
        public int minFrameRate;
        public int resolutionHeight;
        public int resolutionWidth;
        final /* synthetic */ ThunderVideoPublishEngineImp this$0;

        public VideoPublishWeakNetParam(ThunderVideoPublishEngineImp r1) {
            this.this$0 = r1;
        }
    }

    static {
    }

    public ThunderVideoPublishEngineImp() {
        this.mCameraState = 5;
        this.bStartCameraCapture = true;
        this.mUiHandler = new Handler(Looper.getMainLooper());
        final CountDownLatch r1 = new CountDownLatch(1);
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new AnonymousClass1(this, r1), "\u200bcom.thunder.livesdk.video.ThunderVideoPublishEngineImp", "com.thunder.livesdk.video.ThunderVideoPublishEngineImp#<init>"), "\u200bcom.thunder.livesdk.video.ThunderVideoPublishEngineImp").start();
        r1.await(500, TimeUnit.MILLISECONDS);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        ThunderLog.error("ThunderVideoPublishEngineImp", "testVideoEncoderCrash waitSync crash " + e.toString());
    }

    static /* synthetic */ void access$000(ThunderVideoPublishEngineImp r0, byte[] r1, int r2, int r3, int r4, int r5, long r6) {
        r0.setOriginFrameToEncode(r1, r2, r3, r4, r5, r6);
    }

    static /* synthetic */ void access$100(ThunderVideoPublishEngineImp r0, int r1, int r2, int r3, int r4, int r5, long r6, float[] r8) {
        r0.setOriginTextureToEncode(r1, r2, r3, r4, r5, r6, r8);
    }

    static /* synthetic */ void access$200(ThunderVideoPublishEngineImp r0, ThunderExternalVideoFrame r1) {
        r0.setExternalFrameToEncode(r1);
    }

    public static String getVideoPubLibVersion() {
        return BuildConfig.VERSION_NAME;
    }

    private native void onUpdateVideoSizeChanged(long r1, long r3, int r5, int r6);

    private native void onVideoAnchorStatus(long r1, int r3);

    private native void onVideoCaptureEncodeEvent(long r1, int r3);

    private native void onVideoCaptureExposureChanged(long r1, float r3, float r4, float r5, float r6);

    private native void onVideoCaptureFocusChanged(long r1, float r3, float r4, float r5, float r6);

    private native void onVideoCaptureStatus(long r1, int r3);

    private native void onVideoEncodedFrame(long r1, byte[] r3, int r4, long r5, long r7, int r9, int r10, boolean r11, int r12, int r13, int r14, byte[] r15, int r16);

    private native void onVideoFrameProcessTime(long r1, float r3, float r4);

    private native void onVideoPublisherParamChanged(long r1, VideoPublishParams r3);

    private void reset() {
        this.mCaptureType = 0;
        this.mCameraState = 5;
        this.bStartEncode = false;
    }

    private void setExternalFrameToEncode(ThunderExternalVideoFrame r4) {
        if (this.mPublisher == null) goto L7;
        if (r4 == null) goto L8;
        YMFExternalFrame r0 = new YMFExternalFrame();
        r0.data = r4.data;
        r0.format = r4.format;
        r0.width = r4.width;
        r0.height = r4.height;
        r0.textureID = r4.textureID;
        r0.textureFormat = r4.textureFormat;
        r0.rotation = r4.rotation;
        r0.transform = r4.transform;
        r0.scaleMode = r4.scaleMode;
        r0.timeStamp = r4.timeStamp;
        this.mPublisher.setOriginExternalFrameToEncode(r0);
        return;
    L8:
        return;
    }

    private void setOriginFrameToEncode(byte[] r11, int r12, int r13, int r14, int r15, long r16) {
        YMFLiveAPI r1 = this.mPublisher;
        if (r1 == null) goto L6;
        r1.setOriginFrameToEncode(r11, r12, r13, r14, r15, r16, 1);
        return;
    }

    private void setOriginTextureToEncode(int r12, int r13, int r14, int r15, int r16, long r17, float[] r19) {
        YMFLiveAPI r1 = this.mPublisher;
        if (r1 == null) goto L6;
        r1.setOriginTextureToEncode(r12, r13, r14, r15, r16, r17, r19, 1);
        return;
    }

    private VideoEncoderType switchVideoEncodeType(int r2) {
        VideoEncoderType r0 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r2 == 200) goto L15;
        if (r2 == 201) goto L19;
        if (r2 == 220) goto L18;
        if (r2 == 221) goto L17;
        return VideoEncoderType.DEFAULT;
    L17:
        return VideoEncoderType.SOFT_ENCODER_H265;
    L18:
        return VideoEncoderType.HARD_ENCODER_H265;
    L19:
        return VideoEncoderType.SOFT_ENCODER_X264;
    L15:
        return VideoEncoderType.HARD_ENCODER_H264;
    }

    private int switchVideoEncoderId(VideoEncoderType r3) {
        if (r3 != VideoEncoderType.HARD_ENCODER_H264) goto L6;
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L6:
        if (r3 != VideoEncoderType.SOFT_ENCODER_X264) goto L9;
        return 201;
    L9:
        if (r3 != VideoEncoderType.HARD_ENCODER_H265) goto L12;
        return 220;
    L12:
        if (r3 != VideoEncoderType.SOFT_ENCODER_H265) goto L17;
        return 221;
    L17:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    public int attachVideoCapture(Object r7, int r8) {
        if (this.mPublisher != null) goto L5;
        return -4001;
    L5:
        int r0 = this.mCaptureType;
        if (r8 != r0) goto L18;
        if (r0 == 0) goto L15;
        if (r0 != 1) goto L12;
        if (this.mCapture.equals(r7) == true) goto L15;
    L12:
        if (this.mCaptureType != 2) goto L18;
        if (this.mCapture.equals(r7) == false) goto L18;
    L15:
        ThunderLog.error("ThunderVideoPublishEngineImp", "attachVideoCapture same captureType curType %d, newType %d", new Object[]{Integer.valueOf(this.mCaptureType), Integer.valueOf(r8)});
        return -4001;
    L18:
        if (this.bStartEncode == false) goto L31;
        ThunderVideoCapture r1 = this.mCapture;
        if (r1 == null) goto L30;
        int r2 = this.mCaptureType;
        if (r2 == 0) goto L30;
        if (r1 == null) goto L27;
        if (r2 != 1) goto L27;
        this.mPublisher.stopEncodeScreen();
        this.mPublisher.stopScreenCapture();
    L27:
        if (r1 == null) goto L31;
        if (r2 != 2) goto L31;
        this.mPublisher.stopEncodeOrigin();
        this.mPublisher.stopOriginCapture();
        this.mCapture.stopCapture();
    L30:
        this.mPublisher.stopEncodeVideo();
    L31:
        this.mCaptureType = r8;
        this.mCapture = (ThunderVideoCapture) r7;
        if (ThunderLog.isInfoValid() == false) goto L35;
        ThunderLog.info("ThunderVideoPublishEngineImp", "attach capture: %s, type %d", new Object[]{this.mCapture.toString(), Integer.valueOf(this.mCaptureType)});
    L35:
        if (this.bStartEncode == false) goto L50;
        this.mPublisher.setAbroadNetWorkStrategy(VideoConfigManager.instance().getAbroadNetWorkStrategy());
        this.mPublisher.notifyChangeVideoSourceState();
        ThunderVideoCapture r9 = this.mCapture;
        if (r9 != null) goto L39;
    L45:
        if (r9 != null) goto L47;
    L49:
        this.mPublisher.startEncodeVideo();
        goto L50
    L47:
        if (this.mCaptureType != 1) goto L49;
        this.mPublisher.startScreenCapture(((ThunderScreenCapture) r9).getMediaProjection());
        this.mPublisher.startEncodeScreen();
        goto L50
    L39:
        if (this.mCaptureType != 2) goto L45;
        if (((com.thunder.livesdk.a) r9).a() != 2) goto L43;
        this.mPublisher.startOriginCapture(true);
    L44:
        this.mCapture.startCapture(new AnonymousClass2(this));
        this.mPublisher.startEncodeOrigin();
        goto L50
    L43:
        this.mPublisher.startOriginCapture(false);
    L50:
        return 0;
    }

    public Object captureLocalScreenShot() {
        return this.mPublisher.captureLocalScreenShot();
    }

    public void changeScreenLiveMode(boolean r2, Object r3) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 == null) goto L6;
        r0.changeScreenLiveMode(Boolean.valueOf(r2), (Bitmap) r3);
        return;
    }

    public void checkPublishVideoConfigAvailable(VideoPublishConfig r5) {
        if (r5.codecid == 220) goto L5;
        return;
    L5:
        if (YMFLiveAPI.getSupportH265EncodeProperty() == 1) goto L9;
        r5.codecid = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        ThunderLog.error("ThunderVideoPublishEngineImp", "checkPublishVideoConfigAvailable PHONE_CODEC_HW_H265 not support. ");
        float r0 = r5.encodeCodeRate;
        float r1 = r5.h264h265CodeRateRatio;
        r5.encodeCodeRate = (int) (r0 * (r1 + 1.0f));
        r5.maxCodeRate = (int) (r5.maxCodeRate * (r1 + 1.0f));
        r5.minCodeRate = (int) (r5.minCodeRate * (r1 + 1.0f));
        return;
    }

    public void destroyPublishEngine() {
        YMFLiveUsrBehaviorStat.getInstance().setYMFBehaviorEventListener(null);
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 == null) goto L5;
        r0.destory();
    L5:
        reset();
    }

    public int enableVideoPublishBufferProcess(boolean r3) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderVideoPublishEngineImp", "enableVideoPublishBufferProcess:" + r3);
    L6:
        return this.mPublisher.setYuvCanvasMode(r3);
    }

    public String getAnchorHiidoStatInfo(long r4) {
        if (this.mVideoPubHiidoUtil == null) goto L5;
        String r0 = d.b();
    L7:
        return VideoDataStat.getInstance().getAnchorVideoData(r4) + r0;
    L5:
        r0 = "";
        goto L7
    }

    public float getCameraMaxZoomFactor() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001.0f;
    L7:
        return r0.getCameraMaxZoomFactor();
    }

    public float getCameraZoomFactor() {
        return this.mCurZoomFactor;
    }

    public VideoPublishLowStreamConfig getLowVideoStreamConfig(int r3, int r4) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r3 <= 0) goto L10;
        if (r4 <= 0) goto L10;
        YMFLowStreamEncoderConfig r5 = r0.getLowVideoStreamConfig(r3, r4);
        VideoPublishLowStreamConfig r6 = new VideoPublishLowStreamConfig(this);
        r6.type = r5.mConfigId;
        r6.codecid = r5.mEncoderId;
        r6.encodeCodeRate = r5.mCodeRate;
        r6.encodeFrameRate = r5.mFrameRate;
        r6.minCodeRate = r5.mMinCodeRate;
        r6.maxCodeRate = r5.mMaxCodeRate;
        r6.encoderParam = r5.mEncodeParam;
        r6.resolutionHeight = r5.mEncodeHeight;
        r6.resolutionWidth = r5.mEncodeWidth;
        r6.transcoding = r5.mTranscoding;
        return r6;
    L10:
        return null;
    }

    public int getPublishRuntimeInfo(int r3, int r4) {
        switch(r3) {
            case 0: goto L27;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            case 4: goto L23;
            case 5: goto L8;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        return 0;
    L5:
        YMFLiveAPI r5 = this.mPublisher;
        YMFLiveAPI.VideoPublishInfoEnum r0 = YMFLiveAPI.VideoPublishInfoEnum.DYNAMIC_RANGE_TYPE;
    L7:
        return r5.getVideoPublishInfo(r0, r4);
    L8:
        int r6 = this.mPublisher.getVideoPublishInfo(YMFLiveAPI.VideoPublishInfoEnum.ENCODETYPE, r4);
        if (VideoEncoderType.HARD_ENCODER_H264.ordinal() != r6) goto L11;
        return 1;
    L11:
        if (VideoEncoderType.HARD_ENCODER_H265.ordinal() != r6) goto L14;
        return 1;
    L14:
        if (VideoEncoderType.SOFT_ENCODER_X264.ordinal() != r6) goto L16;
        return 2;
    L16:
        if (VideoEncoderType.SOFT_ENCODER_H265.ordinal() == r6) goto L28;
        return 0;
    L28:
        return 2;
    L23:
        r5 = this.mPublisher;
        r0 = YMFLiveAPI.VideoPublishInfoEnum.DYNAMIC_ENC_FRAME_RATE;
        goto L7
    L24:
        r5 = this.mPublisher;
        r0 = YMFLiveAPI.VideoPublishInfoEnum.PREVIEW_FRAME_RATE;
        goto L7
    L25:
        r5 = this.mPublisher;
        r0 = YMFLiveAPI.VideoPublishInfoEnum.RESOLUTION;
        goto L7
    L26:
        r5 = this.mPublisher;
        r0 = YMFLiveAPI.VideoPublishInfoEnum.BITRATE;
        goto L7
    L27:
        r5 = this.mPublisher;
        r0 = YMFLiveAPI.VideoPublishInfoEnum.FRAME;
        goto L7
    }

    public int getVideoCaptureOrientation() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.getCameraOrientation();
    }

    public String getVideoEncodeBaseStatics(int r2) {
        return YMFLiveStatisticManager.getInstance().getBaseUploadVideoStatistics(r2);
    }

    public String getVideoEncodeStatics(boolean r4, int r5) {
        if (this.mVideoPubHiidoUtil == null) goto L5;
        String r0 = d.b();
    L7:
        return YMFLiveStatisticManager.getInstance().getUploadVideoStatistics(r4, r5) + r0;
    L5:
        r0 = "";
        goto L7
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraAutoFocusFaceModeSupported();
    }

    public boolean isCameraManualExposurePositionSupported() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraManualExposurePositionSupported();
    }

    public boolean isCameraManualFocusPositionSupported() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraManualFocusPositionSupported();
    }

    public boolean isCameraOpen() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraOpen();
    }

    public boolean isCameraTorchSupported() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraTorchSupported();
    }

    public boolean isCameraZoomSupported() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isCameraZoomSupported();
    }

    public boolean isFrontCamera() {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.isFrontCamera();
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraOpenFail(String r1) {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraOpenSuccess() {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void notifyCameraPreviewParameter(int r1, int r2, int r3, CameraInterface.CameraResolutionMode r4) {
    }

    public void notifyEncodeBlackList(String r6) {
        if (r6.isEmpty() == false) goto L5;
        return;
    L5:
        String[] r7 = r6.split(",");
        int r1 = 0;
    L7:
        if (r1 >= r7.length) goto L19;
        if (r7[r1].equalsIgnoreCase(YYVideoCodec.getH264EncodeName()) == true) goto L13;
        if (r7[r1].equalsIgnoreCase(YYVideoCodec.getH265EncodeName()) == true) goto L13;
    L18:
        r1 = r1 + 1;
    L13:
        if (this.mPublisher == null) goto L18;
        if (ThunderLog.isInfoValid() == false) goto L17;
        ThunderLog.info("ThunderVideoPublishEngineImp", "notifyEncodeBlackList to videoLib, content: %s", new Object[]{r7[r1]});
    L17:
        this.mPublisher.setHardwareEncoderAvailable(false);
        goto L18
    }

    @Override // com.yy.mediaframework.stat.IYMFBehaviorEventListener
    public void onBehaviorEvent(String r1, String r2, String r3, int r4) {
        ThunderNative.makeBehaviorEvent(r1, r2, r3, r4);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraExposureAreaChanged(Rect r8) {
        long r1 = mCallBackPtr;
        float r3 = r8.left;
        float r4 = r8.top;
        onVideoCaptureExposureChanged(r1, r3, r4, r8.right - r3, r4 - r8.bottom);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraFocusAreaChanged(Rect r8) {
        long r1 = mCallBackPtr;
        float r3 = r8.left;
        float r4 = r8.top;
        onVideoCaptureFocusChanged(r1, r3, r4, r8.right - r3, r4 - r8.bottom);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualOpen(boolean r1) {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualPictureSwitch() {
    }

    public int onDynamicBitrate(long r2) {
        this.mPublisher.setNetworkBitrateSuggest(((int) r2) * 1000);
        return 0;
    }

    @Override // com.yy.mediaframework.IPublishListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r20) {
        byte[] r3 = r20.data;
        int r4 = r20.len;
        int r12 = r20.svcTid;
        int r13 = r20.svcSid;
        int r9 = r20.frameType;
        int r14 = r20.streamId;
        long r5 = r20.pts;
        long r7 = r20.dts;
        VideoEncoderType r1 = r20.encodeType;
        byte[] r15 = r20.extraData;
        int r11 = r20.extraDataLen;
        int r10 = 2;
        boolean r16 = false;
        switch(AnonymousClass5.$SwitchMap$com$yy$mediaframework$base$VideoEncoderType[r1.ordinal()]) {
            case 1: goto L8;
            case 2: goto L6;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L5;
            case 6: goto L5;
            default: goto L8;
        };
    L5:
        ThunderLog.warn("yvideo-Java", "unknown encoder type" + r1.toString());
        goto L8
    L6:
        r10 = 1;
    L7:
        r16 = true;
    L8:
        r10 = 1;
    L9:
        byte[] r0 = r20.yySeiData;
        if (r0 == null) goto L12;
        ThunderNative.sendMediaExtraInfo(r5, r0);
    L12:
        long r2 = mCallBackPtr;
        if (r2 == 0) goto L16;
        onVideoEncodedFrame(r2, r3, r4, r5, r7, r9, r10, r16, r12, r13, r14, r15, r11);
        return;
    }

    public int onRequestIFrame() {
        this.mPublisher.requestEncodeIFrame();
        return 0;
    }

    @Override // com.yy.mediaframework.ITextureListener
    public int onTextureCallback(int r3, int r4, int r5) {
        if (this.mCapture != null) goto L5;
        return r3;
    L5:
        if (this.mCaptureType != 0) goto L16;
        ThunderDefaultCamera r0 = ThunderEngine.getDefaluteCamera();
        if (r0 != null) goto L11;
        return r3;
    L11:
        if (r0.getCameraDataCallback() != null) goto L14;
        return r3;
    L14:
        return r0.getCameraDataCallback().onTextureCallback(r3, r4, r5);
    L16:
        return r3;
    }

    @Override // com.yy.mediaframework.IPublishListener
    public void onUpdateVideoSizeChanged(long r8, int r10, int r11) {
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L6;
        onUpdateVideoSizeChanged(r1, r8, r10, r11);
        return;
    }

    @Override // com.yy.mediaframework.IPublishListener
    public void onVideoAnchorStatus(Constant.AnchorStatus r6) {
        if (this.bUserCallEncode == true) goto L8;
        if (r6 != Constant.AnchorStatus.AnchorStatus_Encoding) goto L8;
        return;
    L8:
        if (r6 != Constant.AnchorStatus.AnchorStatus_Encoding) goto L10;
        this.bUserCallEncode = false;
    L10:
        long r0 = mCallBackPtr;
        if (r0 == 0) goto L14;
        onVideoAnchorStatus(r0, r6.ordinal());
        return;
    }

    @Override // com.yy.mediaframework.IPublishListener
    public void onVideoFrameProcessTime(float r6, float r7) {
        long r0 = mCallBackPtr;
        if (r0 == 0) goto L6;
        onVideoFrameProcessTime(r0, r7, r6);
        return;
    }

    @Override // com.yy.mediaframework.stat.IYMFExceptionListener
    public void onVideoLiveAbnormalStateNotification(YMFLiveExceptionType r6) {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info("ThunderVideoPublishEngineImp", "onVideoLiveAbnormalStateNotification:" + r6);
    L5:
        long r0 = mCallBackPtr;
        if (r0 == 0) goto L11;
        onVideoCaptureEncodeEvent(r0, r6.getValue());
        if (r6 != YMFLiveExceptionType.AnchorStatus_CAPTURE_USED_BY_HIGHER_PRIORITY) goto L12;
        this.mCameraState = 3;
        onVideoCaptureStatus(mCallBackPtr, 3);
        return;
    L12:
        return;
    }

    @Override // com.yy.mediaframework.IPublishListener
    public void onVideoPublisherParamChanged(VideoPublisheParam r7) {
        if (mCallBackPtr == 0) goto L15;
        VideoPublishParams r0 = new VideoPublishParams(this);
        r0.bLowLatency = r7.bLowLatency;
        r0.bWebSdkCompatibility = r7.bWebSdkCompatibility;
        r0.bEnableLocalDualStreamMode = r7.bEnableLocalDualStreamMode;
        r0.bCustomCfg = r7.bCustomCfg;
        r0.bCustomVideoCfg = r7.bCustomVideoCfg;
        r0.captureFrameRate = r7.captureFrameRate;
        r0.captureResolutionWidth = r7.captureResolutionWidth;
        r0.captureResolutionHeight = r7.captureResolutionHeight;
        r0.screenOrientation = r7.screenOrientation;
        r0.codecid = r7.codecid;
        r0.enableAutoPreset = r7.enableAutoPreset;
        r0.h264h265CodeRateRatio = r7.h264h265CodeRateRatio;
        r0.bFrameNum = r7.bFrameNum;
        r0.encodeFrameRate = r7.encodeFrameRate;
        r0.encodeBitrate = r7.encodeBitrate / 1000;
        r0.encodeMaxBitrate = r7.encodeMaxBitrate / 1000;
        r0.encodeMinBitrate = r7.encodeMinBitrate / 1000;
        r0.encodeResolutionWidth = r7.encodeResolutionWidth;
        r0.encodeResolutionHeight = r7.encodeResolutionHeight;
        r0.weakNetConfigsIntervalSecs = r7.weakNetConfigsIntervalSecs;
        r0.degradationStrategy = r7.mDegradationStrategy;
        r0.cameraCaptureStrategy = r7.mCameraCaptureStrategy;
        r0.encoderParam = r7.encoderParam;
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r2 >= r7.weakNetConfigs.size()) goto L9;
        ResolutionModifyConfig r3 = r7.weakNetConfigs.get(r2);
        VideoPublishWeakNetParam r4 = new VideoPublishWeakNetParam(this);
        r4.codecid = switchVideoEncoderId(r3.videoEncoderType);
        r4.encoderParam = r3.encoderParams;
        r4.resolutionWidth = r3.width;
        r4.resolutionHeight = r3.height;
        r4.minCodeRate = r3.minCodeRate / 1000;
        r4.maxCodeRate = r3.maxCodeRate / 1000;
        r4.minFrameRate = r3.minFrameRate;
        r4.maxFrameRate = r3.maxFrameRate;
        r0.weakNetCfgs.add(r4);
        r2 = r2 + 1;
    L9:
        if (r1 >= r7.lowStreamConfigs.size()) goto L11;
        YMFLowStreamEncoderConfig r5 = r7.lowStreamConfigs.get(r1);
        VideoPublishLowStreamConfig r6 = new VideoPublishLowStreamConfig(this);
        r6.type = r5.mConfigId;
        r6.resolutionWidth = r5.mEncodeWidth;
        r6.resolutionHeight = r5.mEncodeHeight;
        r6.encodeCodeRate = r5.mCodeRate / 1000;
        r6.maxCodeRate = r5.mMaxCodeRate / 1000;
        r6.minCodeRate = r5.mMinCodeRate / 1000;
        r6.encodeFrameRate = r5.mFrameRate;
        r6.codecid = r5.mEncoderId;
        r6.transcoding = r5.mTranscoding;
        r6.encoderParam = r5.mEncodeParam;
        r0.lowStreamCfgs.add(r6);
        r1 = r1 + 1;
        goto L9
    L11:
        onVideoPublisherParamChanged(mCallBackPtr, r0);
        return;
    }

    public int pauseVideoCapture(boolean r2) {
        this.mCameraState = this.mPublisher.pauseVideoCapture(r2);
        return 0;
    }

    public void pubInit() {
        this.mPublisher = YMFLiveAPI.getInstance();
        this.mVideoPubHiidoUtil = new d(YYVideoLibMgr.instance().getAppContext());
        this.mPublisher.setPublishListener(this);
        this.mPublisher.setCameraListener(this);
        YMFLiveUsrBehaviorStat.getInstance().setYMFBehaviorEventListener(this);
        YMFLiveExceptionStat.getInstance().setYMFExceptionListener(this);
    }

    @Override // com.yy.mediaframework.CameraListener
    public void reSetEncodingState() {
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean r2) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.setCameraAutoFocusFaceModeEnabled(r2);
    }

    public int setCameraExposurePosition(float r2, float r3) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.setCameraExposurePosition(r2, r3);
    }

    public int setCameraFocusPosition(float r2, float r3) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.setCameraFocusPosition(r2, r3);
    }

    public int setCameraPosition(int r2) {
        ThunderDefaultCamera r0 = ThunderEngine.getDefaluteCamera();
        if (r0 == null) goto L5;
        ((ThunderPreviewConfig) r0.getCaptureConfig()).cameraPosition = r2;
        return this.mPublisher.setCameraPosition(r2);
    L5:
        ThunderLog.warn("ThunderVideoPublishEngineImp", "setCameraPosition get null camera");
        return -4001;
    }

    public boolean setCameraTorchOn(boolean r2) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.setCameraTorchOn(r2);
    }

    public int setCameraZoomFactor(float r2) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.setCameraZoomFactor(r2);
    }

    public int setCaptureReplaceImage(Object r2) {
        return this.mPublisher.setCaptureReplaceImage((Bitmap) r2);
    }

    public int setLocalVideoMirrorMode(int r2) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 != null) goto L7;
        return -4001;
    L7:
        return r0.setLocalVideoMirrorMode(r2);
    }

    public void setPreviewRenderMode(int r2) {
        this.mPublisher.setPreviewRenderMode(r2);
    }

    public int setPubWatermark(int r10, int r11, int r12, int r13, String r14) {
        Bitmap r0 = null;
        if (r14 != null) goto L27;
    L10:
        Bitmap r15 = null;
    L11:
        return this.mPublisher.setWatermark(r0, r10, r11);
    L13:
        e = e;
    L14:
        e.printStackTrace();
        if (r0 != null) goto L17;
    L19:
        if (r15 != null) goto L21;
    L23:
        return 0;
    L21:
        if (r15.isRecycled() == true) goto L23;
        r15.recycle();
        goto L23
    L17:
        if (r0.isRecycled() == true) goto L19;
        r0.recycle();
        goto L19
    L27:
    L8:
        e = e;
        r15 = null;
        goto L14
    L5:
        if (r14.isEmpty() == true) goto L10;
        FileInputStream r1 = new FileInputStream(r14);     // Catch: Exception -> L8
        r15 = BitmapFactory.decodeStream(r1);     // Catch: Exception -> L8
        r1.close();     // Catch: Exception -> L13
        int r5 = r15.getWidth();     // Catch: Exception -> L13
        int r6 = r15.getHeight();     // Catch: Exception -> L13
        Matrix r7 = new Matrix();     // Catch: Exception -> L13
        r7.postScale(r12 / r5, r13 / r6);     // Catch: Exception -> L13
        r0 = Bitmap.createBitmap(r15, 0, 0, r5, r6, r7, true);     // Catch: Exception -> L13
        goto L11
    }

    public int setPublisherPtsAdjustVal(int r4) {
        YMFLiveAPI r0 = this.mPublisher;
        if (r0 == null) goto L7;
        r0.setDeltaYYPtsMillions(r4);
        return 0;
    L7:
        return 0;
    }

    public int setVideoCommonConfigMode(int r3) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderVideoPublishEngineImp", "setVideoCommonConfigMode:" + r3);
    L6:
        return this.mPublisher.setVideoCommonConfigMode(r3);
    }

    public void setVideoPublishEngineCallBack(long r1) {
        mCallBackPtr = r1;
    }

    public int startEncodeVideo() {
        this.bUserCallEncode = true;
        this.mPublisher.setAbroadNetWorkStrategy(VideoConfigManager.instance().getAbroadNetWorkStrategy());
        ThunderVideoCapture r1 = this.mCapture;
        if (r1 != null) goto L5;
    L11:
        if (r1 == null) goto L16;
        if (this.mCaptureType != 1) goto L16;
        this.mPublisher.startScreenCapture(((ThunderScreenCapture) r1).getMediaProjection());
        this.mPublisher.startEncodeScreen();
    L18:
        this.bStartEncode = true;
        return 0;
    L16:
        if (this.mCaptureType != 0) goto L18;
        this.mPublisher.startEncodeVideo();
        goto L18
    L5:
        if (this.mCaptureType != 2) goto L11;
        if (((com.thunder.livesdk.a) r1).a() != 2) goto L9;
        this.mPublisher.startOriginCapture(true);
    L10:
        this.mCapture.startCapture(new AnonymousClass4(this));
        this.mPublisher.startEncodeOrigin();
        goto L18
    L9:
        this.mPublisher.startOriginCapture(false);
        goto L10
    }

    public int startPreview(final Object r9, int r10) {
        if (r9 != null) goto L5;
    L17:
        this.mPublisher.startPreview(null, r10);
        if (ThunderLog.isInfoValid() == false) goto L25;
        ThunderLog.info("ThunderVideoPublishEngineImp", "startPreview: invalid view " + r9);
        return 0;
    L25:
        return 0;
    L5:
        if ((r9 instanceof ThunderPreviewView) == false) goto L17;
        ThunderPreviewView r1 = (ThunderPreviewView) r9;
        if (r1.checkViewType(this.mPublisher.getPreViewType()) == false) goto L16;
        ThunderLog.warn("ThunderVideoPublishEngineImp", "startPreview: enableVideoPublishBufferProcess error!");
        final CountDownLatch r2 = new CountDownLatch(1);
        if (Thread.currentThread().getId() != this.mUiHandler.getLooper().getThread().getId()) goto L11;
        r1.changeViewType();
        goto L16
    L11:
        this.mUiHandler.post(new AnonymousClass3(this, r9, r2));
        r2.await();     // Catch: Exception -> L14
    L14:
        e = move-exception;
        ThunderLog.error("ThunderVideoPublishEngineImp", "changeViewType waitSync crash " + e.toString());
    L16:
        this.mPublisher.startPreview(r1.getSurfaceView(), r10);
        return 0;
    }

    public int startVideoCapture() {
        int r0 = this.mPublisher.startVideoCapture();
        this.mCameraState = r0;
        this.bStartCameraCapture = true;
        long r1 = mCallBackPtr;
        if (r1 == 0) goto L6;
        onVideoCaptureStatus(r1, r0);
    L6:
        return this.mCameraState;
    }

    public boolean startVideoEngine() {
        return true;
    }

    public int stopEncodeVideo() {
        ThunderVideoCapture r0 = this.mCapture;
        if (r0 != null) goto L5;
    L7:
        if (r0 != null) goto L9;
    L11:
        this.mPublisher.stopEncodeVideo();
    L12:
        this.bStartEncode = false;
        return 0;
    L9:
        if (this.mCaptureType != 1) goto L11;
        this.mPublisher.stopEncodeScreen();
        this.mPublisher.stopScreenCapture();
        goto L12
    L5:
        if (this.mCaptureType != 2) goto L7;
        this.mPublisher.stopEncodeOrigin();
        this.mPublisher.stopOriginCapture();
        this.mCapture.stopCapture();
        goto L12
    }

    public int stopPreview() {
        this.mPublisher.stopPreview();
        return 0;
    }

    public int stopVideoCapture() {
        this.mPublisher.stopVideoCapture();
        this.bStartCameraCapture = false;
        long r1 = mCallBackPtr;
        if (r1 != 0) goto L5;
    L7:
        return 0;
    L5:
        if (this.mCameraState != 0) goto L7;
        onVideoCaptureStatus(r1, 5);
        goto L7
    }

    public boolean stopVideoEngine() {
        return true;
    }

    public void updateArgoConfig(HashMap<String, String> r7) {
        if (r7.isEmpty() == false) goto L6;
        return;
    L6:
        if (ThunderLog.isInfoValid() == false) goto L8;
        ThunderLog.info("ThunderVideoPublishEngineImp", "updateArgoConfig:" + r7);
    L8:
        this.mPublisher.setVideoUpCommonConfig(r7);
    L22:
        e = move-exception;
        e.printStackTrace();
        return;
    L10:
        if (r7.containsKey("drtPublishEnabled") == false) goto L13;
        sDrtPublishEnabled = Integer.parseInt(r7.get("drtPublishEnabled"));     // Catch: NumberFormatException -> L22
    L13:
        if (r7.containsKey("drtPlayEnabled") == false) goto L16;
        sDrtPlayEnabled = Integer.parseInt(r7.get("drtPlayEnabled"));     // Catch: NumberFormatException -> L22
    L16:
        if (r7.containsKey("drtCodecRateRatio") == false) goto L19;
        sDrtCodecRateRatio = Float.parseFloat(r7.get("drtCodecRateRatio"));     // Catch: NumberFormatException -> L22
    L19:
        if (r7.containsKey("drtUpgradeEnabled") == false) goto L27;
        sDrtUpgradeEnabled = Integer.parseInt(r7.get("drtUpgradeEnabled"));     // Catch: NumberFormatException -> L22
        return;
    }

    public void updateVideoEncoderConfig(HashMap<String, String> r3) {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info("ThunderVideoPublishEngineImp", "updateVideoEncoderConfig " + r3);
    L5:
        this.mPublisher.setCustomVideoConfig(r3);
        YYVideoLibMgr.instance().updateArgoConfig(r3);
    }

    public int updateVideoPublishConfig(VideoPublishParams r14) {
        VideoPublisheParam r0 = new VideoPublisheParam();
        r0.bLowLatency = r14.bLowLatency;
        r0.bWebSdkCompatibility = r14.bWebSdkCompatibility;
        r0.bCustomCfg = r14.bCustomCfg;
        r0.bCustomVideoCfg = r14.bCustomVideoCfg;
        r0.captureFrameRate = r14.captureFrameRate;
        r0.captureResolutionWidth = r14.captureResolutionWidth;
        r0.captureResolutionHeight = r14.captureResolutionHeight;
        r0.screenOrientation = r14.screenOrientation;
        int r1 = r14.codecid;
        r0.codecid = r1;
        r0.enableAutoPreset = r14.enableAutoPreset;
        r0.h264h265CodeRateRatio = r14.h264h265CodeRateRatio;
        r0.bFrameNum = r14.bFrameNum;
        r0.encodeFrameRate = r14.encodeFrameRate;
        r0.encodeBitrate = r14.encodeBitrate * 1000;
        r0.encodeMaxBitrate = r14.encodeMaxBitrate * 1000;
        r0.encodeMinBitrate = r14.encodeMinBitrate * 1000;
        r0.encodeResolutionWidth = r14.encodeResolutionWidth;
        r0.encodeResolutionHeight = r14.encodeResolutionHeight;
        r0.weakNetConfigsIntervalSecs = r14.weakNetConfigsIntervalSecs;
        r0.encodeType = switchVideoEncodeType(r1);
        r0.bEnableLocalDualStreamMode = r14.bEnableLocalDualStreamMode;
        r0.mDegradationStrategy = r14.degradationStrategy;
        r0.mCameraCaptureStrategy = r14.cameraCaptureStrategy;
        r0.encoderParam = r14.encoderParam;
        Iterator<VideoPublishWeakNetParam> r2 = r14.weakNetCfgs.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        VideoPublishWeakNetParam r3 = r2.next();
        ResolutionModifyConfig r12 = new ResolutionModifyConfig(r3.resolutionWidth, r3.resolutionHeight, r3.minCodeRate * 1000, r3.maxCodeRate * 1000, r3.minFrameRate, r3.maxFrameRate, switchVideoEncodeType(r3.codecid), r3.encoderParam);
        r0.weakNetConfigs.add(r12);
        goto L4
    L6:
        Iterator<VideoPublishLowStreamConfig> r15 = r14.lowStreamCfgs.iterator();
    L8:
        if (r15.hasNext() == false) goto L10;
        VideoPublishLowStreamConfig r4 = r15.next();
        YMFLowStreamEncoderConfig r5 = new YMFLowStreamEncoderConfig();
        r5.mConfigId = r4.type;
        r5.mEncoderId = r4.codecid;
        r5.mEncodeWidth = r4.resolutionWidth;
        r5.mEncodeHeight = r4.resolutionHeight;
        r5.mFrameRate = r4.encodeFrameRate;
        r5.mCodeRate = r4.encodeCodeRate * 1000;
        r5.mMaxCodeRate = r4.maxCodeRate * 1000;
        r5.mMinCodeRate = r4.minCodeRate * 1000;
        r5.mTranscoding = r4.transcoding;
        r5.mEncodeParam = r4.encoderParam;
        r0.lowStreamConfigs.add(r5);
        goto L8
    L10:
        this.mPublisher.updatePublisherConfig(r0);
        return 0;
    }
}
