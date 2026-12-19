package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.YMFStreamSyncSourceManager;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.utils.TimeUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractSurfaceTextureCaptureFilter extends AbstractYYMediaFilter implements SurfaceTexture.OnFrameAvailableListener {
    private long averageDealTime;
    private long feedCurrentTime;
    private long feedFrameCounter;
    private long lastPrintTime;
    private List<Long> mCaptureAverageDealTimeList;
    private List<Long> mCaptureMaxDealTimeList;
    private List<Long> mCaptureRateList;
    public SurfaceTexture mCaptureSurfaceTexture;
    public int mCaptureTextureId;
    protected Context mContext;
    private int mCount;
    VideoLiveFilterContext mFilterContext;
    private HandlerThread mHandlerThread;
    AtomicBoolean mInited;
    private long mLastAndoridPtsNanos;
    private long mLastTimeStamp;
    private long mLastYYPtsMillions;
    private AtomicBoolean mNewFrameArrived;
    private RectF mScreenCropArea;
    private AtomicBoolean mStopFlag;
    public long mTextureCreatedThreadId;
    private int mTimerInterval;
    private Handler mWorkerHandler;
    private long maxDealTime;

    private static class WorkerHandler extends Handler {
        private WeakReference<AbstractSurfaceTextureCaptureFilter> mWeakFilter;

        public WorkerHandler(AbstractSurfaceTextureCaptureFilter r1, Looper r2) {
            super(r2);
            this.mWeakFilter = new WeakReference(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r4 = r3.what;
            AbstractSurfaceTextureCaptureFilter r0 = this.mWeakFilter.get();
            if (r0 != null) goto L6;
            YMFLog.warn(IMediaFilter.TAG, "[SCapture]", "captureFilter is null");
            return;
        L6:
            if (r4 != 0) goto L10;
            AbstractSurfaceTextureCaptureFilter.access$000(r0);
            return;
        }
    }

    public AbstractSurfaceTextureCaptureFilter(VideoLiveFilterContext r6) {
        this.mCaptureTextureId = -1;
        this.mTextureCreatedThreadId = -1;
        this.mInited = new AtomicBoolean(false);
        this.mFilterContext = null;
        this.mLastTimeStamp = 0;
        this.mCount = 0;
        this.mLastAndoridPtsNanos = 0;
        this.mLastYYPtsMillions = 0;
        this.mTimerInterval = 33;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastPrintTime = 0;
        this.mCaptureRateList = new ArrayList();
        this.maxDealTime = 0;
        this.averageDealTime = 0;
        this.mCaptureAverageDealTimeList = new ArrayList();
        this.mCaptureMaxDealTimeList = new ArrayList();
        this.mScreenCropArea = null;
        this.mStopFlag = new AtomicBoolean(true);
        this.mNewFrameArrived = new AtomicBoolean(false);
        YMFLog.info(this, "[SCapture]", "new AbstractSurfaceTextureCaptureFilter...");
        this.mFilterContext = r6;
    }

    static /* synthetic */ void access$000(AbstractSurfaceTextureCaptureFilter r0) {
        r0.handlerScreenCaptureLoop();
    }

    static /* synthetic */ void access$100(AbstractSurfaceTextureCaptureFilter r0, SurfaceTexture r1) {
        r0.handleFrameAvailable(r1);
    }

    private void handleFrameAvailable(SurfaceTexture r11) {
        long r0 = System.currentTimeMillis();
        if (this.mInited.get() == true) goto L5;
    L26:
        YMFLog.error(this, "[SCapture]", "handleFrameAvailble, not same surfaceTexture or not initialized");
        return;
    L5:
        if (r11.equals(this.mCaptureSurfaceTexture) == false) goto L26;
        if (this.mNewFrameArrived.get() == true) goto L10;
        return;
    L10:
        long r2 = TimeUtil.getTickCountLong();
        long r4 = r2 - this.mLastTimeStamp;
        this.mLastTimeStamp = r2;
        r11.updateTexImage();
        YYMediaSample r3 = YYMediaSampleAlloc.instance().alloc();
        if (this.mLastTimeStamp != 0) goto L13;
        r3.mAndoridPtsNanos = r11.getTimestamp();
        r3.mYYPtsMillions = TimeUtil.getTickCountLong();
    L14:
        VideoLiveFilterContext r5 = this.mFilterContext;
        int r6 = r5.mVirtualDisplayWidth;
        r3.mWidth = r6;
        r3.mHeight = r5.mVirtualDisplayHeight;
        this.mLastAndoridPtsNanos = r3.mAndoridPtsNanos;
        this.mLastYYPtsMillions = r3.mYYPtsMillions;
        if (r6 != r5.getScreenRecordConfig().getWidth()) goto L24;
        VideoLiveFilterContext r7 = this.mFilterContext;
        if (r7.mVirtualDisplayHeight != r7.getScreenRecordConfig().getHeight()) goto L24;
        r3.mResMode = this.mFilterContext.getCameraPreviewConfig().getResMode();
        r3.mImageFormat = 17;
        r3.mCameraFacing = 0;
        r3.mOrientation = 0;
        r11.getTransformMatrix(r3.mMainTransformer);
        r3.mMasterTextureId = this.mCaptureTextureId;
        r3.mTextureTarget = 36197;
        r3.mTextureCreatedThreadId = this.mTextureCreatedThreadId;
        r3.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r3.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r3.mEncoderType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;
        r3.mScreenCropArea = this.mScreenCropArea;
        if (YMFStreamSyncSourceManager.getInstance().getAndResetSyncSourceFlag(r3.mYYPtsMillions) == false) goto L22;
        YMFLog.info(this, "[SSRC]", " ssrc :" + r3.mYYPtsMillions + "," + YMFStreamSyncSourceManager.getInstance().mHighStreamFirstSsrc);
    L22:
        deliverToDownStream(r3);
        r3.decRef();
        printScreenRecordFrameRate(System.currentTimeMillis() - r0);
        return;
    L24:
        updateScreenSize();
        return;
    L13:
        r3.mAndoridPtsNanos = this.mLastAndoridPtsNanos + (1000000 * r4);
        r3.mYYPtsMillions = this.mLastYYPtsMillions + r4;
        goto L14
    }

    private void handlerScreenCaptureLoop() {
        if (this.mStopFlag.get() == true) goto L5;
        this.mWorkerHandler.removeMessages(0);
        this.mWorkerHandler.sendEmptyMessageDelayed(0, 1000 / this.mFilterContext.getVideoEncoderConfig().mFrameRate);
    L5:
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this, r0));
        r0.await(1000, TimeUnit.MILLISECONDS);     // Catch: InterruptedException -> L8
        return;
    L8:
        e = move-exception;
        YMFLog.info(this, "[SCapture]", "handlerScreenCaptureLoop:" + e.toString());
    }

    private void printFrameRate(String r5, List<Long> r6, List<Long> r7, List<Long> r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r1 = " ";
    L6:
        if (r0 >= r6.size()) goto L8;
        r1 = r1 + r6.get(r0) + ":" + r7.get(r0) + ":" + r8.get(r0) + ", ";
        r0 = r0 + 1;
        goto L6
    L8:
        YMFLog.info(this, "[SCapture]", "handleFrameAvailable feed data frame rate:[" + r1 + "] tyoe:[" + r5 + "] gpu:" + this.mFilterContext.mHasBeautyProcess);
    }

    private void printScreenRecordFrameRate(long r6) {
        this.feedFrameCounter++;     // Catch: Exception -> L12
        long r0 = System.currentTimeMillis();     // Catch: Exception -> L12
        this.feedCurrentTime = r0;     // Catch: Exception -> L12
        long r2 = this.maxDealTime;     // Catch: Exception -> L12
        if (r2 >= r6) goto L5;
        r2 = r6;
    L5:
        this.maxDealTime = r2;     // Catch: Exception -> L12
        this.averageDealTime += r6;     // Catch: Exception -> L12
        if ((r0 - this.lastPrintTime) < 1000) goto L17;
        this.mCaptureRateList.add(Long.valueOf(this.feedFrameCounter));     // Catch: Exception -> L12
        this.mCaptureAverageDealTimeList.add(Long.valueOf(this.averageDealTime / this.feedFrameCounter));     // Catch: Exception -> L12
        this.mCaptureMaxDealTimeList.add(Long.valueOf(this.maxDealTime));     // Catch: Exception -> L12
        if (this.mCaptureRateList.size() < 5) goto L10;
        printFrameRate("ScreenCapture", this.mCaptureRateList, this.mCaptureAverageDealTimeList, this.mCaptureMaxDealTimeList);     // Catch: Exception -> L12
        this.mCaptureRateList.clear();     // Catch: Exception -> L12
        this.mCaptureMaxDealTimeList.clear();     // Catch: Exception -> L12
        this.mCaptureAverageDealTimeList.clear();     // Catch: Exception -> L12
    L10:
        this.feedFrameCounter = 0;     // Catch: Exception -> L12
        this.lastPrintTime = this.feedCurrentTime;     // Catch: Exception -> L12
        this.maxDealTime = 0;     // Catch: Exception -> L12
        this.averageDealTime = 0;     // Catch: Exception -> L12
        return;
    L17:
        return;
    L12:
        e = move-exception;
        YMFLog.error(this, "[SCapture]", "printScreenRecordFrameRate exception:" + e.toString());
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[SCapture]", "AbstractSurfaceTextureCaptureFilter deInit begin");
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doDeInit();
    L6:
        Handler r1 = this.mWorkerHandler;
        if (r1 == null) goto L9;
        r1.removeCallbacksAndMessages(null);
        this.mWorkerHandler = null;
    L9:
        HandlerThread r2 = this.mHandlerThread;
        if (r2 == null) goto L12;
        r2.getLooper().quit();
        this.mHandlerThread = null;
    L12:
        YMFLog.info(this, "[SCapture]", "AbstractSurfaceTextureCaptureFilter deInit done");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        goto L6
    }

    @TargetApi(16)
    protected void doDeInit() {
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "doDeInit: no Initalized state, so return";
    L5:
        YMFLog.info(this, "[SCapture]", r0);
        return;
    L7:
        YMFLog.info(this, "[SCapture]", "doDeInit begin");
        int r1 = this.mCaptureTextureId;
        if (r1 <= 0) goto L10;
        GLES20.glDeleteTextures(1, new int[]{r1}, 0);
        this.mCaptureTextureId = -1;
    L10:
        SurfaceTexture r2 = this.mCaptureSurfaceTexture;
        if (r2 == null) goto L13;
        r2.detachFromGLContext();
        this.mCaptureSurfaceTexture.release();
        this.mCaptureSurfaceTexture = null;
    L13:
        stopCapture();
        r0 = "doDeInit done";
        goto L5
    }

    @TargetApi(15)
    protected void doInit() {
        YMFLog.info(this, "[SCapture]", "AbstractSurfaceTextureCaptureFilter doInit begin");
        AtomicBoolean r0 = this.mInited;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        int[] r2 = new int[1];     // Catch: Throwable -> L12
        GLES20.glGenTextures(1, r2, 0);     // Catch: Throwable -> L12
        int r3 = r2[0];     // Catch: Throwable -> L12
        this.mCaptureTextureId = r3;     // Catch: Throwable -> L12
        GLES20.glBindTexture(36197, r3);     // Catch: Throwable -> L12
        GLES20.glTexParameterf(36197, 10241, 9729.0f);     // Catch: Throwable -> L12
        GLES20.glTexParameterf(36197, 10240, 9729.0f);     // Catch: Throwable -> L12
        GLES20.glTexParameteri(36197, 10242, 33071);     // Catch: Throwable -> L12
        GLES20.glTexParameteri(36197, 10243, 33071);     // Catch: Throwable -> L12
        this.mCaptureSurfaceTexture = new SurfaceTexture(this.mCaptureTextureId);     // Catch: Throwable -> L12
        VideoLiveFilterContext r4 = this.mFilterContext;     // Catch: Throwable -> L12
        r4.mVirtualDisplayWidth = r4.getScreenRecordConfig().getWidth();     // Catch: Throwable -> L12
        VideoLiveFilterContext r5 = this.mFilterContext;     // Catch: Throwable -> L12
        r5.mVirtualDisplayHeight = r5.getScreenRecordConfig().getHeight();     // Catch: Throwable -> L12
        SurfaceTexture r6 = this.mCaptureSurfaceTexture;     // Catch: Throwable -> L12
        VideoLiveFilterContext r7 = this.mFilterContext;     // Catch: Throwable -> L12
        r6.setDefaultBufferSize(r7.mVirtualDisplayWidth, r7.mVirtualDisplayHeight);     // Catch: Throwable -> L12
        this.mCaptureSurfaceTexture.setOnFrameAvailableListener(this);     // Catch: Throwable -> L12
        this.mTextureCreatedThreadId = Thread.currentThread().getId();     // Catch: Throwable -> L12
        YMFLog.info(this, "[SCapture]", "screenRecord fps:" + this.mFilterContext.getVideoEncoderConfig().mFrameRate);     // Catch: Throwable -> L12
        this.mTimerInterval = 1000 / this.mFilterContext.getVideoEncoderConfig().mFrameRate;     // Catch: Throwable -> L12
        b r8 = new b("YY_yyvideolib_Screen_Thread", "\u200bcom.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter", "com.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter#doInit");     // Catch: Throwable -> L12
        this.mHandlerThread = r8;     // Catch: Throwable -> L12
        f.h(r8, "\u200bcom.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter").start();     // Catch: Throwable -> L12
        this.mWorkerHandler = new WorkerHandler(this, this.mHandlerThread.getLooper());     // Catch: Throwable -> L12
        this.mInited.set(true);     // Catch: Throwable -> L12
        this.mInited.notifyAll();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        YMFLog.info(this, "[SCapture]", "AbstractSurfaceTextureCaptureFilter doInit done, surface texture width:" + this.mFilterContext.mVirtualDisplayWidth + " height:" + this.mFilterContext.mVirtualDisplayHeight);
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mCaptureSurfaceTexture;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r2) {
        this.mNewFrameArrived.set(true);
    }

    public void setScreenCropArea(RectF r3) {
        YMFLog.info(this, "[SCapture]", "setScreenCropArea, rectF:" + r3);
        this.mScreenCropArea = r3;
    }

    public void startCapture() {
        YMFLog.info(this, "[SCapture]", "startCapture...");
        if (this.mStopFlag.get() == true) goto L5;
        return;
    L5:
        this.mStopFlag.set(false);
        if (this.mStopFlag.get() == true) goto L11;
        Handler r0 = this.mWorkerHandler;
        if (r0 == null) goto L12;
        r0.sendEmptyMessageDelayed(0, 1000 / this.mFilterContext.getVideoEncoderConfig().mFrameRate);
        return;
    L12:
        return;
    }

    public void stopCapture() {
        YMFLog.info(this, "[SCapture]", "stopCapture...");
        this.mStopFlag.set(true);
        Handler r0 = this.mWorkerHandler;
        if (r0 == null) goto L6;
        r0.removeCallbacksAndMessages(null);
        return;
    }

    public void updateScreenSize() {
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter updateScreenSize begin");
        this.mCaptureSurfaceTexture.setOnFrameAvailableListener(null);
        this.mNewFrameArrived.set(false);
        int r1 = this.mCaptureTextureId;
        if (r1 <= 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r1}, 0);
        this.mCaptureTextureId = -1;
    L5:
        SurfaceTexture r2 = this.mCaptureSurfaceTexture;
        if (r2 == null) goto L8;
        r2.detachFromGLContext();
        this.mCaptureSurfaceTexture.release();
        this.mCaptureSurfaceTexture = null;
    L8:
        int[] r3 = new int[1];
        GLES20.glGenTextures(1, r3, 0);
        int r4 = r3[0];
        this.mCaptureTextureId = r4;
        GLES20.glBindTexture(36197, r4);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        this.mCaptureSurfaceTexture = new SurfaceTexture(this.mCaptureTextureId);
        VideoLiveFilterContext r5 = this.mFilterContext;
        r5.mVirtualDisplayWidth = r5.getScreenRecordConfig().getWidth();
        VideoLiveFilterContext r6 = this.mFilterContext;
        r6.mVirtualDisplayHeight = r6.getScreenRecordConfig().getHeight();
        SurfaceTexture r7 = this.mCaptureSurfaceTexture;
        VideoLiveFilterContext r8 = this.mFilterContext;
        r7.setDefaultBufferSize(r8.mVirtualDisplayWidth, r8.mVirtualDisplayHeight);
        this.mCaptureSurfaceTexture.setOnFrameAvailableListener(this);
        this.mNewFrameArrived.set(false);
        YMFLog.info(this, "[SCapture]", "updateScreenSize surface texture width:" + this.mFilterContext.mVirtualDisplayWidth + " height:" + this.mFilterContext.mVirtualDisplayHeight);
    }
}
