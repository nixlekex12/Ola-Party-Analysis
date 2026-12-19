package com.ycloud.mediafilters;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.common.g;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediacodec.videocodec.X264SoftEncoder;
import com.ycloud.toolbox.gles.reader.b;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.sys.e;
import com.ycloud.ymrmodel.ImageBufferPool;
import com.ycloud.ymrmodel.JVideoEncodedData;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.f;
import com.yy.hiyo.aab.aop.a;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"NewApi"})
public class X264SoftEncoderFilter extends AbstractEncoderFilter implements Runnable {
    private static String mEncoderNameCurrent = "X264Soft";
    private long encodeTime;
    private AtomicInteger mBitRateReqInKbps;
    private int mCameraFacing;
    private String mConfigStr;
    private long mDecodeBreakCnt;
    private int mDiscardCnt;
    private long mEncodeCnt;
    private long mEncodeCost;
    private int mEncodeHeight;
    private Thread mEncodeThread;
    private int mEncodeWidth;
    private X264SoftEncoder mEncoder;
    private MediaFilterContext mFilterContext;
    private GlCliper mGLCliper;
    private b mGlImageReader;
    private long mGlReadCnt;
    private long mGlReadCost;
    private volatile EncoderHandler mHandler;
    private boolean mIFrameMode;
    private long mIdleTime;
    private boolean mInputEndOfStream;
    private int mInputFrameCnt;
    private long mLastDecodeTimeStamp;
    private long mLastInputPts;
    private final String mLowDelayConfigStr;
    private long mMuxCost;
    private String mNoBFrameConfigStr;
    private boolean mReady;
    private Object mReadyFence;
    private boolean mRecordMode;
    private boolean mRunning;
    private long mStartedTimeMs;
    private boolean mStoped;
    private AtomicInteger mSyncFrameCnt;
    private ImageBufferPool mYUVImagePool;
    private YUVInputBufferQueue mYuvImageQueue;
    private long readPixelTime;

    private static class EncoderHandler extends Handler {
        private WeakReference<X264SoftEncoderFilter> mWeakEncoder;

        EncoderHandler(X264SoftEncoderFilter r2) {
            this.mWeakEncoder = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            int r5 = r4.what;
            X264SoftEncoderFilter r0 = this.mWeakEncoder.get();
            if (r0 != null) goto L7;
            c.v(this, "EncoderHandler.handleMessage: encoder is null");
            return;
        L7:
            if (r5 != 1) goto L9;
            X264SoftEncoderFilter.access$000(r0);
            return;
        L9:
            if (r5 != 2) goto L17;
            if (X264SoftEncoderFilter.access$100(r0) == null) goto L14;
            c.j(this, "[x264] YuvImageQueue offer wait total timeMs: " + X264SoftEncoderFilter.access$200(r0).getWaitTimeMs());
            X264SoftEncoder.destroyEncoder(X264SoftEncoderFilter.access$100(r0));
            X264SoftEncoderFilter.access$102(r0, null);
        L14:
            if (Looper.myLooper() == null) goto L20;
            Looper.myLooper().quit();
            return;
        L20:
            return;
        L17:
            throw new RuntimeException("Unhandled msg what=" + r5);
        }
    }

    public static class YUVInputBufferQueue {
        private AtomicInteger mBufferCnt;
        private Object mLock;
        private int mMaxBufferCnt;
        private int mMinBufferCnt;
        ConcurrentLinkedQueue<com.ycloud.toolbox.yuv.b> mSampleBufferQueue;
        private long mWaitTimeMs;

        public YUVInputBufferQueue(int r3, int r4) {
            this.mSampleBufferQueue = new ConcurrentLinkedQueue();
            this.mLock = new Object();
            this.mBufferCnt = new AtomicInteger(0);
            this.mWaitTimeMs = 0;
            this.mMinBufferCnt = r3;
            this.mMaxBufferCnt = r4;
        }

        public long getWaitTimeMs() {
            return this.mWaitTimeMs;
        }

