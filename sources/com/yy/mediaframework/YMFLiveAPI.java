package com.yy.mediaframework;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.media.projection.MediaProjection;
import android.opengl.EGL14;
import android.view.SurfaceView;
import com.yy.hiyo.aab.aop.a;
import com.yy.mediaframework.api.IYMFEncoderStatisticListener;
import com.yy.mediaframework.api.YMFEncoderStatisticInfo;
import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.VideoPublisheParam;
import com.yy.mediaframework.base.YMFCustomVideoUtil;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.screenlive.ScreenLiveSessionYCloud;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes8.dex */
public class YMFLiveAPI implements IEncoderListener, CameraListener, IYMFDeliverCallback {
    private static YMFLiveAPI mInstance;
    private boolean mAnchorStatusPreviewingCallback;
    private boolean mCameraCapturePauseFlag;
    private CameraListener mCameraListener;
    private boolean mCameraOpened;
    private CameraPreviewConfig mCameraPreviewConfig;
    private SurfaceView mCameraSurfaceView;
    private Bitmap mCaptureReplaceBitmap;
    private Object mDataAsyncLock;
    private Constant.EncodedStream mEncodedStreamFlag;
    private List<YMFEncoderStatisticInfo> mEncoderStatInfoList;
    private YMFExternalTextureSessionYCloud mExternalVideoLiveSessionYCloud;
    private long mFrameCount;
    private IYMFEncoderStatisticListener mIEncoderStatisticListener;
    private IPublishListener mIPublishListener;
    private Bitmap mLocalBitmap;
    private boolean mNeedCheckCameraCfgFlag;
    private boolean mNeedCheckEncoderCfgFlag;
    private boolean mNeedLowDelayChangeFlag;
    private boolean mNeedRestartCaptureFlag;
    private boolean mNeedRestartEncoderFlag;
    private int mNotifyLowStreamResolutioHeight;
    private int mNotifyLowStreamResolutioWidth;
    private int mNotifyResolutioHeight;
    private int mNotifyResolutioWidth;
    private boolean mOnlyRestartCapture;
    private boolean mOriginCaptureFlag;
    private boolean mOriginCaptureInputTexture;
    private long mOriginFrameLastTimeStamp;
    private boolean mScreenCaptureFlag;
    private ScreenLiveSessionYCloud mScreenLiveSessionYCloud;
    private VideoPublisheParam mUploadParams;
    private boolean mUserForceMode;
    private VideoEncoderConfig mVideoEncoderConfig;
    private VideoLiveSessionYCloud mVideoLiveSessionYCloud;

    /* JADX INFO: renamed from: com.yy.mediaframework.YMFLiveAPI$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$Constant$EncodedStream = null;

        static {
            int[] r0 = new int[Constant.EncodedStream.values().length];
            $SwitchMap$com$yy$mediaframework$Constant$EncodedStream = r0;
            r0[Constant.EncodedStream.CameraStream.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$yy$mediaframework$Constant$EncodedStream[Constant.EncodedStream.ScreenStream.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$yy$mediaframework$Constant$EncodedStream[Constant.EncodedStream.OriginStream.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static final enum VideoPublishInfoEnum extends Enum<VideoPublishInfoEnum> {
        private static final /* synthetic */ VideoPublishInfoEnum[] $VALUES = null;
        public static final VideoPublishInfoEnum AUTOPRESET = null;
        public static final VideoPublishInfoEnum BFRAME_ENCODE = null;
        public static final VideoPublishInfoEnum BITRATE = null;
        public static final VideoPublishInfoEnum CAPTUREFPS = null;
        public static final VideoPublishInfoEnum CAPTUREFPSMODE = null;
        public static final VideoPublishInfoEnum CAPTUREMODE = null;
        public static final VideoPublishInfoEnum CAPTURERESOLUTION = null;
        public static final VideoPublishInfoEnum CFG_BFRAME_NUM = null;
        public static final VideoPublishInfoEnum DYNAMIC_ENC_FRAME_RATE = null;
        public static final VideoPublishInfoEnum DYNAMIC_RANGE_TYPE = null;
        public static final VideoPublishInfoEnum ENCODETYPE = null;
        public static final VideoPublishInfoEnum FRAME = null;
        public static final VideoPublishInfoEnum LOW_DELAY_MODE = null;
        public static final VideoPublishInfoEnum PREVIEW_FRAME_RATE = null;
        public static final VideoPublishInfoEnum PRRVIEWTYPE = null;
        public static final VideoPublishInfoEnum RESOLUTION = null;
        public static final VideoPublishInfoEnum SETCAPTUREFPS = null;
        public static final VideoPublishInfoEnum SVC_MODE = null;
        public static final VideoPublishInfoEnum YUVTEXTUREMODE = null;

        static {
            VideoPublishInfoEnum r0 = new VideoPublishInfoEnum("FRAME", 0);
            FRAME = r0;
            VideoPublishInfoEnum r1 = new VideoPublishInfoEnum("BITRATE", 1);
            BITRATE = r1;
            VideoPublishInfoEnum r3 = new VideoPublishInfoEnum("RESOLUTION", 2);
            RESOLUTION = r3;
            VideoPublishInfoEnum r5 = new VideoPublishInfoEnum("DYNAMIC_ENC_FRAME_RATE", 3);
            DYNAMIC_ENC_FRAME_RATE = r5;
            VideoPublishInfoEnum r7 = new VideoPublishInfoEnum("PREVIEW_FRAME_RATE", 4);
            PREVIEW_FRAME_RATE = r7;
            VideoPublishInfoEnum r9 = new VideoPublishInfoEnum("ENCODETYPE", 5);
            ENCODETYPE = r9;
            VideoPublishInfoEnum r11 = new VideoPublishInfoEnum("CAPTUREMODE", 6);
            CAPTUREMODE = r11;
            VideoPublishInfoEnum r13 = new VideoPublishInfoEnum("PRRVIEWTYPE", 7);
            PRRVIEWTYPE = r13;
            VideoPublishInfoEnum r15 = new VideoPublishInfoEnum("CAPTUREFPSMODE", 8);
            CAPTUREFPSMODE = r15;
            VideoPublishInfoEnum r14 = new VideoPublishInfoEnum("CAPTUREFPS", 9);
            CAPTUREFPS = r14;
            VideoPublishInfoEnum r12 = new VideoPublishInfoEnum("SETCAPTUREFPS", 10);
            SETCAPTUREFPS = r12;
            VideoPublishInfoEnum r10 = new VideoPublishInfoEnum("YUVTEXTUREMODE", 11);
            YUVTEXTUREMODE = r10;
            VideoPublishInfoEnum r8 = new VideoPublishInfoEnum("CAPTURERESOLUTION", 12);
            CAPTURERESOLUTION = r8;
            VideoPublishInfoEnum r6 = new VideoPublishInfoEnum("SVC_MODE", 13);
            SVC_MODE = r6;
            VideoPublishInfoEnum r4 = new VideoPublishInfoEnum("LOW_DELAY_MODE", 14);
            LOW_DELAY_MODE = r4;
            VideoPublishInfoEnum r2 = new VideoPublishInfoEnum("CFG_BFRAME_NUM", 15);
            CFG_BFRAME_NUM = r2;
            VideoPublishInfoEnum r16 = new VideoPublishInfoEnum("BFRAME_ENCODE", 16);
            BFRAME_ENCODE = r16;
            VideoPublishInfoEnum r17 = new VideoPublishInfoEnum("AUTOPRESET", 17);
            AUTOPRESET = r17;
            VideoPublishInfoEnum r18 = new VideoPublishInfoEnum("DYNAMIC_RANGE_TYPE", 18);
            DYNAMIC_RANGE_TYPE = r18;
            $VALUES = new VideoPublishInfoEnum[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18};
        }

        private VideoPublishInfoEnum(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoPublishInfoEnum valueOf(String r1) {
            return (VideoPublishInfoEnum) Enum.valueOf(VideoPublishInfoEnum.class, r1);
        }

        public static VideoPublishInfoEnum[] values() {
            return (VideoPublishInfoEnum[]) $VALUES.clone();
        }
    }

    private YMFLiveAPI() {
        this.mAnchorStatusPreviewingCallback = true;
        this.mEncodedStreamFlag = Constant.EncodedStream.NoneStream;
        this.mDataAsyncLock = new Object();
        this.mCaptureReplaceBitmap = null;
        this.mOriginCaptureInputTexture = false;
        this.mOriginFrameLastTimeStamp = -1;
    }

    static /* synthetic */ Bitmap access$002(YMFLiveAPI r0, Bitmap r1) {
        r0.mLocalBitmap = r1;
        return r1;
    }

    private int deInitOriginLiveSession() {
        YMFLog.info(this, "[Procedur]", "deInitOriginLiveSession....");
        monitor-enter(this);
        YMFExternalTextureSessionYCloud r0 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        r0.setEncoderListener(null);     // Catch: Throwable -> L10
        this.mExternalVideoLiveSessionYCloud.stopAndRelease();     // Catch: Throwable -> L10
        this.mExternalVideoLiveSessionYCloud = null;     // Catch: Throwable -> L10
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        return 0;
    L10:
        th = move-exception;
        throw th;
    }

    private int deInitScreenSession() {
        YMFLog.info(this, "[Procedur]", "deInitScreenSession....");
        monitor-enter(this);
        YMFExternalTextureSessionYCloud r0 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        r0.setEncoderListener(null);     // Catch: Throwable -> L10
        this.mExternalVideoLiveSessionYCloud.stopAndRelease();     // Catch: Throwable -> L10
        this.mExternalVideoLiveSessionYCloud = null;     // Catch: Throwable -> L10
    L7:
        monitor-exit(this);     // Catch: Throwable -> L10
        return 0;
    L10:
        th = move-exception;
        throw th;
    }

    private void deInitVideoLiveSession() {
        YMFLog.info(this, "[Procedur]", "deInitLiveSession...");
        monitor-enter(this);
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L9
        if (r0 == null) goto L7;
        r0.setCameraListener(null);     // Catch: Throwable -> L9
        this.mVideoLiveSessionYCloud.setEncoderListener(null);     // Catch: Throwable -> L9
        this.mVideoLiveSessionYCloud.setPreviewSurfaceView(null);     // Catch: Throwable -> L9
        this.mVideoLiveSessionYCloud.reSetPreviewState();     // Catch: Throwable -> L9
        this.mVideoLiveSessionYCloud.stopAndRelease();     // Catch: Throwable -> L9
        this.mVideoLiveSessionYCloud = null;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private void disassembleUploadParams() {
        if (this.mCameraPreviewConfig != null) goto L6;
        this.mCameraPreviewConfig = new CameraPreviewConfig();
    L6:
        if (this.mUploadParams.mCameraCaptureStrategy != Constant.CaptureStrategy.PerformanceMode.ordinal()) goto L8;
        CameraInterface.CameraResolutionMode r0 = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_PRECISE_MODE;
    L9:
        boolean r2 = false;
        if (this.mNeedCheckCameraCfgFlag == false) goto L25;
        CameraPreviewConfig r1 = this.mCameraPreviewConfig;
        int r4 = r1.mCaptureResolutionWidth;
        VideoPublisheParam r5 = this.mUploadParams;
        if (r4 != r5.captureResolutionWidth) goto L22;
        if (r1.mCaptureResolutionHeight != r5.captureResolutionHeight) goto L22;
        if (r1.mCaptureFrameRate < (r5.encodeFrameRate + 2)) goto L22;
        if (r1.mCaptureOrientation != r5.screenOrientation) goto L22;
        if (r0 != r1.mCameraResolutionMode) goto L22;
    L24:
        this.mNeedRestartCaptureFlag = false;
    L22:
        if (this.mCameraCapturePauseFlag == true) goto L24;
        this.mNeedRestartCaptureFlag = true;
    L25:
        CameraPreviewConfig r3 = this.mCameraPreviewConfig;
        r3.mCameraResolutionMode = r0;
        VideoPublisheParam r6 = this.mUploadParams;
        r3.mCaptureOrientation = r6.screenOrientation;
        r3.mCameraPosition = UploadStreamStateParams.mCameraPosition;
        r3.mCaptureResolutionWidth = r6.captureResolutionWidth;
        r3.mCaptureResolutionHeight = r6.captureResolutionHeight;
        r3.mCaptureFrameRate = r6.captureFrameRate;
        if (this.mVideoEncoderConfig != null) goto L29;
        this.mVideoEncoderConfig = new VideoEncoderConfig();
    L29:
        if (this.mNeedCheckEncoderCfgFlag == false) goto L41;
        VideoEncoderConfig r7 = this.mVideoEncoderConfig;
        int r8 = r7.mEncodeWidth;
        VideoPublisheParam r9 = this.mUploadParams;
        if (r8 == r9.encodeResolutionWidth) goto L33;
    L40:
        this.mNeedRestartEncoderFlag = true;
        goto L41
    L33:
        if (r7.mEncodeHeight != r9.encodeResolutionHeight) goto L40;
        if (r7.mEncodeType != r9.encodeType) goto L40;
        if (r7.mFrameRate != r9.encodeFrameRate) goto L40;
        this.mNeedRestartEncoderFlag = false;
    L41:
        VideoEncoderConfig r10 = this.mVideoEncoderConfig;
        VideoPublisheParam r11 = this.mUploadParams;
        r10.mEncodeWidth = r11.encodeResolutionWidth;
        r10.mEncodeHeight = r11.encodeResolutionHeight;
        r10.mEncodeType = r11.encodeType;
        r10.mEncodeParameter = r11.encoderParam;
        r10.mFrameRate = r11.encodeFrameRate;
        r10.mBitRate = r11.encodeBitrate;
        r10.mMaxBitRate = r11.encodeMaxBitrate;
        r10.mBFrameNum = r11.bFrameNum;
        r10.mH264H265CodeRateRatio = r11.h264h265CodeRateRatio;
        if (r11.bLowLatency == false) goto L44;
    L47:
        r2 = true;
    L49:
        if (this.mNeedRestartEncoderFlag == false) goto L51;
    L53:
        this.mVideoEncoderConfig.mLowDelay = r2;
        return;
    L51:
        if (r2 == r10.mLowDelay) goto L53;
        YMFLiveUsrBehaviorStat.getInstance().notifyLowDelayFlagChange(this.mVideoEncoderConfig.mLowDelay, r2);
        this.mNeedLowDelayChangeFlag = true;
        goto L53
    L44:
        if (r11.bWebSdkCompatibility == true) goto L47;
        if (r11.bEnableLocalDualStreamMode == false) goto L49;
    L8:
        r0 = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE;
        goto L9
    }

    public static YMFLiveAPI getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new YMFLiveAPI();
    L6:
        return mInstance;
    }

