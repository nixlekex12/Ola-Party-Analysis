package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import android.util.Log;
import com.ycloud.api.common.SampleType;
import com.ycloud.mediacodec.VideoDecodeType;
import com.ycloud.svplayer.CodecBufferCompatWrapper;
import com.ycloud.svplayer.FfmpegCodecWrapper;
import com.ycloud.svplayer.ICodec;
import com.ycloud.svplayer.MediaInfo;
import com.ycloud.svplayer.NativeFfmpeg;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.toolbox.video.a;
import com.ycloud.ymrmodel.YYMediaSample;
import com.ycloud.ymrmodel.YYMediaSampleAlloc;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class FfmpegMediaCodecDecoderFilter extends AbstractMediaDecoderFilter implements b.InterfaceC0720b, MediaBufferQueue.InputCallback, MediaBufferQueue.OutputCallback<YYMediaSample>, NativeFfmpeg.Callback {
    private static String TAG = "FfmpegMediaCodecDecoderFilter";
    private YYMediaSampleAlloc mAllocator;
    private MediaCodec.BufferInfo mBufferInfo;
    private CodecBufferCompatWrapper mCodecBufferCompatWrapper;
    private ICodec mDecoder;
    private VideoDecoderGroupFilter mDecoderGroup;
    private b mDecoderThread;
    protected TreeMap<Long, Long> mDts2PtsMap;
    private boolean mError;
    private MediaFilterContext mFilterContext;
    private int mFrameNo;
    protected int mHeight;
    protected MediaBufferQueue<YYMediaSample> mInputBufferQueue;
    private boolean mInputEos;
    private volatile boolean mIsStopped;
    protected YYMediaSample mLastDecodeSample;
    protected MediaBufferQueue<YYMediaSample> mOutputBufferQueue;
    private boolean mOutputEos;
    protected AbstractYYMediaFilter mOutputFilter;
    private boolean mOutputTextureMode;
    protected int mPlanHeight;
    protected int mPlanWidth;
    protected AtomicInteger mSampleCounter;
    protected int mWidth;

    static {
    }

    public FfmpegMediaCodecDecoderFilter(MediaFilterContext r4) {
        this.mDts2PtsMap = new TreeMap();
        this.mSampleCounter = new AtomicInteger(0);
        this.mDecoderThread = null;
        this.mOutputTextureMode = false;
        this.mFilterContext = null;
        this.mError = false;
        this.mDecoder = null;
        this.mInputEos = false;
        this.mOutputEos = false;
        this.mBufferInfo = null;
        this.mFrameNo = 1;
        this.mIsStopped = false;
        this.mAllocator = null;
        this.mDecoderGroup = null;
        this.mFilterContext = r4;
    }

    static /* synthetic */ void access$000(FfmpegMediaCodecDecoderFilter r0, int r1, String r2) {
        r0.onDecoderError(r1, r2);
    }

    private void addSampleToCodec() {
    L2:
        YYMediaSample r0 = (YYMediaSample) this.mInputBufferQueue.peek();
        if (r0 == null) goto L19;
        if (this.mAllocator != null) goto L8;
        this.mAllocator = r0.mAllocator;
    L8:
        int r1 = this.mDecoder.dequeueInputBuffer(0);
        if (r1 < 0) goto L15;
        if (r0.mEndOfStream == true) goto L12;
        this.mDts2PtsMap.put(Long.valueOf(r0.mYYPtsMillions), Long.valueOf(r0.mYYPtsMillions));
        int r7 = r0.mBufferSize;
        long r8 = r0.mAndoridPtsNanos / 1000;
        this.mCodecBufferCompatWrapper.getInputBuffer(r1).put(r0.mDataByteBuffer);
        this.mDecoder.queueInputBuffer(r1, 0, r7, r8, 0);
        Log.e(TAG, "queue inputindex: " + r1);
        this.mInputBufferQueue.remove();
        goto L2
    L12:
        this.mDecoder.queueInputBuffer(r1, 0, 0, 0, 4);
        this.mInputBufferQueue.remove();
        this.mInputEos = true;
        return;
    L15:
        return;
    }

    private void decodeFrameDelay(long r3) {
        b r0 = this.mDecoderThread;
        if (r0 == null) goto L6;
        r0.j(20000, r3);
        return;
    }

    private void decodeSampleFromCodec() {
    L2:
        int r0 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, 0);
        if (r0 == (-3)) goto L41;
        if (r0 == (-2)) goto L39;
        if (r0 == (-1)) goto L36;
        if (r0 == 1) goto L33;
        if (r0 < 0) goto L2;
        Log.e(TAG, "got frame");
        YYMediaSampleAlloc r2 = this.mAllocator;
        if (r2 != null) goto L14;
        r2 = YYMediaSampleAlloc.globalAllocator();
    L14:
        YYMediaSample r3 = r2.alloc();
        Iterator<Map.Entry<Long, Long>> r4 = this.mDts2PtsMap.entrySet().iterator();
        if (r4.hasNext() == false) goto L18;
        r3.mYYPtsMillions = r4.next().getValue().longValue();
        r4.remove();
    L18:
        if ((this.mBufferInfo.flags & 4) == 0) goto L24;
        this.mOutputEos = true;
        this.mFilterContext.mStateMonitor.s(0);
        r3.mEndOfStream = true;
        r3.mDeliverToEncoder = true;
        r3.mSampleType = SampleType.VIDEO;
        if (tryToDeliverToOuputFilter(r3) == false) goto L21;
    L23:
        r3.decRef();
        this.mDecoder.releaseOutputBuffer(r0, false);
        goto L2
    L21:
        this.mDecoder.releaseOutputBuffer(r0, false);
        return;
    L24:
        ByteBuffer r5 = this.mCodecBufferCompatWrapper.getOutputBuffer(r0);
        this.mFrameNo++;
        Log.e(TAG, "buffeinfo size:" + this.mBufferInfo.size + "data.remaing: " + r5.remaining());
        ByteBuffer r6 = ByteBuffer.allocate(r5.remaining());
        r3.mDataByteBuffer = r6;
        if (r6 == null) goto L26;
        r6.put(r5);
        r3.mDataByteBuffer.flip();
        r3.mBufferOffset = 0;
        r3.mDeliverToEncoder = true;
        r3.mWidth = this.mWidth;
        r3.mHeight = this.mHeight;
        r3.mPlanWidth = this.mPlanWidth;
        r3.mPlanHeight = this.mPlanHeight;
        r3.mSampleType = SampleType.VIDEO;
        r3.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r3.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        long r7 = r3.mYYPtsMillions;
        r3.mAndoridPtsNanos = 1000000 * r7;
        this.mFilterContext.mStateMonitor.r(0, r7);
        if (tryToDeliverToOuputFilter(r3) == true) goto L23;
        this.mDecoder.releaseOutputBuffer(r0, false);
        return;
    L26:
        c.e(TAG, "no memory to allocate for decode");
        this.mError = true;
        return;
    L33:
        Log.e(TAG, "MediaCodec.VIDEO_SCALING_MODE_SCALE_TO_FIT");
        return;
    L36:
        if (this.mOutputEos == true) goto L54;
        decodeFrameDelay(10);
        return;
    L54:
        return;
    L39:
        Log.e(TAG, "MediaCodec.INFO_OUTPUT_FORMAT_CHANGED");
        return;
    L41:
        Log.e(TAG, "MediaCodec.INFO_OUTPUT_BUFFERS_CHANGED");
    }

    @TargetApi(16)
    private void doInitDecoder() {
        int r0 = a.a(this.mMediaFormat);
        if (r0 != 6) goto L5;
    L6:
        int r1 = this.mMediaFormat.getInteger("width");
        int r2 = this.mMediaFormat.getInteger("height");
        this.mWidth = r1;
        this.mPlanWidth = r1;
        this.mHeight = r2;
        this.mPlanHeight = r2;
        Log.e(TAG, "formatWidth: " + r1);
        Log.e(TAG, "formatHeight: " + r2);
        int r3 = r1 / 16;
        int r4 = r1 % 16;
        int r5 = r2 / 16;
        int r6 = r2 % 16;
    L7:
        this.mBufferInfo = new MediaCodec.BufferInfo();
        FfmpegCodecWrapper r7 = new FfmpegCodecWrapper(null, true, this);
        this.mDecoder = r7;
        r7.setCallback(new AnonymousClass1(this));
        Log.e(TAG, "format: " + this.mMediaFormat.toString());
        this.mDecoder.configure(this.mMediaFormat, null, null, 0);
        this.mDecoder.start();
        this.mCodecBufferCompatWrapper = new CodecBufferCompatWrapper(this.mDecoder);
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] create FfmpegCodecWrapper successed");
        return;
    L5:
        if (r0 != 7) goto L7;
        goto L6
    }

    private void onDecoderError(int r3, String r4) {
        VideoDecoderGroupFilter r0 = this.mDecoderGroup;
        if (r0 == null) goto L6;
        r0.onDecodeError(VideoDecodeType.FFMPEG_DECODE, r3, r4);
        return;
    }

    private boolean tryToDeliverToOuputFilter(YYMediaSample r3) {
        AbstractYYMediaFilter r0 = this.mOutputFilter;
        if (r0 != null) goto L5;
    L9:
        this.mLastDecodeSample = r3;
        decodeFrameDelay(100);
        return false;
    L5:
        if (r0.processMediaSample(r3, this) == false) goto L9;
        return true;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    public void decodeFrame() {
        b r0 = this.mDecoderThread;
        if (r0 == null) goto L6;
        r0.i(20000);
        return;
    }

    public void doDecodeFrame() {
        if (this.mIsStopped == false) goto L6;
        return;
    L6:
        if (this.mDecoder != null) goto L8;
        return;
    L8:
        if (this.mInputBufferQueue == null) goto L25;
        YYMediaSample r0 = this.mLastDecodeSample;
        if (r0 == null) goto L17;
        if (tryToDeliverToOuputFilter(r0) == true) goto L15;
        return;
    L15:
        this.mLastDecodeSample.decRef();
        this.mLastDecodeSample = null;
    L17:
        if (this.mInputEos == true) goto L20;
        addSampleToCodec();
    L20:
        if (this.mOutputEos == true) goto L24;
        decodeSampleFromCodec();
        return;
    L24:
        return;
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.InputCallback
    public void getMediaSample(SampleType r2) {
        if (r2 == SampleType.VIDEO) goto L5;
        return;
    L5:
        decodeFrame();
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void handleMessage(Message r2) {
        int r3 = r2.what;
        if (r3 != 20000) goto L5;
        doDecodeFrame();
        return;
    L5:
        if (r3 != 20010) goto L11;
        doInitDecoder();
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    @TargetApi(16)
    public void initDecoder(MediaFormat r2) {
        super.initDecoder(r2);
        b r3 = new b("ffmpegDecoder");
        this.mDecoderThread = r3;
        r3.m(this);
        this.mDecoderThread.o();
        this.mDecoderThread.i(20010);
    }

    @Override // com.ycloud.svplayer.NativeFfmpeg.Callback
    public void onFormatChanged(MediaInfo r3) {
        this.mWidth = r3.width;
        this.mHeight = r3.height;
        this.mPlanWidth = r3.planeWidth;
        this.mPlanHeight = r3.planeHeight;
        Log.e(TAG, "onFormatChanged:width=" + this.mWidth + ",height=" + this.mHeight + ",planeWidth=" + this.mPlanWidth + ",planeHeight=" + this.mPlanHeight);
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onPause() {
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] onPause");
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onResume() {
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] onResume");
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStart() {
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] onStart");
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] onStop");
    }

    /* JADX INFO: renamed from: outputMediaSample, reason: avoid collision after fix types in other method */
    public void outputMediaSample2(YYMediaSample r4) {
        Log.e(TAG, "[FfmpegMediaCodecDecoderFilter] outputMediaSample sample.buffersize: " + r4.mBufferSize);
        decodeFrame();
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.OutputCallback
    public /* bridge */ /* synthetic */ void outputMediaSample(YYMediaSample r1) {
        outputMediaSample2(r1);
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    public void releaseDecoder() {
        Log.e(TAG, "releaseDecoder ffmpeg");
        super.releaseDecoder();
        this.mIsStopped = true;
        b r0 = this.mDecoderThread;
        if (r0 == null) goto L5;
        r0.p();
        this.mDecoderThread = null;
    L5:
        ICodec r1 = this.mDecoder;
        if (r1 == null) goto L8;
        r1.stop();
        this.mDecoder.release();
        this.mDecoder = null;
    L8:
        this.mInputBufferQueue = null;
        this.mAllocator = null;
    }

    public void setInputBufferQueue(MediaBufferQueue<YYMediaSample> r1) {
        this.mInputBufferQueue = r1;
        r1.setOutputCallback(this);
    }

    public void setOutputBufferQueue(MediaBufferQueue<YYMediaSample> r1) {
        this.mOutputBufferQueue = r1;
        r1.setInputCallback(this);
    }

    public void setOutputFilter(AbstractYYMediaFilter r1) {
        this.mOutputFilter = r1;
    }

    public void setVideoDecoderGroup(VideoDecoderGroupFilter r1) {
        this.mDecoderGroup = r1;
    }

    public void setmOutputTextureMode(boolean r1) {
        this.mOutputTextureMode = r1;
    }
}