        public void offer(com.ycloud.toolbox.yuv.b r6, long r7) throws InterruptedException {
            if (this.mBufferCnt.get() <= this.mMaxBufferCnt) goto L14;
            Object r0 = this.mLock;
            monitor-enter(r0);
        L11:
            th = move-exception;
            throw th;
        L7:
            if (this.mBufferCnt.get() <= this.mMaxBufferCnt) goto L9;
            long r1 = System.currentTimeMillis();     // Catch: Throwable -> L11
            this.mLock.wait(r7);     // Catch: Throwable -> L11
            this.mWaitTimeMs += System.currentTimeMillis() - r1;     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
        L14:
            this.mSampleBufferQueue.offer(r6);
            this.mBufferCnt.getAndAdd(1);
        }

        public com.ycloud.toolbox.yuv.b poll() {
            com.ycloud.toolbox.yuv.b r0 = this.mSampleBufferQueue.poll();
            if (r0 != null) goto L5;
        L16:
            return r0;
        L5:
            if (this.mBufferCnt.decrementAndGet() != this.mMinBufferCnt) goto L16;
            Object r1 = this.mLock;
            monitor-enter(r1);
        L13:
            th = move-exception;
            throw th;
        L9:
            if (this.mBufferCnt.get() != this.mMinBufferCnt) goto L11;
            this.mLock.notifyAll();     // Catch: Throwable -> L13
        L11:
            monitor-exit(r1);     // Catch: Throwable -> L13
            goto L16
        }