    public static int getSupportH265EncodeProperty() {
        return YYVideoCodec.getSupportH265Property();
    }

    private int initOriginLiveSession(Object r4) {
        YMFLog.info(this, "[Procedur]", "initOriginLiveSession...");
        if (this.mExternalVideoLiveSessionYCloud == null) goto L5;
        deInitOriginLiveSession();
    L5:
        YMFExternalTextureSessionYCloud r0 = new YMFExternalTextureSessionYCloud(YYVideoSDK.getInstance().getAppContext(), Constant.VideoStreamType.OriginData, r4);
        this.mExternalVideoLiveSessionYCloud = r0;
        r0.initOriginDataFilter();
        this.mExternalVideoLiveSessionYCloud.setEncoderListener(this);
        return 0;
    }

    private int initScreenSession() {
        YMFLog.info(this, "[Procedur]", "initScreenLiveSession...");
        if (this.mScreenLiveSessionYCloud == null) goto L5;
        deInitScreenSession();
    L5:
        ScreenLiveSessionYCloud r0 = new ScreenLiveSessionYCloud(YYVideoSDK.getInstance().getAppContext(), Constant.VideoStreamType.Screen);
        this.mScreenLiveSessionYCloud = r0;
        r0.setEncoderListener(this);
        return 0;
    }

