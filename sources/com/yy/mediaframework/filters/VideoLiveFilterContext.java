package com.yy.mediaframework.filters;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.GlManager;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.UploadStreamStateParams;
import com.yy.mediaframework.VideoRenderPosition;
import com.yy.mediaframework.background.Background;
import com.yy.mediaframework.background.BackgroundTexture;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.YMFLowStreamEncoderConfig;
import com.yy.mediaframework.base.YYUserLiveConfig;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.inteligence.dynamictexture.IDynamicTexture;
import com.yy.mediaframework.model.Rect;
import com.yy.mediaframework.screenshot.ScreenShot;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.stat.LocalEncodeParamTipsMgr;
import com.yy.mediaframework.utils.VideoEntities;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;
import com.yy.mediaframework.watermark.WaterMarkTexture;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
public class VideoLiveFilterContext {
    public Context mAndroidContext;
    public BackgroundTexture mBackgroundTexture;
    public VideoRenderPosition mCameraPostion;
    public VideoEntities.CameraPreviewConfig mCameraPreviewConfig;
    public AtomicBoolean mChangeEncoderFlag;
    private AtomicBoolean mColorChartLiveEnable;
    public VideoEncoderConfig mDefaultVideoEncoderConfig;
    public IYMFDeliverCallback mDeliverCallback;
    private boolean mDisableBeauty;
    private boolean mDoHaveReceiveIFrame;
    private IDynamicTexture mDynamicTexture;
    public boolean mEnableUnderflowStrategy;
    private LocalEncodeParamTipsMgr mEncodeParamTipsMgr;
    private Constant.EncoderInputMode mEncoderInputMode;
    public GlManager mGlManager;
    public boolean mHardwareEncode;
    public boolean mHasBeautyProcess;
    private LiveSessionType mLiveSessionType;
    public List<YMFLowStreamEncoderConfig> mLowStreamEncoderConfigs;
    private boolean mLowStreamEncoderEnable;
    private AtomicBoolean mMirrorFlag;
    public int mPeripheralsOrientation;
    public VideoRenderPosition mPeripheralsPosition;
    private AtomicBoolean mPictureInPictureFlag;
    private AtomicBoolean mPictureSwitch;
    private AtomicBoolean mPreviewMirrorFlag;
    private RotationVectorSensor mRotationVectorSensor;
    public int mScreenDensityDpi;
    public int mScreenHeight;
    private AtomicBoolean mScreenLiveMode;
    private int mScreenLiveTextureId;
    public VideoEntities.ScreenRecordConfig mScreenRecordConfig;
    private ScreenShot mScreenShot;
    public int mScreenWidth;
    private AtomicBoolean mSetCaptureReplaceImageFlag;
    public AtomicBoolean mSurfaceDestoryState;
    public ReentrantLock mSurfaceDestoryStateLock;
    private boolean mUseCanvasSurfaceView;
    private boolean mUseGLSurfaceView;
    private boolean mUseYuvCapture;
    public boolean mUsedAbroadNetWorkStrategy;
    private AtomicReference<YYUserLiveConfig> mUserLiveConfig;
    public VideoEncoderConfig mVideoEncoderConfig;
    public int mViewState;
    public int mVirtualDisplayHeight;
    public int mVirtualDisplayWidth;
    public WaterMarkTexture mWaterMarkTexture;
    private waterMarkUpdate mWaterMarkUpdateCB;
    private WaterMark mWatermark;
    private boolean mYuvTextureMode;

    public interface waterMarkUpdate {
        void onWaterMarkUpdate(WaterMark r1);
    }