        public int size() {
            return this.mBufferCnt.get();
        }
    }

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        JVideoEncodedData.nativeClassInit();     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.e(IMediaFilter.TAG, "LoadLibrary failed, UnsatisfiedLinkError " + e.getMessage());
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        g.e(true);
        return;
    }

    public X264SoftEncoderFilter(MediaFilterContext r6, boolean r7) {
        this.mLowDelayConfigStr = "preset=yy:keyint=72:min-keyint=72:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=2:subme=3:me=dia:analyse=i4x4,i8x8,p8x8,b8x8:direct=spatial:weightp=0:weightb=0:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=0:";
        this.mBitRateReqInKbps = new AtomicInteger(0);
        this.mConfigStr = "preset=yyveryfast:bframes=3:b-pyramid=none:threads=0:sliced-threads=0:rc-lookahead=0:sync-lookahead=1:mbtree=0:force-cfr=0:chroma_me=0:psy=0:b-adapt=0:keyint=120:min-keyint=90:subme=1:weightp=0:weightb=0:aq-mode=0:";
        this.mNoBFrameConfigStr = "preset=yyveryfast:bframes=0:b-pyramid=none:threads=0:sliced-threads=0:rc-lookahead=0:sync-lookahead=1:mbtree=0:force-cfr=0:chroma_me=0:psy=0:b-adapt=0:keyint=120:min-keyint=90:subme=1:weightp=0:weightb=0:8x8dct=0:aq-mode=0:";
        this.mYUVImagePool = null;
        this.mYuvImageQueue = null;
        this.mEncoder = null;
        this.mEncodeWidth = 0;
        this.mEncodeHeight = 0;
        this.mReadyFence = new Object();
        this.mRunning = false;
        this.mGlImageReader = null;
        this.mGLCliper = null;
        this.mFilterContext = null;
        this.encodeTime = 0;
        this.readPixelTime = 0;
        this.mStartedTimeMs = 0;
        this.mSyncFrameCnt = new AtomicInteger(0);
        this.mCameraFacing = -1;
        this.mIFrameMode = true;
        this.mStoped = false;
        this.mDiscardCnt = 0;
        this.mGlReadCost = 0;
        this.mGlReadCnt = 0;
        this.mEncodeCost = 0;
        this.mEncodeCnt = 0;
        this.mMuxCost = 0;
        this.mInputFrameCnt = 0;
        this.mInputEndOfStream = false;
        this.mIdleTime = 0;
        this.mLastDecodeTimeStamp = 0;
        this.mDecodeBreakCnt = 0;
        this.mEncodeThread = null;
        this.mLastInputPts = -1;
        this.mFilterContext = r6;
        this.mRecordMode = r7;
        c.j(this, "[Encoder]X264SoftEncoderFilter constructor!!");
    }

    static /* synthetic */ void access$000(X264SoftEncoderFilter r0) {
        r0.handleFrameAvailable();
    }

    static /* synthetic */ X264SoftEncoder access$100(X264SoftEncoderFilter r0) {
        return r0.mEncoder;
    }

    static /* synthetic */ X264SoftEncoder access$102(X264SoftEncoderFilter r0, X264SoftEncoder r1) {
        r0.mEncoder = r1;
        return r1;
    }

    static /* synthetic */ YUVInputBufferQueue access$200(X264SoftEncoderFilter r0) {
        return r0.mYuvImageQueue;
    }

    private void deliverEndOfStream() {
        c.j(this, "[Encoder]X264 deliver end of stream to next filter");
        YYMediaSample r0 = this.mFilterContext.getSampleAllocator().alloc();
        r0.mSampleType = SampleType.VIDEO;
        r0.mEndOfStream = true;
        r0.mEncoderType = VideoEncoderType.SOFT_ENCODER_X264;
        deliverToDownStream(r0);
        r0.decRef();
    }

    public static String getEncoderName() {
        return mEncoderNameCurrent;
    }

    private void handleEndOfStream() {
        long r0 = System.currentTimeMillis();
        c.j(this, "[x264] flush begin");
        JVideoEncodedData[] r2 = this.mEncoder.flush();
        c.j(this, "[x264] flush end");
        this.mFilterContext.getMediaStats().j();
        if (r2 == null) goto L5;
        this.mFilterContext.getMediaStats().k(r2.length);
    L5:
        this.mEncodeCost += System.currentTimeMillis() - r0;
        this.mFilterContext.getMediaStats().b(System.currentTimeMillis() - r0);
        if (r2 == null) goto L11;
        int r1 = 0;
    L9:
        if (r1 >= r2.length) goto L11;
        JVideoEncodedData r3 = r2[r1];
        r3.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        YYMediaSample r4 = r3.toYYMediaSample(this.mFilterContext.getSampleAllocator());
        long r5 = System.currentTimeMillis();
        deliverToDownStream(r4);
        this.mMuxCost += System.currentTimeMillis() - r5;
        this.mEncodeCnt++;
        r4.decRef();
        r1 = r1 + 1;
    L11:
        deliverEndOfStream();
    }

    private void handleFrameAvailable() {
        if (this.mLastDecodeTimeStamp == 0) goto L6;
        this.mIdleTime += System.currentTimeMillis() - this.mLastDecodeTimeStamp;
        this.mFilterContext.getMediaStats().f(System.currentTimeMillis() - this.mLastDecodeTimeStamp);
    L6:
        if (this.mStoped == true) goto L14;
        com.ycloud.toolbox.yuv.b r0 = this.mYuvImageQueue.poll();
        if (r0 == null) goto L10;
        this.mFilterContext.getFilterFlowController().onVideoEncodeInput();
        int r4 = 0;
        if (r0.e == true) goto L13;
        System.currentTimeMillis();
        if (this.mEncoder == null) goto L18;
        int r3 = this.mEncodeWidth;
        int r5 = r0.mWidth;
        if (r3 == r5) goto L23;
    L24:
        handleEncodeResolution(r5, r0.mHeight);
        this.mEncodeWidth = r0.mWidth;
        this.mEncodeHeight = r0.mHeight;
    L26:
        if (checkEncodeUpdate(r0.mWidth, r0.mHeight, r0.d, r0.b, r0.c, r0.f) == false) goto L40;
        String r6 = this.mEncoderConfig.mEncodeParameter;
        if (r6 != null) goto L30;
    L31:
        VideoEncoderConfig r7 = this.mEncoderConfig;
        if (r7.mFrameRate >= 15) goto L34;
        String r8 = this.mNoBFrameConfigStr;
    L35:
        r7.mEncodeParameter = r8;
    L37:
        if (this.mEncoderConfig.mLowDelay == false) goto L39;
        c.j(this, "[Encoder]X264 handleFrame lowDelay");
        this.mEncoderConfig.mEncodeParameter = "preset=yy:keyint=72:min-keyint=72:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=2:subme=3:me=dia:analyse=i4x4,i8x8,p8x8,b8x8:direct=spatial:weightp=0:weightb=0:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=0:";
    L39:
        c.j(this, "[Encoder]config changed, restart the encoder!! config=" + this.mEncoderConfig.toString());
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / Segment.SHARE_MINIMUM);
        X264SoftEncoder.destroyEncoder(this.mEncoder);
        X264SoftEncoder r9 = X264SoftEncoder.createEncoder();
        this.mEncoder = r9;
        r9.initEncoder(this.mEncoderConfig, this.mFilterContext.getRecordConfig());
        this.mEncodeParam = this.mEncoderConfig.toString();
        goto L40
    L34:
        r8 = this.mConfigStr;
        goto L35
    L30:
        if (r6.isEmpty() == false) goto L37;
    L40:
        long r10 = System.currentTimeMillis();
        JVideoEncodedData[] r11 = null;
        long r12 = this.mLastInputPts;
        if (r12 == (-1)) goto L47;
        if (r0.a > r12) goto L47;
        c.j(this, "handleFrameAvailable drop frame:" + r0.a);
    L54:
        if (r11 == null) goto L55;
        this.mFilterContext.getMediaStats().k(r11.length);
        this.mEncodeCost += System.currentTimeMillis() - r10;
        this.mFilterContext.getMediaStats().b(System.currentTimeMillis() - r10);
        int r13 = 0;
    L59:
        if (r13 >= r11.length) goto L62;
        JVideoEncodedData r14 = r11[r13];
        r14.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        YYMediaSample r15 = r14.toYYMediaSample(this.mFilterContext.getSampleAllocator());
        long r16 = System.currentTimeMillis();
        deliverToDownStream(r15);
        this.mMuxCost += System.currentTimeMillis() - r16;
        this.mEncodeCnt++;
        handleEncodedFrameStats(r11[r13].mDataLen, r0.mDataBuffer.array().length, r15.mFrameType);
        r15.decRef();
        r13 = r13 + 1;
    L62:
        if (r4 >= r11.length) goto L64;
        r11[r4].releaseVideoByteBuffer();
        r4 = r4 + 1;
        goto L62
    L64:
        this.mYUVImagePool.freeBuffer(r0);
        System.currentTimeMillis();
        if ((System.currentTimeMillis() - this.encodeTime) < 3000) goto L6;
        c.j(this, "[Encoder]processMediaSample encode time,  avg= " + (this.mEncodeCost / this.mEncodeCnt) + " totalCost=" + this.mEncodeCost + " frameCnt=" + this.mEncodeCnt);
        c.j(this, "[Encoder]processMediaSample mux time,  avg= " + (this.mMuxCost / this.mEncodeCnt) + " totalCost=" + this.mMuxCost + " frameCnt=" + this.mEncodeCnt);
        this.encodeTime = System.currentTimeMillis();
        goto L6
    L55:
        c.e(this, "[Encoder]handleFrameAvailable outputVideoArray null!");
        this.mYUVImagePool.freeBuffer(r0);
        return;
    L47:
        if (this.mSyncFrameCnt.get() <= 0) goto L49;
    L52:
        r11 = this.mEncoder.encode(r0.mDataBuffer, r0.a, 0);
        this.mSyncFrameCnt.decrementAndGet();
    L53:
        this.mFilterContext.getMediaStats().j();
        this.mLastInputPts = r0.a;
        goto L54
    L49:
        if (this.mIFrameMode == true) goto L52;
        r11 = this.mEncoder.encode(r0.mDataBuffer, r0.a, 255);
        goto L53
    L23:
        if (this.mEncodeHeight == r0.mHeight) goto L26;
    L18:
        c.e(this, "handleFrameAvailable encoder is null!");
        return;
    L13:
        c.j(this, "[x264] thread idle time:" + this.mIdleTime + " breakCnt=" + this.mDecodeBreakCnt);
        handleEndOfStream();
        this.mFilterContext.mStateMonitor.v(0);
        goto L14
    L10:
        this.mDecodeBreakCnt++;
        this.mFilterContext.getMediaStats().e();
    L14:
        this.mLastDecodeTimeStamp = System.currentTimeMillis();
    }

    private void sendEndOfStreamMessage() {
        c.j(this, "[x264] sendEndOfStreamMessage begin");
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        com.ycloud.toolbox.yuv.b r1 = new com.ycloud.toolbox.yuv.b();     // Catch: Throwable -> L15
        r1.mDataBuffer = null;     // Catch: Throwable -> L15
        r1.e = true;     // Catch: Throwable -> L15
        this.mYuvImageQueue.offer(r1, 60000);     // Catch: InterruptedException -> L7 Throwable -> L15
    L10:
        if (this.mHandler == null) goto L12;
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));     // Catch: Throwable -> L15
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        c.j(this, "[x264] sendEndOfStreamMessage end");
        return;
    L7:
        e = move-exception;
        c.e(this, "[exception] x264 encoder input queue fail: " + e.toString());     // Catch: Throwable -> L15
        e.printStackTrace();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void adjustBitRate(int r3) {
        if (this.mBitRateReqInKbps.get() != r3) goto L6;
        c.j(this, "[Encoder]adjustBitRate, original bitrate is " + r3 + " already");
        return;
    L6:
        c.j(this, "[Encoder]adjustBitRate, target bitRate: " + r3);
        this.mBitRateReqInKbps.set(r3);
        Object r4 = this.mReadyFence;
        monitor-enter(r4);
        X264SoftEncoder r0 = this.mEncoder;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.adjustBitRate(this.mBitRateReqInKbps.get());     // Catch: Throwable -> L13
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public VideoEncoderType getEncoderFilterType() {
        return VideoEncoderType.SOFT_ENCODER_X264;
    }

    public boolean isRecording() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
        boolean r1 = this.mRunning;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        Object r15 = this.mReadyFence;
        monitor-enter(r15);
    L60:
        th = move-exception;
        throw th;
    L5:
        if (this.mReady == true) goto L8;
        monitor-exit(r15);     // Catch: Throwable -> L60
        return false;
    L8:
        monitor-exit(r15);     // Catch: Throwable -> L60
        if (this.mInputEndOfStream == false) goto L12;
    L59:
        return false;
    L12:
        if (this.mStoped == true) goto L59;
        if ((r13.mBufferFlag & 4) == 0) goto L17;
    L58:
        c.j(this, "[Encoder]processMediaSample: end of stream");
        this.mInputEndOfStream = true;
        sendEndOfStreamMessage();
        goto L59
    L17:
        if (r13.mEndOfStream == true) goto L58;
        Object r16 = this.mReadyFence;
        monitor-enter(r16);
    L55:
        th = move-exception;
        throw th;
    L22:
        if (this.mStoped == false) goto L25;
        monitor-exit(r16);     // Catch: Throwable -> L55
        return false;
    L25:
        long r2 = System.currentTimeMillis();     // Catch: Throwable -> L55
        VideoEncoderConfig r4 = this.mFilterContext.getVideoEncoderConfig();     // Catch: Throwable -> L55
        if (r13.mEncodeWidth == r4.getEncodeWidth()) goto L28;
    L29:
        r4.setEncodeSize(r13.mEncodeWidth, r13.mEncodeHeight);     // Catch: Throwable -> L55
    L30:
        this.mGLCliper.clip(r13, r13.mEncodeWidth, r13.mEncodeHeight, false);     // Catch: Throwable -> L55
        this.mFilterContext.getMediaStats().a(System.currentTimeMillis() - r2);     // Catch: Throwable -> L55
        long r5 = System.currentTimeMillis();     // Catch: Throwable -> L55
        com.ycloud.toolbox.yuv.b r6 = (com.ycloud.toolbox.yuv.b) this.mYUVImagePool.newBuffer(r13.mEncodeWidth, r13.mEncodeHeight);     // Catch: Throwable -> L55
        if (r6 != null) goto L36;
        c.v(this, "[Encoder]ByteBufferPool is empty!");     // Catch: Throwable -> L55
        this.mDiscardCnt++;     // Catch: Throwable -> L55
        monitor-exit(r16);     // Catch: Throwable -> L55
        return false;
    L36:
        if (this.mGlImageReader.f(r13.mTextureId, r13.mEncodeWidth, r13.mEncodeHeight, r6.mDataBuffer) == true) goto L39;
        monitor-exit(r16);     // Catch: Throwable -> L55
        return false;
    L39:
        this.mFilterContext.getMediaStats().d(System.currentTimeMillis() - r5);     // Catch: Throwable -> L55
        long r7 = System.currentTimeMillis();     // Catch: Throwable -> L55
        if (this.mRecordMode == false) goto L42;
        r6.a = ((long) e.a()) - this.mStartedTimeMs;     // Catch: Throwable -> L55
    L43:
        r6.b = this.mFilterContext.getVideoEncoderConfig().mFrameRate;     // Catch: Throwable -> L55
        r6.c = this.mFilterContext.getVideoEncoderConfig().mBitRate;     // Catch: Throwable -> L55
        r6.d = this.mFilterContext.getVideoEncoderConfig().mLowDelay;     // Catch: Throwable -> L55
        r6.f = this.mFilterContext.getVideoEncoderConfig().mEncodeParameter;     // Catch: Throwable -> L55
        r6.e = this.mInputEndOfStream;     // Catch: Throwable -> L55
        this.mYuvImageQueue.offer(r6, 60000);     // Catch: InterruptedException -> L46 Throwable -> L55
    L48:
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1));     // Catch: Throwable -> L55
        this.mFilterContext.mStateMonitor.u(0, r13.mYYPtsMillions);     // Catch: Throwable -> L55
        this.mGlReadCnt++;     // Catch: Throwable -> L55
        this.mGlReadCost = this.mGlReadCost + (r7 - r2);     // Catch: Throwable -> L55
        monitor-exit(r16);     // Catch: Throwable -> L55
        if ((System.currentTimeMillis() - this.readPixelTime) < 3000) goto L53;
        c.j(this, "[Encoder]processMediaSample read pixel buffer time,  avg=" + (this.mGlReadCost / this.mGlReadCnt) + " total=" + this.mGlReadCost + " framecnt=" + this.mGlReadCnt);
        this.readPixelTime = System.currentTimeMillis();
        this.mGlReadCost = 0;
        this.mGlReadCnt = 0;
    L53:
        handleCaptureFrameStats();
        return true;
    L46:
        e = move-exception;
        c.e(this, "[exception] x264 encoder input queue fail: " + e.toString());     // Catch: Throwable -> L55
        e.printStackTrace();     // Catch: Throwable -> L55
        goto L48
    L42:
        r6.a = r13.mYYPtsMillions;     // Catch: Throwable -> L55
        goto L43
    L28:
        if (r13.mEncodeHeight == r4.getEncodeHeight()) goto L30;
        goto L29
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void requestSyncFrame() {
        c.j(this, "[Encoder]requestSyncFrame");
        this.mSyncFrameCnt.addAndGet(1);
    }

    @Override // java.lang.Runnable
    public void run() {
        c.j(this, "[tracer] run before prepare");
        Looper.prepare();
        Object r2 = this.mReadyFence;     // Catch: Throwable -> L19
        monitor-enter(r2);     // Catch: Throwable -> L19
        this.mHandler = new EncoderHandler(this);     // Catch: Throwable -> L16
        this.mReady = true;     // Catch: Throwable -> L16
        this.mReadyFence.notify();     // Catch: Throwable -> L16
        c.j(this, "[tracer] run notify ready");     // Catch: Throwable -> L16
        monitor-exit(r2);     // Catch: Throwable -> L16
        Looper.loop();     // Catch: Throwable -> L19
        c.j(this, "[tracer] Encoder thread exiting");
        Object r3 = this.mReadyFence;
        monitor-enter(r3);
        this.mRunning = false;     // Catch: Throwable -> L13
        this.mReady = false;     // Catch: Throwable -> L13
        this.mHandler = null;     // Catch: Throwable -> L13
        monitor-exit(r3);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        c.e(this, "[exception] exception occur, " + th.toString());     // Catch: Throwable -> L29
        c.j(this, "[tracer] Encoder thread exiting");
        monitor-enter(this.mReadyFence);
        this.mRunning = false;     // Catch: Throwable -> L26
        this.mReady = false;     // Catch: Throwable -> L26
        this.mHandler = null;     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        c.j(this, "[tracer] Encoder thread exiting");
        monitor-enter(this.mReadyFence);
        this.mRunning = false;     // Catch: Throwable -> L35
        this.mReady = false;     // Catch: Throwable -> L35
        this.mHandler = null;     // Catch: Throwable -> L35
        throw th;
    L35:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public boolean startEncode() {
        Object r0 = this.mReadyFence;
        monitor-enter(r0);
    L47:
        th = move-exception;
        throw th;
    L5:
        if (this.mRunning == false) goto L10;
        c.v(this, "[Encoder]X264 Encoder thread already running");     // Catch: Throwable -> L47
        monitor-exit(r0);     // Catch: Throwable -> L47
        return true;
    L10:
        if (this.mStoped == false) goto L14;
        c.e(this, "X264SoftEncoderFilter is stoped");     // Catch: Throwable -> L47
        monitor-exit(r0);     // Catch: Throwable -> L47
        return false;
    L14:
        setEncodeCfg(this.mFilterContext.getVideoEncoderConfig());     // Catch: Throwable -> L47
        this.mSyncFrameCnt.set(0);     // Catch: Throwable -> L47
        this.mRunning = true;     // Catch: Throwable -> L47
        com.ycloud.toolbox.gles.reader.a.a(this.mFilterContext.getAndroidContext());     // Catch: Throwable -> L47
        this.mGlImageReader = new b(this.mFilterContext.getVideoEncoderConfig().getEncodeWidth(), this.mFilterContext.getVideoEncoderConfig().getEncodeHeight());     // Catch: Throwable -> L47
        this.mGLCliper = new GlCliper();     // Catch: Throwable -> L47
        this.mYUVImagePool = new ImageBufferPool(this.mEncoderConfig.getEncodeWidth(), this.mEncoderConfig.getEncodeHeight(), 2, 35, com.ycloud.toolbox.yuv.b.class, 0);     // Catch: Throwable -> L47
        this.mYuvImageQueue = new YUVInputBufferQueue(10, 20);     // Catch: Throwable -> L47
        c.j(this, "[Encoder]X264SoftEncoderFilter startEncode width " + this.mEncoderConfig.getEncodeWidth() + " height " + this.mEncoderConfig.getEncodeHeight() + " bitRate " + this.mEncoderConfig.mBitRate + " mFrameCnt " + this.mEncoderConfig.mFrameRate);     // Catch: Throwable -> L47
        this.mBitRateReqInKbps.set(this.mEncoderConfig.mBitRate / Segment.SHARE_MINIMUM);     // Catch: Throwable -> L47
        Object r1 = this.mReadyFence;     // Catch: Throwable -> L47
        monitor-enter(r1);     // Catch: Throwable -> L47
        String r4 = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L44
        if (r4 != null) goto L19;
    L20:
        VideoEncoderConfig r5 = this.mEncoderConfig;     // Catch: Throwable -> L44
        if (r5.mFrameRate >= 15) goto L24;
        String r6 = this.mNoBFrameConfigStr;     // Catch: Throwable -> L44
    L23:
        r5.mEncodeParameter = r6;     // Catch: Throwable -> L44
        this.mFilterContext.getVideoEncoderConfig().mEncodeParameter = this.mEncoderConfig.mEncodeParameter;     // Catch: Throwable -> L44
    L26:
        VideoEncoderConfig r7 = this.mEncoderConfig;     // Catch: Throwable -> L44
        if (r7.mLowDelay == false) goto L30;
        c.j(this, "[Encoder]X264 startEncode lowDelay");     // Catch: Throwable -> L44
        this.mEncoderConfig.mEncodeParameter = "preset=yy:keyint=72:min-keyint=72:scenecut=0:bframes=0:b-adapt=0:b-pyramid=none:threads=2:sliced-threads=0:ref=2:subme=3:me=dia:analyse=i4x4,i8x8,p8x8,b8x8:direct=spatial:weightp=0:weightb=0:8x8dct=1:cabac=1:deblock=0,0:psy=0:trellis=0:aq-mode=0:rc-lookahead=0:sync-lookahead=0:mbtree=0:force-cfr=0:";     // Catch: Throwable -> L44
    L32:
        this.mEncodeParam = this.mEncoderConfig.toString();     // Catch: Throwable -> L44
        monitor-exit(r1);     // Catch: Throwable -> L44
        X264SoftEncoder r2 = X264SoftEncoder.createEncoder();     // Catch: Throwable -> L47
        this.mEncoder = r2;     // Catch: Throwable -> L47
        r2.initEncoder(this.mEncoderConfig, this.mFilterContext.getRecordConfig());     // Catch: Throwable -> L47
        this.mIFrameMode = this.mEncoderConfig.mIFrameMode;     // Catch: Throwable -> L47
        c.j(this, "set full I frame mode:" + this.mIFrameMode);     // Catch: Throwable -> L47
        f r3 = new f(this, "ymrsdk_x264Encoder", "\u200bcom.ycloud.mediafilters.X264SoftEncoderFilter", "com.ycloud.mediafilters.X264SoftEncoderFilter#startEncode");     // Catch: Throwable -> L47
        this.mEncodeThread = r3;     // Catch: Throwable -> L47
        f.h(r3, "\u200bcom.ycloud.mediafilters.X264SoftEncoderFilter").start();     // Catch: Throwable -> L47
    L36:
        if (this.mReady == true) goto L41;
        c.j(this, "[thdsync] ready fence waitting");     // Catch: InterruptedException -> L39 Throwable -> L47
        this.mReadyFence.wait();     // Catch: InterruptedException -> L39 Throwable -> L47
        c.j(this, "[thdsync] got ready fence ");     // Catch: InterruptedException -> L39 Throwable -> L47
    L39:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L47
        goto L36
    L41:
        monitor-exit(r0);     // Catch: Throwable -> L47
        this.mFilterContext.mStateMonitor.w(0);
        this.mDiscardCnt = 0;
        this.mStartedTimeMs = e.a();
        c.j(this, "[Encoder]X264SoftEncoderFilter startEncode finished!");
        return true;
    L30:
        if (r7.mHighQuality == false) goto L32;
        c.j(this, "[Encoder]X264 startEncode high quality");     // Catch: Throwable -> L44
        goto L32
    L24:
        r6 = this.mConfigStr;     // Catch: Throwable -> L44
        goto L23
    L19:
        if (r4.isEmpty() == false) goto L26;
    L44:
        th = move-exception;
        throw th;     // Catch: Throwable -> L47
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void stopEncode() {
        Thread r0 = this.mEncodeThread;
        Object r1 = this.mReadyFence;
        monitor-enter(r1);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (this.mStoped == false) goto L9;
        c.j(this, "X264Filter is stoped!!");     // Catch: Throwable -> L27
        monitor-exit(r1);     // Catch: Throwable -> L27
        return;
    L9:
        this.mStoped = true;     // Catch: Throwable -> L27
        c.j(this, "[Encoder]X264 stopEncode begin");     // Catch: Throwable -> L27
        this.mCameraFacing = -1;     // Catch: Throwable -> L27
        b r3 = this.mGlImageReader;     // Catch: Throwable -> L27
        if (r3 == null) goto L12;
        r3.b();     // Catch: Throwable -> L27
        this.mGlImageReader = null;     // Catch: Throwable -> L27
    L12:
        GlCliper r4 = this.mGLCliper;     // Catch: Throwable -> L27
        if (r4 == null) goto L15;
        r4.deInit();     // Catch: Throwable -> L27
        this.mGLCliper = null;     // Catch: Throwable -> L27
    L15:
        this.mSyncFrameCnt.set(0);     // Catch: Throwable -> L27
        if (this.mHandler == null) goto L18;
        this.mHandler.removeMessages(1);     // Catch: Throwable -> L27
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2));     // Catch: Throwable -> L27
    L18:
        this.mEncodeThread = null;     // Catch: Throwable -> L27
        monitor-exit(r1);     // Catch: Throwable -> L27
        if (r0 != null) goto L30;
    L25:
        c.j(this, "[Encoder]X264 stopEncode end, discardCnt=" + this.mDiscardCnt);
        this.mDiscardCnt = 0;
        return;
    L30:
        r0.join();     // Catch: InterruptedException -> L23
    L23:
        e = move-exception;
        e.printStackTrace();
        goto L25
    }

    public void stopRecording() {
        this.mSyncFrameCnt.set(0);
    }
}
