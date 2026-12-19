package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import com.ycloud.api.common.SampleType;
import com.ycloud.mediacodec.VideoDecodeType;
import com.ycloud.svplayer.MediaInfo;
import com.ycloud.svplayer.NativeFfmpeg;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.toolbox.video.a;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class FfmpegDecoderFilter extends AbstractMediaDecoderFilter implements b.InterfaceC0720b, MediaBufferQueue.InputCallback, MediaBufferQueue.OutputCallback<YYMediaSample>, NativeFfmpeg.Callback {
    private VideoDecoderGroupFilter mDecoderGroup;
    private b mDecoderThread;
    protected TreeMap<Long, Long> mDts2PtsMap;
    private boolean mError;
    private MediaFilterContext mFilterContext;
    protected int mHeight;
    protected ByteBuffer mInputBuffer;
    protected MediaBufferQueue<YYMediaSample> mInputBufferQueue;
    protected boolean mInputEndOfStream;
    protected YYMediaSample mLastDecodeSample;
    protected NativeFfmpeg mNativeFfmpgDecoder;
    protected ByteBuffer mOutputBuffer;
    protected MediaBufferQueue<YYMediaSample> mOutputBufferQueue;
    protected boolean mOutputEndOfStream;
    protected AbstractYYMediaFilter mOutputFilter;
    private boolean mOutputTextureMode;
    protected int mPlanHeight;
    protected int mPlanWidth;
    protected AtomicInteger mSampleCounter;
    protected int mWidth;

    public FfmpegDecoderFilter(MediaFilterContext r3) {
        this.mDts2PtsMap = new TreeMap();
        this.mSampleCounter = new AtomicInteger(0);
        this.mDecoderThread = null;
        this.mOutputTextureMode = false;
        this.mError = false;
        this.mDecoderGroup = null;
        this.mFilterContext = r3;
    }

    private void decodeFrameDelay(long r3) {
        b r0 = this.mDecoderThread;
        if (r0 == null) goto L6;
        r0.j(20000, r3);
        return;
    }

    private void onError(int r3, String r4) {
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
        if (this.mInputEndOfStream == false) goto L7;
        processEndofStream();
        return;
    L7:
        if (this.mInputBufferQueue != null) goto L10;
        return;
    L10:
        if (this.mError == true) goto L51;
        YYMediaSample r0 = this.mLastDecodeSample;
        if (r0 != null) goto L14;
    L17:
        YYMediaSample r1 = (YYMediaSample) this.mInputBufferQueue.peek();
        if (r1 == null) goto L19;
        if (r1.mEndOfStream == true) goto L22;
        ByteBuffer r2 = this.mOutputBuffer;
        if (r2 == null) goto L26;
        r2.rewind();
        this.mDts2PtsMap.put(Long.valueOf(r1.mYYPtsMillions), Long.valueOf(r1.mYYPtsMillions));
        this.mInputBuffer.rewind();
        this.mInputBuffer.put(r1.mDataByteBuffer);
        if (r1.mFrameType != 0) goto L30;
        boolean r3 = true;
    L31:
        int r4 = this.mNativeFfmpgDecoder.decode(this.mInputBuffer, this.mOutputBuffer, r3);
        if (r4 != (-2)) goto L34;
        c.v(IMediaFilter.TAG, "allocate new buffer:width=" + this.mPlanWidth + ",height=" + this.mPlanHeight);
        ByteBuffer r5 = ByteBuffer.allocateDirect((int) (((double) (this.mPlanWidth * this.mPlanHeight)) * 1.5d));
        this.mOutputBuffer = r5;
        r4 = this.mNativeFfmpgDecoder.decode(this.mInputBuffer, r5, r3);
    L34:
        if (r4 > 0) goto L35;
        if (r4 == 0) goto L47;
        if (r4 != (-1)) goto L10;
        c.e(this, "decoder error!!!");
        this.mError = true;
        onError(-8, "ffmpeg decode filter decode failed!");
        goto L10
    L47:
        this.mInputBufferQueue.remove();
        goto L10
    L35:
        this.mInputBufferQueue.remove();
        YYMediaSample r6 = this.mFilterContext.getSampleAllocator().alloc();
        Iterator<Map.Entry<Long, Long>> r7 = this.mDts2PtsMap.entrySet().iterator();
        if (r7.hasNext() == false) goto L38;
        r6.mYYPtsMillions = r7.next().getValue().longValue();
        r7.remove();
    L38:
        ByteBuffer r8 = ByteBuffer.allocate(this.mOutputBuffer.remaining());
        r6.mDataByteBuffer = r8;
        if (r8 == null) goto L40;
        r8.put(this.mOutputBuffer);
        r6.mDataByteBuffer.position(0);
        r6.mBufferOffset = 0;
        r6.mDeliverToEncoder = true;
        r6.mWidth = this.mWidth;
        r6.mHeight = this.mHeight;
        r6.mPlanWidth = this.mPlanWidth;
        r6.mPlanHeight = this.mPlanHeight;
        r6.mSampleType = SampleType.VIDEO;
        r6.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r6.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        long r9 = r6.mYYPtsMillions;
        r6.mAndoridPtsNanos = 1000000 * r9;
        this.mFilterContext.mStateMonitor.r(0, r9);
        if (tryToDeliverToOuputFilter(r6) == false) goto L70;
        r6.decRef();
        goto L10
    L70:
        return;
    L40:
        c.e(IMediaFilter.TAG, "no memory to allocate for decode");
        this.mError = true;
        return;
    L30:
        r3 = false;
        goto L31
    L26:
        return;
    L22:
        c.j(this, "decoder recv end of input stream");
        this.mInputEndOfStream = true;
        processEndofStream();
        return;
    L19:
        return;
    L14:
        if (tryToDeliverToOuputFilter(r0) == false) goto L69;
        this.mLastDecodeSample.decRef();
        this.mLastDecodeSample = null;
        goto L17
    L69:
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
        if (r2.what != 20000) goto L7;
        doDecodeFrame();
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    @TargetApi(16)
    public void initDecoder(MediaFormat r6) {
        super.initDecoder(r6);
        int r0 = a.a(r6);
        NativeFfmpeg r1 = new NativeFfmpeg();
        this.mNativeFfmpgDecoder = r1;
        r1.setCallback(this);
        if (this.mNativeFfmpgDecoder.create(a.a(r6), r6) >= 0) goto L6;
        onError(-7, "ffmpeg decoder filter create decoder failed!");
    L6:
        if (r0 != 6) goto L8;
    L9:
        int r2 = r6.getInteger("width");
        int r7 = r6.getInteger("height");
        this.mWidth = r2;
        this.mPlanWidth = r2;
        this.mHeight = r7;
        this.mPlanHeight = r7;
        int r3 = 16;
        int r4 = (r2 / 16) * 16;
        if ((r2 % 16) != 0) goto L12;
        int r5 = 0;
    L13:
        int r8 = r4 + r5;
        int r9 = (r7 / 16) * 16;
        if ((r7 % 16) != 0) goto L16;
        r3 = 0;
    L16:
        int r10 = (int) (((double) (r8 * (r9 + r3))) * 1.5d);
        this.mOutputBuffer = ByteBuffer.allocateDirect(r10);
        this.mInputBuffer = ByteBuffer.allocateDirect(r10);
    L17:
        b r11 = new b("ffmpegDecoder");
        this.mDecoderThread = r11;
        r11.m(this);
        this.mDecoderThread.o();
        c.j(this, "initDecoder finish frameType:" + r0);
        return;
    L12:
        r5 = 16;
        goto L13
    L8:
        if (r0 != 7) goto L17;
        goto L9
    }

    @Override // com.ycloud.svplayer.NativeFfmpeg.Callback
    public void onFormatChanged(MediaInfo r3) {
        this.mWidth = r3.width;
        this.mHeight = r3.height;
        this.mPlanWidth = r3.planeWidth;
        this.mPlanHeight = r3.planeHeight;
        c.v(IMediaFilter.TAG, "onFormatChanged:width=" + this.mWidth + ",height=" + this.mHeight + ",planeWidth=" + this.mPlanWidth + ",planeHeight=" + this.mPlanHeight);
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onPause() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onResume() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStart() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
    }

    /* JADX INFO: renamed from: outputMediaSample, reason: avoid collision after fix types in other method */
    public void outputMediaSample2(YYMediaSample r4) {
        Process.myPid();
        Log.e(IMediaFilter.TAG, "[FfmpegDecoderFilter] sample.buffersize: " + r4.mBufferSize);
        decodeFrame();
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.OutputCallback
    public /* bridge */ /* synthetic */ void outputMediaSample(YYMediaSample r1) {
        outputMediaSample2(r1);
    }

    public void processEndofStream() {
        this.mInputEndOfStream = true;
        if (this.mOutputEndOfStream == false) goto L5;
        return;
    L5:
        YYMediaSample r1 = this.mLastDecodeSample;
        if (r1 != null) goto L8;
    L15:
        this.mOutputBuffer.rewind();
        c.j(this, "decoder flush begin!!");
        int r2 = this.mNativeFfmpgDecoder.flush(this.mOutputBuffer);
        c.j(this, "decoder flush end!!");
        if (r2 > 0) goto L17;
        if (r2 != 0) goto L27;
        c.j(this, "FfmpegDecoderFilter processEndOfStream flush decoder: EGAIN");
        goto L5
    L27:
        if (r2 != (-2)) goto L32;
        this.mFilterContext.mStateMonitor.s(0);
        c.j(this, "FfmpegDecoderFilter end of stream begin!");
        YYMediaSample r3 = this.mFilterContext.getSampleAllocator().alloc();
        r3.mEndOfStream = true;
        r3.mDeliverToEncoder = true;
        r3.mSampleType = SampleType.VIDEO;
        if (tryToDeliverToOuputFilter(r3) == false) goto L44;
        r3.decRef();
        c.j(this, "FfmpegDecoderFilter end of stream end!");
        this.mOutputEndOfStream = true;
        return;
    L44:
        return;
    L32:
        c.j(this, "FfmpegDecoderFilter processEndOfStream flush decoder fail:" + r2);
        onError(-8, "ffmpeg decoder filter decode failed when flush.");
        return;
    L17:
        YYMediaSample r4 = this.mFilterContext.getSampleAllocator().alloc();
        Iterator<Map.Entry<Long, Long>> r5 = this.mDts2PtsMap.entrySet().iterator();
        if (r5.hasNext() == false) goto L20;
        r4.mYYPtsMillions = r5.next().getValue().longValue();
        r5.remove();
    L20:
        ByteBuffer r6 = ByteBuffer.allocate(this.mOutputBuffer.remaining());
        r4.mDataByteBuffer = r6;
        r6.put(this.mOutputBuffer);
        r4.mDataByteBuffer.position(0);
        r4.mBufferOffset = 0;
        r4.mDeliverToEncoder = true;
        r4.mWidth = this.mWidth;
        r4.mHeight = this.mHeight;
        r4.mPlanWidth = this.mPlanWidth;
        r4.mPlanHeight = this.mPlanHeight;
        r4.mEncodeWidth = this.mFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r4.mEncodeHeight = this.mFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r4.mSampleType = SampleType.VIDEO;
        long r7 = r4.mYYPtsMillions;
        r4.mAndoridPtsNanos = 1000000 * r7;
        this.mFilterContext.mStateMonitor.r(0, r7);
        if (tryToDeliverToOuputFilter(r4) == false) goto L46;
        r4.decRef();
        goto L5
    L46:
        return;
    L8:
        if (tryToDeliverToOuputFilter(r1) == false) goto L45;
        YYMediaSample r8 = this.mLastDecodeSample;
        if (r8.mEndOfStream == true) goto L12;
        r8.decRef();
        this.mLastDecodeSample = null;
        goto L15
    L12:
        c.j(this, "processEndOfStream, end of stream 1");
        this.mOutputEndOfStream = true;
        this.mLastDecodeSample.decRef();
        this.mLastDecodeSample = null;
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    public void releaseDecoder() {
        c.j(this, "releaseDecoder ffmpeg");
        super.releaseDecoder();
        b r0 = this.mDecoderThread;
        if (r0 == null) goto L5;
        r0.p();
        this.mDecoderThread = null;
    L5:
        NativeFfmpeg r1 = this.mNativeFfmpgDecoder;
        if (r1 == null) goto L8;
        r1.destroy();
        this.mNativeFfmpgDecoder = null;
    L8:
        this.mOutputBuffer = null;
        this.mInputBufferQueue = null;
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
