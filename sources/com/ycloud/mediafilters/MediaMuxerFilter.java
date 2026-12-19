package com.ycloud.mediafilters;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.common.f;
import com.ycloud.api.process.b;
import com.ycloud.mediacodec.IMediaMuxer;
import com.ycloud.mediacodec.engine.AndroidMediaMuxer;
import com.ycloud.mediacodec.engine.FfmMediaMuxer;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.mediarecord.mediacodec.QueuedMuxer;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class MediaMuxerFilter extends AbstractYYMediaFilter {
    private boolean mAndroidMuxer;
    MediaCodec.BufferInfo mAudioBufferInfo;
    boolean mAudioEndOfStream;
    MediaFilterContext mFilterContext;
    protected boolean mHasFailed;
    AtomicBoolean mInited;
    private InterLeaveSyncer mInterleaveSyncer;
    protected AtomicReference<b> mMediaListener;
    private f mMp4MuxOptions;
    QueuedMuxer mQueuedMuxer;
    private boolean mSingleStreamStopTriggerMode;
    private boolean mVideoAudioSync;
    MediaCodec.BufferInfo mVideoBufferInfo;
    boolean mVideoEndOfStream;

    public MediaMuxerFilter(MediaFilterContext r4, boolean r5) {
        this.mMediaListener = new AtomicReference(null);
        this.mHasFailed = false;
        this.mFilterContext = null;
        this.mQueuedMuxer = null;
        this.mVideoEndOfStream = false;
        this.mAudioEndOfStream = false;
        this.mInited = new AtomicBoolean(false);
        this.mVideoBufferInfo = new MediaCodec.BufferInfo();
        this.mAudioBufferInfo = new MediaCodec.BufferInfo();
        this.mVideoAudioSync = true;
        this.mSingleStreamStopTriggerMode = true;
        this.mInterleaveSyncer = null;
        this.mAndroidMuxer = r5;
        this.mFilterContext = r4;
    }

    private boolean allEndOfStream() {
        if (this.mVideoEndOfStream == true) goto L5;
    L9:
        return false;
    L5:
        if (this.mAudioEndOfStream == false) goto L7;
    L8:
        return true;
    L7:
        if (this.mQueuedMuxer.getAudioEnable() == true) goto L9;
        goto L8
    }

    private void checkFailed() {
        if (this.mQueuedMuxer.isFailed() == true) goto L5;
        return;
    L5:
        if (this.mHasFailed == true) goto L13;
        this.mHasFailed = true;
        StringBuilder r1 = new StringBuilder();
        if (this.mAndroidMuxer == false) goto L9;
        String r2 = "MediaMuxer";
    L10:
        r1.append(r2);
        r1.append("failed when write sample");
        onError(-21, r1.toString());
        return;
    L9:
        r2 = "ffmpeg muxer";
        goto L10
    }

    private void doProcessAudioSample(YYMediaSample r10) {
        MediaFormat r0 = r10.mMediaFormat;
        if (r0 != null) goto L5;
    L7:
        int r1 = r10.mBufferFlag;
        if ((r1 & 4) == 0) goto L15;
        if (this.mAudioEndOfStream == true) goto L15;
        this.mQueuedMuxer.stop(SampleType.AUDIO);
        this.mAudioEndOfStream = true;
        c.j(this, "[muxer] audio end of stream");
        this.mFilterContext.mStateMonitor.G(1);
        tryNotifyEndOfStream();
        InterLeaveSyncer r11 = this.mInterleaveSyncer;
        if (r11 == null) goto L22;
        r11.setEndOfStream(SampleType.VIDEO);
        return;
    L22:
        return;
    L15:
        if ((r1 & 2) != 0) goto L25;
        ByteBuffer r5 = r10.mDataByteBuffer;
        if (r5 == null) goto L24;
        MediaCodec.BufferInfo r6 = this.mAudioBufferInfo;
        r6.size = r10.mBufferSize;
        r6.offset = r10.mBufferOffset;
        r6.flags = r1;
        long r2 = r10.mAndoridPtsNanos / 1000;
        r6.presentationTimeUs = r2;
        this.mQueuedMuxer.writeSampleData(SampleType.AUDIO, r5, r6, r2 / 1000);
        this.mFilterContext.mStateMonitor.I(1, r10.mYYPtsMillions);
        return;
    L24:
        return;
    L25:
        return;
    L5:
        if (r10.mDataByteBuffer != null) goto L7;
        this.mQueuedMuxer.setOutputFormat(SampleType.AUDIO, r0);
    }

    private void doProcessVideoSample(YYMediaSample r10) {
        MediaFormat r0 = r10.mMediaFormat;
        if (r0 != null) goto L5;
    L7:
        int r1 = r10.mBufferFlag;
        if ((r1 & 4) == 0) goto L13;
        QueuedMuxer r11 = this.mQueuedMuxer;
        SampleType r2 = SampleType.VIDEO;
        r11.stop(r2);
        this.mVideoEndOfStream = true;
        c.j(this, "[muxer] video end of stream");
        this.mFilterContext.mStateMonitor.G(0);
        tryNotifyEndOfStream();
        InterLeaveSyncer r12 = this.mInterleaveSyncer;
        if (r12 == null) goto L23;
        r12.setEndOfStream(r2);
        return;
    L23:
        return;
    L13:
        if ((r1 & 2) != 0) goto L26;
        ByteBuffer r5 = r10.mDataByteBuffer;
        if (r5 == null) goto L25;
        MediaCodec.BufferInfo r6 = this.mVideoBufferInfo;
        r6.size = r10.mBufferSize;
        r6.offset = r10.mBufferOffset;
        r6.flags = r1;
        r6.presentationTimeUs = r10.mAndoridPtsNanos / 1000;
        this.mQueuedMuxer.writeSampleData(SampleType.VIDEO, r5, r6, r10.mDtsMillions);
        YYMediaFilterListener r3 = this.mFilterListener.get();
        if (r3 == null) goto L20;
        r3.onFilterProcessMediaSample(this, r10.mSampleType, r10.mYYPtsMillions);
    L20:
        this.mFilterContext.mStateMonitor.I(0, r10.mYYPtsMillions);
        return;
    L25:
        return;
    L26:
        return;
    L5:
        if (r10.mDataByteBuffer != null) goto L7;
        this.mQueuedMuxer.setOutputFormat(SampleType.VIDEO, r0);
        c.j(this, "[muxer][MediaMuxer]video mediaformat: " + r10.mMediaFormat.toString() + " container what:" + r10.mMediaFormat.containsKey("what") + " enumSize:");
    }

    private boolean getAudioEnable() {
        QueuedMuxer r0 = this.mQueuedMuxer;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.getAudioEnable();
    }

    private boolean getAudioEnd() {
        if (this.mAudioEndOfStream == false) goto L5;
    L8:
        return true;
    L5:
        if (this.mQueuedMuxer.getAudioEnable() == false) goto L8;
        return false;
    }

    private boolean getVideoEnd() {
        return this.mVideoEndOfStream;
    }

    private void onError(int r2, String r3) {
        AtomicReference<b> r0 = this.mMediaListener;
        if (r0 == null) goto L8;
        b r1 = r0.get();
        if (r1 == null) goto L9;
        r1.onError(r2, r3);
        return;
    L9:
        return;
    }

    private void tryNotifyEndOfStream() {
        if (allEndOfStream() == true) goto L6;
        c.e(IMediaFilter.TAG, "Not All end! Audio " + this.mAudioEndOfStream + " video " + this.mVideoEndOfStream + " AudioEnable " + this.mQueuedMuxer.getAudioEnable());
        return;
    L6:
        c.l(IMediaFilter.TAG, "All end finished");
        YYMediaFilterListener r0 = this.mFilterListener.get();
        if (r0 == null) goto L10;
        r0.onFilterEndOfStream(this);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[MediaMuxer]MediaMuxerFilter deInit， but it is not initialized!!";
    L5:
        c.j(this, r0);
        return;
    L7:
        c.j(this, "[MediaMuxer]MediaMuxerFilter deInit begin!!");
        QueuedMuxer r1 = this.mQueuedMuxer;
        if (r1 == null) goto L13;
        r1.stop(SampleType.VIDEO);
        if (this.mFilterContext.getRecordConfig().getEnableAudioRecord() == false) goto L12;
        this.mQueuedMuxer.stop(SampleType.AUDIO);
    L12:
        this.mQueuedMuxer = null;
    L13:
        r0 = "[MediaMuxer]MediaMuxerFilter deInit end!!";
        goto L5
    }

    @TargetApi(18)
    public void init() {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "[MediaMuxer]MediaMuxerFilter is initialized already, so just return");
        return;
    L6:
        c.j(this, "[MediaMuxer]MediaMuxerFilter init begin!!");
        this.mVideoEndOfStream = false;
        this.mAudioEndOfStream = false;
        RecordConfig r1 = this.mFilterContext.getRecordConfig();
    L13:
        e = move-exception;
        e.printStackTrace();
        this.mInited.set(false);
        c.e(this, "[MediaMuxer][exception] MediaMuxerFilter init exception: " + e.toString());
        StringBuilder r2 = new StringBuilder();
        if (this.mAndroidMuxer == false) goto L17;
        String r3 = "MediaMuxer";
    L18:
        r2.append(r3);
        r2.append("create muxer failed.");
        onError(-20, r2.toString());
    L19:
        c.j(this, "[MediaMuxer]MediaMuxerFilter init success!!");
        this.mInited.set(true);
        this.mFilterContext.mStateMonitor.H(0);
        this.mFilterContext.mStateMonitor.H(1);
        return;
    L17:
        r3 = "ffmpeg muxer";
        goto L18
    L8:
        if (this.mAndroidMuxer == false) goto L10;
        IMediaMuxer r4 = new AndroidMediaMuxer(r1.getRecordFilePath(), 0);     // Catch: IOException -> L13
    L11:
        r4.setOrientationHint(0);     // Catch: IOException -> L13
        QueuedMuxer r5 = new QueuedMuxer(r4, new AnonymousClass1(this), r1.getEnableAudioRecord());     // Catch: IOException -> L13
        this.mQueuedMuxer = r5;     // Catch: IOException -> L13
        r5.setSingleStreamOfEndMode(this.mSingleStreamStopTriggerMode);     // Catch: IOException -> L13
        this.mQueuedMuxer.setVideoAudioSync(this.mSingleStreamStopTriggerMode);     // Catch: IOException -> L13
        this.mQueuedMuxer.setEnableAudioRecord(r1.getEnableAudioRecord());     // Catch: IOException -> L13
        this.mQueuedMuxer.setRecordListener(r1.getRecordListener());     // Catch: IOException -> L13
        this.mQueuedMuxer.setInterleaveSync(this.mInterleaveSyncer);     // Catch: IOException -> L13
        this.mQueuedMuxer.setMP4MuxOptions(null);     // Catch: IOException -> L13
        goto L19
    L10:
        r4 = new FfmMediaMuxer(r1.getRecordFilePath());     // Catch: IOException -> L13
        goto L11
    }

    protected void processAudioSample(YYMediaSample r2) {
        if (this.mAudioEndOfStream == false) goto L6;
        c.e(this, "[muxer] processAudioSample, audio end of stream, but receive a sample again");
    L6:
        if (this.mInited.get() == true) goto L9;
        c.e(IMediaFilter.TAG, "[muxer] should init first .");
        return;
    L9:
        doProcessAudioSample(r2);
        checkFailed();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r3, Object r4) {
        if (this.mInited.get() == true) goto L6;
        c.e(IMediaFilter.TAG, "Should init first !");
        return false;
    L6:
        SampleType r5 = r3.mSampleType;
        if (r5 != SampleType.VIDEO) goto L10;
        processVideoSample(r3);
    L12:
        deliverToDownStream(r3);
        return false;
    L10:
        if (r5 != SampleType.AUDIO) goto L12;
        processAudioSample(r3);
        goto L12
    }

    protected void processVideoSample(YYMediaSample r2) {
        if (this.mInited.get() == true) goto L5;
        return;
    L5:
        doProcessVideoSample(r2);
        checkFailed();
    }

    public void setEnableAudio(boolean r2) {
        this.mFilterContext.getRecordConfig().setEnableAudioRecord(r2);
        QueuedMuxer r0 = this.mQueuedMuxer;
        if (r0 == null) goto L6;
        r0.setEnableAudioRecord(r2);
        return;
    }

    public void setInterleaveSync(InterLeaveSyncer r2) {
        this.mInterleaveSyncer = r2;
        QueuedMuxer r0 = this.mQueuedMuxer;
        if (r0 == null) goto L6;
        r0.setInterleaveSync(r2);
        return;
    }

    public void setMediaListener(b r2) {
        this.mMediaListener = new AtomicReference(r2);
    }

    public void setMp4MuxOptions(f r2) {
        QueuedMuxer r0 = this.mQueuedMuxer;
        if (r0 == null) goto L6;
        r0.setMP4MuxOptions(r2);
        return;
    }

    public void setSingleStreamOfEndMode(boolean r1) {
        this.mSingleStreamStopTriggerMode = r1;
    }

    public void setVideoAudioSync(boolean r1) {
        this.mVideoAudioSync = r1;
    }
}
