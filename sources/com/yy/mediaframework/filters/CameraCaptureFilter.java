package com.yy.mediaframework.filters;

import android.annotation.SuppressLint;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import com.yy.mediaframework.CameraInterface;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.GlManager;
import com.yy.mediaframework.IYMFDeliverCallback;
import com.yy.mediaframework.YMFStreamSyncSourceManager;
import com.yy.mediaframework.extra.YYSeiData;
import com.yy.mediaframework.facedetection.PreviewFrameCallback;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.stat.VideoDataStat;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"NewApi"})
public class CameraCaptureFilter extends AbstractYYMediaFilter implements SurfaceTexture.OnFrameAvailableListener, PreviewFrameCallback {
    private long averageDealTime;
    private long feedCurrentTime;
    private long feedFrameCounter;
    private long lastPrintTime;
    private AtomicInteger mCameraFps;
    private byte[] mCameraNV21Data;
    private AtomicBoolean mCameraNV21DataUsed;
    private List<Long> mCaptureAverageDealTimeList;
    private ReentrantLock mCaptureLock;
    private List<Long> mCaptureMaxDealTimeList;
    private List<Long> mCaptureRateList;
    public SurfaceTexture[] mCaptureSurfaceTextures;
    public int[] mCaptureTexturesIds;
    private long mCurrentFrameTimeDeltaTickcountNanos;
    private long mDropCount;
    private List<Long> mDropCountList;
    private int mExpectDataLen;
    VideoLiveFilterContext mFilterContext;
    private int mHeight;
    AtomicBoolean mInited;
    private long mLastTick;
    public float[] mSlaveTransformer;
    public long mTextureCreatedThreadId;
    private int mWidth;
    private long mYuvCaptureYYPtsMillions;
    private long maxDealTime;

    static {
    }

    public CameraCaptureFilter(VideoLiveFilterContext r6) {
        this.mTextureCreatedThreadId = -1;
        this.mInited = new AtomicBoolean(false);
        this.mFilterContext = null;
        this.mCurrentFrameTimeDeltaTickcountNanos = 0;
        this.mSlaveTransformer = new float[16];
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastPrintTime = 0;
        this.mCaptureRateList = new ArrayList();
        this.maxDealTime = 0;
        this.averageDealTime = 0;
        this.mDropCount = 0;
        this.mLastTick = 0;
        this.mDropCountList = new ArrayList();
        this.mCaptureAverageDealTimeList = new ArrayList();
        this.mCaptureMaxDealTimeList = new ArrayList();
        this.mCameraNV21Data = null;
        this.mYuvCaptureYYPtsMillions = 0;
        this.mCameraNV21DataUsed = new AtomicBoolean(true);
        this.mCameraFps = new AtomicInteger(0);
        this.mWidth = 0;
        this.mHeight = 0;
        this.mCaptureLock = new ReentrantLock(true);
        this.mFilterContext = r6;
        YMFLog.info(this, "[CCapture]", "CameraCaptureFilter construct");
    }

    static /* synthetic */ void access$000(CameraCaptureFilter r0) {
        r0.doInit();
    }

    static /* synthetic */ void access$100(CameraCaptureFilter r0) {
        r0.doDeInit();
    }

    static /* synthetic */ void access$200(CameraCaptureFilter r0, SurfaceTexture r1) {
        r0.handleFrameAvailable(r1);
    }

    static /* synthetic */ void access$300(CameraCaptureFilter r0) {
        r0.handleFrameAvaliable();
    }