    public VideoLiveFilterContext(Context r8, Constant.VideoStreamType r9) {
        this.mLiveSessionType = LiveSessionType.LIVE_MODE_NORMAL;
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        this.mDefaultVideoEncoderConfig = new VideoEncoderConfig();
        this.mLowStreamEncoderConfigs = new LinkedList();
        this.mCameraPreviewConfig = new VideoEntities.CameraPreviewConfig();
        this.mScreenRecordConfig = new VideoEntities.ScreenRecordConfig();
        this.mAndroidContext = null;
        boolean r1 = true;
        this.mHardwareEncode = true;
        this.mDoHaveReceiveIFrame = false;
        this.mDynamicTexture = null;
        this.mScreenShot = null;
        this.mUserLiveConfig = new AtomicReference(null);
        this.mEncodeParamTipsMgr = null;
        this.mMirrorFlag = new AtomicBoolean(false);
        this.mPreviewMirrorFlag = new AtomicBoolean(true);
        this.mSetCaptureReplaceImageFlag = new AtomicBoolean(false);
        this.mPictureInPictureFlag = new AtomicBoolean(false);
        this.mPictureSwitch = new AtomicBoolean(true);
        this.mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        this.mWaterMarkTexture = null;
        this.mWatermark = null;
        this.mWaterMarkUpdateCB = null;
        this.mBackgroundTexture = null;
        this.mColorChartLiveEnable = new AtomicBoolean(false);
        this.mPeripheralsOrientation = 1;
        this.mScreenLiveMode = new AtomicBoolean(false);
        this.mScreenLiveTextureId = -1;
        this.mSurfaceDestoryStateLock = new ReentrantLock(true);
        this.mSurfaceDestoryState = new AtomicBoolean(false);
        this.mVirtualDisplayWidth = 0;
        this.mVirtualDisplayHeight = 0;
        this.mUsedAbroadNetWorkStrategy = false;
        this.mEnableUnderflowStrategy = true;
        this.mUseGLSurfaceView = false;
        this.mUseCanvasSurfaceView = false;
        this.mUseYuvCapture = false;
        this.mDisableBeauty = false;
        this.mHasBeautyProcess = false;
        this.mLowStreamEncoderEnable = false;
        this.mViewState = 0;
        this.mYuvTextureMode = false;
        this.mChangeEncoderFlag = new AtomicBoolean(false);
        GlManager r3 = new GlManager(r9.ordinal(), null);
        this.mGlManager = r3;
        r3.setVideoLiveFilterContext(this);
        this.mAndroidContext = r8.getApplicationContext();
        this.mEncodeParamTipsMgr = new LocalEncodeParamTipsMgr();
        this.mCameraPostion = new VideoRenderPosition(0, new Rect(0.6f, 0.4f, 1.0f, 0.0f), 1);
        this.mPeripheralsPosition = new VideoRenderPosition(0, new Rect(0.0f, 0.0f, 1.0f, 1.0f), 1);
        if (r9 == Constant.VideoStreamType.Camera) goto L5;
        return;
    L5:
        if (UploadStreamStateParams.mCaptureMode != Constant.CaptureMode.YuvMode) goto L7;
        boolean r10 = true;
    L8:
        setUseYuvCapture(r10);
        setDisableBeauty(UploadStreamStateParams.mDisableBeauty);
        setEncoderInputMode(UploadStreamStateParams.mEncoderInputMode);
        if (UploadStreamStateParams.mPreviewMode != Constant.PreviewMode.CanvasMode) goto L11;
        boolean r11 = true;
    L12:
        setUseCanvasSurfaceView(r11);
        if (UploadStreamStateParams.mPreviewMode == Constant.PreviewMode.GlSurfaceMode) goto L16;
        r1 = false;
    L16:
        setUseGLSurfaceView(r1);
        setYuvTextureMode(UploadStreamStateParams.mYuvTextureMode);
        return;
    L11:
        r11 = false;
        goto L12
    L7:
        r10 = false;
        goto L8
    }

