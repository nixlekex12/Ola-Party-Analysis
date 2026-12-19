package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.common.g;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.hiyo.aab.aop.a;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class FFmpegDemuxDecodeFilter extends AbstractYYMediaFilter {
    private long mContext;
    private long mDuration;
    private String mFileName;
    private MediaFilterContext mFilterContext;
    private ByteBuffer mFrameBuffer;
    private int mHeight;
    private AtomicBoolean mInited;
    private Object mLock;
    private int mOutputHeight;
    private int mOutputWidth;
    private int mRotate;
    private int mSnapShotCnt;
    private long mStartTime;
    private int mWidth;

    static {
        g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        c.d("FFmpegDemuxDecodeFilter", "load so fail");
        e.printStackTrace();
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

    public FFmpegDemuxDecodeFilter(MediaFilterContext r3) {
        this.mInited = new AtomicBoolean(false);
        this.mLock = new Object();
        this.mFilterContext = r3;
    }

    private native long ffmpegDemuxDecodeCreatCtx();

    private native long ffmpegDemuxDecodeRelease(long r1);

    private native void ffmpegDemuxDecodeStart(long r1, String r3, long r4, long r6, long r8, long r10);

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        Object r0 = this.mLock;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == true) goto L9;
        c.e("FFmpegDemuxDecodeFilter", "Should init first !");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L9:
        long r1 = this.mContext;     // Catch: Throwable -> L18
        if (r1 == 0) goto L13;
        ffmpegDemuxDecodeRelease(r1);     // Catch: Throwable -> L18
        this.mContext = 0;     // Catch: Throwable -> L18
    L13:
        if (this.mFrameBuffer == null) goto L15;
        this.mFrameBuffer = null;     // Catch: Throwable -> L18
    L15:
        this.mInited.set(false);     // Catch: Throwable -> L18
        c.l("FFmpegDemuxDecodeFilter", "deInit OK .");     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
    }

    public void init(String r6, int r7, int r8, int r9) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mFileName = r6;     // Catch: Throwable -> L12
        long r1 = ffmpegDemuxDecodeCreatCtx();     // Catch: Throwable -> L12
        this.mContext = r1;     // Catch: Throwable -> L12
        if (r1 != 0) goto L9;
        c.e("FFmpegDemuxDecodeFilter", "init failed, mContext == 0, mContext:" + this.mContext);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L9:
        this.mOutputWidth = r7;     // Catch: Throwable -> L12
        this.mOutputHeight = r8;     // Catch: Throwable -> L12
        this.mSnapShotCnt = r9;     // Catch: Throwable -> L12
        this.mInited.set(true);     // Catch: Throwable -> L12
        c.l("FFmpegDemuxDecodeFilter", "Init OK .");     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public ByteBuffer mallocByteBuffer(int r2, int r3, int r4) {
        if (this.mInited.get() == true) goto L7;
        c.e("FFmpegDemuxDecodeFilter", "Should init first !");
        return null;
    L7:
        if (this.mWidth == r2) goto L9;
    L13:
        this.mWidth = r2;
        this.mHeight = r3;
        this.mRotate = r4;
        this.mFrameBuffer = ByteBuffer.allocateDirect(((r2 * r3) * 3) / 2);     // Catch: Throwable -> L16
    L19:
        return this.mFrameBuffer;
    L16:
        th = move-exception;
        c.e(this, "allocate frame buffer failed: " + th.getMessage());
        goto L19
    L9:
        if (this.mHeight != r3) goto L13;
        ByteBuffer r0 = this.mFrameBuffer;
        if (r0 == null) goto L13;
        return r0;
    }

    @TargetApi(16)
    public void onVideoFrameDataReady(int r6, long r7) {
        if (this.mInited.get() == true) goto L6;
        c.e("FFmpegDemuxDecodeFilter", "Should init first !");
        return;
    L6:
        YYMediaSample r0 = this.mFilterContext.getSampleAllocator().alloc();
        if (r6 <= 0) goto L20;
        r0.mSampleType = SampleType.VIDEO;
        r0.mYYPtsMillions = r7;
        r0.mAndoridPtsNanos = r7 * 1000000;
        r0.mWidth = this.mWidth;
        r0.mHeight = this.mHeight;
        r0.mDisplayRotation = this.mRotate;
        r0.mEncodeWidth = this.mOutputWidth;
        r0.mEncodeHeight = this.mOutputHeight;
        r0.mDeliverToEncoder = true;
        ByteBuffer r8 = ByteBuffer.allocateDirect(r6);
        ByteBuffer r9 = this.mFrameBuffer;
        if (r9 != null) goto L11;
    L18:
        c.e("FFmpegDemuxDecodeFilter", "frameBuffer size and sample buffer size not equal, just return");
        r0.decRef();
        return;
    L11:
        if (r9.remaining() > r6) goto L18;
        r8.put(this.mFrameBuffer);     // Catch: BufferOverflowException -> L15
    L17:
        this.mFrameBuffer.rewind();
        r8.rewind();
        r0.mDataByteBuffer = r8;
        r0.mBufferSize = r6;
    L21:
        deliverToDownStream(r0);
        r0.decRef();
        return;
    L15:
        e = move-exception;
        c.e("FFmpegDemuxDecodeFilter", "Exception " + e.getMessage());
        goto L17
    L20:
        c.l("FFmpegDemuxDecodeFilter", " video end of stream");
        r0.mEndOfStream = true;
        r0.mDeliverToEncoder = true;
        r0.mDataByteBuffer = null;
        r0.mBufferOffset = 0;
        r0.mBufferSize = 0;
        r0.mWidth = this.mWidth;
        r0.mHeight = this.mHeight;
        r0.mEncodeWidth = this.mOutputWidth;
        r0.mEncodeHeight = this.mOutputHeight;
        r0.mBufferFlag |= 4;
        goto L21
    }

    public void setSnapshotRange(int r4, int r5) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mStartTime = r4;     // Catch: Throwable -> L8
        this.mDuration = r5;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void start() {
        Object r0 = this.mLock;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.mInited.get() == true) goto L9;
        c.e("FFmpegDemuxDecodeFilter", "Should init first !");     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L9:
        long r6 = Runtime.getRuntime().availableProcessors();     // Catch: Throwable -> L20
        String r1 = this.mFileName;     // Catch: Throwable -> L20
        if (r1 != null) goto L12;
    L17:
        c.e("FFmpegDemuxDecodeFilter", "Snapshot file path is NULL !");     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L12:
        if (r1.isEmpty() == true) goto L17;
        ffmpegDemuxDecodeStart(this.mContext, this.mFileName, r6, this.mSnapShotCnt, this.mStartTime, this.mDuration);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
    }
}