    private void calculateCameraCaptureFrameRate(long r7) {
        this.feedFrameCounter++;     // Catch: Exception -> L15
        long r0 = System.currentTimeMillis();     // Catch: Exception -> L15
        this.feedCurrentTime = r0;     // Catch: Exception -> L15
        long r2 = this.maxDealTime;     // Catch: Exception -> L15
        if (r2 >= r7) goto L5;
        r2 = r7;
    L5:
        this.maxDealTime = r2;     // Catch: Exception -> L15
        this.averageDealTime += r7;     // Catch: Exception -> L15
        if ((r0 - this.lastPrintTime) < 1000) goto L20;
        this.mCameraFps.set((int) this.feedFrameCounter);     // Catch: Exception -> L15
        this.mCaptureRateList.add(Long.valueOf(this.feedFrameCounter));     // Catch: Exception -> L15
        this.mCaptureAverageDealTimeList.add(Long.valueOf(this.averageDealTime / this.feedFrameCounter));     // Catch: Exception -> L15
        this.mCaptureMaxDealTimeList.add(Long.valueOf(this.maxDealTime));     // Catch: Exception -> L15
        this.mDropCountList.add(Long.valueOf(this.mDropCount));     // Catch: Exception -> L15
        IYMFDeliverCallback r8 = this.mFilterContext.mDeliverCallback;     // Catch: Exception -> L15
        if (r8 == null) goto L10;
        r8.onVideoFrameProcessTime(this.maxDealTime, this.averageDealTime / this.feedFrameCounter);     // Catch: Exception -> L15
    L10:
        VideoDataStat.getInstance().setCameraCaptureFrameRate(this.feedFrameCounter);     // Catch: Exception -> L15
        if (this.mCaptureRateList.size() < 5) goto L13;
        printFrameRate("CameraCapture", this.mCaptureRateList, this.mCaptureAverageDealTimeList, this.mCaptureMaxDealTimeList, this.mDropCountList);     // Catch: Exception -> L15
        this.mCaptureRateList.clear();     // Catch: Exception -> L15
        this.mCaptureMaxDealTimeList.clear();     // Catch: Exception -> L15
        this.mCaptureAverageDealTimeList.clear();     // Catch: Exception -> L15
        this.mDropCountList.clear();     // Catch: Exception -> L15
    L13:
        this.feedFrameCounter = 0;     // Catch: Exception -> L15
        this.lastPrintTime = this.feedCurrentTime;     // Catch: Exception -> L15
        this.maxDealTime = 0;     // Catch: Exception -> L15
        this.averageDealTime = 0;     // Catch: Exception -> L15
        this.mDropCount = 0;     // Catch: Exception -> L15
        return;
    L20:
        return;
    L15:
        e = move-exception;
        YMFLog.error(this, "[CCapture]", "printCameraCaptureFrameRate exception:" + e.toString());
    }

    private boolean checkDataValidataion(byte[] r5, long r6) {
        int r0 = CameraInterface.getInstance().getPreviewFormat();
        int r1 = CameraInterface.getInstance().getCurrentPreviewBufferSize();
        this.mExpectDataLen = r1;
        if (r0 == 17) goto L5;
    L13:
        YMFLog.error(this, "[CCapture]", "checkDataValidataion mImageFormat != NV21 or data length error.");
        return false;
    L5:
        if (r5.length < r1) goto L13;
        if ((r6 - this.mLastTick) >= ((1000.0f / this.mFilterContext.getVideoEncoderConfig().getFrameRate()) - 10.0f)) goto L11;
        this.mDropCount++;
        return false;
    L11:
        this.mLastTick = r6;
        return true;
    }

