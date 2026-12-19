package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.process.d;
import com.ycloud.api.process.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidDemuxDecodeFilter extends AbstractYYMediaFilter {
    private MediaCodec.BufferInfo mBufferInfo;
    private String mCodecMIME;
    private Handler mDecodeHandler;
    private HandlerThread mDecodeThread;
    private boolean mEndOfInputStream;
    private boolean mEndOfOutputStream;
    private EventCallBack mEventCallback;
    private AudioFilterContext mFilterContext;
    private ByteBuffer mFrameBuffer;
    private int mHeight;
    private AtomicBoolean mInited;
    private ByteBuffer[] mInputBuffers;
    private int mInputFrameCount;
    private final Object mLock;
    private ByteBuffer[] mOutputBuffers;
    private int mOutputFrameCount;
    private int mOutputHeight;
    private int mOutputWidth;
    private int mRotate;
    private ExecutorService mSingleThreadExecutor;
    private int mSnapShotCnt;
    private double mSnapshotOffsetTime;
    private long mTargetPTS;
    private final boolean mUseSeekMode;
    private double mVideoDuration;
    private MediaFormat mVideoFormat;
    private int mWidth;
    private MediaCodec mediaCodec;
    private MediaExtractor mediaExtractor;
    private long startTime;

    public interface EventCallBack {
        void onError(String r1);

        void onFinished();
    }

    private class InitParam {
        private int outputHeight;
        private int outputWidth;
        private String path;
        private int snapshotCount;
        final /* synthetic */ AndroidDemuxDecodeFilter this$0;

        private InitParam(AndroidDemuxDecodeFilter r1, String r2, int r3, int r4, int r5) {
            this.this$0 = r1;
            this.path = r2;
            this.outputWidth = r3;
            this.outputHeight = r4;
            this.snapshotCount = r5;
        }

        /* synthetic */ InitParam(AndroidDemuxDecodeFilter r1, String r2, int r3, int r4, int r5, AnonymousClass1 r6) {
            this(r1, r2, r3, r4, r5);
        }

        static /* synthetic */ String access$000(InitParam r0) {
            return r0.path;
        }

        static /* synthetic */ int access$100(InitParam r0) {
            return r0.outputWidth;
        }

        static /* synthetic */ int access$200(InitParam r0) {
            return r0.outputHeight;
        }

        static /* synthetic */ int access$300(InitParam r0) {
            return r0.snapshotCount;
        }
    }

    public AndroidDemuxDecodeFilter(AudioFilterContext r4) {
        this.mLock = new Object();
        this.mUseSeekMode = false;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mOutputWidth = 0;
        this.mOutputHeight = 0;
        this.mSnapShotCnt = 0;
        this.mRotate = 0;
        this.mFrameBuffer = null;
        this.mInited = new AtomicBoolean(false);
        this.mEndOfInputStream = false;
        this.mEndOfOutputStream = false;
        this.mTargetPTS = 0;
        this.mFilterContext = r4;
        b r5 = new b("AndroidDemuxDecode", "\u200bcom.ycloud.mediafilters.AndroidDemuxDecodeFilter", "com.ycloud.mediafilters.AndroidDemuxDecodeFilter#<init>");
        this.mDecodeThread = r5;
        f.h(r5, "\u200bcom.ycloud.mediafilters.AndroidDemuxDecodeFilter").start();
        final Looper r0 = this.mDecodeThread.getLooper();
        this.mDecodeHandler = new AnonymousClass1(this, r0);
        this.mSingleThreadExecutor = a.h("\u200bcom.ycloud.mediafilters.AndroidDemuxDecodeFilter", "com.ycloud.mediafilters.AndroidDemuxDecodeFilter#<init>");
        c.l("AndroidDemuxDecodeFilter", "mDecodeThread " + this.mDecodeThread.getId() + " start success.");
    }

    static /* synthetic */ void access$400(AndroidDemuxDecodeFilter r0, String r1, int r2, int r3, int r4) {
        r0.initInternal(r1, r2, r3, r4);
    }

    static /* synthetic */ void access$500(AndroidDemuxDecodeFilter r0) {
        r0.deinitInternal();
    }

    static /* synthetic */ void access$600(AndroidDemuxDecodeFilter r0) {
        r0.decodeVideoFrame();
    }

    static /* synthetic */ void access$700(AndroidDemuxDecodeFilter r0, long r1) {
        r0.doSeekToTargetPTS(r1);
    }

    static /* synthetic */ EventCallBack access$900(AndroidDemuxDecodeFilter r0) {
        return r0.mEventCallback;
    }

    private void continueProcess() {
        Handler r0 = this.mDecodeHandler;
        if (r0 != null) goto L6;
        c.e("AndroidDemuxDecodeFilter", "continueProcess mDecodeHandler == null. ");
        return;
    L6:
        Message r1 = r0.obtainMessage();
        r1.what = 258;
        this.mDecodeHandler.sendMessage(r1);
    }

    @TargetApi(16)
    private void decodeVideoFrame() {
        if (this.mInited.get() == true) goto L6;
        c.e("AndroidDemuxDecodeFilter", "Not inited yet.");
        return;
    L6:
        boolean r9 = false;
    L55:
        e = e;
    L56:
        c.e("AndroidDemuxDecodeFilter", "Exception: " + e + ", Message " + e.getMessage());
        handleCallback(513, "Exception:" + e + "," + e.getMessage());
        boolean r1 = r9;
        r9 = true;
    L58:
        if (this.mEndOfOutputStream == true) goto L65;
        if (r9 == true) goto L65;
        if (this.mSnapShotCnt <= 0) goto L65;
        if (r1 == false) goto L64;
        this.mTargetPTS += (long) this.mSnapshotOffsetTime;
        c.l("AndroidDemuxDecodeFilter", "Get the target frame, next Target is " + this.mTargetPTS + " mSnapshotOffsetTime" + this.mSnapshotOffsetTime + " mSnapShotCnt " + this.mSnapShotCnt);
    L64:
        continueProcess();
        return;
    L65:
        c.l("AndroidDemuxDecodeFilter", "DecodeVideoFrame Finish, input " + this.mInputFrameCount + " output " + this.mOutputFrameCount + " Cost " + (System.currentTimeMillis() - this.startTime));
        handleCallback(512, null);
        return;
    L8:
        if (this.mEndOfInputStream == true) goto L16;
        int r12 = this.mediaCodec.dequeueInputBuffer(5000);     // Catch: Exception -> L55
        if (r12 < 0) goto L16;
        int r4 = this.mediaExtractor.readSampleData(this.mFrameBuffer, 0);     // Catch: Exception -> L55
        long r15 = this.mediaExtractor.getSampleTime();     // Catch: Exception -> L55
        if (r4 >= 0) goto L14;
        this.mEndOfInputStream = true;     // Catch: Exception -> L55
        c.l("AndroidDemuxDecodeFilter", " mEndOfInputStream true.");     // Catch: Exception -> L55
        int r14 = 0;
        int r17 = 4;
    L15:
        this.mediaCodec.queueInputBuffer(r12, 0, r14, r15, r17);     // Catch: Exception -> L55
        this.mediaExtractor.advance();     // Catch: Exception -> L55
        goto L16
    L14:
        this.mInputBuffers[r12].clear();     // Catch: Exception -> L55
        this.mInputBuffers[r12].put(this.mFrameBuffer.array(), 0, r4);     // Catch: Exception -> L55
        this.mInputFrameCount++;     // Catch: Exception -> L55
        r14 = r4;
        r17 = 0;
    L16:
        int r11 = this.mediaCodec.dequeueOutputBuffer(this.mBufferInfo, 5000);     // Catch: Exception -> L55
        if (r11 < 0) goto L39;
        MediaCodec.BufferInfo r0 = this.mBufferInfo;     // Catch: Exception -> L55
        long r5 = r0.presentationTimeUs;     // Catch: Exception -> L55
        int r3 = r0.size;     // Catch: Exception -> L55
        int r6 = r0.flags;     // Catch: Exception -> L55
        int r2 = r0.offset;     // Catch: Exception -> L55
        if ((r6 & 4) == 0) goto L22;
        this.mEndOfOutputStream = true;     // Catch: Exception -> L55
        c.l("AndroidDemuxDecodeFilter", " mEndOfOutputStream true. ");     // Catch: Exception -> L55
    L22:
        if (r5 >= (this.mTargetPTS * 1000)) goto L24;
    L30:
        r1 = false;
    L69:
    L36:
        e = e;
        r9 = r1;
        goto L56
    L32:
        if (this.mEndOfOutputStream == true) goto L34;
        this.mOutputFrameCount++;     // Catch: Exception -> L36
    L34:
        this.mediaCodec.releaseOutputBuffer(r11, false);     // Catch: Exception -> L36
        goto L58
    L24:
        if (this.mEndOfOutputStream == true) goto L30;
        ByteBuffer r7 = this.mOutputBuffers[r11];     // Catch: Exception -> L55
        r7.position(r2);     // Catch: Exception -> L55
        r7.limit(r2 + r3);     // Catch: Exception -> L55
        ByteBuffer r8 = ByteBuffer.allocate(r3);     // Catch: Exception -> L55
        r8.clear();     // Catch: Exception -> L55
        r8.put(r7);     // Catch: Exception -> L55
        r8.rewind();     // Catch: Exception -> L55
        processVideoFrame(r8, r3, r5, r6);     // Catch: Exception -> L55
        this.mSnapShotCnt--;     // Catch: Exception -> L28
        r1 = true;
    L28:
        e = e;
        r9 = true;
        goto L56
    L39:
        if (r11 != (-2)) goto L52;
        MediaFormat r10 = this.mediaCodec.getOutputFormat();     // Catch: Exception -> L55
        this.mWidth = r10.getInteger("width");     // Catch: Exception -> L55
        if (r10.containsKey("crop-left") == true) goto L43;
    L45:
        this.mHeight = r10.getInteger("height");     // Catch: Exception -> L55
        if (r10.containsKey("crop-top") == true) goto L48;
    L50:
        c.l("AndroidDemuxDecodeFilter", "INFO_OUTPUT_FORMAT_CHANGED . width " + this.mWidth + " height " + this.mHeight);     // Catch: Exception -> L55
    L54:
        r1 = false;
        goto L58
    L48:
        if (r10.containsKey("crop-bottom") == false) goto L50;
        this.mHeight = (r10.getInteger("crop-bottom") + 1) - r10.getInteger("crop-top");     // Catch: Exception -> L55
        goto L50
    L43:
        if (r10.containsKey("crop-right") == false) goto L45;
        this.mWidth = (r10.getInteger("crop-right") + 1) - r10.getInteger("crop-left");     // Catch: Exception -> L55
        goto L45
    L52:
        if (r11 != (-3)) goto L54;
        c.l("AndroidDemuxDecodeFilter", "INFO_OUTPUT_BUFFERS_CHANGED .");     // Catch: Exception -> L55
        this.mOutputBuffers = this.mediaCodec.getOutputBuffers();     // Catch: Exception -> L55
        goto L54
    }

    @TargetApi(16)
    private void deinitInternal() {
        c.l("AndroidDemuxDecodeFilter", "deinitInternal start .");
        MediaCodec r0 = this.mediaCodec;
        if (r0 != null) goto L27;
    L13:
        MediaExtractor r1 = this.mediaExtractor;
        if (r1 == null) goto L16;
        r1.release();
        this.mediaExtractor = null;
    L16:
        this.mDecodeHandler.removeMessages(258);
        this.mBufferInfo = null;
        this.mInputBuffers = null;
        this.mOutputBuffers = null;
        this.mFrameBuffer = null;
        this.mInited.set(false);
        Object r2 = this.mLock;
        monitor-enter(r2);
        this.mLock.notifyAll();     // Catch: Throwable -> L22
        monitor-exit(r2);     // Catch: Throwable -> L22
        c.l("AndroidDemuxDecodeFilter", " deinitInternal end. ");
        return;
    L22:
        th = move-exception;
        throw th;
    L27:
        r0.stop();     // Catch: Throwable -> L6 IllegalStateException -> L8
    L5:
        this.mediaCodec.release();
        this.mediaCodec = null;
        goto L13
    L8:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception :" + e.getMessage());     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        this.mediaCodec.release();
        this.mediaCodec = null;
        throw th;
    }

    @TargetApi(16)
    private void doSeekToTargetPTS(long r4) {
        MediaExtractor r0 = this.mediaExtractor;
        if (r0 == null) goto L6;
        r0.seekTo(r4 * 1000, 0);
        return;
    }

    private void handleCallback(final int r3, final String r4) {
        if (this.mEventCallback == null) goto L8;
        ExecutorService r0 = this.mSingleThreadExecutor;
        if (r0 == null) goto L9;
        r0.execute(new AnonymousClass2(this, r3, r4));
        return;
    L9:
        return;
    }

    private void initInternal(String r3, int r4, int r5, int r6) {
        c.l("AndroidDemuxDecodeFilter", "initInternal start.");
        if (mediaExtractorInit(r3) == true) goto L13;
        c.e("AndroidDemuxDecodeFilter", "initVideoExtractor failed.");
        Object r7 = this.mLock;
        monitor-enter(r7);
        this.mLock.notifyAll();     // Catch: Throwable -> L9
        monitor-exit(r7);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        if (mediaCodecInit() == true) goto L22;
        c.e("AndroidDemuxDecodeFilter", "MediaCodecInit failed.");
        Object r8 = this.mLock;
        monitor-enter(r8);
        this.mLock.notifyAll();     // Catch: Throwable -> L19
        monitor-exit(r8);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    L22:
        this.mOutputWidth = r4;
        this.mOutputHeight = r5;
        this.mSnapShotCnt = r6;
        this.mFrameBuffer = ByteBuffer.allocate((this.mWidth * this.mHeight) * 4);
        this.mInited.set(true);
        Object r9 = this.mLock;
        monitor-enter(r9);
        this.mLock.notifyAll();     // Catch: Throwable -> L28
        monitor-exit(r9);     // Catch: Throwable -> L28
        c.l("AndroidDemuxDecodeFilter", "initInternal end.");
        return;
    L28:
        th = move-exception;
        throw th;
    }

    @TargetApi(16)
    private boolean mediaCodecInit() {
        if (this.mediaCodec == null) goto L13;
    L12:
        return false;
    L13:
    L10:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception :" + e.getMessage());
        goto L12
    L5:
        if (Build.VERSION.SDK_INT != 21) goto L7;
        this.mVideoFormat.setString("frame-rate", null);     // Catch: Exception -> L10
    L7:
        this.mediaCodec = MediaCodec.createByCodecName(new MediaCodecList(0).findDecoderForFormat(this.mVideoFormat));     // Catch: Exception -> L10
        c.l("AndroidDemuxDecodeFilter", "Create MIME " + this.mCodecMIME + ", Decoder : " + this.mediaCodec.getName());     // Catch: Exception -> L10
        this.mediaCodec.configure(this.mVideoFormat, null, null, 0);     // Catch: Exception -> L10
        this.mediaCodec.start();     // Catch: Exception -> L10
        this.mInputBuffers = this.mediaCodec.getInputBuffers();     // Catch: Exception -> L10
        this.mOutputBuffers = this.mediaCodec.getOutputBuffers();     // Catch: Exception -> L10
        this.mBufferInfo = new MediaCodec.BufferInfo();     // Catch: Exception -> L10
        return true;
    }

    @TargetApi(16)
    private boolean mediaExtractorInit(String r8) {
        if (this.mediaExtractor != null) goto L21;
        MediaExtractor r1 = new MediaExtractor();
        this.mediaExtractor = r1;
        r1.setDataSource(r8);     // Catch: IOException -> L19
        int r2 = 0;
    L8:
        if (r2 >= this.mediaExtractor.getTrackCount()) goto L21;
        MediaFormat r3 = this.mediaExtractor.getTrackFormat(r2);
        String r4 = r3.getString("mime");
        if (r4 == null) goto L18;
        if (r4.startsWith("video") == false) goto L18;
        this.mediaExtractor.selectTrack(r2);
        this.mVideoFormat = r3;
        this.mWidth = r3.getInteger("width");
        this.mHeight = r3.getInteger("height");
        this.mCodecMIME = r4;
        d r5 = e.a(r8, true);
        float r6 = 0.0f;
        if (r5 == null) goto L16;
        this.mRotate = (int) r5.n;
        r6 = r5.l;
        this.mVideoDuration = r5.e;
    L16:
        c.l("AndroidDemuxDecodeFilter", "Extractor path :" + r8 + " width " + this.mWidth + " height " + this.mHeight + " MIME " + r4 + " rotate " + this.mRotate + " mFrameRate " + r6 + " duration " + this.mVideoDuration);
        return true;
    L18:
        r2 = r2 + 1;
    L19:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception: " + e.getMessage());
    L21:
        return false;
    }

    @TargetApi(16)
    private void processVideoFrame(ByteBuffer r6, int r7, long r8, int r10) {
        YYMediaSample r0 = this.mFilterContext.getAllocator().alloc();
        if (r7 > 0) goto L5;
    L7:
        c.l("AndroidDemuxDecodeFilter", " video end of stream");
        r0.mEndOfStream = true;
        r0.mDeliverToEncoder = false;
        r0.mDataByteBuffer = null;
        r0.mBufferOffset = 0;
        r0.mBufferSize = 0;
        r0.mWidth = this.mWidth;
        r0.mHeight = this.mHeight;
        r0.mEncodeWidth = this.mOutputWidth;
        r0.mEncodeHeight = this.mOutputHeight;
        r0.mBufferFlag |= 4;
    L8:
        deliverToDownStream(r0);
        r0.decRef();
        c.l("AndroidDemuxDecodeFilter", "processVideoFrame pts :" + r8);
        return;
    L5:
        if ((r10 & 4) != 0) goto L7;
        r0.mSampleType = SampleType.VIDEO;
        r0.mYYPtsMillions = r8;
        r0.mAndoridPtsNanos = 1000000 * r8;
        r0.mWidth = this.mWidth;
        r0.mHeight = this.mHeight;
        r0.mDisplayRotation = this.mRotate;
        r0.mEncodeWidth = this.mOutputWidth;
        r0.mEncodeHeight = this.mOutputHeight;
        r0.mDeliverToEncoder = false;
        r0.mDataByteBuffer = r6;
        r0.mBufferSize = r7;
        r0.mBufferFlag = r10;
        goto L8
    }

    private void seekToNextTargetPTS(long r3) {
        Handler r0 = this.mDecodeHandler;
        if (r0 != null) goto L6;
        c.e("AndroidDemuxDecodeFilter", "continueProcess mDecodeHandler == null. ");
        return;
    L6:
        Message r1 = r0.obtainMessage();
        r1.what = 259;
        r1.obj = Long.valueOf(r3);
        this.mDecodeHandler.sendMessage(r1);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.get() == true) goto L6;
        c.v("AndroidDemuxDecodeFilter", "Not inited yet!");
        return;
    L6:
        Handler r0 = this.mDecodeHandler;
        if (r0 == null) goto L9;
        Message r1 = r0.obtainMessage();
        r1.what = 257;
        this.mDecodeHandler.sendMessage(r1);
    L9:
        c.l("AndroidDemuxDecodeFilter", " deInit start .");
        Object r2 = this.mLock;
        monitor-enter(r2);
        this.mLock.wait();     // Catch: Throwable -> L13 InterruptedException -> L15
        c.l("AndroidDemuxDecodeFilter", " wait deinitInternal OK.");     // Catch: Throwable -> L13 InterruptedException -> L15
    L17:
        monitor-exit(r2);     // Catch: Throwable -> L13
        Handler r3 = this.mDecodeHandler;
        if (r3 == null) goto L21;
        r3.removeCallbacksAndMessages(null);
        this.mDecodeHandler = null;
    L21:
        HandlerThread r4 = this.mDecodeThread;
        if (r4 == null) goto L28;
        long r5 = r4.getId();
        this.mDecodeThread.quitSafely();
        this.mDecodeThread.join();     // Catch: InterruptedException -> L26
        c.l("AndroidDemuxDecodeFilter", "Decode Thread " + r5 + " Exit .");     // Catch: InterruptedException -> L26
        this.mDecodeThread = null;     // Catch: InterruptedException -> L26
    L26:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception: " + e.getMessage());
    L28:
        ExecutorService r6 = this.mSingleThreadExecutor;
        if (r6 == null) goto L31;
        r6.shutdown();
        this.mSingleThreadExecutor = null;
    L31:
        c.l("AndroidDemuxDecodeFilter", " deInit end .");
        return;
    L13:
        th = move-exception;
        throw th;
    L15:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception: " + e.getMessage());     // Catch: Throwable -> L13
        goto L17
    }

    public boolean init(String r10, int r11, int r12, int r13) {
        if (this.mDecodeHandler != null) goto L8;
        String r14 = "AndroidDemuxDecodeFilter";
        String r15 = "init mDecodeHandler == null. ";
    L5:
        c.e(r14, r15);
        return false;
    L8:
        if (this.mInited.get() == false) goto L12;
        c.v("AndroidDemuxDecodeFilter", "already inited yet.");
        return true;
    L12:
        if (com.ycloud.toolbox.file.a.d(r10) == false) goto L30;
        if (r11 <= 0) goto L30;
        if (r12 <= 0) goto L30;
        if (r13 <= 0) goto L30;
        InitParam r0 = new InitParam(this, r10, r11, r12, r13, null);
        Message r16 = this.mDecodeHandler.obtainMessage();
        r16.what = 256;
        r16.obj = r0;
        this.mDecodeHandler.sendMessage(r16);
        c.l("AndroidDemuxDecodeFilter", "init start.");
        Object r17 = this.mLock;
        monitor-enter(r17);
        this.mLock.wait();     // Catch: Throwable -> L21 InterruptedException -> L23
    L25:
        monitor-exit(r17);     // Catch: Throwable -> L21
        c.l("AndroidDemuxDecodeFilter", "init end, " + this.mInited.get());
        return this.mInited.get();
    L21:
        th = move-exception;
        throw th;
    L23:
        e = move-exception;
        c.e("AndroidDemuxDecodeFilter", "Exception:" + e.getMessage());     // Catch: Throwable -> L21
    L30:
        r14 = "AndroidDemuxDecodeFilter";
        r15 = "Parameter Invalid !";
        goto L5
    }

    public void setEventCallback(EventCallBack r1) {
        this.mEventCallback = r1;
    }

    public void setSnapshotRange(int r14, int r15) {
        long r0 = r14;
        long r2 = r15;
        if (r0 >= 0) goto L5;
    L12:
        this.mTargetPTS = r0;
        c.l("AndroidDemuxDecodeFilter", "setSnapshotRange [" + r14 + "," + (r14 + r15) + "] timeOffset " + this.mSnapshotOffsetTime);
        return;
    L5:
        if (r2 <= 0) goto L12;
        double r4 = r0;
        double r6 = this.mVideoDuration;
        if (r4 >= r6) goto L12;
        r0 = r0 * 1000;
        long r3 = r2 * 1000;
        if ((r0 + r3) <= (1000.0d * r6)) goto L11;
        r3 = (((long) r6) * 1000) - r0;
    L11:
        this.mSnapshotOffsetTime = r3 / ((long) this.mSnapShotCnt);
        goto L12
    }

    public void start() {
        Handler r0 = this.mDecodeHandler;
        if (r0 != null) goto L6;
        c.e("AndroidDemuxDecodeFilter", "start mDecodeHandler == null || mInited false. ");
        return;
    L6:
        Message r1 = r0.obtainMessage();
        r1.what = 258;
        this.mDecodeHandler.sendMessage(r1);
        c.l("AndroidDemuxDecodeFilter", " start.");
        this.startTime = System.currentTimeMillis();
    }
}
