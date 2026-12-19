package com.yy.mediaframework;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.YYUserLiveConfig;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.gles.EglFactory;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.ExternalDecodeInfo;
import com.yy.mediaframework.model.ExternalYYMediaSample;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.stat.UploadStatManager;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class CameraSurfaceView extends SurfaceView implements SurfaceHolder.Callback, IMediaCodecUpload, CameraListener, GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo, GetAnchorStatInfoInterface.IGetImageFilterInfo {
    private boolean bEnableFaceDetected;
    private String m3dArEffectPath;
    private String mArJoyPKEffect;
    private int mArJoyPKIndex;
    private String mArJoyPKTag;
    private Background mBackground;
    private String mBeauty5EffectPath;
    private float mBeautyIntensity;
    VideoRenderPosition mCameraPostion;
    public Context mContext;
    private long mDeltaPts;
    private IDynamicTexture mDynamicTexture;
    private boolean mEnableColorChartLive;
    private boolean mEnableMirror;
    private VideoEncoderConfig mEncoderConfig;
    private boolean mEncoderEnabled;
    private IEncoderListener mEncoderListener;
    private Map<Integer, Float> mFaceLiftValue;
    private float mFaceLigtVal;
    private String mFilterEffectPath;
    private Map<String, String> mFilterParams;
    private FilterType mFilterType;
    private IGPUProcess mGPUImageProcess;
    private String mGiftEffectPath;
    private boolean mHardwareEncoderAvailable;
    ExternalInterface.IExternalCameraData mIExternalCameraData;
    ExternalInterface.IExternalDecode mIExternalDecode;
    private boolean mIsFadeOutEffect;
    private boolean mIsGifFadeOutEffect;
    private boolean mIsNeedLimitFaceNum;
    private VideoLiveSession mLiveSession;
    private boolean mLiveSessionAutoMode;
    private String mLockedLandScapeEffectPath;
    private String mLockedPortraitEffectPath;
    private String mLockingLandScapeEffectPath;
    private String mLockingPortraitEffectPath;
    DecodeVideoConfig mOutdoorVideoConfig;
    VideoRenderPosition mPeripheralsPosition;
    DecodeVideoConfig mPeripheralsVideoConfig;
    private PreviewFrameCallback mPreviewCallback;
    public CameraInterface.CameraResolutionMode mResMode;
    private List<ResolutionModifyConfig> mResolutionModifyConfigs;
    private int mResolutionModifyInterval;
    private String mSearchingLandScapeEffectPath;
    private String mSearchingPortraitEffectPath;
    private String mStickerEffect;
    private float mStickerEffectParam;
    private String mStickerEffectPath;
    private String mStickerLutEffect;
    private float mThinFaceParam;
    public YYUserLiveConfig mUserLiveConfig;
    private String[] mVenusModelPath;
    private WaterMark mWaterMark;
    private String mWitnessFilterPath;
    private boolean onDualCameraOpened;

    public CameraSurfaceView(Context r2) {
        this(r2, null);
    }

    public CameraSurfaceView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mFilterType = FilterType.Normal;
        this.mUserLiveConfig = new YYUserLiveConfig();
        this.mStickerEffectPath = null;
        this.mStickerLutEffect = null;
        this.mStickerEffect = null;
        this.mGiftEffectPath = null;
        this.mFilterEffectPath = null;
        this.mWitnessFilterPath = null;
        this.mBeauty5EffectPath = null;
        this.mSearchingPortraitEffectPath = null;
        this.mLockingPortraitEffectPath = null;
        this.mLockedPortraitEffectPath = null;
        this.mSearchingLandScapeEffectPath = null;
        this.mLockingLandScapeEffectPath = null;
        this.mLockedLandScapeEffectPath = null;
        this.m3dArEffectPath = null;
        this.mArJoyPKEffect = null;
        this.mArJoyPKTag = null;
        this.mDeltaPts = 0;
        this.mIsFadeOutEffect = false;
        this.mLiveSessionAutoMode = true;
        this.onDualCameraOpened = false;
        this.mHardwareEncoderAvailable = false;
        this.mEnableColorChartLive = false;
        this.mEnableMirror = false;
        this.mIsNeedLimitFaceNum = false;
        this.mIsGifFadeOutEffect = false;
        this.mFaceLiftValue = new HashMap();
        this.mVenusModelPath = null;
        this.bEnableFaceDetected = false;
        this.mContext = r3.getApplicationContext();
        init();
    }

    private void fakeBackground() {
        if (this.mBackground != null) goto L6;
        this.mBackground = new Background(null, 960, 544, 0, 0, Background.Align.FullScreen);
        return;
    }

    private void init() {
        getHolder().addCallback(this);
        CameraInterface.getInstance().setCameraListener(this);
    }

    private boolean isUse(float r2) {
        if (r2 <= 1.0E-5f) goto L5;
        return true;
    L5:
        return false;
    }

    private void notifySurfaceChanged(SurfaceHolder r5, int r6, int r7, int r8) {
        if (this.mLiveSession == null) goto L6;
        YMFLog.info(this, "[Preview ]", String.format(Locale.getDefault() + "notifySurfaceChanged width:%d, height:%d", new Object[]{Integer.valueOf(r7), Integer.valueOf(r8)}));
        this.mLiveSession.onSurfaceInfoEvent(2, EglFactory.newSurfaceInfo(r5, r7, r8));
        return;
    }

    private void notifySurfaceCreate(SurfaceHolder r4) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.onSurfaceInfoEvent(1, EglFactory.newSurfaceInfo(r4, 0, 0));
        return;
    }

    private void notifySurfaceDestroyed(SurfaceHolder r3) {
        VideoLiveSession r4 = this.mLiveSession;
        if (r4 == null) goto L6;
        r4.onSurfaceInfoEvent(3, null);
        return;
    }

    public void addPreviewFrameCallback(PreviewFrameCallback r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.registerPreviewCallback(r2);
        return;
    }

    public void destroyLiveSession() {
        UploadStatManager.getInstance().setIGetCurrentCameraStatInfo(null);
        UploadStatManager.getInstance().setIGetImageFilterInfo(null);
        YMFLog.info(this, "[Preview ]", "stopLiveSession");
        if (this.mLiveSession != null) goto L5;
        return;
    L5:
        if (getHolder() == null) goto L7;
        notifySurfaceDestroyed(getHolder());
    L7:
        this.mLiveSession.stopAndRelease();
        this.mLiveSession = null;
    }

    public void enableColorChartLive(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableColorChartLive:" + r3);
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L5;
        r0.enableColorChartLive(r3);
    L5:
        this.mEnableColorChartLive = r3;
    }

    public void enableMirror(boolean r3) {
        YMFLog.info(this, "[Encoder ]", "enableEncodeMirror:" + r3);
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L5;
        r0.enableMirror(r3);
    L5:
        this.mEnableMirror = r3;
    }

    public IDynamicTexture getDynamicTexture() {
        return this.mDynamicTexture;
    }

    public FilterType getFilterType() {
        return this.mFilterType;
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
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.startPreview(r3, r4, r5, r6);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraExposureAreaChanged(Rect r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.onCameraExposureAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onCameraFocusAreaChanged(Rect r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.onCameraFocusAreaChanged(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualOpen(boolean r2) {
        this.onDualCameraOpened = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.onDualOpen(r2);
        return;
    }

    @Override // com.yy.mediaframework.CameraListener
    public void onDualPictureSwitch() {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.onDualPictureSwitch();
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onExternalVideoEnd() {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 != null) goto L6;
        YMFLog.error(this, "[Decoder ]", "invalid VideoLiveSession");
        return;
    L6:
        r0.onExternalVideoEnd();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public int onGetAnchorCurrentBitRate() {
        VideoEncoderConfig r0 = this.mEncoderConfig;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getBitRate();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public String onGetAnchorCurrentDIPRate() {
        VideoEncoderConfig r0 = this.mEncoderConfig;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getRealDPI();
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetCurrentCameraEncodeStatInfo
    public int onGetAnchorCurrentFrameRate() {
        VideoEncoderConfig r0 = this.mEncoderConfig;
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
        return this.mThinFaceParam;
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
        return isUse(this.mThinFaceParam);
    }

    @Override // com.yy.mediaframework.GetAnchorStatInfoInterface.IGetImageFilterInfo
    public boolean onGetHasSticker() {
        String r0 = this.mStickerEffectPath;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.equals("") == true) goto L7;
        return true;
    }

    public void onPause() {
        setKeepScreenOn(false);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoConfigReceived(DecodeVideoConfig r2) {
        this.mPeripheralsVideoConfig = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 != null) goto L6;
        YMFLog.error(this, "[Decoder ]", "onPeripheralsVideoConfigReceived:invalid VideoLiveSession");
        return;
    L6:
        r0.onPeripheralsVideoConfigReceived(r2);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoDataReceived(DecodeVideoSample r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 != null) goto L6;
        YMFLog.error(this, "[Decoder ]", "onPeripheralsVideoDataReceived:invalid VideoLiveSession");
        return;
    L6:
        r0.onPeripheralsVideoDataReceived(r2);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void onPeripheralsVideoEnd() {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 != null) goto L6;
        YMFLog.error(this, "[Decoder ]", "onPeripheralsVideoConfigReceived:invalid VideoLiveSession");
        return;
    L6:
        r0.onPeripheralsVideoEnd();
    }

    public void onResume() {
        setKeepScreenOn(true);
    }

    public void onTouch(MotionEvent r2) {
        YYCamera.getInstance().handleFocusMetering(r2);
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushEncodeExternalData(ExternalYYMediaSample r5) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L9;
        YYMediaSample r1 = null;
        Object r2 = r5.mSample;
        if ((r2 instanceof YYMediaSample) == false) goto L7;
        r1 = (YYMediaSample) r2;
        r1.mMasterTextureId = r5.mMasterTextureId;
        r1.mYYPtsMillions = r5.mPts;
    L7:
        r0.startEncodeExternalData(r1);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void pushExternalVideoDecodeInfo(ExternalDecodeInfo r3) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L8;
        if (r3 == null) goto L8;
        r0.onOutdoorVideoConfigReceived(r3.convertToConfig());
        this.mLiveSession.onOutdoorVideoDataReceived(r3.convertToStreamInfo());
        return;
    L8:
        YMFLog.error(this, "[Decoder ]", "invalid VideoLiveSession or sample is null");
    }

    @Override // com.yy.mediaframework.CameraListener
    public void reSetEncodingState() {
    }

    public void removePreviewFrameCallback(PreviewFrameCallback r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.unregisterPreviewCallback(r2);
        return;
    }

    public void requestEncodeIFrame() {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.requestIFrame();
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setBackground(Background r2) {
        this.mBackground = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setBackground(r2);
        return;
    }

    public void setDeltaYYPtsMillions(long r3) {
        YMFLog.info(this, "[Encoder ]", "setDeltaYYPtsMillions:" + r3);
        this.mDeltaPts = r3;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setDeltaYYPtsMillions(r3);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setDynamicTexture(IDynamicTexture r2) {
        this.mDynamicTexture = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setDynamicTexture(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setEncoderConfig(VideoEncoderConfig r3) {
        YMFLog.info(this, "[Encoder ]", "setEncoderConfig:" + r3);
        this.mEncoderConfig = r3;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setEncoderConfig(r3);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setEncoderListener(IEncoderListener r3) {
        YMFLog.info(this, "[Encoder ]", "setEncoderListener:" + r3);
        this.mEncoderListener = r3;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setEncoderListener(r3);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalDecodeInterface(ExternalInterface.IExternalDecode r2) {
        this.mIExternalDecode = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setExternalDecodeInterface(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setExternalVideoInterface(ExternalInterface.IExternalCameraData r2) {
        this.mIExternalCameraData = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setExternalCameraDataCallback(r2);
        return;
    }

    public void setFilterInfo(FilterType r2, Map<String, String> r3) {
        this.mFilterType = r2;
        this.mFilterParams = r3;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setFilterInfo(r2, r3);
        return;
    }

    public void setFilterType(FilterType r2) {
        this.mFilterType = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setFilterType(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setGLManagerRunnable(Runnable r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setGLManagerRunnable(r2);
        return;
    }

    public void setGPUImageBeautyFilter(IGPUProcess r2) {
        this.mGPUImageProcess = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L5;
        r0.setGPUImageBeautyFilter(r2);
        return;
    L5:
        YMFLog.error(this, "[Beauty  ]", "setGPUImageBeautyFilter failed");
    }

    public void setHardwareEncoderAvailable(boolean r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L5;
        r0.setHardwareEncoderAvailable(r2);
    L5:
        this.mHardwareEncoderAvailable = r2;
        YMFLog.info(this, "[Encoder ]", "setHardwareEncoderAvailable:" + this.mHardwareEncoderAvailable);
    }

    public void setLiveSessionAutoMode(boolean r1) {
        this.mLiveSessionAutoMode = r1;
    }

    public void setLowDelayMode(boolean r2) {
        this.mEncoderConfig.mLowDelay = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setLowDelayMode(r2);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setNetworkBitrateSuggest(int r3) {
        if (this.mLiveSession == null) goto L6;
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest outside:" + r3);
        this.mLiveSession.setNetworkBitrateSuggest(r3);
        return;
    }

    public void setResolutionModifyConfigs(List<ResolutionModifyConfig> r2, int r3) {
        this.mResolutionModifyConfigs = r2;
        this.mResolutionModifyInterval = r3;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setResolutionModifyConfigs(r2, r3);
        return;
    }

    public void setSurfaceSizeChange(int r3, int r4) {
        YMFLog.info(this, "[Preview ]", "setSurfaceSizeChange:" + r3 + "*" + r4);
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setSurfaceChanged(r3, r4);
        return;
    }

    public void setUserLiveConfig(YYUserLiveConfig r2) {
        this.mUserLiveConfig.assign(r2);
        VideoLiveSession r3 = this.mLiveSession;
        if (r3 == null) goto L6;
        r3.setUserLiveConfig(this.mUserLiveConfig);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setVideoRenderPosition(VideoRenderPosition r4) {
        if (r4 != null) goto L7;
        String r5 = "invalid VideoRenderPositon, return";
    L5:
        YMFLog.error(this, "[Decoder ]", r5);
        return;
    L7:
        int r1 = r4.channalId;
        if (r1 >= 1000) goto L10;
        this.mCameraPostion = r4;
    L12:
        VideoLiveSession r2 = this.mLiveSession;
        if (r2 != null) goto L15;
        r5 = "onPeripheralsVideoConfigReceived:invalid VideoLiveSession";
        goto L5
    L15:
        r2.setVideoRenderPostion(r4);
        return;
    L10:
        if (r1 <= 1000) goto L12;
        this.mPeripheralsPosition = r4;
        goto L12
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void setWaterMark(WaterMark r2) {
        this.mWaterMark = r2;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.setWaterMark(r2);
        return;
    }

    public void setupLiveSession() {
        UploadStatManager.getInstance().setIGetCurrentCameraStatInfo(this);
        UploadStatManager.getInstance().setIGetImageFilterInfo(this);
        YMFLog.info(this, "[Preview ]", "setupLiveSession");
        if (this.mLiveSession == null) goto L5;
        destroyLiveSession();
    L5:
        this.mLiveSession = new VideoLiveSession(this.mContext);
        if (CameraInterface.getInstance().isCameraOpened() == false) goto L11;
        if (CameraInterface.getInstance().getPreviewSize() == null) goto L11;
        this.mResMode = CameraInterface.getInstance().getResolutionMode();
        this.mLiveSession.startPreview(CameraInterface.getInstance().getPreviewSize().width, CameraInterface.getInstance().getPreviewSize().height, CameraInterface.getInstance().getAndroidCameraFacing(), this.mResMode);
    L11:
        if (getHolder() == null) goto L13;
        notifySurfaceCreate(getHolder());
    L13:
        this.mLiveSession.setFilterInfo(this.mFilterType, this.mFilterParams);
        this.mLiveSession.setEncoderListener(this.mEncoderListener);
        this.mLiveSession.setWaterMark(this.mWaterMark);
        this.mLiveSession.setBackground(this.mBackground);
        this.mLiveSession.setDynamicTexture(this.mDynamicTexture);
        this.mLiveSession.setResolutionModifyConfigs(this.mResolutionModifyConfigs, this.mResolutionModifyInterval);
        this.mLiveSession.setDeltaYYPtsMillions(this.mDeltaPts);
        this.mLiveSession.setExternalDecodeInterface(this.mIExternalDecode);
        this.mLiveSession.setExternalCameraDataCallback(this.mIExternalCameraData);
        IGPUProcess r0 = this.mGPUImageProcess;
        if (r0 == null) goto L17;
        this.mLiveSession.setGPUImageBeautyFilter(r0);
    L17:
        if (this.m3dArEffectPath == null) goto L19;
        this.mLiveSession.startRvSensor();
    L19:
        VideoEncoderConfig r1 = this.mEncoderConfig;
        if (r1 == null) goto L22;
        this.mLiveSession.setEncoderConfig(r1);
        this.mLiveSession.setLowDelayMode(this.mEncoderConfig.mLowDelay);
    L22:
        YYUserLiveConfig r2 = this.mUserLiveConfig;
        if (r2 == null) goto L26;
        this.mLiveSession.setUserLiveConfig(r2);
    L26:
        if (this.mEncoderEnabled == false) goto L28;
        this.mLiveSession.startEncoder();
    L28:
        this.mLiveSession.onDualOpen(this.onDualCameraOpened);
        this.mLiveSession.setHardwareEncoderAvailable(this.mHardwareEncoderAvailable);
        this.mLiveSession.enableColorChartLive(this.mEnableColorChartLive);
        this.mLiveSession.enableMirror(this.mEnableMirror);
        DecodeVideoConfig r3 = this.mPeripheralsVideoConfig;
        if (r3 == null) goto L31;
        this.mLiveSession.onPeripheralsVideoConfigReceived(r3);
    L31:
        DecodeVideoConfig r4 = this.mOutdoorVideoConfig;
        if (r4 == null) goto L34;
        this.mLiveSession.onOutdoorVideoConfigReceived(r4);
    L34:
        VideoRenderPosition r5 = this.mCameraPostion;
        if (r5 == null) goto L37;
        this.mLiveSession.setVideoRenderPostion(r5);
    L37:
        VideoRenderPosition r6 = this.mPeripheralsPosition;
        if (r6 == null) goto L41;
        this.mLiveSession.setVideoRenderPostion(r6);
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void startEncoder() {
        this.mEncoderEnabled = true;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.startEncoder();
        return;
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void stopEncoder() {
        this.mEncoderEnabled = false;
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.stopEncoder();
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r3, int r4, int r5, int r6) {
        YMFLog.info(this, "[Preview ]", "surfaceChanged format:" + r4 + ", width:" + r5 + ", height:" + r6);
        notifySurfaceChanged(r3, r4, r5, r6);
        CameraInterface.getInstance().setSurfaceViewSize(r5, r6);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r2) {
        YMFLog.info(this, "[Preview ]", "surfaceCreated");
        if (this.mLiveSessionAutoMode == false) goto L6;
        setupLiveSession();
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r2) {
        VideoLiveSession r3 = this.mLiveSession;
        if (r3 == null) goto L7;
        VideoLiveFilterContext r4 = r3.mFilterContext;
        if (r4 == null) goto L7;
        r4.mSurfaceDestoryStateLock.lock();
        this.mLiveSession.mFilterContext.mSurfaceDestoryState.set(true);
        this.mLiveSession.mFilterContext.mSurfaceDestoryStateLock.unlock();
    L7:
        YMFLog.info(this, "[Preview ]", "surfaceDestroyed");
        destroyLiveSession();
    }

    @Override // com.yy.mediaframework.IMediaCodecUpload
    public void takeScreenShot(ScreenShotCallback r2) {
        VideoLiveSession r0 = this.mLiveSession;
        if (r0 == null) goto L6;
        r0.takeScreenShot(r2);
        return;
    }
}