    private void doDeInit() {
        AtomicBoolean r0 = this.mInited;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == true) goto L9;
        YMFLog.info(this, "[CCapture]", "doDeInit: no Initalized state, so return");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L9:
        YMFLog.info(this, "[CCapture]", "doDeInit begin");     // Catch: Throwable -> L18
        CameraInterface.getInstance().reSetPreviewSurfaceTexture(this.mCaptureSurfaceTextures);     // Catch: Throwable -> L18
        SurfaceTexture[] r1 = this.mCaptureSurfaceTextures;     // Catch: Throwable -> L18
        int r2 = r1.length;     // Catch: Throwable -> L18
        int r4 = 0;
    L10:
        if (r4 >= r2) goto L12;
        r1[r4].release();     // Catch: Throwable -> L18
        r4 = r4 + 1;     // Catch: Throwable -> L18
        goto L10
    L12:
        int[] r3 = this.mCaptureTexturesIds;     // Catch: Throwable -> L18
        if (r3.length <= 0) goto L15;
        GLES20.glDeleteTextures(this.mCaptureSurfaceTextures.length, r3, 0);     // Catch: Throwable -> L18
    L15:
        this.mCameraNV21Data = null;     // Catch: Throwable -> L18
        this.mInited.set(false);     // Catch: Throwable -> L18
        this.mInited.notifyAll();     // Catch: Throwable -> L18
        YMFLog.info(this, "[CCapture]", "doDeInit done");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
    }

    private void doInit() {
        YMFLog.info(this, "[CCapture]", "CameraCaptureFilter doInit begin");
        AtomicBoolean r0 = this.mInited;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L9:
        if (CameraInterface.getInstance().isDualCameraSupported() == false) goto L11;
        this.mCaptureTexturesIds = new int[2];     // Catch: Throwable -> L20
        this.mCaptureSurfaceTextures = new SurfaceTexture[2];     // Catch: Throwable -> L20
    L12:
        int r4 = 0;
        GLES20.glGenTextures(this.mCaptureSurfaceTextures.length, this.mCaptureTexturesIds, 0);     // Catch: Throwable -> L20
    L13:
        int[] r1 = this.mCaptureTexturesIds;     // Catch: Throwable -> L20
        if (r4 >= r1.length) goto L16;
        GLES20.glBindTexture(36197, r1[r4]);     // Catch: Throwable -> L20
        GLES20.glTexParameterf(36197, 10241, 9729.0f);     // Catch: Throwable -> L20
        GLES20.glTexParameterf(36197, 10240, 9729.0f);     // Catch: Throwable -> L20
        GLES20.glTexParameteri(36197, 10242, 33071);     // Catch: Throwable -> L20
        GLES20.glTexParameteri(36197, 10243, 33071);     // Catch: Throwable -> L20
        this.mCaptureSurfaceTextures[r4] = new SurfaceTexture(this.mCaptureTexturesIds[r4]);     // Catch: Throwable -> L20
        this.mCaptureSurfaceTextures[r4].setDefaultBufferSize(this.mFilterContext.getCameraPreviewConfig().getWidth(), this.mFilterContext.getCameraPreviewConfig().getHeight());     // Catch: Throwable -> L20
        YMFLog.info(this, "[CCapture]", "setDefaultBufferSize:" + this.mFilterContext.getCameraPreviewConfig().getWidth() + "*" + this.mFilterContext.getCameraPreviewConfig().getHeight() + " texture:" + this.mCaptureSurfaceTextures[r4]);     // Catch: Throwable -> L20
        this.mCaptureSurfaceTextures[r4].setOnFrameAvailableListener(this);     // Catch: Throwable -> L20
        r4 = r4 + 1;     // Catch: Throwable -> L20
        goto L13
    L16:
        this.mTextureCreatedThreadId = Thread.currentThread().getId();     // Catch: Throwable -> L20
        YMFLiveStatisticManager.getInstance().setGpuDeviceName(GlUtil.getGpuVendor());     // Catch: Throwable -> L20
        this.mCameraNV21Data = null;     // Catch: Throwable -> L20
        this.mInited.set(true);     // Catch: Throwable -> L20
        this.mInited.notifyAll();     // Catch: Throwable -> L20
        this.mYuvCaptureYYPtsMillions = 0;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        YMFLog.info(this, "[CCapture]", "CameraCaptureFilter doInit done");
        return;
    L11:
        this.mCaptureTexturesIds = new int[1];     // Catch: Throwable -> L20
        this.mCaptureSurfaceTextures = new SurfaceTexture[1];     // Catch: Throwable -> L20
        goto L12
    }

    private void handleFrameAvailable(SurfaceTexture r15) {
        long r0 = System.currentTimeMillis();
        if (this.mInited.get() == true) goto L5;
    L55:
        YMFLog.error(this, "[CCapture]", "handleFrameAvailble, not same surfaceTexture or not initialized");
        return;
    L5:
        if (r15.equals(this.mCaptureSurfaceTextures[0]) == false) goto L7;
    L9:
        r15.updateTexImage();
        if (this.mFilterContext.getPictureInPictureFlag() == false) goto L18;
        SurfaceTexture[] r2 = this.mCaptureSurfaceTextures;
        if (r2.length <= 1) goto L18;
        if (r2[1].equals(r15) == false) goto L18;
        r15.getTransformMatrix(this.mSlaveTransformer);
        return;
    L18:
        if (this.mCurrentFrameTimeDeltaTickcountNanos == 0) goto L20;
    L22:
        YYMediaSample r3 = YYMediaSampleAlloc.instance().alloc();
        r3.mWidth = this.mFilterContext.getCameraPreviewConfig().getWidth();
        r3.mHeight = this.mFilterContext.getCameraPreviewConfig().getHeight();
        long r6 = r15.getTimestamp();
        r3.mAndoridPtsNanos = r6;
        long r12 = this.mCurrentFrameTimeDeltaTickcountNanos;
        if (r12 != 0) goto L25;
        long r7 = TimeUtil.getTickCountLong();
    L26:
        r3.mYYPtsMillions = r7;
        r3.mResMode = this.mFilterContext.getCameraPreviewConfig().getResMode();
        r3.mPictureInPictureDisplayInfo = CameraInterface.getInstance().getPictureInPictureDisplayInfo();
        YYSeiData r4 = CameraInterface.getInstance().getYYSeiQueue().poll();
        r3.mYYSeiData = r4;
        if (r4 != null) goto L29;
    L31:
        r3.mImageFormat = 17;
        r3.mCameraFacing = CameraInterface.getInstance().getAndroidCameraFacing();
        if (this.mFilterContext.getCaptureReplaceImageFlag() == false) goto L34;
        r3.mCameraFacing = 0;
    L34:
        r3.mOrginalCameraFacing = CameraInterface.getInstance().getOrginalCameraFacing();
        r3.mOrientation = this.mFilterContext.mAndroidContext.getResources().getConfiguration().orientation;
        r3.mVideoStabilization = this.mFilterContext.getVideoEncoderConfig().videoStabilization;
        r15.getTransformMatrix(r3.mMainTransformer);
        if (this.mFilterContext.getPictureInPictureFlag() == true) goto L37;
        r3.mMasterTextureId = this.mCaptureTexturesIds[0];
        r3.mSlaveTextureId = -1;
        r3.mSlaveTransformer = null;
    L43:
        if (this.mFilterContext.getMirrorFlag() == false) goto L45;
        r3.mIsMirrorEnable = true;
    L47:
        if (this.mFilterContext.getPreviwMirrorFlag() == false) goto L49;
        r3.mIsPreviewMirrorEnable = true;
    L50:
        r3.mTextureTarget = 36197;
        r3.mTextureCreatedThreadId = this.mTextureCreatedThreadId;
        r3.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r3.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r3.mEncoderType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;
        r3.mScreenCropArea = null;
        r3.mImageFormat = 70;
        r3.mEncoderInputMode = Constant.EncoderInputMode.SURFACE;
        r3.mUseGPUBeauty = this.mFilterContext.mHasBeautyProcess;
        YMFLiveStatisticManager.getInstance().beginCalcPureCap2PreProcessLatency();
        YMFLiveStatisticManager.getInstance().setCameraCaptureFrameRate();
        YMFLiveStatisticManager.getInstance().beginCapture2Encode(r3.mYYPtsMillions);
        YMFLiveStatisticManager.getInstance().setVideoPtsMaxDiff(r3.mYYPtsMillions);
        if (YMFStreamSyncSourceManager.getInstance().getAndResetSyncSourceFlag(r3.mYYPtsMillions) == false) goto L53;
        YMFLog.info(this, "[SSRC]", " ssrc :" + r3.mYYPtsMillions + "," + YMFStreamSyncSourceManager.getInstance().mHighStreamFirstSsrc);
    L53:
        deliverToDownStream(r3);
        r3.decRef();
        calculateCameraCaptureFrameRate(System.currentTimeMillis() - r0);
        return;
    L49:
        r3.mIsPreviewMirrorEnable = false;
        goto L50
    L45:
        r3.mIsMirrorEnable = false;
        goto L47
    L37:
        if (r3.mOrginalCameraFacing != r3.mCameraFacing) goto L39;
        int[] r16 = this.mCaptureTexturesIds;
        r3.mMasterTextureId = r16[0];
        int r17 = r16[1];
    L40:
        r3.mSlaveTextureId = r17;
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_DUALCAMERA);
        r3.mSlaveTransformer = this.mSlaveTransformer;
        goto L43
    L39:
        int[] r18 = this.mCaptureTexturesIds;
        r3.mMasterTextureId = r18[1];
        r17 = r18[0];
        goto L40
    L29:
        if (r4.data == null) goto L31;
        CameraInterface.getInstance().getPtsSeiMap().put(Long.valueOf(r3.mYYPtsMillions), r3.mYYSeiData);
        goto L31
    L25:
        r7 = (r6 - r12) / 1000000;
        goto L26
    L20:
        if (r15.getTimestamp() == 0) goto L22;
        this.mCurrentFrameTimeDeltaTickcountNanos = r15.getTimestamp() - (TimeUtil.getTickCountLong() * 1000000);
        YMFLog.info(this, "[CCapture]", "onFrameAvailable timestamp:" + r15.getTimestamp() + " tickcount:" + TimeUtil.getTickCountLong() + " delta:" + this.mCurrentFrameTimeDeltaTickcountNanos);
        goto L22
    L7:
        if (r15.equals(this.mCaptureSurfaceTextures[1]) == true) goto L9;
        goto L9
    }

    private void handleFrameAvaliable() {
        if (this.mInited.get() == true) goto L5;
        return;
    L5:
        if (this.mCameraNV21DataUsed.get() == true) goto L54;
        long r0 = System.currentTimeMillis();
        YYMediaSample r2 = YYMediaSampleAlloc.instance().alloc();
        this.mCaptureLock.lock();
        r2.mDataBytes = this.mCameraNV21Data;
        r2.mIsYUVBuffer = true;
        r2.mMasterTextureId = -1;
        r2.mSlaveTextureId = -1;
        r2.mTextureTarget = -1;
        r2.mScreenCropArea = null;
        VideoLiveFilterContext r6 = this.mFilterContext;
        r2.mUseGPUBeauty = r6.mHasBeautyProcess;
        r2.mIsMirrorEnable = r6.getMirrorFlag();
        r2.mImageFormat = 0;
        r2.mResMode = this.mFilterContext.getCameraPreviewConfig().getResMode();
        r2.mYYPtsMillions = this.mYuvCaptureYYPtsMillions;
        r2.mCameraFacing = CameraInterface.getInstance().getAndroidCameraFacing();
        r2.mOrientation = this.mFilterContext.mAndroidContext.getResources().getConfiguration().orientation;
        r2.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r2.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r2.mEncoderType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;
        r2.mEncoderInputMode = this.mFilterContext.getEncoderInputMode();
        r2.mIsPreviewMirrorEnable = this.mFilterContext.getPreviwMirrorFlag();
        r2.mDataMirror = false;
        YYSeiData r7 = CameraInterface.getInstance().getYYSeiQueue().poll();
        r2.mYYSeiData = r7;
        if (r7 == null) goto L13;
        if (r7.data == null) goto L13;
        CameraInterface.getInstance().getPtsSeiMap().put(Long.valueOf(r2.mYYPtsMillions), r2.mYYSeiData);
    L13:
        if (r2.mCameraFacing != 0) goto L15;
        r2.mIsMirrorEnable = false;
        r2.mIsPreviewMirrorEnable = false;
    L15:
        CameraInterface r8 = CameraInterface.getInstance();
        r2.mWidth = this.mWidth;
        r2.mHeight = this.mHeight;
        int r9 = r8.getRotation();
        r2.mCameraRotate = r9;
        if (r9 != 90) goto L18;
    L21:
        boolean r10 = true;
    L22:
        r2.mSwapWidthHeight = r10;
        if (YMFStreamSyncSourceManager.getInstance().getAndResetSyncSourceFlag(r2.mYYPtsMillions) == false) goto L26;
        YMFLog.info(this, "[SSRC]", " ssrc :" + r2.mYYPtsMillions + "," + YMFStreamSyncSourceManager.getInstance().mHighStreamFirstSsrc);
    L26:
        if (this.mFilterContext.isYuvTextureMode() == false) goto L28;
    L29:
        r2.mCameraNV21DataUsed = this.mCameraNV21DataUsed;
        if (this.mFilterContext.getCaptureReplaceImageFlag() == false) goto L32;
        r2.mCameraFacing = 0;
    L32:
        r2.mOrginalCameraFacing = CameraInterface.getInstance().getOrginalCameraFacing();
        r2.mPictureInPictureDisplayInfo = CameraInterface.getInstance().getPictureInPictureDisplayInfo();
        if (this.mFilterContext.getPictureInPictureFlag() == true) goto L35;
        r2.mMasterTextureId = this.mCaptureTexturesIds[0];
        r2.mSlaveTextureId = -1;
        r2.mSlaveTransformer = null;
    L41:
        if (this.mFilterContext.getMirrorFlag() == false) goto L43;
        r2.mIsMirrorEnable = true;
    L45:
        if (this.mFilterContext.getPreviwMirrorFlag() == false) goto L47;
        r2.mIsPreviewMirrorEnable = true;
    L48:
        YMFLiveStatisticManager.getInstance().beginCalcPureCap2PreProcessLatency();
        YMFLiveStatisticManager.getInstance().beginCapture2Encode(r2.mYYPtsMillions);
        YMFLiveStatisticManager.getInstance().setVideoPtsMaxDiff(r2.mYYPtsMillions);
        this.mCaptureLock.unlock();
        deliverToDownStream(r2);
        r2.decRef();
        if (this.mFilterContext.isYuvTextureMode() == true) goto L51;
        this.mCameraNV21DataUsed.set(true);
    L51:
        YMFLiveStatisticManager.getInstance().setCameraCaptureFrameRate();
        calculateCameraCaptureFrameRate(System.currentTimeMillis() - r0);
        return;
    L47:
        r2.mIsPreviewMirrorEnable = false;
        goto L48
    L43:
        r2.mIsMirrorEnable = false;
        goto L45
    L35:
        if (r2.mOrginalCameraFacing != r2.mCameraFacing) goto L37;
        int[] r4 = this.mCaptureTexturesIds;
        r2.mMasterTextureId = r4[0];
        int r5 = r4[1];
    L38:
        r2.mSlaveTextureId = r5;
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_DUALCAMERA);
        r2.mSlaveTransformer = this.mSlaveTransformer;
        goto L41
    L37:
        int[] r11 = this.mCaptureTexturesIds;
        r2.mMasterTextureId = r11[1];
        r5 = r11[0];
        goto L38
    L28:
        if (this.mFilterContext.isUseYuvCapture() == false) goto L48;
    L18:
        if (r9 == 270) goto L21;
        r10 = false;
        goto L22
    }

    private void printFrameRate(String r5, List<Long> r6, List<Long> r7, List<Long> r8, List<Long> r9) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r1 = " ";
    L6:
        if (r0 >= r6.size()) goto L8;
        r1 = r1 + r6.get(r0) + ":" + r7.get(r0) + ":" + r8.get(r0) + ":" + r9.get(r0) + ", ";
        r0 = r0 + 1;
        goto L6
    L8:
        YMFLog.info(this, "[CCapture]", "handleFrameAvailable feed data frame rate::[" + r1 + "] type:" + r5 + " yuv:" + this.mFilterContext.isUseYuvCapture() + " beauty:" + this.mFilterContext.mHasBeautyProcess + " ViewState:" + this.mFilterContext.mViewState);
    }

    private void requireDealCameraFrame() {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        handleFrameAvaliable();
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass5(this));
    }

    private String transform2String(float[] r5) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append(String.valueOf(r5[r2]));
        r0.append("_");
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doDeInit();
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this));
    }

    public SurfaceTexture[] getCaptureSurfaceTextures() {
        return this.mCaptureSurfaceTextures;
    }

    public int getCurrentCameraFps() {
        return this.mCameraFps.get();
    }

    public void init() {
        YMFLog.info(this, "[CCapture]", "CameraCaptureFilter init begin");
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doInit();
    L6:
        YMFLog.info(this, "[CCapture]", "CameraCaptureFilter init done");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        goto L6
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(final SurfaceTexture r3) {
        if (this.mFilterContext.isUseYuvCapture() == true) goto L11;
        if (this.mFilterContext.isYuvTextureMode() == true) goto L11;
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L9;
        handleFrameAvailable(r3);
        return;
    L9:
        GlManager r0 = this.mFilterContext.getGlManager();
        Runnable r1 = new AnonymousClass3(this, r3);
    L13:
        r0.post(r1);
        return;
    L11:
        if (this.mFilterContext.isYuvTextureMode() == true) goto L16;
        r0 = this.mFilterContext.getGlManager();
        r1 = new AnonymousClass4(this, r3);
        goto L13
    }

    @Override // com.yy.mediaframework.facedetection.PreviewFrameCallback
    public void onPreviewFrameAvailable(int r1, byte[] r2, int r3, int r4, Camera r5, YYSeiData r6) {
        if (this.mFilterContext.isUseYuvCapture() == true) goto L7;
        if (this.mFilterContext.isYuvTextureMode() == true) goto L7;
        return;
    L7:
        if (this.mCameraNV21DataUsed.get() == false) goto L16;
        this.mCaptureLock.lock();
        byte[] r7 = this.mCameraNV21Data;
        if (r7 != null) goto L11;
    L12:
        this.mWidth = r3;
        this.mHeight = r4;
        this.mCameraNV21Data = new byte[((r3 * r4) * ImageFormat.getBitsPerPixel(17)) / 8];
    L13:
        this.mYuvCaptureYYPtsMillions = TimeUtil.getTickCountLong();
        System.arraycopy(r2, 0, this.mCameraNV21Data, 0, r2.length);
        this.mCaptureLock.unlock();
        this.mCameraNV21DataUsed.set(false);
        requireDealCameraFrame();
        return;
    L11:
        if (r7.length == r2.length) goto L13;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }
}
