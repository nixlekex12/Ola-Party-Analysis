package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Looper;
import android.os.Message;
import com.ycloud.api.common.SampleType;
import com.ycloud.datamanager.a;
import com.ycloud.datamanager.d;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.thread.b;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class MemInputFilter extends AbstractInputFilter implements b.InterfaceC0720b, MediaBufferQueue.InputCallback {
    private ByteBuffer mAudioBuffer;
    private boolean mAudioEndOfStream;
    private MediaExtractor mAudioExtractor;
    private MediaFormat mAudioFormat;
    private InterLeaveSyncer.InterleaveStreamChecker mInterleaveChecker;
    private MediaFilterContext mMediaFilterContext;
    private b mReadThread;
    private ByteBuffer mVideoBuffer;
    private boolean mVideoEndOfStream;
    private MediaExtractor mVideoExtractor;
    private MediaFormat mVideoFormat;
    private int mVideoHeight;
    private AtomicInteger mVideoIds;
    private int mVideoWidth;

    public MemInputFilter(MediaFilterContext r3) {
        this.mVideoIds = new AtomicInteger(0);
        this.mInterleaveChecker = null;
        this.mMediaFilterContext = r3;
    }

    @TargetApi(16)
    private void doVideoSeekTo(long r3) {
        this.mVideoOutputBufferQueue.clear();
        if (this.mVideoExtractor == null) goto L16;
        this.mVideoIds.set(0);
        this.mVideoExtractor.seekTo(r3, 0);
        YYMediaSample r4 = this.mMediaFilterContext.getSampleAllocator().alloc();
        r4.mSampleType = SampleType.VIDEO;
        r4.mMediaFormat = this.mVideoFormat;
        r4.mSampleId = this.mVideoIds.getAndAdd(1);
        if (this.mVideoFormat.containsKey("width") == false) goto L8;
        r4.mWidth = this.mVideoFormat.getInteger("width");
    L8:
        if (this.mVideoFormat.containsKey("height") == false) goto L10;
        r4.mHeight = this.mVideoFormat.getInteger("height");
    L10:
        c.j(this, "MemInputFilter.videotrack. width=" + r4.mWidth + " height=" + r4.mHeight);
        this.mVideoWidth = r4.mWidth;
        this.mVideoHeight = r4.mHeight;
        deliverToDownStream(r4);     // Catch: Exception -> L13
    L15:
        r4.decRef();
    L13:
        e = move-exception;
        c.e(this, "MemInputFilter.videoTrack mediaforat exception: " + e.toString());
    L16:
        readFrameInternel(SampleType.VIDEO);
    }

    @TargetApi(16)
    private boolean open_stream() {
        if (this.mVideoExtractor != null) goto L26;
        MediaExtractor r0 = new MediaExtractor(0);
        this.mVideoExtractor = r0;
        r0.setUseType(0);
        MediaFormat r1 = this.mVideoExtractor.getTrackFormat(0);
        this.mVideoFormat = r1;
        if (r1 != null) goto L8;
        c.e("MemInputFilter", "mVideoFormat == null");
        return false;
    L8:
        this.mVideoExtractor.seekTo(0, 0);
        YYMediaSample r2 = this.mMediaFilterContext.getSampleAllocator().alloc();
        r2.mSampleType = SampleType.VIDEO;
        r2.mMediaFormat = this.mVideoFormat;
        r2.mSampleId = this.mVideoIds.getAndAdd(1);
        if (this.mVideoFormat.containsKey("width") == false) goto L12;
        r2.mWidth = this.mVideoFormat.getInteger("width");
    L12:
        if (this.mVideoFormat.containsKey("height") == false) goto L14;
        r2.mHeight = this.mVideoFormat.getInteger("height");
    L14:
        c.j(this, "MemInputFilter.videotrack. width=" + r2.mWidth + " height=" + r2.mHeight);
        this.mVideoWidth = r2.mWidth;
        this.mVideoHeight = r2.mHeight;
        deliverToDownStream(r2);     // Catch: Exception -> L17
    L19:
        r2.decRef();
        IMediaSession r3 = this.mMediaSession;
        if (r3 == null) goto L23;
        r3.setInputVideoFormat(this.mVideoFormat);
    L23:
        if (this.mVideoBuffer != null) goto L26;
        this.mVideoBuffer = ByteBuffer.allocate(1048576);
    L17:
        e = move-exception;
        c.e(this, "MemInputFilter.videoTrack mediaforat exception: " + e.toString());
    L26:
        if (this.mAudioExtractor != null) goto L36;
        MediaExtractor r4 = new MediaExtractor(1);
        this.mAudioExtractor = r4;
        r4.setUseType(0);
        MediaFormat r5 = this.mAudioExtractor.getTrackFormat(0);
        this.mAudioFormat = r5;
        if (r5 != null) goto L30;
        c.v("MemInputFilter", "mAudioFormat == null, Have BackGround Music or Video only mode.");
        goto L36
    L30:
        this.mAudioExtractor.seekTo(0, 0);
        YYMediaSample r6 = this.mMediaFilterContext.getSampleAllocator().alloc();
        r6.mSampleType = SampleType.AUDIO;
        r6.mMediaFormat = this.mVideoFormat;
        deliverToDownStream(r6);
        r6.decRef();
        IMediaSession r7 = this.mMediaSession;
        if (r7 == null) goto L34;
        r7.setInputAudioFormat(this.mAudioFormat);
    L34:
        if (this.mAudioBuffer != null) goto L36;
        this.mAudioBuffer = ByteBuffer.allocate(131072);
    L36:
        this.mMediaFilterContext.mStateMonitor.F(0);
        return true;
    }

    private void readFrame(SampleType r3) {
        SampleType r0 = SampleType.VIDEO;
        if (r3 == r0) goto L5;
    L7:
        r0 = SampleType.AUDIO;
        if (r3 == r0) goto L10;
        return;
    L10:
        if (this.mAudioEndOfStream == true) goto L14;
    L6:
        readFrameInternel(r0);
        return;
    L14:
        return;
    L5:
        if (this.mVideoEndOfStream == true) goto L7;
        goto L6
    }

    private void readFrameInternel(SampleType r15) {
        SampleType r0 = SampleType.VIDEO;
        if (r15 != r0) goto L5;
        MediaExtractor r1 = this.mVideoExtractor;
        MediaFormat r2 = this.mVideoFormat;
        ByteBuffer r3 = this.mVideoBuffer;
        MediaBufferQueue r4 = this.mVideoOutputBufferQueue;
    L6:
        if (r1 == null) goto L39;
        if (r3 == null) goto L41;
        if (r15 != r0) goto L13;
        InterLeaveSyncer.InterleaveStreamChecker r5 = this.mInterleaveChecker;
        if (r5 == null) goto L13;
        r5.check();
    L13:
        int r6 = r1.readSampleData(r3, 0);
        YYMediaSample r7 = this.mMediaFilterContext.getSampleAllocator().alloc();
        r7.mSampleType = r15;
        if (r6 != (-1)) goto L19;
        c.j(this, "MemInputFilter end of stream, type " + r15);
        this.mMediaFilterContext.mStateMonitor.E(0);
        r7.mEndOfStream = true;
        r7.mDataByteBuffer = null;
        r7.mBufferOffset = 0;
        r7.mBufferSize = 0;
        if (r15 != r0) goto L18;
        this.mVideoEndOfStream = true;
    L27:
        if (r4 != null) goto L29;
    L37:
        r7.decRef();
        return;
    L29:
        if (r4.add(r7) == false) goto L37;
        if (r6 == (-1)) goto L36;
        this.mMediaFilterContext.getMediaStats().m();
        InterLeaveSyncer.InterleaveStreamChecker r16 = this.mInterleaveChecker;
        if (r16 == null) goto L36;
        if (r7.mSampleType != r0) goto L36;
        r16.setLastDts(r7.mAndoridPtsNanos / 1000000);
    L36:
        r7.decRef();
        r1.advance();
        this.mMediaFilterContext.mStateMonitor.D(0, r7.mYYPtsMillions);
        return;
    L18:
        this.mAudioEndOfStream = true;
        goto L27
    L19:
        ByteBuffer r12 = ByteBuffer.allocate(r6);
        r12.clear();
        r3.rewind();
        r3.get(r12.array(), 0, r6);
        if (r15 != r0) goto L22;
        r7.mWidth = this.mVideoWidth;
        r7.mHeight = this.mVideoHeight;
        r7.mSampleId = this.mVideoIds.getAndAdd(1);
    L22:
        if (r15 == r0) goto L24;
    L26:
        r7.mMediaFormat = r2;
        r7.mDataByteBuffer = r12;
        r7.mBufferOffset = 0;
        r7.mBufferSize = r6;
        long r8 = r1.getSampleTime() * 1000;
        r7.mAndoridPtsNanos = r8;
        r7.mYYPtsMillions = r8 / 1000000;
        r7.mDataByteBuffer.rewind();
        goto L27
    L24:
        if ((r1.getSampleFlags() & 1) == 0) goto L26;
        r7.mFrameType = 0;
        goto L26
    L41:
        return;
    L39:
        return;
    L5:
        r1 = this.mAudioExtractor;
        r2 = this.mAudioFormat;
        r3 = this.mAudioBuffer;
        r4 = this.mAudioOutputBufferQueue;
        goto L6
    }

    @TargetApi(18)
    private int writeAudioToMp4(MediaMuxer r8, MediaCodec.BufferInfo r9, int r10) {
        com.ycloud.datamanager.c r2 = a.n().r();
        if (r2 == null) goto L14;
        r2.a.rewind();
        ByteBuffer r3 = ByteBuffer.allocate(r2.c);
        r3.clear();
        r3.put(r2.a.array(), r2.b, r2.c);
        r3.rewind();
        r2.a.rewind();
        r9.flags = r2.d;
        r9.offset = r2.b;
        r9.presentationTimeUs = r2.e;
        r9.size = r2.c;
        r8.writeSampleData(r10, r3, r9);     // Catch: IllegalArgumentException -> L7 IllegalStateException -> L9
    L12:
        a.n().b();
        return 0;
    L7:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r12 = "IllegalArgumentException ";
    L11:
        r11.append(r12);
        r11.append(e.toString());
        r11.append(" ");
        r11.append(e.getMessage());
        c.e("MemInputFilter", r11.toString());
    L9:
        e = e;
        r11 = new StringBuilder();
        r12 = "IllegalStateException ";
        goto L11
    L14:
        return -1;
    }

    @TargetApi(18)
    private int writeVideoToMp4(MediaMuxer r8, MediaCodec.BufferInfo r9, int r10) {
        d r2 = com.ycloud.datamanager.b.q().u();
        if (r2 == null) goto L16;
        r2.a.rewind();
        ByteBuffer r3 = ByteBuffer.allocate(r2.c);
        r3.clear();
        r3.put(r2.a.array(), r2.b, r2.c);
        r3.rewind();
        r2.a.rewind();
        r9.flags = r2.d;
        r9.offset = r2.b;
        r9.presentationTimeUs = r2.e;
        r9.size = r2.c;
    L9:
        e = e;
        StringBuilder r11 = new StringBuilder();
        String r12 = "IllegalArgumentException ";
    L13:
        r11.append(r12);
        r11.append(e.toString());
        r11.append(" ");
        r11.append(e.getMessage());
        c.e("MemInputFilter", r11.toString());
    L14:
        com.ycloud.datamanager.b.q().b();
        return 0;
    L11:
        e = e;
        r11 = new StringBuilder();
        r12 = "IllegalStateException ";
        goto L13
    L6:
        if (r2.f == 2) goto L14;
        r8.writeSampleData(r10, r3, r9);     // Catch: IllegalArgumentException -> L9 IllegalStateException -> L11
    L16:
        return -1;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
    }

    @TargetApi(18)
    public int exportAVFromMemToMp4(String r18) {
        c.l("MemInputFilter", "start exportAVFromMemToMp4 path " + r18);
        long r4 = System.currentTimeMillis();     // Catch: IOException -> L38
        MediaMuxer r6 = new MediaMuxer(r18, 0);     // Catch: IOException -> L38
        MediaFormat r0 = a.n().g();     // Catch: IOException -> L38
        MediaCodec.BufferInfo r10 = null;
        if (r0 == null) goto L6;
        int r1 = r6.addTrack(r0);     // Catch: IOException -> L38
        MediaCodec.BufferInfo r12 = new MediaCodec.BufferInfo();     // Catch: IOException -> L38
        a.n().u(0, 0);     // Catch: IOException -> L38
        MediaCodec.BufferInfo r13 = r12;
        boolean r14 = true;
        boolean r15 = false;
        int r16 = r1;
    L7:
        MediaFormat r2 = com.ycloud.datamanager.b.q().p();     // Catch: IOException -> L38
        if (r2 == null) goto L10;
        int r3 = r6.addTrack(r2);     // Catch: IOException -> L38
        r10 = new MediaCodec.BufferInfo();     // Catch: IOException -> L38
        com.ycloud.datamanager.b.q().x(0, 0);     // Catch: IOException -> L38
        int r8 = r3;
        boolean r9 = true;
        boolean r11 = false;
    L11:
        if (r9 == true) goto L44;
        if (r14 == true) goto L44;
        c.e("MemInputFilter", " bVideoEnable " + r9 + " bAudioEnable " + r14);     // Catch: IOException -> L38
        return -1;
    L44:
        r6.start();     // Catch: IllegalStateException -> L17 IOException -> L38
    L20:
        if (r9 == false) goto L25;
        if (r11 == true) goto L25;
        if (writeVideoToMp4(r6, r10, r8) >= 0) goto L25;
        r11 = true;
    L25:
        if (r14 == false) goto L30;
        if (r15 == true) goto L30;
        if (writeAudioToMp4(r6, r13, r16) >= 0) goto L30;
        r15 = true;
    L30:
        if (r11 == false) goto L20;
        if (r15 == false) goto L20;
        r6.stop();     // Catch: IllegalStateException -> L34 IOException -> L38
        r6.release();     // Catch: IllegalStateException -> L34 IOException -> L38
    L36:
        c.l("MemInputFilter", "exportToMp4 cost " + (System.currentTimeMillis() - r4));     // Catch: IOException -> L38
        return 0;
    L34:
        e = move-exception;
        c.e("MemInputFilter", "MediaMuxer stop failed," + e.getMessage());     // Catch: IOException -> L38
    L17:
        e = move-exception;
        c.e("MemInputFilter", "MediaMuxer start failed," + e.getMessage());     // Catch: IOException -> L38
        goto L20
    L10:
        c.v("MemInputFilter", "videoFormat == null");     // Catch: IOException -> L38
        r8 = -1;
        r9 = false;
        r11 = true;
        goto L11
    L6:
        c.v("MemInputFilter", "audioFormat == null");     // Catch: IOException -> L38
        r13 = null;
        r16 = -1;
        r14 = false;
        r15 = true;
    L38:
        e = move-exception;
        c.e("MemInputFilter", "IOException : " + e.getMessage());
        return -1;
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.InputCallback
    public void getMediaSample(SampleType r4) {
        b r0 = this.mReadThread;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.d() != null) goto L8;
        return;
    L8:
        if (Looper.myLooper() != this.mReadThread.d().getLooper()) goto L10;
        readFrame(r4);
        return;
    L10:
        Message r1 = new Message();
        r1.what = 1;
        if (r4 != SampleType.VIDEO) goto L14;
        r1.arg1 = 0;
    L16:
        this.mReadThread.k(r1);
        return;
    L14:
        if (r4 != SampleType.AUDIO) goto L16;
        r1.arg1 = 1;
        goto L16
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
        c.e("MemInputFilter", "open_stream failed!");
    }

    @Override // com.ycloud.toolbox.thread.b.InterfaceC0720b
    public void onStop() {
        MediaExtractor r0 = this.mVideoExtractor;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        MediaExtractor r1 = this.mAudioExtractor;
        if (r1 == null) goto L8;
        r1.release();
    L8:
        this.mVideoBuffer = null;
        this.mAudioBuffer = null;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void setAudioOutputQueue(MediaBufferQueue r1) {
        super.setAudioOutputQueue(r1);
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
        c.j(this, "MemInputFilter.start begin");
        if (this.mMediaFilterContext.getInterleaveSyncer() == null) goto L5;
        this.mInterleaveChecker = this.mMediaFilterContext.getInterleaveSyncer().createStreamChecker(SampleType.VIDEO);
    L5:
        b r0 = new b("ymrsdk_memInput");
        this.mReadThread = r0;
        r0.m(this);
        this.mReadThread.o();
        c.j(this, "MemInputFilter start end");
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void stop() {
        if (this.mReadThread == null) goto L9;
        InterLeaveSyncer.InterleaveStreamChecker r0 = this.mInterleaveChecker;
        if (r0 == null) goto L7;
        r0.stop();
    L7:
        this.mReadThread.p();
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractInputFilter
    public void videoSeekTo(long r3) {
        c.j(this, "MemInputFilter.seekVideoToBegin");
        b r0 = this.mReadThread;
        if (r0 != null) goto L5;
    L12:
        c.j(this, "MemInputFilter.seekVideoToBegin, input thread is null");
        return;
    L5:
        if (r0.d() == null) goto L12;
        if (Looper.myLooper() != this.mReadThread.d().getLooper()) goto L10;
        doVideoSeekTo(r3);
        return;
    L10:
        Message r1 = new Message();
        r1.what = 2;
        r1.obj = Long.valueOf(r3);
        this.mReadThread.k(r1);
    }
}
