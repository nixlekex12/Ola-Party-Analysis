package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.view.Surface;
import com.ycloud.api.common.SampleType;
import com.ycloud.gpuimagefilter.utils.b;
import com.ycloud.mediacodec.AbstractMediaCodecDecoder;
import com.ycloud.mediacodec.AbstractMediaCodecDecoderAsync;
import com.ycloud.mediacodec.VideoDecodeType;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediacodec.videocodec.VideoMediaCodecDecoderAsync;
import com.ycloud.toolbox.gles.utils.h;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class H264HwDecoderFilter extends AbstractMediaDecoderFilter implements SurfaceTexture.OnFrameAvailableListener, AbstractMediaCodecDecoder.Callback, AbstractMediaCodecDecoderAsync.ISampleBufferQueue {
    private ConcurrentLinkedQueue<Long> mCachedPtsList;
    private LinkedHashMap<Integer, RectF> mClipRects;
    long mCurrBufferPts;
    VideoMediaCodecDecoderAsync mDecoder;
    private VideoDecoderGroupFilter mDecoderGroup;
    h mExtTexture;
    int mFrameCnt;
    private boolean mHaveFirstFrame;
    int mHeight;
    protected AtomicReference<MediaBufferQueue<YYMediaSample>> mInputBufferQueue;
    Surface mSurface;
    boolean mSurfaceMode;
    SurfaceTexture mSurfaceTexture;
    private boolean mUsePtsFromBufferInfo;
    MediaFilterContext mVideoFilterContext;
    int mWidth;

    public H264HwDecoderFilter(MediaFilterContext r5, boolean r6) {
        this.mInputBufferQueue = new AtomicReference(null);
        this.mDecoder = null;
        this.mSurface = null;
        this.mSurfaceTexture = null;
        this.mExtTexture = null;
        this.mVideoFilterContext = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mFrameCnt = 0;
        this.mSurfaceMode = false;
        this.mCurrBufferPts = -1;
        this.mHaveFirstFrame = false;
        this.mCachedPtsList = new ConcurrentLinkedQueue();
        this.mDecoderGroup = null;
        this.mUsePtsFromBufferInfo = false;
        this.mClipRects = null;
        this.mVideoFilterContext = r5;
        this.mSurfaceMode = r6;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        c.j(this, "deInit");
        super.deInit();
        Surface r0 = this.mSurface;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        SurfaceTexture r1 = this.mSurfaceTexture;
        if (r1 == null) goto L8;
        r1.release();
        this.mSurfaceTexture = null;
    L8:
        h r2 = this.mExtTexture;
        if (r2 == null) goto L11;
        r2.d();
        this.mExtTexture = null;
    L11:
        this.mClipRects = null;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    public void decodeFrame() {
        if (this.mDecoder == null) goto L6;
        c.b(this, "decoder: processMediaSample");
        this.mDecoder.decodeMediaSample(null);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    @TargetApi(16)
    public void initDecoder(MediaFormat r3) {
        c.j(this, "H264HwDecoderFilter initDecoder begin");
        super.initDecoder(r3);
        this.mWidth = r3.getInteger("width");
        this.mHeight = r3.getInteger("height");
        this.mVideoFilterContext.getGLManager().registerFilter(this);
        if (this.mSurfaceMode == false) goto L5;
        initDecoderSurface();
    L6:
        this.mVideoFilterContext.mStateMonitor.t(0);
        this.mDecoder.setCallback(this);
        c.j(this, "H264HwDecoderFilter initDecoder end");
        return;
    L5:
        this.mDecoder = new VideoMediaCodecDecoderAsync(this.mMediaFormat, null, this);
        goto L6
    }

    public void initDecoderSurface() {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.mDecoder != null) goto L20;
        final AtomicBoolean r0 = new AtomicBoolean(false);     // Catch: Throwable -> L22
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass1(this, this, r0));     // Catch: Throwable -> L22
        c.j(this, " syncObj check");     // Catch: Throwable -> L22
        if (r0.get() == true) goto L19;
        monitor-enter(r0);     // Catch: Throwable -> L22
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L9:
        if (r0.get() == false) goto L27;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
    L27:
        r0.wait();     // Catch: InterruptedException -> L12 Throwable -> L16
    L12:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L16
    L19:
        c.j(this, " syncObj checked");     // Catch: Throwable -> L22
        this.mDecoder = new VideoMediaCodecDecoderAsync(this.mMediaFormat, this.mSurface, this);     // Catch: Throwable -> L22
    L20:
        monitor-exit(this);     // Catch: Throwable -> L22
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onClipRectUpdate(float r4, float r5, float r6, float r7, long r8) {
        if (this.mClipRects != null) goto L5;
        this.mClipRects = new LinkedHashMap();
    L5:
        this.mClipRects.put(Integer.valueOf((int) r8), new RectF(r5, r6, r7, r4));
        c.l(IMediaFilter.TAG, "H264HwDecoderFilter onClipRectUpdate rect bottom " + r4 + " top " + r6 + " left " + r5 + " right " + r7 + " ptsMillions " + r8);
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onEndOfInputStream() {
        this.mHaveFirstFrame = false;
        this.mCachedPtsList.clear();
        if (this.mSurfaceMode == false) goto L5;
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass3(this));
        return;
    L5:
        YYMediaSample r0 = this.mVideoFilterContext.getSampleAllocator().alloc();
        r0.mSampleType = SampleType.VIDEO;
        r0.mBufferFlag |= 4;
        r0.mEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        r0.mDeliverToEncoder = true;
        deliverToDownStream(r0);
        r0.decRef();
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onError(int r3, String r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("h264HwDecoder error: ");
        if (r4 != null) goto L5;
        String r1 = "";
    L6:
        r0.append(r1);
        c.e(this, r0.toString());
        this.mHaveFirstFrame = false;
        this.mCachedPtsList.clear();
        VideoDecoderGroupFilter r2 = this.mDecoderGroup;
        if (r2 == null) goto L10;
        r2.onDecodeError(VideoDecodeType.HARD_DECODE, r3, r4);
        return;
    L10:
        return;
    L5:
        r1 = r4;
        goto L6
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onFormatChanged(MediaFormat r1) {
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r13) {
    L28:
        e = move-exception;
        c.e(this, "H264HwDecoderFilter.onFrameAvaible exception: " + e.toString());
        this.mDecoder.stopDecode();
        this.mDecoder.releaseDecoder();
        onError(-6, "onFrameAvailable:" + e.getMessage());
        return;
    L3:
        if (r13.equals(this.mSurfaceTexture) == true) goto L6;
        c.e(this, "[tracer] H264HwDecoderFilter.handleFrameAvailble, not same surfaceTexture or not initialized");     // Catch: Exception -> L28
        return;
    L6:
        long r0 = System.currentTimeMillis();     // Catch: Exception -> L28
        this.mVideoFilterContext.getMediaStats().g(System.currentTimeMillis() - r0);     // Catch: Exception -> L28
        YYMediaSample r2 = this.mVideoFilterContext.getSampleAllocator().alloc();     // Catch: Exception -> L28
        r2.mWidth = this.mWidth;     // Catch: Exception -> L28
        r2.mHeight = this.mHeight;     // Catch: Exception -> L28
        r2.mTextureId = this.mExtTexture.f();     // Catch: Exception -> L28
        r2.mTextureTarget = 36197;     // Catch: Exception -> L28
        long r3 = r13.getTimestamp();     // Catch: Exception -> L28
        r2.mAndoridPtsNanos = r3;     // Catch: Exception -> L28
        r2.mYYPtsMillions = r3 / 1000000;     // Catch: Exception -> L28
        r2.mDeliverToEncoder = true;     // Catch: Exception -> L28
        r2.mClipWidth = r2.mWidth;     // Catch: Exception -> L28
        r2.mClipHeight = r2.mHeight;     // Catch: Exception -> L28
        r13.updateTexImage();     // Catch: Exception -> L28
        if (this.mCachedPtsList.isEmpty() == true) goto L9;
        this.mUsePtsFromBufferInfo = true;     // Catch: Exception -> L28
    L11:
        if (this.mUsePtsFromBufferInfo == false) goto L17;
        long r8 = this.mCachedPtsList.poll().longValue();     // Catch: Exception -> L14
        r2.mYYPtsMillions = r8;     // Catch: Exception -> L14
        r2.mAndoridPtsNanos = r8 * 1000000;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        c.e(IMediaFilter.TAG, "mCachedPtsList Exception: " + e.toString() + e.getMessage());     // Catch: Exception -> L28
    L17:
        if (this.mHaveFirstFrame == true) goto L21;
        this.mHaveFirstFrame = true;     // Catch: Exception -> L28
        if (r2.mYYPtsMillions == 0) goto L21;
        r2.mYYPtsMillions = 0;     // Catch: Exception -> L28
        r2.mAndoridPtsNanos = 0;     // Catch: Exception -> L28
    L21:
        LinkedHashMap<Integer, RectF> r4 = this.mClipRects;     // Catch: Exception -> L28
        if (r4 == null) goto L26;
        RectF r5 = b.a(r4, (int) r2.mYYPtsMillions);     // Catch: Exception -> L28
        if (r5 == null) goto L26;
        r2.mClipInputBottom = r5.bottom;     // Catch: Exception -> L28
        r2.mClipInputTop = r5.top;     // Catch: Exception -> L28
        r2.mClipInputLeft = r5.left;     // Catch: Exception -> L28
        r2.mClipInputRight = r5.right;     // Catch: Exception -> L28
        c.b(IMediaFilter.TAG, "H264HwDecoderFilter onFrameAvailable   YYPtsMillions " + r2.mYYPtsMillions + " Left " + r2.mClipInputLeft + " Right " + r2.mClipInputRight + " Bottom " + r2.mClipInputBottom + " Top " + r2.mClipInputTop);     // Catch: Exception -> L28
    L26:
        r2.mEncodeWidth = this.mVideoFilterContext.getVideoEncoderConfig().getEncodeWidth();     // Catch: Exception -> L28
        r2.mEncodeHeight = this.mVideoFilterContext.getVideoEncoderConfig().getEncodeHeight();     // Catch: Exception -> L28
        r2.mEncoderType = this.mVideoFilterContext.getVideoEncoderConfig().mEncodeType;     // Catch: Exception -> L28
        c.b(this, "[Encoder] decoder: recv decoded frame!!, [pts]" + (r2.mAndoridPtsNanos / 1000000) + " frameCnt=" + this.mFrameCnt);     // Catch: Exception -> L28
        r13.getTransformMatrix(r2.mTransform);     // Catch: Exception -> L28
        VideoMediaCodecDecoderAsync r14 = this.mDecoder;     // Catch: Exception -> L28
        int r6 = this.mFrameCnt + 1;     // Catch: Exception -> L28
        this.mFrameCnt = r6;     // Catch: Exception -> L28
        r14.setmOutputConsumeCnt(r6);     // Catch: Exception -> L28
        this.mVideoFilterContext.mStateMonitor.r(0, r2.mYYPtsMillions);     // Catch: Exception -> L28
        deliverToDownStream(r2);     // Catch: Exception -> L28
        this.mVideoFilterContext.getMediaStats().c(System.currentTimeMillis() - r0);     // Catch: Exception -> L28
        r2.decRef();     // Catch: Exception -> L28
        return;
    L9:
        c.e(IMediaFilter.TAG, "[PtsExport]decode to queue:cachedPts is empty");     // Catch: Exception -> L28
        this.mUsePtsFromBufferInfo = false;     // Catch: Exception -> L28
        goto L11
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onOutputBuffer(ByteBuffer r5, MediaCodec.BufferInfo r6, long r7, MediaFormat r9) {
        this.mVideoFilterContext.getMediaStats().l();
        YYMediaSample r10 = this.mVideoFilterContext.getSampleAllocator().alloc();
        int r0 = this.mWidth;
        r10.mWidth = r0;
        int r1 = this.mHeight;
        r10.mHeight = r1;
        r10.mTextureId = -1;
        r10.mTextureTarget = -1;
        long r8 = r7 * 1000;
        r10.mAndoridPtsNanos = r8;
        r10.mYYPtsMillions = r8 / 1000000;
        r10.mDeliverToEncoder = true;
        r10.mClipWidth = r0;
        r10.mClipHeight = r1;
        r10.mEncodeWidth = this.mVideoFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r10.mEncodeHeight = this.mVideoFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r10.mEncoderType = this.mVideoFilterContext.getVideoEncoderConfig().mEncodeType;
        r10.mDataByteBuffer = ByteBuffer.allocate(r6.size);
        int r11 = r5.position();
        r5.position(r6.offset);
        r10.mDataByteBuffer.put(r5);
        r5.position(r11);
        r10.mBufferSize = r6.size;
        r10.mBufferOffset = 0;
        deliverToDownStream(r10);
        r10.decRef();
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoder.Callback
    public void onOutputSurface(MediaFormat r3, long r4) {
        if (this.mSurfaceMode == false) goto L5;
        this.mCachedPtsList.add(Long.valueOf(r4 / 1000));
    L5:
        this.mVideoFilterContext.getMediaStats().l();
        this.mCurrBufferPts = r4;
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoderAsync.ISampleBufferQueue
    public YYMediaSample peek() {
        MediaBufferQueue<YYMediaSample> r0 = this.mInputBufferQueue.get();
        if (r0 != null) goto L5;
        return null;
    L5:
        return (YYMediaSample) r0.peek();
    }

    @Override // com.ycloud.mediafilters.AbstractMediaDecoderFilter
    public void releaseDecoder() {
        c.j(this, "releaseDecoder");
        monitor-enter(this);
        VideoMediaCodecDecoderAsync r0 = this.mDecoder;     // Catch: Throwable -> L11
        if (r0 == null) goto L7;
        r0.releaseDecoder();     // Catch: Throwable -> L11
        this.mDecoder = null;     // Catch: Throwable -> L11
    L7:
        this.mDecoderGroup = null;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        this.mVideoFilterContext.getGLManager().post(new AnonymousClass2(this));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediacodec.AbstractMediaCodecDecoderAsync.ISampleBufferQueue
    public boolean remove() {
        MediaBufferQueue<YYMediaSample> r0 = this.mInputBufferQueue.get();
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.remove();
    }

    public void setInputBufferQueue(MediaBufferQueue<YYMediaSample> r2) {
        this.mInputBufferQueue = new AtomicReference(r2);
    }

    public void setVideoDecoderGroup(VideoDecoderGroupFilter r1) {
        this.mDecoderGroup = r1;
    }
}
