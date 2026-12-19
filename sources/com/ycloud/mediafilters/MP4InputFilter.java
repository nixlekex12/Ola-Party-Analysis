package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.RectF;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.Message;
import com.ycloud.api.common.SampleType;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.svplayer.MediaExtractorCompositor;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class MP4InputFilter extends AbstractInputFilter implements b.InterfaceC0720b, MediaBufferQueue.InputCallback {
    private Context mAndroidContext;
    private boolean mAudioEndOfStream;
    private MediaFormat mAudioFormat;
    private int mAudioFrameCnt;
    private int mAudioTrackIndex;
    private MediaExtractor mExtractor;
    private InterLeaveSyncer.InterleaveStreamChecker mInterleaveChecker;
    private AtomicBoolean mIsThreadStarted;
    private long mLastVideoReadPts;
    private MediaFilterContext mMediaFilterContext;
    private String mMp4Filename;
    private ByteBuffer mReadBuffer;
    private b mReadThread;
    private Object mThreadObj;
    private boolean mVideoEndOfStream;
    private MediaFormat mVideoFormat;
    private int mVideoFrameCnt;
    private int mVideoHeight;
    private AtomicInteger mVideoIds;
    private int mVideoTrackIndex;
    private int mVideoWidth;

    public MP4InputFilter(String r5, MediaFilterContext r6) {
        this.mVideoTrackIndex = -1;
        this.mAudioTrackIndex = -1;
        this.mVideoIds = new AtomicInteger(0);
        this.mLastVideoReadPts = -1;
        this.mReadBuffer = null;
        this.mInterleaveChecker = null;
        this.mThreadObj = new Object();
        this.mIsThreadStarted = new AtomicBoolean(false);
        this.mMp4Filename = r5;
        this.mAndroidContext = r6.getAndroidContext();
        this.mMediaFilterContext = r6;
    }

    private void doVideoSeekTo(long r4) {
        this.mVideoOutputBufferQueue.clear();
        this.mVideoIds.set(0);
        this.mExtractor.seekTo(r4, 0);
        c.j(this, "[seek] doVideoSeekTo: " + r4);
        this.mVideoFrameCnt = 0;
        readFrame(SampleType.VIDEO);
    }

    private void readFrame(SampleType r14) {
        int r1 = 0;
        int r2 = 0;
    L3:
        int r3 = r1 + 1;
        if (r1 >= 32) goto L63;
        if (this.mVideoEndOfStream == true) goto L51;
        SampleType r4 = SampleType.VIDEO;
        if (r14 != r4) goto L13;
        InterLeaveSyncer.InterleaveStreamChecker r5 = this.mInterleaveChecker;
        if (r5 == null) goto L13;
        r5.check();
    L13:
        if (this.mReadBuffer != null) goto L15;
        this.mReadBuffer = ByteBuffer.allocate((this.mVideoWidth * this.mVideoHeight) * 4);
    L15:
        this.mReadBuffer.clear();
        int r6 = this.mExtractor.readSampleData(this.mReadBuffer, 0);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        YYMediaSample r7 = this.mMediaFilterContext.getSampleAllocator().alloc();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mSampleType = r4;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mVideoChangedType = this.mExtractor.videoChangedType();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        MediaExtractor r8 = this.mExtractor;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        if ((r8 instanceof MediaExtractorCompositor) == false) goto L22;
        RectF r9 = ((MediaExtractorCompositor) r8).getCurrentClipRect();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        if (r9 == null) goto L22;
        r7.mClipInputBottom = r9.bottom;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mClipInputTop = r9.top;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mClipInputLeft = r9.left;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mClipInputRight = r9.right;     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L22:
        if (r7.mVideoChangedType != 1) goto L25;
        ByteBuffer r10 = ByteBuffer.allocate(r6);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r10.put(this.mReadBuffer.array(), 0, r6);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r10.flip();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mWidth = this.mVideoWidth;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mHeight = this.mVideoHeight;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mMediaFormat = this.mVideoFormat;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mDataByteBuffer = r10;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferOffset = 0;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferSize = r6;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mSampleId = this.mVideoIds.getAndAdd(1);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        long r11 = this.mExtractor.getSampleTime() * 1000;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mAndoridPtsNanos = r11;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mYYPtsMillions = r11 / 1000000;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mDataByteBuffer.rewind();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        this.mVideoOutputBufferQueue.add(r7);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.decRef();     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L62:
        r1 = r3;
        goto L3
    L25:
        if (r6 != (-1)) goto L27;
        c.j(this, "MP4InputFilter video end of stream");     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mEndOfStream = true;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mDataByteBuffer = null;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferOffset = 0;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferSize = 0;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mSampleId = this.mVideoIds.getAndAdd(1);     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L28:
        MediaBufferQueue r12 = this.mVideoOutputBufferQueue;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        if (r12 != null) goto L31;
    L41:
        this.mVideoIds.decrementAndGet();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.decRef();     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L76:
        return;
    L31:
        if (r12.add(r7) == false) goto L41;
        if (r6 == (-1)) goto L36;
        this.mMediaFilterContext.getMediaStats().m();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        InterLeaveSyncer.InterleaveStreamChecker r13 = this.mInterleaveChecker;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        if (r13 == null) goto L36;
        r13.setLastDts(r7.mAndoridPtsNanos / 1000000);     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L36:
        this.mVideoFrameCnt++;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        this.mExtractor.advance();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        if (r6 != (-1)) goto L39;
        this.mMediaFilterContext.mStateMonitor.E(0);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        this.mVideoEndOfStream = true;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        c.j(this, "[input] MP4InputFilter get a video frame, sampleSize " + r6 + " frameCnt =" + (this.mVideoFrameCnt - 1) + " pts=" + this.mLastVideoReadPts);     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L40:
        r7.decRef();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        goto L51
    L39:
        this.mMediaFilterContext.mStateMonitor.D(0, r7.mYYPtsMillions);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        this.mLastVideoReadPts = r7.mAndoridPtsNanos / 1000000;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        goto L40
    L27:
        ByteBuffer r15 = ByteBuffer.allocate(r6);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r15.put(this.mReadBuffer.array(), 0, r6);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r15.flip();     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mWidth = this.mVideoWidth;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mHeight = this.mVideoHeight;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mMediaFormat = this.mVideoFormat;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mDataByteBuffer = r15;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferOffset = 0;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mBufferSize = r6;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mSampleId = this.mVideoIds.getAndAdd(1);     // Catch: Exception -> L43 IllegalArgumentException -> L45
        long r16 = this.mExtractor.getSampleTime() * 1000;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mAndoridPtsNanos = r16;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mYYPtsMillions = r16 / 1000000;     // Catch: Exception -> L43 IllegalArgumentException -> L45
        r7.mDataByteBuffer.rewind();     // Catch: Exception -> L43 IllegalArgumentException -> L45
    L45:
        e = move-exception;
        c.e(this, "[exception] readFrame video: " + e.toString());
        int r17 = r2 + 1;
        if (r2 >= 2) goto L49;
        r2 = r17;
        goto L62
    L49:
        return;
    L43:
        e = move-exception;
        c.e(this, "[exception]: video track" + e.toString());
    L51:
        if (this.mVideoEndOfStream == false) goto L62;
        if (this.mAudioEndOfStream == false) goto L62;
        Object r18 = this.mThreadObj;
        monitor-enter(r18);
        this.mReadThread.p();     // Catch: Throwable -> L59
        monitor-exit(r18);     // Catch: Throwable -> L59
        return;
    L59:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.InputCallback
    public void getMediaSample(SampleType r5) {
        Object r0 = this.mThreadObj;
        monitor-enter(r0);
        b r1 = this.mReadThread;     // Catch: Throwable -> L24
        if (r1 != null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L9:
        if (r1.d() != null) goto L13;
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L13:
        if (Looper.myLooper() != this.mReadThread.d().getLooper()) goto L15;
        readFrame(r5);     // Catch: Throwable -> L24
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L24
        return;
    L15:
        Message r2 = new Message();     // Catch: Throwable -> L24
        r2.what = 1;     // Catch: Throwable -> L24
        if (r5 != SampleType.VIDEO) goto L19;
        r2.arg1 = 0;     // Catch: Throwable -> L24
    L21:
        this.mReadThread.k(r2);     // Catch: Throwable -> L24
        goto L22
    L19:
        if (r5 != SampleType.AUDIO) goto L21;
        r2.arg1 = 1;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 != 1) goto L11;
        int r4 = r3.arg1;
        if (r4 != 0) goto L8;
        SampleType r5 = SampleType.VIDEO;
    L7:
        readFrame(r5);
        return;
    L8:
        if (r4 != 1) goto L15;
        r5 = SampleType.AUDIO;
        goto L7
    L15:
        return;
    L11:
        if (r0 != 2) goto L16;
        doVideoSeekTo(((Long) r3.obj).longValue());
        return;
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onPause() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onResume() {
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStart() {
        if (open_stream() == false) goto L5;
        readFrame(SampleType.VIDEO);
        readFrame(SampleType.AUDIO);
        return;
    L5:
        com.ycloud.api.process.b r0 = this.mMediaListener.get();
        if (r0 == null) goto L10;
        r0.onError(-2, "error at open_stream");
        return;
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
        MediaExtractor r0 = this.mExtractor;
        if (r0 == null) goto L6;
        r0.release();
        return;
    }

    @TargetApi(16)
    public boolean open_stream() {
        c.j(this, "MP4InputFilter.open_stream begin, mp4Filename:" + this.mMp4Filename);
        MediaExtractor r0 = this.mExtractor;
        if (r0 != null) goto L5;
    L6:
        if (r0 != null) goto L34;
        this.mExtractor = new MediaExtractor(3);
    L34:
        this.mExtractor.setDataSource(this.mMp4Filename, null);     // Catch: IOException -> L28
        int r2 = this.mExtractor.getTrackIndex("video/");
        if (r2 != (-1)) goto L30;
        String r1 = " mp4 file has no video track, filename=" + this.mMp4Filename;
    L13:
        c.e(this, r1);
        stop();
        return false;
    L30:
        this.mExtractor.selectTrack(r2);     // Catch: IllegalArgumentException -> L25
        this.mVideoFormat = this.mExtractor.getTrackFormat(r2);
        YYMediaSample r3 = this.mMediaFilterContext.getSampleAllocator().alloc();
        r3.mSampleType = SampleType.VIDEO;
        MediaFormat r4 = this.mVideoFormat;
        r3.mMediaFormat = r4;
        r3.mWidth = r4.getInteger("width");
        r3.mHeight = this.mVideoFormat.getInteger("height");
        r3.mSampleId = this.mVideoIds.getAndAdd(1);
        c.b(this, "MP4InputFilter.videotrack. width=" + r3.mWidth + " height=" + r3.mHeight);
        this.mVideoWidth = r3.mWidth;
        this.mVideoHeight = r3.mHeight;
        deliverToDownStream(r3);     // Catch: Exception -> L19
    L21:
        r3.decRef();
        IMediaSession r5 = this.mMediaSession;
        if (r5 == null) goto L24;
        r5.setInputVideoFormat(this.mVideoFormat);
    L24:
        return true;
    L19:
        e = move-exception;
        c.e(this, "MP4InputFitler.videoTrack mediaforat exception: " + e.toString());
    L25:
        e = move-exception;
        StringBuilder r6 = new StringBuilder();
        r6.append(" mp4 file video track error, filename=");
        r6.append(this.mMp4Filename);
        r6.append(", ex=");
        String r7 = e.getMessage();
    L27:
        r6.append(r7);
        r1 = r6.toString();
    L28:
        e = move-exception;
        e.printStackTrace();
        r6 = new StringBuilder();
        r6.append("[exception] setDataSource: ");
        r7 = e.toString();
        goto L27
    L5:
        if (this.mVideoFormat != null) goto L24;
        goto L6
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void setAudioOutputQueue(MediaBufferQueue r1) {
        super.setAudioOutputQueue(r1);
    }

    public void setExtractor(MediaExtractor r1) {
        this.mExtractor = r1;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void setVideoOutputQueue(MediaBufferQueue r1) {
        super.setVideoOutputQueue(r1);
        if (r1 == null) goto L6;
        r1.setInputCallback(this);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void start() {
        if (this.mIsThreadStarted.get() == false) goto L6;
        return;
    L6:
        if (this.mMediaFilterContext.getInterleaveSyncer() == null) goto L8;
        this.mInterleaveChecker = this.mMediaFilterContext.getInterleaveSyncer().createStreamChecker(SampleType.VIDEO);
    L8:
        this.mIsThreadStarted.set(true);
        Object r0 = this.mThreadObj;
        monitor-enter(r0);
        c.j(this, "MP4InputFilter.start begin");     // Catch: Throwable -> L13
        b r1 = new b("ymrsdk_mp4Input");     // Catch: Throwable -> L13
        this.mReadThread = r1;     // Catch: Throwable -> L13
        r1.m(this);     // Catch: Throwable -> L13
        this.mReadThread.o();     // Catch: Throwable -> L13
        c.j(this, "MP4InputFilter start end");     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void stop() {
        if (this.mIsThreadStarted.get() == true) goto L5;
        return;
    L5:
        InterLeaveSyncer.InterleaveStreamChecker r0 = this.mInterleaveChecker;
        if (r0 == null) goto L8;
        r0.stop();
    L8:
        this.mIsThreadStarted.set(false);
        Object r1 = this.mThreadObj;
        monitor-enter(r1);
        c.j(this, "MP4InputFilter.stop begin");     // Catch: Throwable -> L16
        b r2 = this.mReadThread;     // Catch: Throwable -> L16
        if (r2 == null) goto L13;
        r2.p();     // Catch: Throwable -> L16
    L13:
        c.j(this, "MP4InputFilter.stop end");     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void videoSeekTo(long r4) {
        if (this.mIsThreadStarted.get() == true) goto L5;
        return;
    L5:
        Object r0 = this.mThreadObj;
        monitor-enter(r0);
        c.j(this, "[seek] Mp4InputFilter.seekVideoToBegin");     // Catch: Throwable -> L21
        b r1 = this.mReadThread;     // Catch: Throwable -> L21
        if (r1 != null) goto L10;
    L18:
        c.j(this, "Mp4InputFilter.seekVideoToBegin, input thread is null");     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L10:
        if (r1.d() == null) goto L18;
        if (Looper.myLooper() != this.mReadThread.d().getLooper()) goto L15;
        doVideoSeekTo(r4);     // Catch: Throwable -> L21
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L15:
        Message r2 = new Message();     // Catch: Throwable -> L21
        r2.what = 2;     // Catch: Throwable -> L21
        r2.obj = Long.valueOf(r4);     // Catch: Throwable -> L21
        this.mReadThread.k(r2);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }
}
