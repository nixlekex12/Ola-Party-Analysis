package com.ycloud.mediafilters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import com.ycloud.api.videorecord.CameraDataUtils;
import com.ycloud.toolbox.camera.core.g;
import com.ycloud.toolbox.camera.core.i;
import com.ycloud.toolbox.gles.render.f;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.statistics.b;
import com.ycloud.toolbox.yuv.a;
import com.ycloud.ymrmodel.YYMediaSample;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public class CameraCaptureFilter extends AbstractYYMediaFilter implements SurfaceTexture.OnFrameAvailableListener, i {
    private WeakReference<AudioCaptureFilter> mAudioCaptureFilterRef;
    private CameraDataUtils.CameraFacing mCameraFacing;
    private long mCameraFrameCntInFPSLog;
    private final Object mCameraInfoLock;
    private g mCameraInfoX;
    public SurfaceTexture mCaptureSurfaceTexture;
    public h mCaptureTexture;
    private Context mContext;
    private long mCurrentFrameTimeDeltaTickcountNanos;
    private AtomicBoolean mEncodeEnable;
    private AtomicInteger mEventCounter;
    private MediaFilterContext mFilterContext;
    private long mFirstFrameBegin;
    private e mFrameBuffer;
    private long mFrameCnt;
    private long mGLFrameCntInFPSLog;
    private long mGLFrameNanoTimeStartFPSLog;
    public long mGLRenderThreadId;
    private boolean mHasFirstFrame;
    private AtomicBoolean mInited;
    private AtomicBoolean mIsFirstEncodedFrame;
    private boolean mLastFrameDeliverToEncoded;
    private long mLastFrameDeliverToEncodedPtsMs;
    private long mLogTime;
    private f mNV12Renderer;
    private long mRecordStartTime;
    private long mSampleDebugLogTime;
    public long mTextureCreatedThreadId;

    public CameraCaptureFilter(Context r8, MediaFilterContext r9) {
        this.mCameraInfoLock = new Object();
        this.mCaptureTexture = null;
        this.mCaptureSurfaceTexture = null;
        this.mTextureCreatedThreadId = -1;
        this.mGLRenderThreadId = -1;
        this.mInited = new AtomicBoolean(false);
        this.mFilterContext = null;
        this.mCurrentFrameTimeDeltaTickcountNanos = 0;
        this.mRecordStartTime = 0;
        this.mIsFirstEncodedFrame = new AtomicBoolean(false);
        this.mEncodeEnable = new AtomicBoolean(false);
        this.mFrameBuffer = null;
        this.mContext = null;
        this.mNV12Renderer = null;
        this.mEventCounter = new AtomicInteger(0);
        this.mHasFirstFrame = false;
        this.mLastFrameDeliverToEncoded = false;
        this.mFirstFrameBegin = 0;
        this.mFrameCnt = 0;
        this.mLastFrameDeliverToEncodedPtsMs = -1;
        this.mLogTime = 0;
        this.mSampleDebugLogTime = 0;
        this.mGLFrameNanoTimeStartFPSLog = 0;
        this.mGLFrameCntInFPSLog = 0;
        this.mCameraFrameCntInFPSLog = 0;
        this.mCameraFacing = CameraDataUtils.CameraFacing.FacingUnknown;
        this.mCameraInfoX = null;
        this.mAudioCaptureFilterRef = new WeakReference(null);
        this.mContext = r8.getApplicationContext();
        this.mFilterContext = r9;
        c.l(IMediaFilter.TAG, "[Capture][procedure] CameraCaptureFilter ctor");
    }

    static /* synthetic */ void access$000(CameraCaptureFilter r0) {
        r0.doInit();
    }

    static /* synthetic */ void access$100(CameraCaptureFilter r0) {
        r0.doDeInit();
    }

    static /* synthetic */ void access$200(CameraCaptureFilter r0, g r1) {
        r0.initCameraInfo(r1);
    }

    static /* synthetic */ void access$300(CameraCaptureFilter r0, SurfaceTexture r1) {
        r0.handleFrameAvailble(r1);
    }

    private void doDeInit() {
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[Capture][procedure] doDeInit: no Initalized state, so return";
    L5:
        c.j(this, r0);
        return;
    L7:
        c.j(this, "[Capture]sample.mTextureId log : CameraCaptureFilter [procedure] doDeInit begin");
        h r1 = this.mCaptureTexture;
        if (r1 == null) goto L23;
        r1.d();
        this.mCaptureTexture = null;
    L23:
        SurfaceTexture r2 = this.mCaptureSurfaceTexture;     // Catch: RuntimeException -> L14
        if (r2 == null) goto L16;
        r2.detachFromGLContext();     // Catch: RuntimeException -> L14
        this.mCaptureSurfaceTexture.release();     // Catch: RuntimeException -> L14
        this.mCaptureSurfaceTexture = null;     // Catch: RuntimeException -> L14
    L16:
        f r3 = this.mNV12Renderer;
        if (r3 == null) goto L19;
        r3.a();
        this.mNV12Renderer = null;
    L19:
        e r4 = this.mFrameBuffer;
        if (r4 == null) goto L22;
        r4.d();
        this.mFrameBuffer = null;
    L22:
        r0 = "[Capture][procedure] doDeInit end";
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    private void doInit() {
        String r0 = IMediaFilter.TAG;
        c.l(r0, "[Capture][procedure] CameraCaptureFilter.doInit begin");
        AtomicBoolean r1 = this.mInited;
        monitor-enter(r1);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == false) goto L8;
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L8:
        this.mCaptureTexture = new h(true);     // Catch: Throwable -> L12
        this.mCaptureSurfaceTexture = new SurfaceTexture(this.mCaptureTexture.f());     // Catch: Throwable -> L12
        this.mTextureCreatedThreadId = Thread.currentThread().getId();     // Catch: Throwable -> L12
        this.mInited.set(true);     // Catch: Throwable -> L12
        this.mInited.notifyAll();     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        c.l(r0, "[Capture][procedure] CameraCaptureFilter.doInit end");
    }

    private void handleFrameAvailble(SurfaceTexture r5) {
        processFrame(r5);
        if (this.mHasFirstFrame == true) goto L5;
        b.b().c(2, System.currentTimeMillis());
        c.j(this, "camera render texture first frame cost:" + (System.currentTimeMillis() - this.mFirstFrameBegin));
        this.mHasFirstFrame = true;
    L5:
        CameraDataUtils.CameraFacing r6 = this.mCameraFacing;
        if (r6 != CameraDataUtils.CameraFacing.FacingUnknown) goto L8;
    L10:
        this.mCameraFacing = this.mCameraInfoX.a;
        return;
    L8:
        if (r6 == this.mCameraInfoX.a) goto L10;
        b.b().c(3, System.currentTimeMillis());
        goto L10
    }

    private void initCameraInfo(g r4) {
        Object r0 = this.mCameraInfoLock;
        monitor-enter(r0);
        this.mCameraInfoX = new g(r4);     // Catch: Throwable -> L11
        if (r4.a == CameraDataUtils.CameraFacing.FacingUnknown) goto L8;
        com.ycloud.toolbox.camera.b.g().p(this);     // Catch: Throwable -> L11
        String r5 = "[Preprocess][face] handleSetPreviewCallback success, cameraFacing=" + r4.a;     // Catch: Throwable -> L11
    L7:
        c.j(this, r5);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r5 = "[Preprocess][face] handleSetPreviewCallback fail, camera is not open!!!";
    L11:
        th = move-exception;
        throw th;
    }

    private void logSample(YYMediaSample r11, long r12) {
        long r0 = this.mFrameCnt + 1;
        this.mFrameCnt = r0;
        boolean r2 = r11.mDeliverToEncoder;
        if (r2 == false) goto L6;
        this.mLastFrameDeliverToEncodedPtsMs = r11.mAndoridPtsNanos / 1000000;
    L6:
        if ((r0 % 300) != 0) goto L8;
    L12:
        c.l(IMediaFilter.TAG, "[PtsSync]nowNs:" + r12 + ", , recordStartTimeNs:" + this.mRecordStartTime + ", PtsMs:" + (r11.mAndoridPtsNanos / 1000000) + ", deliveredToEncoder:" + r11.mDeliverToEncoder + ", LastEncodePtsMs:" + this.mLastFrameDeliverToEncodedPtsMs + ", mFrameCnt:" + this.mFrameCnt);
    L13:
        this.mLastFrameDeliverToEncoded = r11.mDeliverToEncoder;
        return;
    L8:
        if ((r0 % 30) != 0) goto L11;
        if (r2 == true) goto L12;
    L11:
        if (this.mLastFrameDeliverToEncoded == r2) goto L13;
        goto L12
    }

    private void processFrame(SurfaceTexture r15) {
    L65:
        e = move-exception;
        e.printStackTrace();
        this.mEventCounter.getAndDecrement();
        return;
    L3:
        if (this.mInited.get() == false) goto L62;
        if (r15 != null) goto L6;
    L8:
        d.a("camera processFrame()");     // Catch: Exception -> L65
        if (r15 == null) goto L19;
        if (this.mCurrentFrameTimeDeltaTickcountNanos == 0) goto L13;
    L17:
        r15.updateTexImage();     // Catch: Exception -> L65
    L32:
        YYMediaSample r6 = this.mFilterContext.getSampleAllocator().alloc();     // Catch: Exception -> L65
        long r7 = System.currentTimeMillis();     // Catch: Exception -> L65
        if ((r7 - this.mSampleDebugLogTime) < 10000) goto L35;
        r6.mDebugLog = true;     // Catch: Exception -> L65
        this.mSampleDebugLogTime = r7;     // Catch: Exception -> L65
    L35:
        g r8 = this.mCameraInfoX;     // Catch: Exception -> L65
        r6.mWidth = r8.d;     // Catch: Exception -> L65
        r6.mHeight = r8.e;     // Catch: Exception -> L65
        long r9 = System.nanoTime();     // Catch: Exception -> L65
        this.mGLFrameCntInFPSLog++;     // Catch: Exception -> L65
        r6.mDeliverToEncoder = this.mEncodeEnable.get();     // Catch: Exception -> L65
        if (this.mIsFirstEncodedFrame.get() == false) goto L38;
        this.mRecordStartTime = r9;     // Catch: Exception -> L65
        this.mIsFirstEncodedFrame.set(false);     // Catch: Exception -> L65
    L38:
        r6.mAndoridPtsNanos = r9 - this.mRecordStartTime;     // Catch: Exception -> L65
        logSample(r6, r9);     // Catch: Exception -> L65
        long r10 = this.mCurrentFrameTimeDeltaTickcountNanos;     // Catch: Exception -> L65
        if (r10 != 0) goto L41;
        long r0 = com.ycloud.toolbox.sys.e.b();     // Catch: Exception -> L65
    L42:
        r6.mYYPtsMillions = r0;     // Catch: Exception -> L65
        r6.mResMode = this.mCameraInfoX.n;     // Catch: Exception -> L65
        r6.mThunderboltMillions = com.ycloud.toolbox.sys.e.b();     // Catch: Exception -> L65
        r6.mImageFormat = 17;     // Catch: Exception -> L65
        g r1 = this.mCameraInfoX;     // Catch: Exception -> L65
        if (r1.a != CameraDataUtils.CameraFacing.FacingFront) goto L45;
        boolean r2 = true;
    L46:
        r6.mCameraFacingFront = r2;     // Catch: Exception -> L65
        r6.mDisplayRotation = r1.k;     // Catch: Exception -> L65
        r6.mVideoStabilization = this.mFilterContext.getVideoEncoderConfig().videoStabilization;     // Catch: Exception -> L65
        if (r15 == null) goto L56;
        r15.getTransformMatrix(r6.mTransform);     // Catch: Exception -> L65
        r6.mTextureId = this.mCaptureTexture.f();     // Catch: Exception -> L65
        if (r6.mDebugLog == false) goto L54;
        float r16 = 0.0f;
        long r3 = this.mGLFrameNanoTimeStartFPSLog;     // Catch: Exception -> L65
        if (r9 == r3) goto L53;
        r16 = this.mGLFrameCntInFPSLog / ((r9 - r3) / 1.0E9f);     // Catch: Exception -> L65
    L53:
        this.mGLFrameCntInFPSLog = 0;     // Catch: Exception -> L65
        this.mGLFrameNanoTimeStartFPSLog = r9;     // Catch: Exception -> L65
        c.l(IMediaFilter.TAG, "sample.mTextureId log : CameraCaptureFilter mTextureId = " + r6.mTextureId + " sample.mWidth = " + r6.mWidth + " sample.mHeight = " + r6.mHeight + " fps = " + r16);     // Catch: Exception -> L65
    L54:
        r6.mTextureTarget = 36197;     // Catch: Exception -> L65
        long r4 = this.mTextureCreatedThreadId;     // Catch: Exception -> L65
    L55:
        r6.mTextureCreatedThreadId = r4;     // Catch: Exception -> L65
        r6.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();     // Catch: Exception -> L65
        r6.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();     // Catch: Exception -> L65
        r6.mEncoderType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;     // Catch: Exception -> L65
        r6.mCameraCapture = true;     // Catch: Exception -> L65
        r6.mEffectFiltersTimestamp = new HashMap();     // Catch: Exception -> L65
        AudioCaptureFilter r17 = this.mAudioCaptureFilterRef.get();     // Catch: Exception -> L65
        if (r17 == null) goto L60;
        r6.mRecordAudioVolume = r17.getRecordAudioVolume();     // Catch: Exception -> L65
    L61:
        deliverToDownStream(r6);     // Catch: Exception -> L65
        r6.decRef();     // Catch: Exception -> L65
    L63:
        this.mEventCounter.getAndDecrement();     // Catch: Exception -> L65
        return;
    L60:
        r6.mRecordAudioVolume = 0;     // Catch: Exception -> L65
        goto L61
    L56:
        r6.mTextureId = this.mFrameBuffer.g();     // Catch: Exception -> L65
        r6.mTextureTarget = 3553;     // Catch: Exception -> L65
        r4 = this.mGLRenderThreadId;     // Catch: Exception -> L65
        goto L55
    L45:
        r2 = false;
        goto L46
    L41:
        r0 = (r6.mAndoridPtsNanos - r10) / 1000000;     // Catch: Exception -> L65
        goto L42
    L13:
        if (r15.getTimestamp() == 0) goto L17;
        long r11 = r15.getTimestamp();     // Catch: Exception -> L65
        long r12 = com.ycloud.toolbox.sys.e.b();     // Catch: Exception -> L65
        Long.signum(r12);
        this.mCurrentFrameTimeDeltaTickcountNanos = r11 - (r12 * 1000000);     // Catch: Exception -> L65
        c.j(this, "[Capture]onFrameAvailable timestamp " + r15.getTimestamp() + " tickcount " + com.ycloud.toolbox.sys.e.b() + " delta " + this.mCurrentFrameTimeDeltaTickcountNanos);     // Catch: Exception -> L65
        goto L17
    L19:
        if (this.mGLRenderThreadId != (-1)) goto L22;
        this.mGLRenderThreadId = Thread.currentThread().getId();     // Catch: Exception -> L65
    L22:
        if (this.mFrameBuffer != null) goto L25;
        g r13 = this.mCameraInfoX;     // Catch: Exception -> L65
        this.mFrameBuffer = new e(r13.e, r13.d);     // Catch: Exception -> L65
    L25:
        if (this.mNV12Renderer != null) goto L28;
        f r14 = new f();     // Catch: Exception -> L65
        this.mNV12Renderer = r14;     // Catch: Exception -> L65
        r14.v(0, a.a);     // Catch: Exception -> L65
    L28:
        if (this.mCameraInfoX.a != CameraDataUtils.CameraFacing.FacingBack) goto L30;
        this.mNV12Renderer.i(true);     // Catch: Exception -> L65
    L31:
        this.mNV12Renderer.l(this.mCameraInfoX.l);     // Catch: Exception -> L65
        this.mFrameBuffer.a();     // Catch: Exception -> L65
        com.ycloud.facedetection.a r18 = com.ycloud.facedetection.a.m(this.mContext);     // Catch: Exception -> L65
        g r19 = this.mCameraInfoX;     // Catch: Exception -> L65
        r18.h(r19.d, r19.e, this.mNV12Renderer);     // Catch: Exception -> L65
        this.mFrameBuffer.l();     // Catch: Exception -> L65
        goto L32
    L30:
        this.mNV12Renderer.i(false);     // Catch: Exception -> L65
        goto L31
    L6:
        if (r15.equals(this.mCaptureSurfaceTexture) == true) goto L8;
    L62:
        c.e(this, "[Capture][tracer] handleFrameAvailble, not same surfaceTexture or not initialized");     // Catch: Exception -> L65
        goto L63
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        doDeInit();
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this));
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.mCaptureSurfaceTexture;
    }

    public void init() {
        String r0 = IMediaFilter.TAG;
        c.l(r0, "[Capture][procedure] CameraCaptureFilter.init begin");
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        doInit();
    L6:
        c.l(r0, "[Capture][procedure] CameraCaptureFilter.init end");
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this));
        goto L6
    }

    @Override // com.ycloud.toolbox.camera.core.i
    public void onCameraData(byte[] r12, CameraDataUtils.CameraDataFormat r13) {
        this.mCameraFrameCntInFPSLog++;
        long r0 = this.mLogTime;
        long r1 = System.currentTimeMillis();
        if (r0 != 0) goto L5;
    L4:
        this.mLogTime = r1;
    L8:
        com.ycloud.facedetection.a.m(this.mContext).e(r12, r13);
        if (this.mEventCounter.get() < 3) goto L11;
        return;
    L11:
        this.mEventCounter.getAndIncrement();
        if (this.mHasFirstFrame == true) goto L14;
        this.mFirstFrameBegin = System.currentTimeMillis();
    L14:
        this.mFilterContext.getGLManager().post(new AnonymousClass4(this));
        return;
    L5:
        long r4 = this.mLogTime;
        if ((r1 - r4) < 10000) goto L8;
        float r6 = this.mCameraFrameCntInFPSLog / ((r1 - r4) / 1000.0f);
        this.mCameraFrameCntInFPSLog = 0;
        c.l(IMediaFilter.TAG, "onCameraData width:" + this.mCameraInfoX.d + "height:" + this.mCameraInfoX.e + " fps = " + r6);
        goto L4
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r1) {
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }

    public void setAudioCaptureFilterRef(AudioCaptureFilter r2) {
        this.mAudioCaptureFilterRef = new WeakReference(r2);
    }

    public void setCameraInfo(final g r3) {
        if (this.mFilterContext.getGLManager().checkSameThread() == false) goto L5;
        initCameraInfo(r3);
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this, r3));
    }

    public void setEncodeEnable(boolean r4) {
        c.l(IMediaFilter.TAG, "setEncodeEnable:" + r4);
        this.mEncodeEnable.set(r4);
        this.mRecordStartTime = System.nanoTime();
        this.mIsFirstEncodedFrame.set(r4);
    }
}