    private void initVideoLiveSession() {
        YMFLog.info(this, "[Procedur]", "initLiveSession...");
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.mVideoLiveSessionYCloud == null) goto L7;
        deInitVideoLiveSession();     // Catch: Throwable -> L11
    L7:
        this.mVideoLiveSessionYCloud = new VideoLiveSessionYCloud(YYVideoSDK.getInstance().getAppContext(), Constant.VideoStreamType.Camera);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        CameraInterface.getInstance().setCameraListener(this.mVideoLiveSessionYCloud);
        this.mVideoLiveSessionYCloud.setDeliverCallback(this);
        this.mVideoLiveSessionYCloud.setEncoderListener(this);
        this.mVideoLiveSessionYCloud.setCameraListener(this);
        this.mVideoLiveSessionYCloud.setFilterType(FilterType.BeautyFace);
    }

    public static boolean loadSharedLibrary() {
        a.d("ffmpeg-neon");     // Catch: Throwable -> L5
        boolean r3 = false;
    L11:
        a.d("yyvideosdk");     // Catch: Throwable -> L8
    L10:
        return !r3;
    L8:
        YMFLog.error(null, "[Api     ]", "aabfullvideo flavor load yyvideosdk failed!");
        r3 = true;
    L5:
        YMFLog.error(null, "[Api     ]", "aabfullvideo flavor load ffmpeg-neon failed!");
        r3 = true;
        goto L11
    }

    private void realStartEncodeOrigin() {
        YMFLog.info(this, "[Encoder ]", "realStartEncodeOrigin...");
        this.mExternalVideoLiveSessionYCloud.setDeltaYYPtsMillions(UploadStreamStateParams.mDeltaPtsDts);
        this.mExternalVideoLiveSessionYCloud.setEncoderListener(this);
        this.mExternalVideoLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);
        YMFExternalTextureSessionYCloud r0 = this.mExternalVideoLiveSessionYCloud;
        VideoPublisheParam r1 = this.mUploadParams;
        r0.setLowStreamEncoderConfigs(r1.lowStreamConfigs, r1.bEnableLocalDualStreamMode);
        if (UploadStreamStateParams.mWaterMarkBitmap != null) goto L5;
    L7:
        this.mExternalVideoLiveSessionYCloud.startEncoder();
        List<ResolutionModifyConfig> r2 = this.mUploadParams.weakNetConfigs;
        if (r2 != null) goto L10;
    L12:
        this.mExternalVideoLiveSessionYCloud.setEnableUnderflowStrategy(false);
        return;
    L10:
        if (r2.size() <= 0) goto L12;
        YMFExternalTextureSessionYCloud r3 = this.mExternalVideoLiveSessionYCloud;
        VideoPublisheParam r4 = this.mUploadParams;
        r3.setResolutionModifyConfigs(r4.weakNetConfigs, r4.weakNetConfigsIntervalSecs);
        this.mExternalVideoLiveSessionYCloud.setAbroadNetWorkStrategy(UploadStreamStateParams.mNetWorkStrategy);
        goto L12
    L5:
        if (UploadStreamStateParams.mWaterMarkEffect == true) goto L7;
        this.mExternalVideoLiveSessionYCloud.setWaterMark(UploadStreamStateParams.mWaterMarkBitmap, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);
        UploadStreamStateParams.mWaterMarkEffect = true;
        goto L7
    }

    private void resetUploadStreamParams() {
        UploadStreamStateParams.reset();
        YMFStreamSyncSourceManager.getInstance().deInit();
        this.mUploadParams = null;
        this.mVideoEncoderConfig = null;
        this.mCameraPreviewConfig = null;
        this.mCameraSurfaceView = null;
        this.mCameraCapturePauseFlag = false;
        this.mNeedCheckCameraCfgFlag = false;
        this.mNeedCheckEncoderCfgFlag = false;
        this.mNeedLowDelayChangeFlag = false;
        this.mNeedRestartCaptureFlag = false;
        this.mNeedRestartEncoderFlag = false;
        this.mEncodedStreamFlag = Constant.EncodedStream.NoneStream;
        this.mNotifyResolutioWidth = 0;
        this.mNotifyResolutioHeight = 0;
        this.mNotifyLowStreamResolutioWidth = 0;
        this.mNotifyLowStreamResolutioHeight = 0;
        this.mOnlyRestartCapture = false;
        this.mOriginCaptureFlag = false;
        this.mScreenCaptureFlag = false;
        this.mUserForceMode = false;
    }

    private void setCaptureFpsMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setCaptureFpsMode:" + r4);     // Catch: Throwable -> L9
        Constant.CaptureFpsMode r0 = Constant.CaptureFpsMode.FullSpeed;     // Catch: Throwable -> L9
        if (r4 != r0.ordinal()) goto L6;
        UploadStreamStateParams.mCaptureFpsMode = r0;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L6:
        UploadStreamStateParams.mCaptureFpsMode = Constant.CaptureFpsMode.AlignEncoder;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private void setEncoderStatistic(YMFEncoderStatisticInfo r5) {
        if (this.mEncoderStatInfoList != null) goto L5;
        ArrayList r0 = new ArrayList();
        this.mEncoderStatInfoList = r0;
        r0.add(new YMFEncoderStatisticInfo(0));
        this.mEncoderStatInfoList.add(new YMFEncoderStatisticInfo(1));
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        if (this.mEncoderStatInfoList.size() >= 2) goto L9;
        return;
    L9:
        if (r5.mStreamId != 0) goto L11;
        YMFEncoderStatisticInfo r1 = this.mEncoderStatInfoList.get(0);
    L12:
        r1.assign(r5);
        return;
    L11:
        r1 = this.mEncoderStatInfoList.get(1);
        goto L12
    }

    private void setVideoCaptureMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setVideoCaptureMode:" + r4);     // Catch: Throwable -> L9
        Constant.CaptureMode r0 = Constant.CaptureMode.YuvMode;     // Catch: Throwable -> L9
        if (r4 != r0.ordinal()) goto L6;
        UploadStreamStateParams.mCaptureMode = r0;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L6:
        UploadStreamStateParams.mCaptureMode = Constant.CaptureMode.TextureMode;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private void setVideoDisableBeautyMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setVideoDisableBeautyMode:" + r4);     // Catch: Throwable -> L9
        if (r4 != 1) goto L6;
        UploadStreamStateParams.mDisableBeauty = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L6:
        UploadStreamStateParams.mDisableBeauty = false;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private void setVideoEncoderInputMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setVideoEncoderInputMode:" + r4);     // Catch: Throwable -> L9
        Constant.EncoderInputMode r0 = Constant.EncoderInputMode.BUFFER;     // Catch: Throwable -> L9
        if (r4 != r0.ordinal()) goto L6;
        UploadStreamStateParams.mEncoderInputMode = r0;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L6:
        UploadStreamStateParams.mEncoderInputMode = Constant.EncoderInputMode.SURFACE;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private void setVideoPreviewMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setVideoPreviewMode:" + r4);     // Catch: Throwable -> L12
        Constant.PreviewMode r0 = Constant.PreviewMode.GlSurfaceMode;     // Catch: Throwable -> L12
        if (r4 != r0.ordinal()) goto L6;
    L5:
        UploadStreamStateParams.mPreviewMode = r0;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L6:
        r0 = Constant.PreviewMode.CanvasMode;     // Catch: Throwable -> L12
        if (r4 == r0.ordinal()) goto L5;
        UploadStreamStateParams.mPreviewMode = Constant.PreviewMode.TextureMode;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    private void setYuvTextureMode(boolean r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setYuvTextureMode:" + r4);     // Catch: Throwable -> L6
        UploadStreamStateParams.mYuvTextureMode = r4;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void updateLowStreamParams(List<YMFLowStreamEncoderConfig> r3, boolean r4) {
        int r0 = AnonymousClass2.$SwitchMap$com$yy$mediaframework$Constant$EncodedStream[this.mEncodedStreamFlag.ordinal()];
        if (r0 != 1) goto L5;
        this.mVideoLiveSessionYCloud.setLowStreamEncoderConfigs(r3, r4);
        return;
    L5:
        if (r0 != 2) goto L7;
        this.mScreenLiveSessionYCloud.setLowStreamEncoderConfigs(r3, r4);
        return;
    L7:
        if (r0 != 3) goto L15;
        this.mExternalVideoLiveSessionYCloud.setLowStreamEncoderConfigs(r3, r4);
        return;
    }

    public void addPreviewFrameCallback(PreviewFrameCallback r3) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("addPreviewFrameCallback");     // Catch: Throwable -> L8
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.registerCallback(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public Bitmap captureLocalScreenShot() {
        long r0 = System.currentTimeMillis();
        this.mLocalBitmap = null;
        if (this.mVideoLiveSessionYCloud != null) goto L5;
    L13:
        long r4 = System.currentTimeMillis() - r0;
        StringBuilder r1 = new StringBuilder();
        r1.append("captureLocalScreenShot end,bitmap is null?");
        if (this.mLocalBitmap != null) goto L16;
        String r2 = "y";
    L17:
        r1.append(r2);
        r1.append(" detal time = ");
        r1.append(r4);
        YMFLog.info("[YMFLiveAPI]", "[Preview ]", r1.toString());
        return this.mLocalBitmap;
    L16:
        r2 = "n";
        goto L17
    L5:
        if (this.mCameraSurfaceView == null) goto L13;
        if (this.mCameraOpened == false) goto L13;
        final CountDownLatch r3 = new CountDownLatch(1);
        this.mVideoLiveSessionYCloud.takeScreenShot(new AnonymousClass1(this, r3));
        r3.await(500, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L11
    L11:
        e = move-exception;
        YMFLog.error(this, "[Preview ]", "captureLocalScreenShot barrier.await exception:" + e.toString());
        goto L13
    }

    public void changeScreenLiveMode(Boolean r4, Bitmap r5) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat r0 = YMFLiveUsrBehaviorStat.getInstance();     // Catch: Throwable -> L16
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L16
        r1.append("changeScreenLiveMode,usedBitmap:");     // Catch: Throwable -> L16
        if (r4.booleanValue() == false) goto L6;
        String r2 = "1";
    L7:
        r1.append(r2);     // Catch: Throwable -> L16
        r1.append(",bitmap:");     // Catch: Throwable -> L16
        if (r5 != null) goto L10;
        String r3 = "1";
    L11:
        r1.append(r3);     // Catch: Throwable -> L16
        r0.notifyCallApi(r1.toString());     // Catch: Throwable -> L16
        ScreenLiveSessionYCloud r6 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L16
        if (r6 == null) goto L14;
        r6.changeScreenLiveMode(r4.booleanValue(), r5);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L10:
        r3 = "0";
        goto L11
    L6:
        r2 = "0";
    L16:
        th = move-exception;
        throw th;
    }

    public String checkCamera() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("checkCamera");     // Catch: Throwable -> L21
        YMFLog.info(this, "[CCapture]", "startCheckCamera...");     // Catch: Throwable -> L21
        if (CameraUtils.isCameraAvailable(1) == false) goto L10;
        String r0 = "front camera is supported\n";     // Catch: Throwable -> L21
        Camera r1 = CameraUtils.openCamera(CameraUtils.CameraFacing.FacingFront);     // Catch: Throwable -> L21
        if (r1 == null) goto L8;
        String r2 = r0 + "front camera can be used\n";     // Catch: Throwable -> L21
        r1.release();     // Catch: Throwable -> L21
    L12:
        if (CameraUtils.isCameraAvailable(0) == false) goto L18;
        String r3 = r2 + "back camera is supported\n";     // Catch: Throwable -> L21
        Camera r4 = CameraUtils.openCamera(CameraUtils.CameraFacing.FacingBack);     // Catch: Throwable -> L21
        if (r4 == null) goto L16;
        String r5 = r3 + "back camera can be used\n";     // Catch: Throwable -> L21
        r4.release();     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);     // Catch: Throwable -> L21
        return r5;
    L16:
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L21
        r6.append(r3);     // Catch: Throwable -> L21
        r6.append("back camera cannot be used\n");     // Catch: Throwable -> L21
    L17:
        r5 = r6.toString();     // Catch: Throwable -> L21
        goto L19
    L18:
        r6 = new StringBuilder();     // Catch: Throwable -> L21
        r6.append(r2);     // Catch: Throwable -> L21
        r6.append("back camera is not supported\n");     // Catch: Throwable -> L21
        goto L17
    L8:
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L21
        r7.append(r0);     // Catch: Throwable -> L21
        r7.append("front camera cannot be used\n");     // Catch: Throwable -> L21
    L9:
        r2 = r7.toString();     // Catch: Throwable -> L21
        goto L12
    L10:
        r7 = new StringBuilder();     // Catch: Throwable -> L21
        r7.append("");     // Catch: Throwable -> L21
        r7.append("front camera is not supported\n");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    public void destory() {
        monitor-enter(this);
        YMFLog.info(this, "[Encoder ]", "destory");     // Catch: Throwable -> L37
        this.mAnchorStatusPreviewingCallback = true;     // Catch: Throwable -> L37
        if (this.mNeedCheckEncoderCfgFlag == false) goto L15;
        Constant.EncodedStream r0 = this.mEncodedStreamFlag;     // Catch: Throwable -> L37
        if (r0 != Constant.EncodedStream.ScreenStream) goto L9;
        stopEncodeScreen();     // Catch: Throwable -> L37
        goto L15
    L9:
        if (r0 != Constant.EncodedStream.OriginStream) goto L12;
        stopEncodeOrigin();     // Catch: Throwable -> L37
        goto L15
    L12:
        if (r0 != Constant.EncodedStream.CameraStream) goto L15;
        stopEncodeVideo();     // Catch: Throwable -> L37
    L15:
        if (this.mNeedCheckCameraCfgFlag == false) goto L26;
        if (this.mScreenCaptureFlag == false) goto L20;
        stopScreenCapture();     // Catch: Throwable -> L37
    L20:
        if (this.mOriginCaptureFlag == false) goto L23;
        stopOriginCapture();     // Catch: Throwable -> L37
    L23:
        if (this.mNeedCheckCameraCfgFlag == false) goto L26;
        this.mVideoLiveSessionYCloud.setPreviewSurfaceView(null);     // Catch: Throwable -> L37
        stopVideoCapture();     // Catch: Throwable -> L37
    L26:
        if (this.mVideoLiveSessionYCloud == null) goto L29;
        deInitVideoLiveSession();     // Catch: Throwable -> L37
    L29:
        if (this.mScreenLiveSessionYCloud == null) goto L32;
        deInitScreenSession();     // Catch: Throwable -> L37
    L32:
        if (this.mExternalVideoLiveSessionYCloud == null) goto L34;
        deInitOriginLiveSession();     // Catch: Throwable -> L37
    L34:
        this.mCaptureReplaceBitmap = null;     // Catch: Throwable -> L37
        resetUploadStreamParams();     // Catch: Throwable -> L37
        monitor-exit(this);     // Catch: Throwable -> L37
        return;
    L37:
        th = move-exception;
        throw th;
    }

    public float getCameraMaxZoomFactor() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (YYCamera.getInstance().isZoomSupport() == true) goto L8;
        YMFLog.error("[YMFLiveAPI]", "[CCapture]", "getCameraMaxZoomFactor not support.");     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return 1.0f;
    L8:
        float r0 = YYCamera.getInstance().getMaxZoom();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r0;
    }

    public int getCameraOrientation() {
        monitor-enter(this);
        int r0 = YYCamera.getInstance().getCameraOrientation();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public int getCameraPosition() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("getCameraPosition");     // Catch: Throwable -> L6
        int r0 = YYCamera.getInstance().getCameraFacing().ordinal();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public Constant.EncodedStream getEncodeStreamFlag() {
        return this.mEncodedStreamFlag;
    }

    public YMFLowStreamEncoderConfig getLowVideoStreamConfig(int r2, int r3) {
        monitor-enter(this);
        YMFLowStreamEncoderConfig r4 = YMFCustomVideoUtil.getmInstance().getLowVideoStreamConfig(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public String getNetWeakCfg() {
        monitor-enter(this);
        String r0 = "";
        VideoPublisheParam r1 = this.mUploadParams;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        List<ResolutionModifyConfig> r2 = r1.weakNetConfigs;     // Catch: Throwable -> L13
        if (r2 == null) goto L11;
        Iterator<ResolutionModifyConfig> r3 = r2.iterator();     // Catch: Throwable -> L13
    L9:
        if (r3.hasNext() == false) goto L11;
        ResolutionModifyConfig r4 = r3.next();     // Catch: Throwable -> L13
        r0 = r0 + "[" + r4.width + "x" + r4.height + "@" + r4.minFrameRate + "-" + r4.maxFrameRate + "：" + r4.minCodeRate + "-" + r4.maxCodeRate + "]";     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return r0;
    L13:
        th = move-exception;
        throw th;
    }

    public Constant.PreviewMode getPreViewType() {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.mVideoLiveSessionYCloud != null) goto L7;
        initVideoLiveSession();     // Catch: Throwable -> L19
    L7:
        if (this.mVideoLiveSessionYCloud.mFilterContext.isUseCanvasSurfaceView() == false) goto L12;
        Constant.PreviewMode r0 = Constant.PreviewMode.CanvasMode;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return r0;
    L12:
        if (this.mVideoLiveSessionYCloud.mFilterContext.isUseGLSurfaceView() == false) goto L16;
        Constant.PreviewMode r1 = Constant.PreviewMode.GlSurfaceMode;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return r1;
    L16:
        Constant.PreviewMode r2 = Constant.PreviewMode.TextureMode;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [int] */
    /* JADX WARN: Type inference failed for: r4v14, types: [int] */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    public int getVideoPublishInfo(VideoPublishInfoEnum r7, int r8) {
        Object r0 = this.mDataAsyncLock;
        monitor-enter(r0);
    L143:
        th = move-exception;
        throw th;
    L5:
        if (r7.ordinal() != VideoPublishInfoEnum.CAPTUREMODE.ordinal()) goto L17;
        VideoLiveSessionYCloud r9 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L143
        if (r9 != null) goto L11;
        Constant.CaptureMode r10 = UploadStreamStateParams.mCaptureMode;     // Catch: Throwable -> L143
    L9:
        int r11 = r10.ordinal();     // Catch: Throwable -> L143
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r11;
    L11:
        if (r9.getVideoProcessMode() == false) goto L13;
        r10 = Constant.CaptureMode.YuvMode;     // Catch: Throwable -> L143
        goto L9
    L13:
        r10 = Constant.CaptureMode.TextureMode;     // Catch: Throwable -> L143
        goto L9
    L17:
        if (r7.ordinal() != VideoPublishInfoEnum.PRRVIEWTYPE.ordinal()) goto L31;
        VideoLiveSessionYCloud r12 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L143
        if (r12 != null) goto L22;
        Constant.PreviewMode r13 = UploadStreamStateParams.mPreviewMode;     // Catch: Throwable -> L143
    L21:
        int r14 = r13.ordinal();     // Catch: Throwable -> L143
    L29:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r14;
    L22:
        int r15 = r12.getVideoPreviewMode();     // Catch: Throwable -> L143
        Constant.PreviewMode r16 = Constant.PreviewMode.TextureMode;     // Catch: Throwable -> L143
        if (r15 != r16.ordinal()) goto L25;
    L24:
        r14 = r16.ordinal();     // Catch: Throwable -> L143
        goto L29
    L25:
        int r17 = this.mVideoLiveSessionYCloud.getVideoPreviewMode();     // Catch: Throwable -> L143
        r16 = Constant.PreviewMode.CanvasMode;     // Catch: Throwable -> L143
        if (r17 == r16.ordinal()) goto L24;
        r13 = Constant.PreviewMode.GlSurfaceMode;     // Catch: Throwable -> L143
        goto L21
    L31:
        int r3 = 0;
        if (r7.ordinal() != VideoPublishInfoEnum.CAPTUREFPS.ordinal()) goto L40;
        VideoLiveSessionYCloud r18 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L143
        if (r18 == null) goto L37;
        r3 = r18.getCurrentCameraFps();     // Catch: Throwable -> L143
    L37:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r3;
    L40:
        if (r7.ordinal() != VideoPublishInfoEnum.CAPTUREFPSMODE.ordinal()) goto L45;
        int r19 = UploadStreamStateParams.mCaptureFpsMode.ordinal();     // Catch: Throwable -> L143
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r19;
    L45:
        if (r7.ordinal() != VideoPublishInfoEnum.SETCAPTUREFPS.ordinal()) goto L50;
        int r20 = CameraInterface.mSetCameraFpsParams;     // Catch: Throwable -> L143
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r20;
    L50:
        if (r7.ordinal() == VideoPublishInfoEnum.YUVTEXTUREMODE.ordinal()) goto L52;
        int r4 = -1;
        int r5 = -1;
        r5 = -1;
        ?? r6 = -1;
        ?? r21 = -1;
        int r22 = -1;
        ?? r23 = -1;
        r23 = -1;
        int r24 = -1;
        r4 = -1;
        if (r7.ordinal() != VideoPublishInfoEnum.CAPTURERESOLUTION.ordinal()) goto L66;
        VideoLiveSessionYCloud r25 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L143
        if (r25 == null) goto L63;
        VideoLiveFilterContext r26 = r25.mFilterContext;     // Catch: Throwable -> L143
        if (r26 == null) goto L63;
        r5 = (r26.getCameraPreviewConfig().getWidth() << 16) | this.mVideoLiveSessionYCloud.mFilterContext.getCameraPreviewConfig().getHeight();     // Catch: Throwable -> L143
    L63:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r5;
    L66:
        if (r7.ordinal() != VideoPublishInfoEnum.SVC_MODE.ordinal()) goto L73;
        VideoPublisheParam r27 = this.mUploadParams;     // Catch: Throwable -> L143
        if (r27 == null) goto L70;
        r6 = r27.bIsSVCEncode;     // Catch: Throwable -> L143
    L70:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r6;
    L73:
        if (r7.ordinal() != VideoPublishInfoEnum.LOW_DELAY_MODE.ordinal()) goto L80;
        VideoPublisheParam r28 = this.mUploadParams;     // Catch: Throwable -> L143
        if (r28 == null) goto L77;
        r21 = r28.bLowLatency;     // Catch: Throwable -> L143
    L77:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r21;
    L80:
        if (r7.ordinal() != VideoPublishInfoEnum.CFG_BFRAME_NUM.ordinal()) goto L87;
        VideoPublisheParam r29 = this.mUploadParams;     // Catch: Throwable -> L143
        if (r29 == null) goto L84;
        r22 = r29.bFrameNum;     // Catch: Throwable -> L143
    L84:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r22;
    L87:
        if (r7.ordinal() != VideoPublishInfoEnum.BFRAME_ENCODE.ordinal()) goto L96;
        VideoPublisheParam r30 = this.mUploadParams;     // Catch: Throwable -> L143
        if (r30 != null) goto L91;
    L93:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r23;
    L91:
        if (r30.bFrameNum <= 0) goto L93;
        r23 = UploadStreamStateParams.mBFrameEncode.get();     // Catch: Throwable -> L143
        goto L93
    L96:
        if (r7.ordinal() != VideoPublishInfoEnum.AUTOPRESET.ordinal()) goto L103;
        VideoPublisheParam r31 = this.mUploadParams;     // Catch: Throwable -> L143
        if (r31 == null) goto L100;
        r24 = r31.enableAutoPreset;     // Catch: Throwable -> L143
    L100:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r24;
    L103:
        if (r7.ordinal() != VideoPublishInfoEnum.DYNAMIC_RANGE_TYPE.ordinal()) goto L106;
        monitor-exit(r0);     // Catch: Throwable -> L143
        return 0;
    L106:
        YMFEncoderStatisticInfo r1 = null;
        List<YMFEncoderStatisticInfo> r2 = this.mEncoderStatInfoList;     // Catch: Throwable -> L143
        if (r2 != null) goto L110;
        monitor-exit(r0);     // Catch: Throwable -> L143
        return -1;
    L110:
        Iterator<YMFEncoderStatisticInfo> r32 = r2.iterator();     // Catch: Throwable -> L143
    L112:
        if (r32.hasNext() == false) goto L116;
        YMFEncoderStatisticInfo r33 = r32.next();     // Catch: Throwable -> L143
        if (r33.mStreamId != r8) goto L112;
        r1 = r33;
        goto L112
    L116:
        if (r1 != null) goto L120;
        monitor-exit(r0);     // Catch: Throwable -> L143
        return -1;
    L120:
        if (r7.ordinal() != VideoPublishInfoEnum.FRAME.ordinal()) goto L123;
    L121:
        r4 = r1.mFrameRate;     // Catch: Throwable -> L143
    L141:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r4;
    L123:
        if (r7.ordinal() != VideoPublishInfoEnum.BITRATE.ordinal()) goto L126;
        r4 = r1.mBitRate;     // Catch: Throwable -> L143
        goto L141
    L126:
        if (r7.ordinal() != VideoPublishInfoEnum.RESOLUTION.ordinal()) goto L129;
        r4 = (r1.mWidth << 16) | r1.mHeight;     // Catch: Throwable -> L143
        goto L141
    L129:
        if (r7.ordinal() != VideoPublishInfoEnum.DYNAMIC_ENC_FRAME_RATE.ordinal()) goto L134;
        if (r1.mStreamId != 0) goto L121;
        r4 = VideoDataStat.getInstance().getDynamicEncodeFrameRate();     // Catch: Throwable -> L143
        goto L141
    L134:
        if (r7.ordinal() != VideoPublishInfoEnum.PREVIEW_FRAME_RATE.ordinal()) goto L137;
        r4 = VideoDataStat.getInstance().getPreviewFrameRate();     // Catch: Throwable -> L143
        goto L141
    L137:
        if (r7.ordinal() != VideoPublishInfoEnum.ENCODETYPE.ordinal()) goto L141;
        VideoEncoderType r34 = r1.mEncoderType;     // Catch: Throwable -> L143
        if (r34 == null) goto L141;
        r4 = r34.ordinal();     // Catch: Throwable -> L143
        goto L141
    L52:
        if (UploadStreamStateParams.mYuvTextureMode == false) goto L54;
        r3 = 1;
    L54:
        monitor-exit(r0);     // Catch: Throwable -> L143
        return r3;
    }

    public boolean isCameraAutoFocusFaceModeSupported() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isCameraAutoFocusFaceModeSupported();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isCameraManualExposurePositionSupported() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isCameraManualExposurePositionSupported();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isCameraManualFocusPositionSupported() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isCameraManualFocusPositionSupported();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isCameraOpen() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isCameraOpen();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isCameraTorchSupported() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isTorchSupported();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isCameraZoomSupported() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isZoomSupport();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean isFrontCamera() {
        monitor-enter(this);
        boolean r0 = YYCamera.getInstance().isCameraFront();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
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

    public void notifyChangeVideoSourceState() {
        YMFLog.info(this, "[Api     ]", " notifyChangeVideoSourceState.. ");
        YMFStreamSyncSourceManager.getInstance().changeVideoSource();
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraExposureAreaChanged(Rect r2) {
        CameraListener r0 = this.mCameraListener;
        if (r0 == null) goto L6;
        r0.onCameraExposureAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraFocusAreaChanged(Rect r2) {
        CameraListener r0 = this.mCameraListener;
        if (r0 == null) goto L6;
        r0.onCameraFocusAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualOpen(boolean r1) {
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualPictureSwitch() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeEncParam(String r1) {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFirstFrame() {
        IPublishListener r0 = this.mIPublishListener;
        if (r0 == null) goto L6;
        r0.onVideoAnchorStatus(Constant.AnchorStatus.AnchorStatus_Encoding);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeFrameData(YMFVideoEncodeFrame r2) {
        if (this.mIPublishListener == null) goto L6;
        YMFStreamSyncSourceManager.getInstance().getExtraData(r2);
        this.mIPublishListener.onEncodeFrameData(r2);
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeResolution(int r4, int r5, int r6) {
        IPublishListener r0 = this.mIPublishListener;
        if (r0 == null) goto L18;
        if (r4 != 0) goto L11;
        if (r5 == this.mNotifyResolutioWidth) goto L8;
    L9:
        r0.onUpdateVideoSizeChanged(0, r5, r6);
        this.mNotifyResolutioWidth = r5;
        this.mNotifyResolutioHeight = r6;
        return;
    L8:
        if (r6 != this.mNotifyResolutioHeight) goto L9;
    L11:
        if (r4 == 1) goto L13;
        return;
    L13:
        if (r5 == this.mNotifyLowStreamResolutioWidth) goto L15;
    L16:
        r0.onUpdateVideoSizeChanged(1, r5, r6);
        this.mNotifyLowStreamResolutioWidth = r5;
        this.mNotifyLowStreamResolutioHeight = r6;
        return;
    L15:
        if (r6 != this.mNotifyLowStreamResolutioHeight) goto L16;
        return;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncodeStat(YMFEncoderStatisticInfo r2) {
        Object r0 = this.mDataAsyncLock;
        monitor-enter(r0);
        setEncoderStatistic(r2);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        IYMFEncoderStatisticListener r1 = this.mIEncoderStatisticListener;
        if (r1 == null) goto L15;
        r1.onEncoderStatistics(r2);
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderSwitch() {
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onEncoderTypeChanged(int r4, int r5, VideoEncoderConfig r6) {
        monitor-enter(this);
        YMFLog.warn(this, "[Encoder ]", "onVideoEncoderTypeChanged : " + r4 + " change to " + r5 + ", " + r6.toString());     // Catch: Throwable -> L22
        IPublishListener r7 = this.mIPublishListener;     // Catch: Throwable -> L22
        if (r7 != null) goto L6;
    L20:
        monitor-exit(this);     // Catch: Throwable -> L22
        return;
    L6:
        if (r5 != 200) goto L8;
        VideoPublisheParam r0 = this.mUploadParams;     // Catch: Throwable -> L22
        VideoEncoderType r1 = VideoEncoderType.HARD_ENCODER_H264;     // Catch: Throwable -> L22
    L15:
        r0.encodeType = r1;     // Catch: Throwable -> L22
    L19:
        VideoPublisheParam r2 = this.mUploadParams;     // Catch: Throwable -> L22
        int r3 = r6.mBitRate;     // Catch: Throwable -> L22
        r2.encodeBitrate = r3;     // Catch: Throwable -> L22
        r2.encodeMaxBitrate = r6.mMaxBitRate;     // Catch: Throwable -> L22
        r2.encodeMinBitrate = r3;     // Catch: Throwable -> L22
        r2.codecid = r5;     // Catch: Throwable -> L22
        r7.onVideoPublisherParamChanged(r2);     // Catch: Throwable -> L22
        goto L20
    L8:
        if (r5 != 201) goto L10;
        r0 = this.mUploadParams;     // Catch: Throwable -> L22
        r1 = VideoEncoderType.SOFT_ENCODER_X264;     // Catch: Throwable -> L22
        goto L15
    L10:
        if (r5 != 220) goto L12;
        r0 = this.mUploadParams;     // Catch: Throwable -> L22
        r1 = VideoEncoderType.HARD_ENCODER_H265;     // Catch: Throwable -> L22
        goto L15
    L12:
        if (r5 != 221) goto L19;
        r0 = this.mUploadParams;     // Catch: Throwable -> L22
        r1 = VideoEncoderType.SOFT_ENCODER_H265;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onHardEncoderError() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("onHardEncoderError");     // Catch: Throwable -> L6
        YMFLog.warn(this, "[Encoder ]", "onEncoderSwitch change to softEncoder");     // Catch: Throwable -> L6
        UploadStreamStateParams.mDisableHardEncoder.set(true);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.IYMFDeliverCallback
    public void onRenderFirstFrame() {
        IPublishListener r0 = this.mIPublishListener;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mAnchorStatusPreviewingCallback == false) goto L9;
        this.mAnchorStatusPreviewingCallback = false;
        r0.onVideoAnchorStatus(Constant.AnchorStatus.AnchorStatus_Previewing);
        return;
    }

    @Override // com.yy.mediaframework.IYMFDeliverCallback
    public void onVideoFrameProcessTime(float r2, float r3) {
        monitor-enter(this);
        IPublishListener r0 = this.mIPublishListener;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.onVideoFrameProcessTime(r2, r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.IEncoderListener
    public void onWaterMarkSizeChange(int r1, int r2) {
    }

    public int pauseVideoCapture(boolean r10) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyPauseVideoCapture(r10);     // Catch: Throwable -> L35
        YMFLog.info(this, "[CCapture]", "pauseVideoCapture:" + r10 + ":" + this.mNeedCheckCameraCfgFlag);     // Catch: Throwable -> L35
        if (this.mNeedCheckCameraCfgFlag == false) goto L6;
        YYCamera.getInstance().resumeCameraAutoFocusFace(true);     // Catch: Throwable -> L35
        this.mCameraCapturePauseFlag = r10;     // Catch: Throwable -> L35
        int r0 = 0;
        if (r10 == false) goto L12;
        CameraInterface.getInstance().releaseCamera();     // Catch: Throwable -> L35
        this.mCameraOpened = false;     // Catch: Throwable -> L35
        YMFLiveUsrBehaviorStat.getInstance().notifyCameraCaptureState(false);     // Catch: Throwable -> L35
    L33:
        monitor-exit(this);     // Catch: Throwable -> L35
        return r0;
    L12:
        if (this.mEncodedStreamFlag != Constant.EncodedStream.CameraStream) goto L14;
        YMFStreamSyncSourceManager.getInstance().reStartCapture();     // Catch: Throwable -> L35
    L14:
        YYCamera r2 = YYCamera.getInstance();     // Catch: Throwable -> L35
        CameraPreviewConfig r11 = this.mCameraPreviewConfig;     // Catch: Throwable -> L35
        int r3 = r11.mCaptureResolutionWidth;     // Catch: Throwable -> L35
        int r4 = r11.mCaptureResolutionHeight;     // Catch: Throwable -> L35
        int r5 = r11.mCaptureFrameRate;     // Catch: Throwable -> L35
        if (r11.mCameraPosition != 0) goto L17;
        CameraUtils.CameraFacing r1 = CameraUtils.CameraFacing.FacingFront;     // Catch: Throwable -> L35
    L18:
        r0 = r2.startPreview(r3, r4, r5, r1, r11.mCaptureOrientation, r11.mCameraResolutionMode);     // Catch: Throwable -> L35
        VideoLiveSessionYCloud r12 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L35
        if (r12 == null) goto L26;
        r12.enablePreviewMirror(UploadStreamStateParams.mPreviewMirror);     // Catch: Throwable -> L35
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L35
        if (UploadStreamStateParams.mWaterMarkBitmap != null) goto L23;
    L25:
        this.mVideoLiveSessionYCloud.setScaleMode(UploadStreamStateParams.mScaleMode);     // Catch: Throwable -> L35
        this.mVideoLiveSessionYCloud.setPreviewSurfaceView(this.mCameraSurfaceView);     // Catch: Throwable -> L35
        goto L26
    L23:
        if (UploadStreamStateParams.mWaterMarkEffect == true) goto L25;
        this.mVideoLiveSessionYCloud.setWaterMark(UploadStreamStateParams.mWaterMarkBitmap, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L35
    L26:
        if (r0 != 0) goto L33;
        this.mCameraOpened = true;     // Catch: Throwable -> L35
        if (this.mCameraPreviewConfig.mZoomFactor <= 0.0f) goto L31;
        YYCamera.getInstance().setZoom(this.mCameraPreviewConfig.mZoomFactor);     // Catch: Throwable -> L35
    L31:
        if (this.mCameraPreviewConfig.mIsTorchOn == false) goto L33;
        YYCamera.getInstance().setCameraTorchOn(this.mCameraPreviewConfig.mIsTorchOn);     // Catch: Throwable -> L35
        goto L33
    L17:
        r1 = CameraUtils.CameraFacing.FacingBack;     // Catch: Throwable -> L35
        goto L18
    L6:
        monitor-exit(this);     // Catch: Throwable -> L35
        return -1;
    L35:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void reSetEncodingState() {
    }

    public void removePreviewFrameCallback(PreviewFrameCallback r3) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("removePreviewFrameCallback");     // Catch: Throwable -> L8
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.unregisterCallback(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void requestEncodeIFrame() {
        monitor-enter(this);
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        r0.requestIFrame();     // Catch: Throwable -> L14
    L6:
        ScreenLiveSessionYCloud r1 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r1 == null) goto L9;
        r1.requestIFrame();     // Catch: Throwable -> L14
    L9:
        YMFExternalTextureSessionYCloud r2 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r2 == null) goto L12;
        r2.requestIFrame();     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void setAbroadNetWorkStrategy(boolean r4) {
        monitor-enter(this);
        UploadStreamStateParams.mNetWorkStrategy = r4;     // Catch: Throwable -> L14
        YMFLog.info(this, "[Encoder ]", "setAbroadNetWorkStrategy " + r4);     // Catch: Throwable -> L14
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        r0.setAbroadNetWorkStrategy(r4);     // Catch: Throwable -> L14
    L6:
        YMFExternalTextureSessionYCloud r1 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r1 == null) goto L9;
        r1.setAbroadNetWorkStrategy(r4);     // Catch: Throwable -> L14
    L9:
        ScreenLiveSessionYCloud r2 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r2 == null) goto L12;
        r2.setAbroadNetWorkStrategy(r4);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public int setCameraAutoFocusFaceModeEnabled(boolean r2) {
        monitor-enter(this);
        int r3 = YYCamera.getInstance().setCameraAutoFocusFaceModeEnabled(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public int setCameraExposurePosition(float r2, float r3) {
        monitor-enter(this);
        int r4 = YYCamera.getInstance().setCameraExposurePosition(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public int setCameraFocusPosition(float r2, float r3) {
        monitor-enter(this);
        int r4 = YYCamera.getInstance().setCameraFocusPosition(r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public void setCameraListener(CameraListener r1) {
        this.mCameraListener = r1;
    }

    public int setCameraPosition(int r4) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("setCameraPosition:" + r4);     // Catch: Throwable -> L24
        YMFLog.info(this, "[CCapture]", "setCameraPosition:" + r4);     // Catch: Throwable -> L24
        UploadStreamStateParams.mCameraPosition = r4;     // Catch: Throwable -> L24
        CameraPreviewConfig r0 = this.mCameraPreviewConfig;     // Catch: Throwable -> L24
        if (r0 == null) goto L7;
        r0.mCameraPosition = r4;     // Catch: Throwable -> L24
    L7:
        if (this.mNeedCheckCameraCfgFlag == true) goto L9;
    L22:
        monitor-exit(this);     // Catch: Throwable -> L24
        return 0;
    L9:
        if (this.mCameraCapturePauseFlag == true) goto L22;
        if (YYCamera.getInstance().isCameraFront() == false) goto L15;
        if (UploadStreamStateParams.mCameraPosition == 0) goto L15;
    L18:
        CameraPreviewConfig r5 = this.mCameraPreviewConfig;     // Catch: Throwable -> L24
        if (r5 == null) goto L21;
        r5.mZoomFactor = 1.0f;     // Catch: Throwable -> L24
        r5.mIsTorchOn = false;     // Catch: Throwable -> L24
    L21:
        YYCamera.getInstance().resumeZoomValue(1.0f);     // Catch: Throwable -> L24
        YYCamera.getInstance().switchCamera();     // Catch: Throwable -> L24
        requestEncodeIFrame();     // Catch: Throwable -> L24
        YMFStreamSyncSourceManager.getInstance().changeVideoConfig();     // Catch: Throwable -> L24
        YMFLiveUsrBehaviorStat.getInstance().notifySwitchCamera(true);     // Catch: Throwable -> L24
    L15:
        if (YYCamera.getInstance().isCameraFront() == true) goto L22;
        if (UploadStreamStateParams.mCameraPosition != 0) goto L22;
    L24:
        th = move-exception;
        throw th;
    }

    public boolean setCameraTorchOn(boolean r2) {
        monitor-enter(this);
        CameraPreviewConfig r0 = this.mCameraPreviewConfig;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.mIsTorchOn = r2;     // Catch: Throwable -> L9
    L6:
        boolean r3 = YYCamera.getInstance().setCameraTorchOn(r2);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return r3;
    L9:
        th = move-exception;
        throw th;
    }

    public int setCameraZoomFactor(float r6) {
        monitor-enter(this);
    L20:
        th = move-exception;
        throw th;
    L4:
        if (YYCamera.getInstance().isZoomSupport() == true) goto L8;
        YMFLog.error("[YMFLiveAPI]", "[CCapture]", "setCameraZoomFactor not support.");     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return -1;
    L8:
        float r0 = YYCamera.getInstance().getMaxZoom();     // Catch: Throwable -> L20
        if (r6 <= r0) goto L12;
        r6 = r0;
    L14:
        float r7 = YYCamera.getInstance().setZoom(r6);     // Catch: Throwable -> L20
        CameraPreviewConfig r1 = this.mCameraPreviewConfig;     // Catch: Throwable -> L20
        if (r1 == null) goto L17;
        r1.mZoomFactor = r7;     // Catch: Throwable -> L20
    L17:
        int r8 = (int) r7;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return r8;
    L12:
        if (r6 >= 1.0d) goto L14;
        r6 = 1.0f;
        goto L14
    }

    public int setCaptureReplaceImage(Bitmap r2) {
        this.mCaptureReplaceBitmap = r2;
        if (this.mExternalVideoLiveSessionYCloud == null) goto L6;
        return -4002;
    L6:
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;
        if (r0 == null) goto L9;
        r0.setCaptureReplaceImage(r2);
    L9:
        ScreenLiveSessionYCloud r3 = this.mScreenLiveSessionYCloud;
        if (r3 == null) goto L14;
        r3.setCaptureReplaceImage(this.mCaptureReplaceBitmap);
        return 0;
    L14:
        return 0;
    }

    public void setCustomVideoConfig(HashMap<String, String> r2) {
        YMFCustomVideoUtil.getmInstance().setCustomVideoConfig(r2);
    }

    public void setDeltaYYPtsMillions(long r4) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("setDeltaYYPtsMillions:" + r4);     // Catch: Throwable -> L14
        YMFLog.info(this, "[Api     ]", "setDeltaYYPtsMillions:" + r4);     // Catch: Throwable -> L14
        UploadStreamStateParams.mDeltaPtsDts = r4;     // Catch: Throwable -> L14
        ScreenLiveSessionYCloud r0 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        r0.setDeltaYYPtsMillions(r4);     // Catch: Throwable -> L14
    L6:
        VideoLiveSessionYCloud r5 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r5 == null) goto L9;
        r5.setDeltaYYPtsMillions(UploadStreamStateParams.mDeltaPtsDts);     // Catch: Throwable -> L14
    L9:
        YMFExternalTextureSessionYCloud r6 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r6 == null) goto L12;
        r6.setDeltaYYPtsMillions(UploadStreamStateParams.mDeltaPtsDts);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public void setEncoderStatisticListener(IYMFEncoderStatisticListener r1) {
        this.mIEncoderStatisticListener = r1;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r3) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat r0 = YMFLiveUsrBehaviorStat.getInstance();     // Catch: Throwable -> L13
        if (r3 == null) goto L6;
        boolean r1 = true;
    L7:
        r0.notifySetGPUImageBeautyFilter(r1);     // Catch: Throwable -> L13
        VideoLiveSessionYCloud r2 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        r2.setGPUImageBeautyFilter(r3);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return;
    L10:
        YMFLog.error(this, "[Api     ]", "setGPUImageBeautyFilter failed");     // Catch: Throwable -> L13
        goto L11
    L6:
        r1 = false;
    L13:
        th = move-exception;
        throw th;
    }

    public int setHardwareEncoderAvailable(boolean r4) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat r0 = YMFLiveUsrBehaviorStat.getInstance();     // Catch: Throwable -> L10
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L10
        r1.append("setHardwareEncoderAvailable:");     // Catch: Throwable -> L10
        if (r4 == false) goto L6;
        String r2 = "1";
    L7:
        r1.append(r2);     // Catch: Throwable -> L10
        r0.notifyCallApi(r1.toString());     // Catch: Throwable -> L10
        YMFLog.info(this, "[Api     ]", "setHardwareEncoderAvailable:" + r4);     // Catch: Throwable -> L10
        UploadStreamStateParams.mDisableHardEncoder.set(true);     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return 0;
    L6:
        r2 = "0";
    L10:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public int setLocalVideoCanvas(SurfaceView r1, int r2) {
        monitor-enter(this);
        monitor-exit(this);     // Catch: Throwable -> L6
        return 0;
    L6:
        th = move-exception;
        throw th;
    }

    public int setLocalVideoMirrorMode(int r5) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifySetVideoMirrorMode(r5);     // Catch: Throwable -> L21
        if (r5 != 0) goto L7;
        UploadStreamStateParams.mPreviewMirror = true;     // Catch: Throwable -> L21
    L6:
        UploadStreamStateParams.mEncoderMirror = false;     // Catch: Throwable -> L21
    L16:
        YMFLog.info(this, "[Api     ]", " setLocalVideoMirrorMode:" + r5 + " <" + UploadStreamStateParams.mPreviewMirror + ", " + UploadStreamStateParams.mEncoderMirror + ">");     // Catch: Throwable -> L21
        VideoLiveSessionYCloud r6 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L21
        if (r6 == null) goto L19;
        r6.enablePreviewMirror(UploadStreamStateParams.mPreviewMirror);     // Catch: Throwable -> L21
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);     // Catch: Throwable -> L21
        return 0;
    L7:
        if (r5 != 1) goto L11;
        UploadStreamStateParams.mPreviewMirror = true;     // Catch: Throwable -> L21
    L9:
        UploadStreamStateParams.mEncoderMirror = true;     // Catch: Throwable -> L21
        goto L16
    L11:
        if (r5 != 2) goto L14;
        UploadStreamStateParams.mPreviewMirror = false;     // Catch: Throwable -> L21
        goto L6
    L14:
        if (r5 != 3) goto L16;
        UploadStreamStateParams.mPreviewMirror = false;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    public void setNetworkBitrateSuggest(int r4) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (this.mNeedCheckEncoderCfgFlag == false) goto L27;
        YMFLog.info(this, "[Encoder ]", "live setNetworkBitrateSuggest outside:" + r4 + " NeedCheckEncoderCfg:" + this.mNeedCheckEncoderCfgFlag + ", CameraCapturePause:" + this.mCameraCapturePauseFlag + ", CameraOpened:" + this.mCameraOpened + " OriginCaptureFlag:" + this.mOriginCaptureFlag);     // Catch: Throwable -> L29
        Constant.EncodedStream r0 = this.mEncodedStreamFlag;     // Catch: Throwable -> L29
        if (r0 != Constant.EncodedStream.ScreenStream) goto L11;
        ScreenLiveSessionYCloud r1 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L29
        if (r1 == null) goto L11;
        r1.setNetworkBitrateSuggest(r4);     // Catch: Throwable -> L29
    L11:
        if (r0 != Constant.EncodedStream.OriginStream) goto L18;
        YMFExternalTextureSessionYCloud r2 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L29
        if (r2 == null) goto L18;
        if (this.mOriginCaptureFlag == false) goto L18;
        r2.setNetworkBitrateSuggest(r4);     // Catch: Throwable -> L29
    L18:
        if (r0 != Constant.EncodedStream.CameraStream) goto L26;
        VideoLiveSessionYCloud r3 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L29
        if (r3 == null) goto L26;
        if (this.mCameraCapturePauseFlag == true) goto L26;
        if (this.mCameraOpened == false) goto L26;
        r3.setNetworkBitrateSuggest(r4);     // Catch: Throwable -> L29
    L26:
        YMFLog.warn(this, "[Encoder ]", "Unknown issue. mEncodedStreamFlag:" + this.mEncodedStreamFlag.ordinal());     // Catch: Throwable -> L29
    L27:
        monitor-exit(this);     // Catch: Throwable -> L29
    }

    public void setOriginExternalFrameToEncode(YMFExternalFrame r13) {
        if (r13 != null) goto L5;
        YMFLog.error(this, "[Api     ]", "frame null");
        return;
    L5:
        byte[] r3 = r13.data;
        if (r3 != null) goto L8;
    L10:
        int r4 = r13.textureID;
        if (r4 <= 0) goto L17;
        int r5 = r13.textureFormat;
        if (r5 <= 0) goto L18;
        setOriginTextureToEncode(r4, r5, r13.width, r13.height, r13.rotation, r13.timeStamp, r13.transform, r13.scaleMode);
        return;
    L18:
        return;
    L17:
        return;
    L8:
        if (r3.length <= 0) goto L10;
        setOriginFrameToEncode(r3, r13.format, r13.width, r13.height, r13.rotation, r13.timeStamp, r13.scaleMode);
    }

    public void setOriginFrameToEncode(byte[] r15, int r16, int r17, int r18, int r19, long r20, int r22) {
        long r1 = this.mFrameCount;
        this.mFrameCount = 1 + r1;
        if ((r1 % 300) != 0) goto L7;
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("setOriginFrameToEncode,format:" + r16 + ",width:" + r17 + ",height:" + r18 + ",rotation:" + r19 + ",timeStamp:" + r20 + " scaleMode " + r22);
    L7:
        if (this.mOriginCaptureFlag == true) goto L9;
    L26:
        YMFLog.warn(this, "[Api     ]", "setOriginFrameToEncode not startcapture or params error");
        return;
    L9:
        if (this.mOriginCaptureInputTexture == true) goto L26;
        if (r17 > 1920) goto L26;
        if (r18 > 1920) goto L26;
        if ((r17 * r18) <= 0) goto L26;
        long r12 = this.mOriginFrameLastTimeStamp;
        if (r12 > 0) goto L19;
    L21:
        YMFExternalTextureSessionYCloud r2 = this.mExternalVideoLiveSessionYCloud;
        if (r2 == null) goto L24;
        r2.setOriginFrameToEncode(r15, r16, r17, r18, r19, r20, r22);
    L24:
        this.mOriginFrameLastTimeStamp = r20;
        return;
    L19:
        if (r20 >= r12) goto L21;
        YMFLog.warn(this, "[Api     ]", "setOriginFrameToEncode pts error " + r20 + " < " + this.mOriginFrameLastTimeStamp);
        goto L21
    }

    public void setOriginTextureToEncode(int r15, int r16, int r17, int r18, int r19, long r20, float[] r22, int r23) {
        long r4 = this.mFrameCount;
        this.mFrameCount = 1 + r4;
        if ((r4 % 300) != 0) goto L7;
        YMFLiveUsrBehaviorStat.getInstance().notifyCallApi("setOriginTextureToEncode,inputTexture :" + r15 + ",transformer:" + r22 + "," + r20 + "," + r19 + " scaleMode " + r23);
    L7:
        if (this.mOriginCaptureFlag == true) goto L9;
    L42:
        YMFLog.warn(this, "[Api     ]", "setOriginTextureToEncode not startcapture or params error");
        return;
    L9:
        if (this.mOriginCaptureInputTexture == false) goto L42;
        if (r15 < 0) goto L42;
        if (this.mExternalVideoLiveSessionYCloud != null) goto L32;
        Object r5 = null;
        r5 = EGL14.eglGetCurrentContext();     // Catch: Exception -> L22
        if (r5 != null) goto L44;
        EGL10 r0 = (EGL10) EGLContext.getEGL();     // Catch: Exception -> L22
        if (r0 != null) goto L20;
        YMFLog.error(this, "[Api     ]", "EGL10 mEgl == null");     // Catch: Exception -> L22
        goto L44
    L20:
        r5 = r0.eglGetCurrentContext();     // Catch: Exception -> L22
    L44:
    L24:
        if (r5 != null) goto L27;
        YMFLog.error(this, "[Api     ]", "eglContext == null");
        return;
    L27:
        initOriginLiveSession(r5);
        if (this.mNeedCheckEncoderCfgFlag == false) goto L32;
        if (this.mEncodedStreamFlag != Constant.EncodedStream.OriginStream) goto L32;
        realStartEncodeOrigin();
    L22:
        e = move-exception;
        YMFLog.error(this, "[Api     ]", "eglGetCurrentContext error " + e.toString());
    L32:
        long r8 = this.mOriginFrameLastTimeStamp;
        if (r8 > 0) goto L35;
    L37:
        YMFExternalTextureSessionYCloud r2 = this.mExternalVideoLiveSessionYCloud;
        if (r2 == null) goto L40;
        r2.setOriginTextureToEncode(r15, r16, r22, r17, r18, r20, r19, r23);
    L40:
        this.mOriginFrameLastTimeStamp = r20;
        return;
    L35:
        if (r20 >= r8) goto L37;
        YMFLog.warn(this, "[Api     ]", "setOriginFrameToEncode pts error " + r20 + " < " + this.mOriginFrameLastTimeStamp);
        goto L37
    }

    public int setPreviewRenderMode(int r4) {
        monitor-enter(this);
        if (r4 != 0) goto L9;
        Constant.ScaleMode r0 = Constant.ScaleMode.ScacleToFill;     // Catch: Throwable -> L6
    L5:
        UploadStreamStateParams.mScaleMode = r0;     // Catch: Throwable -> L6
    L14:
        YMFLog.info(this, "[Preview ]", "setPreviewRenderMode " + r4 + " :" + UploadStreamStateParams.mScaleMode);     // Catch: Throwable -> L6
        VideoLiveSessionYCloud r5 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L6
        if (r5 == null) goto L18;
        r5.setScaleMode(UploadStreamStateParams.mScaleMode);     // Catch: Throwable -> L6
    L18:
        monitor-exit(this);     // Catch: Throwable -> L6
        return 0;
    L9:
        if (r4 != 1) goto L12;
        r0 = Constant.ScaleMode.AspectFit;     // Catch: Throwable -> L6
        goto L5
    L12:
        if (r4 != 2) goto L14;
        r0 = Constant.ScaleMode.AspectFill;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public void setPublishListener(IPublishListener r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Procedur]", "setPublishListener:" + r4);     // Catch: Throwable -> L10
        YMFLiveUsrBehaviorStat r0 = YMFLiveUsrBehaviorStat.getInstance();     // Catch: Throwable -> L10
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L10
        r1.append("setPublishListener:");     // Catch: Throwable -> L10
        if (r4 != null) goto L6;
        String r2 = "0";
    L7:
        r1.append(r2);     // Catch: Throwable -> L10
        r0.notifyCallApi(r1.toString());     // Catch: Throwable -> L10
        this.mIPublishListener = r4;     // Catch: Throwable -> L10
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        r2 = "1";
    L10:
        th = move-exception;
        throw th;
    }

    public int setVideoCommonConfigMode(int r4) {
        monitor-enter(this);
        YMFLog.info(this, "[Api     ]", "setVideoCommonConfigMode mode=" + r4);     // Catch: Throwable -> L19
        if (this.mVideoLiveSessionYCloud == null) goto L9;
        YMFLog.error(this, "[Api     ]", "setVideoCommonConfigMode is invalid,mVideoLiveSessionYCloud is not null ,mode = " + r4);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return -1;
    L9:
        if (r4 != 1) goto L11;
        setYuvTextureMode(false);     // Catch: Throwable -> L19
        setVideoCaptureMode(Constant.CaptureMode.YuvMode.ordinal());     // Catch: Throwable -> L19
        setVideoPreviewMode(Constant.PreviewMode.CanvasMode.ordinal());     // Catch: Throwable -> L19
        setVideoDisableBeautyMode(1);     // Catch: Throwable -> L19
        int r5 = Constant.EncoderInputMode.BUFFER.ordinal();     // Catch: Throwable -> L19
    L13:
        setVideoEncoderInputMode(r5);     // Catch: Throwable -> L19
        this.mUserForceMode = true;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return 0;
    L11:
        if (r4 == 2) goto L14;
        setYuvTextureMode(false);     // Catch: Throwable -> L19
        setVideoCaptureMode(Constant.CaptureMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoPreviewMode(Constant.PreviewMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoDisableBeautyMode(0);     // Catch: Throwable -> L19
        r5 = Constant.EncoderInputMode.SURFACE.ordinal();     // Catch: Throwable -> L19
        goto L13
    L14:
        setYuvTextureMode(true);     // Catch: Throwable -> L19
        setVideoCaptureMode(Constant.CaptureMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoPreviewMode(Constant.PreviewMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoDisableBeautyMode(0);     // Catch: Throwable -> L19
        r5 = Constant.EncoderInputMode.SURFACE.ordinal();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    public void setVideoUpCommonConfig(HashMap<String, String> r4) {
        monitor-enter(this);     // Catch: Exception -> L32
    L29:
        th = move-exception;
        throw th;     // Catch: Exception -> L32
    L4:
        if (this.mUserForceMode == true) goto L23;
        if (r4.get("yuvCapture") == null) goto L8;
        String r0 = r4.get("yuvCapture");     // Catch: Throwable -> L29
    L9:
        setVideoCaptureMode(Integer.parseInt(r0));     // Catch: Throwable -> L29
        if (r4.get("canvasOrGl") == null) goto L12;
        String r1 = r4.get("canvasOrGl");     // Catch: Throwable -> L29
    L13:
        setVideoPreviewMode(Integer.parseInt(r1));     // Catch: Throwable -> L29
        if (r4.get("disableBeauty") == null) goto L16;
        String r2 = r4.get("disableBeauty");     // Catch: Throwable -> L29
    L17:
        setVideoDisableBeautyMode(Integer.parseInt(r2));     // Catch: Throwable -> L29
        if (r4.get("encoderInput") == null) goto L20;
        String r3 = r4.get("encoderInput");     // Catch: Throwable -> L29
    L21:
        setVideoEncoderInputMode(Integer.parseInt(r3));     // Catch: Throwable -> L29
        goto L23
    L20:
        r3 = "0";
        goto L21
    L16:
        r2 = "0";
        goto L17
    L12:
        r1 = "0";
        goto L13
    L8:
        r0 = "0";
    L23:
        if (r4.get("captureFpsMode") == null) goto L25;
        String r5 = r4.get("captureFpsMode");     // Catch: Throwable -> L29
    L26:
        setCaptureFpsMode(Integer.parseInt(r5));     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
    L38:
        return;
    L25:
        r5 = "0";
    L32:
        e = move-exception;
        YMFLog.error(this, "[Api     ]", "setVideoUpCommonConfig:" + e.toString());
    }

    public int setWatermark(Bitmap r6, int r7, int r8) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat r0 = YMFLiveUsrBehaviorStat.getInstance();     // Catch: Throwable -> L21
        if (r6 != null) goto L6;
        boolean r3 = true;
    L7:
        r0.notifySetWaterMark(r3, r7, r8);     // Catch: Throwable -> L21
        YMFLog.info(this, "[Api     ]", "setWatermark " + r6 + ":" + r7 + "," + r8 + ",status" + this.mNeedCheckEncoderCfgFlag);     // Catch: Throwable -> L21
        UploadStreamStateParams.mWaterMarkBitmap = r6;     // Catch: Throwable -> L21
        UploadStreamStateParams.mOffsetX = r7;     // Catch: Throwable -> L21
        UploadStreamStateParams.mOffsetY = r8;     // Catch: Throwable -> L21
        VideoLiveSessionYCloud r1 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L21
        if (r1 == null) goto L10;
        r1.setWaterMark(r6, r7, r8);     // Catch: Throwable -> L21
    L10:
        ScreenLiveSessionYCloud r2 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L21
        if (r2 == null) goto L13;
        r2.setWaterMark(r6, r7, r8);     // Catch: Throwable -> L21
    L13:
        YMFExternalTextureSessionYCloud r4 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L21
        if (r4 == null) goto L17;
        r4.setWaterMark(r6, r7, r8);     // Catch: Throwable -> L21
    L17:
        if (this.mNeedCheckEncoderCfgFlag == false) goto L19;
        UploadStreamStateParams.mWaterMarkEffect = true;     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);     // Catch: Throwable -> L21
        return 0;
    L6:
        r3 = false;
    L21:
        th = move-exception;
        throw th;
    }

    public int setYuvCanvasMode(boolean r4) {
        monitor-enter(this);
        monitor-enter(this);     // Catch: Throwable -> L22
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L5:
        if (this.mVideoLiveSessionYCloud == null) goto L10;
        YMFLog.info(this, "[Api     ]", "mVideoLiveSessionYCloud not null:" + r4);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L22
        return -1;
    L10:
        YMFLog.info(this, "[Api     ]", "setYuvCanvasMode:" + r4);     // Catch: Throwable -> L19
        if (r4 == false) goto L14;
        setYuvTextureMode(false);     // Catch: Throwable -> L19
        setVideoCaptureMode(Constant.CaptureMode.YuvMode.ordinal());     // Catch: Throwable -> L19
        setVideoPreviewMode(Constant.PreviewMode.CanvasMode.ordinal());     // Catch: Throwable -> L19
        setVideoDisableBeautyMode(1);     // Catch: Throwable -> L19
        int r5 = Constant.EncoderInputMode.BUFFER.ordinal();     // Catch: Throwable -> L19
    L13:
        setVideoEncoderInputMode(r5);     // Catch: Throwable -> L19
        this.mUserForceMode = true;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L22
        return 0;
    L14:
        setYuvTextureMode(false);     // Catch: Throwable -> L19
        setVideoCaptureMode(Constant.CaptureMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoPreviewMode(Constant.PreviewMode.TextureMode.ordinal());     // Catch: Throwable -> L19
        setVideoDisableBeautyMode(0);     // Catch: Throwable -> L19
        r5 = Constant.EncoderInputMode.SURFACE.ordinal();     // Catch: Throwable -> L19
    L22:
        th = move-exception;
        throw th;
    }

    public int startEncodeOrigin() {
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(2, true);
        if (this.mOriginCaptureInputTexture == false) goto L5;
    L8:
        this.mNeedCheckEncoderCfgFlag = true;
        this.mEncodedStreamFlag = Constant.EncodedStream.OriginStream;
        return 0;
    L5:
        if (this.mExternalVideoLiveSessionYCloud != null) goto L7;
        initOriginLiveSession(null);
    L7:
        realStartEncodeOrigin();
        goto L8
    }

    public int startEncodeScreen() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(1, true);     // Catch: Throwable -> L22
        YMFLog.info(this, "[Encoder ]", "startEncodeScreen...");     // Catch: Throwable -> L22
        if (this.mScreenLiveSessionYCloud != null) goto L6;
        initScreenSession();     // Catch: Throwable -> L22
    L6:
        this.mScreenLiveSessionYCloud.setDeltaYYPtsMillions(UploadStreamStateParams.mDeltaPtsDts);     // Catch: Throwable -> L22
        this.mScreenLiveSessionYCloud.setEncoderListener(this);     // Catch: Throwable -> L22
        this.mScreenLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L22
        ScreenLiveSessionYCloud r0 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L22
        VideoPublisheParam r2 = this.mUploadParams;     // Catch: Throwable -> L22
        r0.setLowStreamEncoderConfigs(r2.lowStreamConfigs, r2.bEnableLocalDualStreamMode);     // Catch: Throwable -> L22
        if (UploadStreamStateParams.mWaterMarkBitmap != null) goto L9;
    L11:
        this.mScreenLiveSessionYCloud.startEncoder();     // Catch: Throwable -> L22
        List<ResolutionModifyConfig> r1 = this.mUploadParams.weakNetConfigs;     // Catch: Throwable -> L22
        if (r1 != null) goto L14;
    L16:
        this.mNeedCheckEncoderCfgFlag = true;     // Catch: Throwable -> L22
        if (this.mEncodedStreamFlag == Constant.EncodedStream.NoneStream) goto L19;
        YMFLog.warn(this, "[Encoder ]", "current has anothre stream encoded " + this.mEncodedStreamFlag);     // Catch: Throwable -> L22
    L19:
        this.mEncodedStreamFlag = Constant.EncodedStream.ScreenStream;     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        return 0;
    L14:
        if (r1.size() <= 0) goto L16;
        ScreenLiveSessionYCloud r3 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L22
        VideoPublisheParam r4 = this.mUploadParams;     // Catch: Throwable -> L22
        r3.setResolutionModifyConfigs(r4.weakNetConfigs, r4.weakNetConfigsIntervalSecs);     // Catch: Throwable -> L22
        this.mScreenLiveSessionYCloud.setAbroadNetWorkStrategy(false);     // Catch: Throwable -> L22
        goto L16
    L9:
        if (UploadStreamStateParams.mWaterMarkEffect == true) goto L11;
        this.mScreenLiveSessionYCloud.setWaterMark(UploadStreamStateParams.mWaterMarkBitmap, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L22
        UploadStreamStateParams.mWaterMarkEffect = true;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    public int startEncodeVideo() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(0, true);     // Catch: Throwable -> L27
        YMFLog.info(this, "[Encoder ]", "startEncodeVideo...");     // Catch: Throwable -> L27
        if (this.mVideoEncoderConfig != null) goto L9;
        YMFLog.error(this, "[CCapture]", "startVideoCapture error: not set UploadParams");     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
        return -1;
    L9:
        if (this.mVideoLiveSessionYCloud != null) goto L11;
        initVideoLiveSession();     // Catch: Throwable -> L27
    L11:
        this.mVideoLiveSessionYCloud.setDeltaYYPtsMillions(UploadStreamStateParams.mDeltaPtsDts);     // Catch: Throwable -> L27
        this.mVideoLiveSessionYCloud.setEncoderListener(this);     // Catch: Throwable -> L27
        this.mVideoLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L27
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L27
        VideoPublisheParam r3 = this.mUploadParams;     // Catch: Throwable -> L27
        r0.setLowStreamEncoderConfigs(r3.lowStreamConfigs, r3.bEnableLocalDualStreamMode);     // Catch: Throwable -> L27
        if (UploadStreamStateParams.mWaterMarkBitmap != null) goto L14;
    L16:
        this.mVideoLiveSessionYCloud.startEncoder();     // Catch: Throwable -> L27
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L27
        List<ResolutionModifyConfig> r1 = this.mUploadParams.weakNetConfigs;     // Catch: Throwable -> L27
        if (r1 != null) goto L19;
    L21:
        this.mNeedCheckEncoderCfgFlag = true;     // Catch: Throwable -> L27
        if (this.mEncodedStreamFlag == Constant.EncodedStream.NoneStream) goto L24;
        YMFLog.warn(this, "[Encoder ]", "has anothre stream encoded " + this.mEncodedStreamFlag);     // Catch: Throwable -> L27
    L24:
        this.mEncodedStreamFlag = Constant.EncodedStream.CameraStream;     // Catch: Throwable -> L27
        monitor-exit(this);     // Catch: Throwable -> L27
        return 0;
    L19:
        if (r1.size() <= 0) goto L21;
        VideoLiveSessionYCloud r2 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L27
        VideoPublisheParam r4 = this.mUploadParams;     // Catch: Throwable -> L27
        r2.setResolutionModifyConfigs(r4.weakNetConfigs, r4.weakNetConfigsIntervalSecs);     // Catch: Throwable -> L27
        this.mVideoLiveSessionYCloud.setAbroadNetWorkStrategy(UploadStreamStateParams.mNetWorkStrategy);     // Catch: Throwable -> L27
        goto L21
    L14:
        if (UploadStreamStateParams.mWaterMarkEffect == true) goto L16;
        this.mVideoLiveSessionYCloud.setWaterMark(UploadStreamStateParams.mWaterMarkBitmap, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L27
        UploadStreamStateParams.mWaterMarkEffect = true;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    }

    public int startOriginCapture(boolean r5) {
        monitor-enter(this);
        this.mOriginCaptureInputTexture = r5;     // Catch: Throwable -> L11
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(2, true);     // Catch: Throwable -> L11
        YMFLiveStatisticManager.getInstance().setCaptureType(3);     // Catch: Throwable -> L11
        YMFLog.info(this, "[Api     ]", "startOriginCapture..." + this.mOriginCaptureInputTexture);     // Catch: Throwable -> L11
        if (r5 == false) goto L6;
    L8:
        this.mOriginCaptureFlag = true;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L6:
        if (this.mExternalVideoLiveSessionYCloud != null) goto L8;
        initOriginLiveSession(null);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public int startPreview(SurfaceView r4, int r5) {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyPreviewState(true, r5);     // Catch: Throwable -> L12
        YMFLog.info(this, "[Preview ]", "startPreview:" + r4 + "," + r5);     // Catch: Throwable -> L12
        setPreviewRenderMode(r5);     // Catch: Throwable -> L12
        this.mCameraSurfaceView = r4;     // Catch: Throwable -> L12
        if (this.mVideoLiveSessionYCloud != null) goto L7;
        initVideoLiveSession();     // Catch: Throwable -> L12
    L7:
        if (this.mCameraOpened == false) goto L10;
        this.mVideoLiveSessionYCloud.setScaleMode(UploadStreamStateParams.mScaleMode);     // Catch: Throwable -> L12
        this.mVideoLiveSessionYCloud.setPreviewSurfaceView(r4);     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return 0;
    L12:
        th = move-exception;
        throw th;
    }

    public int startScreenCapture(MediaProjection r5) {
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(1, true);
        YMFLiveStatisticManager.getInstance().setCaptureType(2);
        YMFLog.info(this, "[SCapture]", "startScreenCapture..." + r5);
        if (this.mScreenLiveSessionYCloud != null) goto L5;
        initScreenSession();
    L5:
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(1, true);     // Catch: Throwable -> L12
        VideoDataStatUtil.putCaptureType(1);     // Catch: Throwable -> L12
        YMFLog.info(this, "[SCapture]", "startScreenCapture..." + r5);     // Catch: Throwable -> L12
        if (this.mScreenLiveSessionYCloud != null) goto L9;
        initScreenSession();     // Catch: Throwable -> L12
    L9:
        ScreenLiveSessionYCloud r0 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L12
        VideoEncoderConfig r2 = this.mVideoEncoderConfig;     // Catch: Throwable -> L12
        r0.setCaptureResolution(r2.mEncodeWidth, r2.mEncodeHeight);     // Catch: Throwable -> L12
        this.mScreenLiveSessionYCloud.setCaptureReplaceImage(this.mCaptureReplaceBitmap);     // Catch: Throwable -> L12
        this.mScreenLiveSessionYCloud.startCapture(r5);     // Catch: Throwable -> L12
        this.mScreenCaptureFlag = true;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return 0;
    L12:
        th = move-exception;
        throw th;
    }

    public int startVideoCapture() {
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(0, true);
        YMFLiveStatisticManager.getInstance().setCaptureType(1);
        if (this.mCameraPreviewConfig != null) goto L6;
        YMFLog.error(this, "[CCapture]", "startVideoCapture error: not set UploadParams");
        return -1;
    L6:
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(0, true);     // Catch: Throwable -> L42
        VideoDataStatUtil.putCaptureType(0);     // Catch: Throwable -> L42
        if (this.mCameraPreviewConfig != null) goto L13;
        YMFLog.error(this, "[CCapture]", "startVideoCapture error: not set UploadParams");     // Catch: Throwable -> L42
        monitor-exit(this);     // Catch: Throwable -> L42
        return -1;
    L13:
        if (this.mCameraOpened == false) goto L18;
        YMFLog.error(this, "[CCapture]", "startVideoCapture camera is opened");     // Catch: Throwable -> L42
        monitor-exit(this);     // Catch: Throwable -> L42
        return 0;
    L18:
        if (this.mVideoLiveSessionYCloud != null) goto L20;
        initVideoLiveSession();     // Catch: Throwable -> L42
    L20:
        YYCamera r3 = YYCamera.getInstance();     // Catch: Throwable -> L42
        CameraPreviewConfig r0 = this.mCameraPreviewConfig;     // Catch: Throwable -> L42
        int r4 = r0.mCaptureResolutionWidth;     // Catch: Throwable -> L42
        int r5 = r0.mCaptureResolutionHeight;     // Catch: Throwable -> L42
        int r6 = r0.mCaptureFrameRate;     // Catch: Throwable -> L42
        if (r0.mCameraPosition != 0) goto L23;
        CameraUtils.CameraFacing r7 = CameraUtils.CameraFacing.FacingFront;     // Catch: Throwable -> L42
    L24:
        int r1 = r3.startPreview(r4, r5, r6, r7, r0.mCaptureOrientation, r0.mCameraResolutionMode);     // Catch: Throwable -> L42
        if (this.mVideoLiveSessionYCloud != null) goto L27;
    L37:
        if (r1 != 0) goto L39;
        this.mCameraOpened = true;     // Catch: Throwable -> L42
    L39:
        this.mNeedCheckCameraCfgFlag = true;     // Catch: Throwable -> L42
        this.mCameraCapturePauseFlag = false;     // Catch: Throwable -> L42
        monitor-exit(this);     // Catch: Throwable -> L42
        return r1;
    L27:
        if (this.mEncodedStreamFlag == Constant.EncodedStream.CameraStream) goto L29;
    L31:
        this.mVideoLiveSessionYCloud.enablePreviewMirror(UploadStreamStateParams.mPreviewMirror);     // Catch: Throwable -> L42
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L42
        this.mVideoLiveSessionYCloud.assignEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L42
        if (UploadStreamStateParams.mWaterMarkBitmap != null) goto L34;
    L36:
        this.mVideoLiveSessionYCloud.setScaleMode(UploadStreamStateParams.mScaleMode);     // Catch: Throwable -> L42
        this.mVideoLiveSessionYCloud.setPreviewSurfaceView(this.mCameraSurfaceView);     // Catch: Throwable -> L42
        this.mVideoLiveSessionYCloud.setCaptureReplaceImage(this.mCaptureReplaceBitmap);     // Catch: Throwable -> L42
        goto L37
    L34:
        if (UploadStreamStateParams.mWaterMarkEffect == true) goto L36;
        this.mVideoLiveSessionYCloud.setWaterMark(UploadStreamStateParams.mWaterMarkBitmap, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L42
        goto L36
    L29:
        if (this.mOnlyRestartCapture == false) goto L31;
        YMFStreamSyncSourceManager.getInstance().reStartCapture();     // Catch: Throwable -> L42
        goto L31
    L23:
        r7 = CameraUtils.CameraFacing.FacingBack;     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        throw th;
    }

    public int stopEncodeOrigin() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(2, false);     // Catch: Throwable -> L9
        YMFLog.info(this, "[Encoder ]", "stopEncodeOrigin...");     // Catch: Throwable -> L9
        YMFExternalTextureSessionYCloud r0 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        r0.setEncoderListener(null);     // Catch: Throwable -> L9
        this.mExternalVideoLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L9
        UploadStreamStateParams.mWaterMarkEffect = false;     // Catch: Throwable -> L9
    L6:
        this.mEncodedStreamFlag = Constant.EncodedStream.NoneStream;     // Catch: Throwable -> L9
        this.mNeedCheckEncoderCfgFlag = false;     // Catch: Throwable -> L9
        this.mNotifyResolutioWidth = 0;     // Catch: Throwable -> L9
        this.mNotifyResolutioHeight = 0;     // Catch: Throwable -> L9
        this.mNotifyLowStreamResolutioWidth = 0;     // Catch: Throwable -> L9
        this.mNotifyLowStreamResolutioHeight = 0;     // Catch: Throwable -> L9
        this.mOriginFrameLastTimeStamp = -1;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return 0;
    L9:
        th = move-exception;
        throw th;
    }

    public int stopEncodeScreen() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(1, false);     // Catch: Throwable -> L11
        YMFLog.info(this, "[Encoder ]", "stopPublishScreenVideo");     // Catch: Throwable -> L11
        ScreenLiveSessionYCloud r0 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        r0.setEncoderListener(null);     // Catch: Throwable -> L11
        this.mScreenLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L11
        UploadStreamStateParams.mWaterMarkEffect = false;     // Catch: Throwable -> L11
    L6:
        this.mEncodedStreamFlag = Constant.EncodedStream.NoneStream;     // Catch: Throwable -> L11
        this.mNotifyResolutioWidth = 0;     // Catch: Throwable -> L11
        this.mNotifyResolutioHeight = 0;     // Catch: Throwable -> L11
        this.mNotifyLowStreamResolutioWidth = 0;     // Catch: Throwable -> L11
        this.mNotifyLowStreamResolutioHeight = 0;     // Catch: Throwable -> L11
        if (this.mScreenCaptureFlag == true) goto L9;
        deInitScreenSession();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int stopEncodeVideo() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyEncodeState(0, false);     // Catch: Throwable -> L14
        YMFLog.info(this, "[Encoder ]", "stopEncodeVideo..");     // Catch: Throwable -> L14
        VideoLiveSessionYCloud r0 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        r0.setEncoderListener(null);     // Catch: Throwable -> L14
        this.mVideoLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L14
        this.mNeedCheckEncoderCfgFlag = false;     // Catch: Throwable -> L14
        UploadStreamStateParams.mWaterMarkEffect = false;     // Catch: Throwable -> L14
        this.mEncodedStreamFlag = Constant.EncodedStream.NoneStream;     // Catch: Throwable -> L14
        if (this.mNeedCheckCameraCfgFlag == true) goto L11;
        deInitVideoLiveSession();     // Catch: Throwable -> L14
    L11:
        this.mNotifyResolutioWidth = 0;     // Catch: Throwable -> L14
        this.mNotifyResolutioHeight = 0;     // Catch: Throwable -> L14
        this.mNotifyLowStreamResolutioWidth = 0;     // Catch: Throwable -> L14
        this.mNotifyLowStreamResolutioHeight = 0;     // Catch: Throwable -> L14
        this.mOnlyRestartCapture = false;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return 0;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L14
        return -1;
    L14:
        th = move-exception;
        throw th;
    }

    public int stopOriginCapture() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(2, false);     // Catch: Throwable -> L8
        YMFLog.info(this, "[CCapture]", "stopOriginCapture...");     // Catch: Throwable -> L8
        this.mFrameCount = 0;     // Catch: Throwable -> L8
        this.mOriginCaptureFlag = false;     // Catch: Throwable -> L8
        if (this.mEncodedStreamFlag == Constant.EncodedStream.OriginStream) goto L6;
        deInitOriginLiveSession();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return 0;
    L8:
        th = move-exception;
        throw th;
    }

    public int stopPreview() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyPreviewState(false, -1);     // Catch: Throwable -> L11
        YMFLog.info(this, "[Preview ]", "stopPreview...");     // Catch: Throwable -> L11
        CameraPreviewConfig r0 = this.mCameraPreviewConfig;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        r0.mIsTorchOn = false;     // Catch: Throwable -> L11
        r0.mZoomFactor = 1.0f;     // Catch: Throwable -> L11
    L6:
        YYCamera.getInstance().resumeZoomValue(1.0f);     // Catch: Throwable -> L11
        this.mCameraSurfaceView = null;     // Catch: Throwable -> L11
        this.mAnchorStatusPreviewingCallback = true;     // Catch: Throwable -> L11
        VideoLiveSessionYCloud r1 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L11
        if (r1 == null) goto L9;
        r1.setPreviewSurfaceView(null);     // Catch: Throwable -> L11
        this.mVideoLiveSessionYCloud.reSetPreviewState();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int stopScreenCapture() {
        monitor-enter(this);
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(1, false);     // Catch: Throwable -> L11
        YMFLog.info(this, "[SCapture]", "stopScreenCapture...");     // Catch: Throwable -> L11
        ScreenLiveSessionYCloud r0 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L11
        if (r0 == null) goto L6;
        r0.stopCapture();     // Catch: Throwable -> L11
    L6:
        this.mScreenCaptureFlag = false;     // Catch: Throwable -> L11
        if (this.mEncodedStreamFlag == Constant.EncodedStream.ScreenStream) goto L9;
        deInitScreenSession();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int stopVideoCapture() {
        monitor-enter(this);
        CameraPreviewConfig r0 = this.mCameraPreviewConfig;     // Catch: Throwable -> L14
        if (r0 == null) goto L6;
        r0.mIsTorchOn = false;     // Catch: Throwable -> L14
        r0.mZoomFactor = 1.0f;     // Catch: Throwable -> L14
    L6:
        YYCamera.getInstance().resumeZoomValue(1.0f);     // Catch: Throwable -> L14
        YMFLiveUsrBehaviorStat.getInstance().notifyCaptureState(0, false);     // Catch: Throwable -> L14
        CameraInterface.getInstance().releaseCamera();     // Catch: Throwable -> L14
        YMFLiveUsrBehaviorStat.getInstance().notifyCameraCaptureState(false);     // Catch: Throwable -> L14
        this.mNeedCheckCameraCfgFlag = false;     // Catch: Throwable -> L14
        this.mCameraOpened = false;     // Catch: Throwable -> L14
        if (this.mNeedCheckEncoderCfgFlag == true) goto L10;
        deInitVideoLiveSession();     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);     // Catch: Throwable -> L14
        return 0;
    L10:
        if (this.mEncodedStreamFlag != Constant.EncodedStream.CameraStream) goto L12;
        this.mOnlyRestartCapture = true;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public boolean updatePublisherConfig(VideoPublisheParam r10) {
        monitor-enter(this);
        YMFLog.info(this, "[Encoder ]", "updatePublisherConfig original :" + r10.toString());     // Catch: Throwable -> L106
        if (this.mUploadParams != null) goto L6;
        this.mUploadParams = new VideoPublisheParam();     // Catch: Throwable -> L106
    L6:
        boolean r0 = this.mUploadParams.checkAndSet(r10);     // Catch: Throwable -> L106
        YMFLog.info(this, "[Encoder ]", "updatePublisherConfig after checkAndSet:" + this.mUploadParams.toString());     // Catch: Throwable -> L106
        if (this.mUploadParams.bCustomVideoCfg == false) goto L10;
        YMFCustomVideoUtil.getmInstance().getEncodedVideoConfig(this.mUploadParams);     // Catch: Throwable -> L106
        YMFLog.info(this, "[Encoder ]", "updatePublisher CustomVideoConfig after adjust:" + r10.toString());     // Catch: Throwable -> L106
    L10:
        if (UploadStreamStateParams.mCaptureFpsMode != Constant.CaptureFpsMode.AlignEncoder) goto L12;
        VideoPublisheParam r1 = this.mUploadParams;     // Catch: Throwable -> L106
        r1.captureFrameRate = r1.encodeFrameRate + 2;     // Catch: Throwable -> L106
        YMFLog.info(this, "[Encoder ]", "updatePublisherConfig AlignEncoder mode,change captureFps " + this.mUploadParams.captureFrameRate + "->" + this.mUploadParams.encodeFrameRate);     // Catch: Throwable -> L106
    L12:
        disassembleUploadParams();     // Catch: Throwable -> L106
        if (r0 == false) goto L15;
        YMFEncoderStatisticInfo r2 = new YMFEncoderStatisticInfo(0);     // Catch: Throwable -> L106
        VideoEncoderConfig r3 = this.mVideoEncoderConfig;     // Catch: Throwable -> L106
        r2.mEncoderType = r3.mEncodeType;     // Catch: Throwable -> L106
        r2.mFrameRate = r3.mFrameRate;     // Catch: Throwable -> L106
        r2.mBitRate = r3.mBitRate;     // Catch: Throwable -> L106
        r2.mWidth = r3.mEncodeWidth;     // Catch: Throwable -> L106
        r2.mHeight = r3.mEncodeHeight;     // Catch: Throwable -> L106
        setEncoderStatistic(r2);     // Catch: Throwable -> L106
        onEncoderTypeChanged(r10.codecid, this.mUploadParams.codecid, this.mVideoEncoderConfig);     // Catch: Throwable -> L106
    L15:
        CameraPreviewConfig r11 = this.mCameraPreviewConfig;     // Catch: Throwable -> L106
        if (r11 == null) goto L19;
        r11.mZoomFactor = 0.0f;     // Catch: Throwable -> L106
        r11.mIsTorchOn = false;     // Catch: Throwable -> L106
    L19:
        if (this.mNeedRestartEncoderFlag == false) goto L69;
        YMFLog.info(this, "[Encoder ]", "updatePublisherConfig restart encoder:" + this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        Constant.EncodedStream r12 = this.mEncodedStreamFlag;     // Catch: Throwable -> L106
        if (r12 != Constant.EncodedStream.CameraStream) goto L42;
        this.mVideoLiveSessionYCloud.setEncoderListener(null);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L106
        if (this.mNeedRestartCaptureFlag == false) goto L29;
        this.mVideoLiveSessionYCloud.mTmpVideoEncoderConfig = this.mVideoEncoderConfig;     // Catch: Throwable -> L106
        YYCamera r4 = YYCamera.getInstance();     // Catch: Throwable -> L106
        CameraPreviewConfig r13 = this.mCameraPreviewConfig;     // Catch: Throwable -> L106
        int r5 = r13.mCaptureResolutionWidth;     // Catch: Throwable -> L106
        int r6 = r13.mCaptureResolutionHeight;     // Catch: Throwable -> L106
        int r7 = r13.mCaptureFrameRate;     // Catch: Throwable -> L106
        if (r13.mCameraPosition != 0) goto L27;
        CameraUtils.CameraFacing r8 = CameraUtils.CameraFacing.FacingFront;     // Catch: Throwable -> L106
    L28:
        r4.changePreviewParameter(r5, r6, r7, r8, r13.mCaptureOrientation, r13.mCameraResolutionMode);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.enablePreviewMirror(UploadStreamStateParams.mPreviewMirror);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L106
        this.mNeedRestartCaptureFlag = false;     // Catch: Throwable -> L106
    L30:
        VideoLiveSessionYCloud r14 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r9 = this.mUploadParams;     // Catch: Throwable -> L106
        r14.setLowStreamEncoderConfigs(r9.lowStreamConfigs, r9.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.setEncoderListener(this);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.startEncoder();     // Catch: Throwable -> L106
        VideoLiveSessionYCloud r15 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r15 == null) goto L35;
        Bitmap r16 = UploadStreamStateParams.mWaterMarkBitmap;     // Catch: Throwable -> L106
        if (r16 == null) goto L35;
        r15.setWaterMark(r16, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L106
    L35:
        List<ResolutionModifyConfig> r17 = this.mUploadParams.weakNetConfigs;     // Catch: Throwable -> L106
        if (r17 != null) goto L38;
    L40:
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L106
    L67:
        YMFStreamSyncSourceManager.getInstance().changeVideoConfig();     // Catch: Throwable -> L106
        this.mNeedRestartEncoderFlag = false;     // Catch: Throwable -> L106
        goto L69
    L38:
        if (r17.size() <= 0) goto L40;
        VideoLiveSessionYCloud r18 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r19 = this.mUploadParams;     // Catch: Throwable -> L106
        r18.setResolutionModifyConfigs(r19.weakNetConfigs, r19.weakNetConfigsIntervalSecs);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.setAbroadNetWorkStrategy(UploadStreamStateParams.mNetWorkStrategy);     // Catch: Throwable -> L106
        goto L40
    L27:
        r8 = CameraUtils.CameraFacing.FacingBack;     // Catch: Throwable -> L106
        goto L28
    L29:
        this.mVideoLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        goto L30
    L42:
        if (r12 != Constant.EncodedStream.ScreenStream) goto L54;
        this.mScreenLiveSessionYCloud.setEncoderListener(null);     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        ScreenLiveSessionYCloud r110 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r20 = this.mUploadParams;     // Catch: Throwable -> L106
        r110.setLowStreamEncoderConfigs(r20.lowStreamConfigs, r20.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        ScreenLiveSessionYCloud r111 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoEncoderConfig r21 = this.mVideoEncoderConfig;     // Catch: Throwable -> L106
        r111.setCaptureResolution(r21.mEncodeWidth, r21.mEncodeHeight);     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.setEncoderListener(this);     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.startEncoder();     // Catch: Throwable -> L106
        ScreenLiveSessionYCloud r112 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r112 == null) goto L48;
        Bitmap r22 = UploadStreamStateParams.mWaterMarkBitmap;     // Catch: Throwable -> L106
        if (r22 == null) goto L48;
        r112.setWaterMark(r22, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L106
    L48:
        List<ResolutionModifyConfig> r113 = this.mUploadParams.weakNetConfigs;     // Catch: Throwable -> L106
        if (r113 == null) goto L67;
        if (r113.size() <= 0) goto L67;
        ScreenLiveSessionYCloud r114 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r23 = this.mUploadParams;     // Catch: Throwable -> L106
        r114.setResolutionModifyConfigs(r23.weakNetConfigs, r23.weakNetConfigsIntervalSecs);     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.setAbroadNetWorkStrategy(UploadStreamStateParams.mNetWorkStrategy);     // Catch: Throwable -> L106
        goto L67
    L54:
        if (r12 != Constant.EncodedStream.OriginStream) goto L67;
        YMFExternalTextureSessionYCloud r115 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r115 == null) goto L67;
        r115.setEncoderListener(null);     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.stopEncoder();     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.setEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        YMFExternalTextureSessionYCloud r116 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r24 = this.mUploadParams;     // Catch: Throwable -> L106
        r116.setLowStreamEncoderConfigs(r24.lowStreamConfigs, r24.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.setEncoderListener(this);     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.startEncoder();     // Catch: Throwable -> L106
        YMFExternalTextureSessionYCloud r117 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r117 == null) goto L62;
        Bitmap r25 = UploadStreamStateParams.mWaterMarkBitmap;     // Catch: Throwable -> L106
        if (r25 == null) goto L62;
        r117.setWaterMark(r25, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L106
    L62:
        List<ResolutionModifyConfig> r118 = this.mUploadParams.weakNetConfigs;     // Catch: Throwable -> L106
        if (r118 == null) goto L67;
        if (r118.size() <= 0) goto L67;
        YMFExternalTextureSessionYCloud r119 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r26 = this.mUploadParams;     // Catch: Throwable -> L106
        r119.setResolutionModifyConfigs(r26.weakNetConfigs, r26.weakNetConfigsIntervalSecs);     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.setAbroadNetWorkStrategy(UploadStreamStateParams.mNetWorkStrategy);     // Catch: Throwable -> L106
    L69:
        if (this.mNeedRestartCaptureFlag == false) goto L81;
        this.mVideoLiveSessionYCloud.mTmpAssignVideoEncoderConfig = this.mVideoEncoderConfig;     // Catch: Throwable -> L106
        YYCamera r27 = YYCamera.getInstance();     // Catch: Throwable -> L106
        CameraPreviewConfig r120 = this.mCameraPreviewConfig;     // Catch: Throwable -> L106
        int r28 = r120.mCaptureResolutionWidth;     // Catch: Throwable -> L106
        int r29 = r120.mCaptureResolutionHeight;     // Catch: Throwable -> L106
        int r30 = r120.mCaptureFrameRate;     // Catch: Throwable -> L106
        if (r120.mCameraPosition != 0) goto L73;
        CameraUtils.CameraFacing r31 = CameraUtils.CameraFacing.FacingFront;     // Catch: Throwable -> L106
    L74:
        r27.changePreviewParameter(r28, r29, r30, r31, r120.mCaptureOrientation, r120.mCameraResolutionMode);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.assignEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        Bitmap r121 = UploadStreamStateParams.mWaterMarkBitmap;     // Catch: Throwable -> L106
        if (r121 == null) goto L77;
        this.mVideoLiveSessionYCloud.setWaterMark(r121, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L106
    L77:
        this.mVideoLiveSessionYCloud.enablePreviewMirror(UploadStreamStateParams.mPreviewMirror);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.enableMirror(UploadStreamStateParams.mEncoderMirror);     // Catch: Throwable -> L106
        this.mNeedRestartCaptureFlag = false;     // Catch: Throwable -> L106
        if (this.mEncodedStreamFlag != Constant.EncodedStream.CameraStream) goto L88;
        YMFStreamSyncSourceManager.getInstance().changeVideoConfig();     // Catch: Throwable -> L106
    L88:
        if (this.mNeedLowDelayChangeFlag == false) goto L103;
        Constant.EncodedStream r122 = this.mEncodedStreamFlag;     // Catch: Throwable -> L106
        if (r122 != Constant.EncodedStream.CameraStream) goto L95;
        VideoLiveSessionYCloud r123 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r123 == null) goto L102;
        VideoPublisheParam r32 = this.mUploadParams;     // Catch: Throwable -> L106
        r123.setLowStreamEncoderConfigs(r32.lowStreamConfigs, r32.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        this.mVideoLiveSessionYCloud.setLowDelayMode(this.mVideoEncoderConfig.mLowDelay);     // Catch: Throwable -> L106
    L102:
        this.mNeedLowDelayChangeFlag = false;     // Catch: Throwable -> L106
        goto L103
    L95:
        if (r122 != Constant.EncodedStream.ScreenStream) goto L98;
        ScreenLiveSessionYCloud r124 = this.mScreenLiveSessionYCloud;     // Catch: Throwable -> L106
        VideoPublisheParam r33 = this.mUploadParams;     // Catch: Throwable -> L106
        r124.setLowStreamEncoderConfigs(r33.lowStreamConfigs, r33.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        this.mScreenLiveSessionYCloud.setLowDelayMode(this.mVideoEncoderConfig.mLowDelay);     // Catch: Throwable -> L106
        goto L102
    L98:
        if (r122 != Constant.EncodedStream.OriginStream) goto L102;
        YMFExternalTextureSessionYCloud r125 = this.mExternalVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r125 == null) goto L102;
        VideoPublisheParam r34 = this.mUploadParams;     // Catch: Throwable -> L106
        r125.setLowStreamEncoderConfigs(r34.lowStreamConfigs, r34.bEnableLocalDualStreamMode);     // Catch: Throwable -> L106
        this.mExternalVideoLiveSessionYCloud.setLowDelayMode(this.mVideoEncoderConfig.mLowDelay);     // Catch: Throwable -> L106
    L103:
        monitor-exit(this);     // Catch: Throwable -> L106
        return true;
    L73:
        r31 = CameraUtils.CameraFacing.FacingBack;     // Catch: Throwable -> L106
        goto L74
    L81:
        if (this.mEncodedStreamFlag != Constant.EncodedStream.NoneStream) goto L88;
        VideoLiveSessionYCloud r126 = this.mVideoLiveSessionYCloud;     // Catch: Throwable -> L106
        if (r126 == null) goto L88;
        r126.assignEncoderConfig(this.mVideoEncoderConfig);     // Catch: Throwable -> L106
        Bitmap r127 = UploadStreamStateParams.mWaterMarkBitmap;     // Catch: Throwable -> L106
        if (r127 == null) goto L88;
        this.mVideoLiveSessionYCloud.setWaterMark(r127, UploadStreamStateParams.mOffsetX, UploadStreamStateParams.mOffsetY);     // Catch: Throwable -> L106
    L106:
        th = move-exception;
        throw th;
    }
}
