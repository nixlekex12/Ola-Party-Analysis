package com.ycloud.mediarecord.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.common.f;
import com.ycloud.api.videorecord.i;
import com.ycloud.mediacodec.IMediaMuxer;
import com.ycloud.mediacodec.engine.FfmMediaMuxer;
import com.ycloud.mediacodec.engine.InterLeaveSyncer;
import com.ycloud.mediarecord.audio.AudioRecordConstant;
import com.ycloud.toolbox.log.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class QueuedMuxer {
    private static final long AUDIO_FRAME_DURATION_US = 0;
    private static final long MAX_SILENT_AUDIO_FRAME_COUNT = 0;
    private static final String TAG = "QueuedMuxer";
    boolean mAudioFinished;
    private MediaFormat mAudioFormat;
    private long mAudioFrameCount;
    private int mAudioTrackIndex;
    private ByteBuffer mByteBuffer;
    private boolean mEnableAudio;
    private AtomicBoolean mErrorOccur;
    private InterLeaveSyncer mInterleaveSyncer;
    private boolean mIsAddVideoTrackFlag;
    private AtomicBoolean mIsStarted;
    private long mLastAudioPts;
    private long mLastVideoPts;
    private Listener mListener;
    private int mLogCnt;
    private IMediaMuxer mMediaMuxer;
    private boolean mNeedAddAudioTrackFlag;
    private i mRecordListener;
    private final List<SampleInfo> mSampleInfoList;
    private boolean mSingleStreamStopTriggerMode;
    private boolean mVideoAudioSync;
    private boolean mVideoFinished;
    private MediaFormat mVideoFormat;
    private long mVideoFrameCount;
    private int mVideoTrackIndex;

    /* JADX INFO: renamed from: com.ycloud.mediarecord.mediacodec.QueuedMuxer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ycloud$api$common$SampleType = null;

        static {
            int[] r0 = new int[SampleType.values().length];
            $SwitchMap$com$ycloud$api$common$SampleType = r0;
            r0[SampleType.VIDEO.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$com$ycloud$api$common$SampleType[SampleType.AUDIO.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public interface Listener {
        void onDetermineOutputFormat(MediaFormat r1, MediaFormat r2);
    }

    private static class SampleInfo {
        private final long mDtsMs;
        private final int mFlags;
        private final long mPresentationTimeUs;
        private final SampleType mSampleType;
        private final int mSize;

        private SampleInfo(SampleType r1, int r2, MediaCodec.BufferInfo r3, long r4) {
            this.mSampleType = r1;
            this.mSize = r2;
            this.mPresentationTimeUs = r3.presentationTimeUs;
            this.mFlags = r3.flags;
            this.mDtsMs = r4;
        }

        /* synthetic */ SampleInfo(SampleType r1, int r2, MediaCodec.BufferInfo r3, long r4, AnonymousClass1 r6) {
            this(r1, r2, r3, r4);
        }

        static /* synthetic */ void access$000(SampleInfo r0, MediaCodec.BufferInfo r1, int r2) {
            r0.writeToBufferInfo(r1, r2);
        }

        static /* synthetic */ SampleType access$100(SampleInfo r0) {
            return r0.mSampleType;
        }

        static /* synthetic */ long access$200(SampleInfo r2) {
            return r2.mDtsMs;
        }

        static /* synthetic */ int access$300(SampleInfo r0) {
            return r0.mSize;
        }

        private void writeToBufferInfo(MediaCodec.BufferInfo r7, int r8) {
            r7.set(r8, this.mSize, this.mPresentationTimeUs, this.mFlags);
        }
    }

    static {
        long r0 = 1024000000 / AudioRecordConstant.SAMPLE_RATE;
        AUDIO_FRAME_DURATION_US = r0;
        MAX_SILENT_AUDIO_FRAME_COUNT = 5000000 / r0;
    }

    public QueuedMuxer(IMediaMuxer r4, Listener r5, boolean r6) {
        this.mEnableAudio = true;
        this.mLastAudioPts = -1;
        this.mLastVideoPts = -1;
        this.mVideoAudioSync = true;
        this.mSingleStreamStopTriggerMode = true;
        this.mErrorOccur = new AtomicBoolean(false);
        this.mMediaMuxer = r4;
        this.mListener = r5;
        this.mSampleInfoList = new ArrayList();
        this.mIsStarted = new AtomicBoolean(false);
        this.mEnableAudio = r6;
        this.mAudioFrameCount = 0;
        this.mVideoFrameCount = 0;
    }

    private boolean checkEndOfStream() {
        if (this.mSingleStreamStopTriggerMode == false) goto L14;
        if (this.mVideoFinished == false) goto L7;
        return true;
    L7:
        if (this.mAudioFinished == true) goto L9;
    L11:
        return false;
    L9:
        if (this.mEnableAudio == false) goto L11;
        return true;
    L14:
        if (this.mVideoFinished == true) goto L16;
    L18:
        return false;
    L16:
        if (this.mAudioFinished == false) goto L18;
        return true;
    }

    private int getTrackIndexForSampleType(SampleType r2) {
        int r3 = AnonymousClass1.$SwitchMap$com$ycloud$api$common$SampleType[r2.ordinal()];
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L9;
        return this.mAudioTrackIndex;
    L9:
        throw new AssertionError();
    L11:
        return this.mVideoTrackIndex;
    }

    private synchronized void startMediaMuxer() {
        monitor-enter(this);
    L40:
        th = move-exception;
        throw th;
    L4:
        if (checkEndOfStream() == false) goto L6;
    L37:
        c.e(TAG, "startMediaMuxer error because stream reach end!");     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L6:
        if (this.mIsStarted.get() == true) goto L37;
        if (this.mEnableAudio == true) goto L11;
        this.mAudioFinished = true;     // Catch: Throwable -> L40
        if (this.mVideoFormat != null) goto L22;
        c.j(this, "setOutputFormat fail, VideoFormat:null");     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L22:
        this.mListener.onDetermineOutputFormat(this.mVideoFormat, this.mAudioFormat);     // Catch: Throwable -> L40
        c.l(TAG, "determine Output format success!!");     // Catch: Throwable -> L40
        this.mMediaMuxer.start();     // Catch: Throwable -> L25
    L27:
        this.mIsStarted.set(true);     // Catch: Throwable -> L40
        c.l(TAG, "[muxer] MediaMuxer start success!!");     // Catch: Throwable -> L40
        int r1 = 0;
        if (this.mByteBuffer != null) goto L30;
        this.mByteBuffer = ByteBuffer.allocate(0);     // Catch: Throwable -> L40
    L30:
        this.mByteBuffer.flip();     // Catch: Throwable -> L40
        MediaCodec.BufferInfo r0 = new MediaCodec.BufferInfo();     // Catch: Throwable -> L40
        Iterator<SampleInfo> r8 = this.mSampleInfoList.iterator();     // Catch: Throwable -> L40
    L32:
        if (r8.hasNext() == false) goto L34;
        SampleInfo r9 = r8.next();     // Catch: Throwable -> L40
        SampleInfo.access$000(r9, r0, r1);     // Catch: Throwable -> L40
        this.mMediaMuxer.writeSampleData(getTrackIndexForSampleType(SampleInfo.access$100(r9)), this.mByteBuffer, r0, SampleInfo.access$200(r9));     // Catch: Throwable -> L40
        r1 = r1 + SampleInfo.access$300(r9);     // Catch: Throwable -> L40
        goto L32
    L34:
        this.mSampleInfoList.clear();     // Catch: Throwable -> L40
        this.mByteBuffer = null;     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L25:
        th = move-exception;
        c.e(TAG, "[muxer] MediaMuxer start exception" + th.toString());     // Catch: Throwable -> L40
        goto L27
    L11:
        if (this.mVideoFormat != null) goto L13;
    L14:
        c.j(this, "setOutputFormat fail, VideoFormat:" + this.mVideoFormat + ",AudioFormat:" + this.mAudioFormat);     // Catch: Throwable -> L40
        monitor-exit(this);
        return;
    L13:
        if (this.mAudioFormat != null) goto L22;
        goto L14
    }

    private void updateInterleaveSync(SampleType r2, long r3) {
        InterLeaveSyncer r0 = this.mInterleaveSyncer;
        if (r0 == null) goto L6;
        r0.setOutputLastDts(r2, r3);
        return;
    }

    public int addTrack(MediaFormat r4) {
        if (this.mIsStarted.get() == false) goto L10;
        c.e(TAG, "muxer already started");
    L10:
        return this.mMediaMuxer.addTrack(r4);
    L7:
        th = move-exception;
        c.e(TAG, "[muxer] add track exception: " + th.toString());
        return -1;
    }

    public boolean getAudioEnable() {
        return this.mEnableAudio;
    }

    public synchronized boolean isFailed() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.mErrorOccur.get() == false) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        IMediaMuxer r1 = this.mMediaMuxer;     // Catch: Throwable -> L14
        if (r1 == null) goto L13;
        boolean r2 = r1.isFailed();     // Catch: Throwable -> L14
        monitor-exit(this);
        return r2;
    L13:
        r0 = false;
        goto L6
    }

    public boolean isRecording() {
        return this.mIsStarted.get();
    }

    public void setEnableAudioRecord(boolean r3) {
        c.j(this, "setEnableAudioRecord enableAudio:" + r3);
        this.mEnableAudio = r3;
        if (r3 == true) goto L6;
        startMediaMuxer();
        return;
    }

    public void setInterleaveSync(InterLeaveSyncer r1) {
        this.mInterleaveSyncer = r1;
    }

    public void setMP4MuxOptions(f r3) {
        IMediaMuxer r0 = this.mMediaMuxer;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0 instanceof FfmMediaMuxer) == false) goto L9;
        ((FfmMediaMuxer) r0).setMP4MuxOptions(r3);
        return;
    }

    public synchronized void setOutputFormat(SampleType r3, MediaFormat r4) {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (checkEndOfStream() == false) goto L6;
    L26:
        c.e(TAG, "setOutputFormat error because stream reach end!");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L6:
        if (this.mIsStarted.get() == true) goto L26;
        int r5 = AnonymousClass1.$SwitchMap$com$ycloud$api$common$SampleType[r3.ordinal()];     // Catch: Throwable -> L29
        if (r5 != 1) goto L11;
        this.mVideoFormat = r4;     // Catch: Throwable -> L29
        String r6 = TAG;     // Catch: Throwable -> L29
        c.l(r6, "add video track");     // Catch: Throwable -> L29
        this.mVideoTrackIndex = addTrack(this.mVideoFormat);     // Catch: Throwable -> L29
        this.mIsAddVideoTrackFlag = true;     // Catch: Throwable -> L29
        if (this.mNeedAddAudioTrackFlag == false) goto L23;
        c.l(r6, "add audio track after video track added");     // Catch: Throwable -> L29
        this.mAudioTrackIndex = addTrack(this.mAudioFormat);     // Catch: Throwable -> L29
        this.mNeedAddAudioTrackFlag = false;     // Catch: Throwable -> L29
    L23:
        startMediaMuxer();     // Catch: Throwable -> L29
        c.l(TAG, "[muxer] setOutputFormat, end!!");     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L11:
        if (r5 != 2) goto L19;
        this.mAudioFormat = r4;     // Catch: Throwable -> L29
        if (this.mIsAddVideoTrackFlag == false) goto L15;
        c.l(TAG, "add audio track");     // Catch: Throwable -> L29
        this.mAudioTrackIndex = addTrack(this.mAudioFormat);     // Catch: Throwable -> L29
        goto L23
    L15:
        c.l(TAG, "add audio track will be delay for video track has not been added");     // Catch: Throwable -> L29
        this.mNeedAddAudioTrackFlag = true;     // Catch: Throwable -> L29
        monitor-exit(this);
        return;
    L19:
        throw new AssertionError();     // Catch: Throwable -> L29
    }

    public void setRecordListener(i r1) {
        this.mRecordListener = r1;
    }

    public void setSingleStreamOfEndMode(boolean r1) {
        this.mSingleStreamStopTriggerMode = r1;
    }

    public void setVideoAudioSync(boolean r1) {
        this.mVideoAudioSync = r1;
    }

    public synchronized boolean stop(SampleType r24) {
        monitor-enter(this);
        int r0 = AnonymousClass1.$SwitchMap$com$ycloud$api$common$SampleType[r24.ordinal()];     // Catch: Throwable -> L74
        if (r0 != 1) goto L7;
        this.mVideoFinished = true;     // Catch: Throwable -> L74
    L12:
        if (checkEndOfStream() == true) goto L14;
    L71:
        monitor-exit(this);
        return false;
    L14:
        if (this.mIsStarted.get() == false) goto L71;
        String r1 = TAG;     // Catch: Throwable -> L74
        c.l(r1, "[muxer] QueuedMuxer stop begin");     // Catch: Throwable -> L74
        int r5 = 185;
        if (this.mEnableAudio == false) goto L22;
        if (this.mAudioFrameCount != 0) goto L22;
        ByteBuffer r12 = ByteBuffer.allocate(185);     // Catch: Exception -> L42 Throwable -> L74
        c.l(r1, "insert slient audio frame");     // Catch: Exception -> L42 Throwable -> L74
        MediaCodec.BufferInfo r4 = new MediaCodec.BufferInfo();     // Catch: Exception -> L42 Throwable -> L74
        SampleType r11 = SampleType.AUDIO;     // Catch: Exception -> L42 Throwable -> L74
        int r19 = getTrackIndexForSampleType(r11);     // Catch: Exception -> L42 Throwable -> L74
        r4.set(0, 185, 0, 1);     // Catch: Exception -> L42 Throwable -> L74
        this.mMediaMuxer.writeSampleData(r19, r12, r4, r4.presentationTimeUs / 1000);     // Catch: Exception -> L42 Throwable -> L74
        updateInterleaveSync(r11, r4.presentationTimeUs / 1000);     // Catch: Exception -> L42 Throwable -> L74
    L22:
        if (this.mEnableAudio == false) goto L83;
        long r10 = this.mLastAudioPts;     // Catch: Exception -> L42 Throwable -> L74
        if (r10 <= 0) goto L83;
        long r13 = this.mLastVideoPts;     // Catch: Exception -> L42 Throwable -> L74
        if (r13 <= 0) goto L83;
        long r14 = r13 - r10;     // Catch: Exception -> L42 Throwable -> L74
        long r6 = AUDIO_FRAME_DURATION_US;     // Catch: Exception -> L42 Throwable -> L74
        if (r14 <= r6) goto L83;
        if (this.mVideoAudioSync == false) goto L83;
        long r7 = r14 / r6;     // Catch: Exception -> L42 Throwable -> L74
        long r15 = MAX_SILENT_AUDIO_FRAME_COUNT;     // Catch: Exception -> L42 Throwable -> L74
        if (r15 > r7) goto L35;
        r7 = r15;
    L35:
        c.l(r1, "diffPts:" + r14 + ",lastVideoPts:" + this.mLastVideoPts + ",lastAudioPts:" + this.mLastAudioPts);     // Catch: Exception -> L42 Throwable -> L74
        int r2 = 0;
    L36:
        if (r2 >= r7) goto L83;
        ByteBuffer r16 = ByteBuffer.allocate(r5);     // Catch: Exception -> L42 Throwable -> L74
        c.l(TAG, "insert slient audio frame");     // Catch: Exception -> L42 Throwable -> L74
        MediaCodec.BufferInfo r3 = new MediaCodec.BufferInfo();     // Catch: Exception -> L42 Throwable -> L74
        SampleType r8 = SampleType.AUDIO;     // Catch: Exception -> L42 Throwable -> L74
        int r17 = getTrackIndexForSampleType(r8);     // Catch: Exception -> L42 Throwable -> L74
        long r20 = r7;
        long r9 = this.mLastAudioPts;     // Catch: Exception -> L42 Throwable -> L74
        r2 = r2 + 1;     // Catch: Exception -> L42 Throwable -> L74
        long r18 = r2;
        long r110 = AUDIO_FRAME_DURATION_US;     // Catch: Exception -> L42 Throwable -> L74
        Long.signum(r18);
        r3.set(0, 185, r9 + (r18 * r110), 1);     // Catch: Exception -> L42 Throwable -> L74
        this.mMediaMuxer.writeSampleData(r17, r16, r3, r3.presentationTimeUs / 1000);     // Catch: Exception -> L42 Throwable -> L74
        updateInterleaveSync(r8, r3.presentationTimeUs / 1000);     // Catch: Exception -> L42 Throwable -> L74
        r7 = r20;
        r5 = 185;
        goto L36
    L83:
        this.mMediaMuxer.stop();     // Catch: IllegalStateException -> L46 Throwable -> L74
        boolean r21 = true;
    L51:
        InterLeaveSyncer r22 = this.mInterleaveSyncer;     // Catch: Throwable -> L74
        if (r22 == null) goto L54;
        r22.setEndOfStream(SampleType.AUDIO);     // Catch: Throwable -> L74
        this.mInterleaveSyncer.setEndOfStream(SampleType.VIDEO);     // Catch: Throwable -> L74
    L54:
        String r23 = TAG;     // Catch: Throwable -> L74
        c.l(r23, "MediaMuxer stop audioFrameCount:" + this.mAudioFrameCount + ",videoFrameCount" + this.mVideoFrameCount);     // Catch: Throwable -> L74
        if (r21 == false) goto L57;
        c.l(r23, "MediaMuxer stop OK");     // Catch: Throwable -> L74
    L57:
        this.mIsStarted.set(false);     // Catch: Throwable -> L74
        this.mMediaMuxer.release();     // Catch: Exception -> L60 Throwable -> L74
    L62:
        this.mMediaMuxer = null;     // Catch: Throwable -> L74
        this.mListener = null;     // Catch: Throwable -> L74
        if (r21 == false) goto L67;
        i r25 = this.mRecordListener;     // Catch: Throwable -> L74
        if (r25 == null) goto L67;
        r25.onStop(true);     // Catch: Throwable -> L74
    L67:
        this.mRecordListener = null;     // Catch: Throwable -> L74
        c.l(TAG, "QueuedMuxer stop end");     // Catch: Throwable -> L74
        monitor-exit(this);
        return true;
    L60:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L74
        goto L62
    L46:
        e = move-exception;
        c.e(TAG, "MediaMuxer stop failed," + e.getMessage());     // Catch: Throwable -> L74
        i r26 = this.mRecordListener;     // Catch: Throwable -> L74
        if (r26 == null) goto L50;
        r26.onStop(false);     // Catch: Throwable -> L74
    L50:
        r21 = false;
    L42:
        e = move-exception;
        c.e(TAG, "insert slient audio frame error:" + e.getMessage());     // Catch: Throwable -> L74
        goto L83
    L7:
        if (r0 != 2) goto L12;
        this.mAudioFinished = true;     // Catch: Throwable -> L74
    L74:
        th = move-exception;
        throw th;
    }

    public synchronized void writeSampleData(SampleType r9, ByteBuffer r10, MediaCodec.BufferInfo r11, long r12) {
        monitor-enter(this);
    L38:
        th = move-exception;
        throw th;
    L4:
        if (r9.equals(SampleType.AUDIO) == false) goto L7;
        this.mAudioFrameCount++;     // Catch: Throwable -> L38
        this.mLastAudioPts = r11.presentationTimeUs;     // Catch: Throwable -> L38
    L41:
    L32:
        e = move-exception;
        this.mErrorOccur.set(true);     // Catch: Throwable -> L38
        c.e(TAG, "QueuedMuxer error" + e.getMessage());     // Catch: Throwable -> L38
    L34:
        monitor-exit(this);
        return;
    L10:
        if (this.mMediaMuxer.isFailed() == false) goto L14;
        monitor-exit(this);
        return;
    L14:
        if (this.mIsStarted.get() == false) goto L17;
        this.mMediaMuxer.writeSampleData(getTrackIndexForSampleType(r9), r10, r11, r12);     // Catch: Exception -> L32 Throwable -> L38
    L16:
        updateInterleaveSync(r9, r12);     // Catch: Exception -> L32 Throwable -> L38
        if (this.mRecordListener == null) goto L34;
        if (r9.equals(SampleType.VIDEO) == false) goto L34;
        this.mRecordListener.onProgress((r11.presentationTimeUs * 1.0f) / 1000000.0f);     // Catch: Exception -> L32 Throwable -> L38
    L17:
        r10.limit(r11.offset + r11.size);     // Catch: Exception -> L32 Throwable -> L38
        r10.position(r11.offset);     // Catch: Exception -> L32 Throwable -> L38
        if (this.mByteBuffer != null) goto L20;
        this.mByteBuffer = ByteBuffer.allocateDirect(1572864).order(ByteOrder.nativeOrder());     // Catch: Exception -> L32 Throwable -> L38
    L20:
        int r0 = this.mByteBuffer.capacity() - this.mByteBuffer.position();     // Catch: Exception -> L32 Throwable -> L38
        if (r11.size <= r0) goto L23;
        c.e(this, "write sample data to queue before muxer start!!!, but cache is not enough, sampleSize: " + r11.size + ", cache_capacity: " + r0);     // Catch: Exception -> L32 Throwable -> L38
    L23:
        this.mByteBuffer.put(r10);     // Catch: Exception -> L32 Throwable -> L38
        this.mSampleInfoList.add(new SampleInfo(r9, r11.size, r11, r12, null));     // Catch: Exception -> L32 Throwable -> L38
        int r13 = this.mLogCnt;     // Catch: Exception -> L32 Throwable -> L38
        this.mLogCnt = r13 + 1;     // Catch: Exception -> L32 Throwable -> L38
        if ((r13 % 500) != 0) goto L16;
        c.l(TAG, "write sample data to queue before muxer start!!!sample type:" + r9 + ",size:" + r11.size + " totalCacheSize:" + this.mByteBuffer.position());     // Catch: Exception -> L32 Throwable -> L38
        goto L16
    L7:
        if (r9.equals(SampleType.VIDEO) == false) goto L36;
        this.mVideoFrameCount++;     // Catch: Throwable -> L38
        this.mLastVideoPts = r11.presentationTimeUs;     // Catch: Throwable -> L38
        goto L41
    L36:
        monitor-exit(this);
    }
}