    public VideoLiveFilterContext(Context r6, Constant.VideoStreamType r7, Object r8) {
        this.mLiveSessionType = LiveSessionType.LIVE_MODE_NORMAL;
        this.mVideoEncoderConfig = new VideoEncoderConfig();
        this.mDefaultVideoEncoderConfig = new VideoEncoderConfig();
        this.mLowStreamEncoderConfigs = new LinkedList();
        this.mCameraPreviewConfig = new VideoEntities.CameraPreviewConfig();
        this.mScreenRecordConfig = new VideoEntities.ScreenRecordConfig();
        this.mAndroidContext = null;
        this.mHardwareEncode = true;
        this.mDoHaveReceiveIFrame = false;
        this.mDynamicTexture = null;
        this.mScreenShot = null;
        this.mUserLiveConfig = new AtomicReference(null);
        this.mEncodeParamTipsMgr = null;
        this.mMirrorFlag = new AtomicBoolean(false);
        this.mPreviewMirrorFlag = new AtomicBoolean(true);
        this.mSetCaptureReplaceImageFlag = new AtomicBoolean(false);
        this.mPictureInPictureFlag = new AtomicBoolean(false);
        this.mPictureSwitch = new AtomicBoolean(true);
        this.mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        this.mWaterMarkTexture = null;
        this.mWatermark = null;
        this.mWaterMarkUpdateCB = null;
        this.mBackgroundTexture = null;
        this.mColorChartLiveEnable = new AtomicBoolean(false);
        this.mPeripheralsOrientation = 1;
        this.mScreenLiveMode = new AtomicBoolean(false);
        this.mScreenLiveTextureId = -1;
        this.mSurfaceDestoryStateLock = new ReentrantLock(true);
        this.mSurfaceDestoryState = new AtomicBoolean(false);
        this.mVirtualDisplayWidth = 0;
        this.mVirtualDisplayHeight = 0;
        this.mUsedAbroadNetWorkStrategy = false;
        this.mEnableUnderflowStrategy = true;
        this.mUseGLSurfaceView = false;
        this.mUseCanvasSurfaceView = false;
        this.mUseYuvCapture = false;
        this.mDisableBeauty = false;
        this.mHasBeautyProcess = false;
        this.mLowStreamEncoderEnable = false;
        this.mViewState = 0;
        this.mYuvTextureMode = false;
        this.mChangeEncoderFlag = new AtomicBoolean(false);
        GlManager r0 = new GlManager(r7.ordinal(), r8);
        this.mGlManager = r0;
        r0.setVideoLiveFilterContext(this);
        this.mAndroidContext = r6.getApplicationContext();
        this.mEncodeParamTipsMgr = new LocalEncodeParamTipsMgr();
        this.mCameraPostion = new VideoRenderPosition(0, new Rect(0.6f, 0.4f, 1.0f, 0.0f), 1);
        this.mPeripheralsPosition = new VideoRenderPosition(0, new Rect(0.0f, 0.0f, 1.0f, 1.0f), 1);
    }

    private void deinitBitmapTexture() {
        GLES20.glDeleteTextures(1, new int[]{this.mScreenLiveTextureId}, 0);
        this.mScreenLiveTextureId = -1;
        YMFLog.info(this, "[SCapture]", "setmScreenLiveMode  deinitBitmapTexture");
    }

    private void initBitmapTexture(Bitmap r5) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GlUtil.checkGlError("glGenTextures");
        int r0 = r1[0];
        this.mScreenLiveTextureId = r0;
        GLES20.glBindTexture(3553, r0);
        GlUtil.checkGlError("glBindTexture " + this.mScreenLiveTextureId);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GlUtil.checkGlError("glTexParameter");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.mScreenLiveTextureId);
        GLUtils.texImage2D(3553, 0, r5, 0);
        YMFLog.info(this, "[SCapture]", "setmScreenLiveMode  initBitmapTexture");
    }

    public void enableLowStreamEncoder(boolean r1) {
        this.mLowStreamEncoderEnable = r1;
    }

    public Context getAndroidContext() {
        return this.mAndroidContext;
    }

    public BackgroundTexture getBackgroundTexture() {
        return this.mBackgroundTexture;
    }

    public int getBackgroundTextureId() {
        BackgroundTexture r0 = this.mBackgroundTexture;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.mbackgroundTextureId;
    }

    public VideoEntities.CameraPreviewConfig getCameraPreviewConfig() {
        return this.mCameraPreviewConfig;
    }

    public boolean getCaptureReplaceImageFlag() {
        return this.mSetCaptureReplaceImageFlag.get();
    }

    public boolean getColorChartLiveEnable() {
        return this.mColorChartLiveEnable.get();
    }

    public VideoEncoderConfig getDefaultVideoEncoderConfig() {
        return this.mDefaultVideoEncoderConfig;
    }

    public boolean getDoHaveReceiveIFrame() {
        return this.mDoHaveReceiveIFrame;
    }

    public IDynamicTexture getDynamicTexture() {
        return this.mDynamicTexture;
    }

    public int getDynamicTextureID() {
        IDynamicTexture r0 = this.mDynamicTexture;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.getDynamicTextureId();
    }

    public LocalEncodeParamTipsMgr getEncodeParamTipsMgr() {
        return this.mEncodeParamTipsMgr;
    }

    public Constant.EncoderInputMode getEncoderInputMode() {
        return this.mEncoderInputMode;
    }

    public GlManager getGLManager() {
        return this.mGlManager;
    }

    public GlManager getGlManager() {
        return this.mGlManager;
    }

    public LiveSessionType getLiveMode() {
        return this.mLiveSessionType;
    }

    public List<YMFLowStreamEncoderConfig> getLowStreamEncoderConfigs() {
        return this.mLowStreamEncoderConfigs;
    }

    public boolean getMirrorFlag() {
        return this.mMirrorFlag.get();
    }

    public boolean getPictureInPictureFlag() {
        return this.mPictureInPictureFlag.get();
    }

    public boolean getPreviwMirrorFlag() {
        return this.mPreviewMirrorFlag.get();
    }

    public RotationVectorSensor getRotationVectorSensor() {
        return this.mRotationVectorSensor;
    }

    public AtomicBoolean getScreenLiveMode() {
        return this.mScreenLiveMode;
    }

    public int getScreenLiveTextureId() {
        return this.mScreenLiveTextureId;
    }

    public VideoEntities.ScreenRecordConfig getScreenRecordConfig() {
        return this.mScreenRecordConfig;
    }

    public ScreenShot getScreenShot() {
        return this.mScreenShot;
    }

    @Deprecated
    public boolean getSwithPictureFlag() {
        return this.mPictureSwitch.get();
    }

    public YYUserLiveConfig getUserLiveConfig() {
        return this.mUserLiveConfig.get();
    }

    public VideoEncoderConfig getVideoEncoderConfig() {
        return this.mVideoEncoderConfig;
    }

    public String getVideoFlowInfomation() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" Capture:");
        String r2 = "tex";
        if (isUseYuvCapture() == false) goto L5;
        String r1 = "yuv";
    L6:
        r0.append(r1);
        r0.append(" beauty:");
        if (isDisableBeauty() == false) goto L9;
        String r3 = "dis";
    L10:
        r0.append(r3);
        r0.append(" Encoder:");
        if (getEncoderInputMode() != Constant.EncoderInputMode.SURFACE) goto L13;
        String r4 = "surface";
    L14:
        r0.append(r4);
        r0.append(" preview:");
        if (isUseCanvasSurfaceView() == false) goto L18;
        r2 = "canvas";
    L20:
        r0.append(r2);
        return r0.toString();
    L18:
        if (isUseGLSurfaceView() == false) goto L20;
        r2 = "GL";
        goto L20
    L13:
        r4 = " buffer";
        goto L14
    L9:
        r3 = "en";
        goto L10
    L5:
        r1 = "tex";
        goto L6
    }

    public WaterMarkTexture getWaterMarkTexture() {
        return this.mWaterMarkTexture;
    }

    public WaterMark getWatermark() {
        return this.mWatermark;
    }

    public int getWatermarkTextureID() {
        WaterMarkTexture r0 = this.mWaterMarkTexture;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.mWaterMarkTextureId;
    }

    public boolean isDisableBeauty() {
        return this.mDisableBeauty;
    }

    public boolean isHardwareEncode() {
        return this.mHardwareEncode;
    }

    public boolean isLowDelayMode() {
        return this.mVideoEncoderConfig.mLowDelay;
    }

    public boolean isLowStreamEncoderEnable() {
        return this.mLowStreamEncoderEnable;
    }

    public boolean isUseCanvasSurfaceView() {
        return this.mUseCanvasSurfaceView;
    }

    public boolean isUseGLSurfaceView() {
        return this.mUseGLSurfaceView;
    }

    public boolean isUseYuvCapture() {
        return this.mUseYuvCapture;
    }

    public boolean isYuvTextureMode() {
        return this.mYuvTextureMode;
    }

    public void setAbroadNetWorkStrategy(boolean r1) {
        this.mUsedAbroadNetWorkStrategy = r1;
    }

    public void setAndroidContext(Context r1) {
        this.mAndroidContext = r1.getApplicationContext();
    }

    public void setBackgroundTexture(Background r9) {
        BackgroundTexture r0 = this.mBackgroundTexture;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mBackgroundTexture = null;
    L5:
        if (r9 == null) goto L7;
        this.mBackgroundTexture = new BackgroundTexture(r9);
        return;
    L7:
        this.mBackgroundTexture = new BackgroundTexture(new Background(null, this.mVideoEncoderConfig.getEncodeWidth(), this.mVideoEncoderConfig.getEncodeHeight(), 0, 0, Background.Align.FullScreen));
    }

    public void setCaptureReplaceImageFlag(boolean r2) {
        this.mSetCaptureReplaceImageFlag.set(r2);
    }

    public void setColorChartLiveEnable(boolean r2) {
        this.mColorChartLiveEnable.set(r2);
    }

    public void setDefaultVideoConfig(VideoEncoderConfig r2) {
        this.mDefaultVideoEncoderConfig.assign(r2);
    }

    public void setDeliverCallback(IYMFDeliverCallback r1) {
        this.mDeliverCallback = r1;
    }

    public void setDisableBeauty(boolean r3) {
        YMFLog.info(this, "[Api     ]", "setDisableBeauty:" + r3);
        this.mDisableBeauty = r3;
    }

    public void setDoHaveReceiveIFrame(boolean r1) {
        this.mDoHaveReceiveIFrame = r1;
    }

    public void setDynamicTexture(IDynamicTexture r1) {
        this.mDynamicTexture = r1;
    }

    public void setEnableUnderflowStrategy(boolean r1) {
        this.mEnableUnderflowStrategy = r1;
    }

    public void setEncoderInputMode(Constant.EncoderInputMode r3) {
        YMFLog.info(this, "[Encoder ]", " setEncoderInputMode:" + this.mEncoderInputMode + " ->" + r3);
        this.mEncoderInputMode = r3;
    }

    public void setGlManager(GlManager r1) {
        this.mGlManager = r1;
    }

    public void setHardwareEncode(boolean r3) {
        YMFLog.warn(this, "[Encoder ]", " setHardwareEncode " + r3);
        this.mHardwareEncode = r3;
    }

    public void setLiveMode(LiveSessionType r1) {
        this.mLiveSessionType = r1;
    }

    public void setLowStreamEncoderConfigs(List<YMFLowStreamEncoderConfig> r2) {
        this.mLowStreamEncoderConfigs.clear();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.size() <= 0) goto L9;
        this.mLowStreamEncoderConfigs.addAll(r2);
        return;
    }

    public void setMirrorFlag(boolean r2) {
        this.mMirrorFlag.set(r2);
    }

    public void setPictureInPictureFlag(boolean r2) {
        this.mPictureInPictureFlag.set(r2);
        if (r2 == true) goto L6;
        this.mPictureSwitch.set(true);
        return;
    }

    public void setPreviewMirrorFlag(boolean r2) {
        this.mPreviewMirrorFlag.set(r2);
    }

    public void setRvSensor(RotationVectorSensor r1) {
        this.mRotationVectorSensor = r1;
    }

    public void setScreenLiveMode(boolean r3, Bitmap r4) {
        this.mScreenLiveMode.set(r3);
        if (r3 == true) goto L5;
        deinitBitmapTexture();
    L8:
        YMFLog.info(this, "[SCapture]", "setmScreenLiveMode:" + r3 + " ," + r4);
        return;
    L5:
        if (this.mScreenLiveTextureId != (-1)) goto L8;
        initBitmapTexture(r4);
        goto L8
    }

    public void setScreenShot(ScreenShot r1) {
        this.mScreenShot = r1;
    }

    public void setSwitchPicture() {
        AtomicBoolean r0 = this.mPictureSwitch;
        r0.set(!r0.get());
    }

    public void setUseCanvasSurfaceView(boolean r3) {
        YMFLog.info(this, "[Api     ]", "setUseSurfaceViewCanvas:" + r3);
        this.mUseCanvasSurfaceView = r3;
    }

    public void setUseGLSurfaceView(boolean r3) {
        YMFLog.info(this, "[Api     ]", "setUseGLSurfaceView:" + r3);
        this.mUseGLSurfaceView = r3;
    }

    public void setUseYuvCapture(boolean r3) {
        YMFLog.info(this, "[Api     ]", "setUseYuvCapture:" + r3);
        this.mUseYuvCapture = r3;
    }

    public void setUserLiveConfig(YYUserLiveConfig r2) {
        this.mUserLiveConfig.set(r2);
    }

    public void setVideoConfig(VideoEncoderConfig r2) {
        this.mVideoEncoderConfig.assign(r2);
    }

    public void setVideoRenderPostion(VideoRenderPosition r3) {
        int r0 = r3.channalId;
        if (r0 >= 1000) goto L5;
        this.mCameraPostion = r3;
        return;
    L5:
        if (r0 <= 1000) goto L9;
        this.mPeripheralsPosition = r3;
        return;
    }

    public void setWaterMarkTexture(WaterMark r3) {
        WaterMarkTexture r0 = this.mWaterMarkTexture;
        if (r0 == null) goto L6;
        r0.destroy();
        this.mWaterMarkTexture = null;
    L6:
        if (this.mWatermark == null) goto L8;
        this.mWatermark = null;
    L8:
        if (r3 == null) goto L10;
        this.mWaterMarkTexture = new WaterMarkTexture(r3);
        this.mWatermark = r3;
    L11:
        waterMarkUpdate r4 = this.mWaterMarkUpdateCB;
        if (r4 == null) goto L15;
        r4.onWaterMarkUpdate(this.mWatermark);
        return;
    L15:
        return;
    L10:
        this.mWaterMarkTexture = null;
        this.mWatermark = null;
        goto L11
    }

    public void setWaterMarkUpdateCB(waterMarkUpdate r1) {
        this.mWaterMarkUpdateCB = r1;
    }

    public void setYuvTextureMode(boolean r3) {
        YMFLog.info(this, "[Api     ]", "setYuvTextureMode:" + r3);
        this.mYuvTextureMode = r3;
    }

    public void updateCameraPreviewConfig(int r2, int r3, int r4, CameraInterface.CameraResolutionMode r5) {
        this.mCameraPreviewConfig.setPreviewSize(r2, r3);
        this.mCameraPreviewConfig.setCameraFacing(r4);
        this.mCameraPreviewConfig.setResMode(r5);
    }
}
