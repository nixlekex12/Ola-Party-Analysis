package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.util.Log;
import com.ycloud.mediacodec.InvalidOutputFormatException;
import com.ycloud.mediacodec.format.IMediaFormatStrategy;
import com.ycloud.mediacodec.utils.MediaExtractorUtils;
import com.ycloud.toolbox.log.c;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class MediaTranscoderEngine {
    private static int OUTPUT_SAMPLE_RATE = 44100;
    private static final String TAG = "MediaTranscoderEngine";
    private TrackTranscoder mAudioTrackTranscoder;
    private int mCropHeight;
    private int mCropOffsetX;
    private int mCropOffsetY;
    private int mCropWidth;
    private long mDurationUs;
    private MediaExtractor mExtractor;
    private FileDescriptor mInputFileDescriptor;
    private boolean mIsNoAudio;
    private MediaMuxer mMuxer;
    private volatile float mProgress;
    private ProgressCallback mProgressCallback;
    private float mSnapshotFrequency;
    private String mSnapshotPath;
    private float mStartTime;
    private float mTotalTime;
    private TrackTranscoder mVideoTrackTranscoder;

    public interface ProgressCallback {
        void onProgress(float r1);
    }

    static {
    }

    public MediaTranscoderEngine() {
        this.mStartTime = -1.0f;
        this.mTotalTime = -1.0f;
    }

    static /* synthetic */ TrackTranscoder access$000(MediaTranscoderEngine r0) {
        return r0.mVideoTrackTranscoder;
    }

    static /* synthetic */ TrackTranscoder access$100(MediaTranscoderEngine r0) {
        return r0.mAudioTrackTranscoder;
    }

    private void runPipelines() {
        if (this.mDurationUs > 0) goto L8;
        this.mProgress = -1.0f;
        ProgressCallback r1 = this.mProgressCallback;
        if (r1 == null) goto L8;
        r1.onProgress(-1.0f);
    L8:
        if (this.mAudioTrackTranscoder != null) goto L10;
        runPipelinesForOnlyVideo();
        return;
    L10:
        runPipelinesForVideoAndAudio();
    }

    private void runPipelinesForOnlyVideo() {
        long r2 = 0;
    L4:
        if (this.mVideoTrackTranscoder.isFinished() == true) goto L30;
        boolean r4 = this.mVideoTrackTranscoder.stepPipeline();
        r2 = r2 + 1;
        if (this.mDurationUs > 0) goto L8;
    L26:
        if (r4 == true) goto L4;
        Thread.sleep(0);     // Catch: InterruptedException -> L29
        goto L4
    L8:
        if ((r2 % 50) != 0) goto L26;
        double r7 = 1.0d;
        if (this.mStartTime < 0.0f) goto L19;
        if (this.mTotalTime < 0.0f) goto L19;
        float r5 = ((this.mVideoTrackTranscoder.getWrittenPresentationTimeUs() / 1000.0f) / 1000.0f) - this.mStartTime;
        if (this.mVideoTrackTranscoder.isFinished() == true) goto L23;
        double r6 = r5 / this.mTotalTime;
    L22:
        r7 = Math.min(1.0d, r6);
    L23:
        float r8 = (float) r7;
        this.mProgress = r8;
        ProgressCallback r9 = this.mProgressCallback;
        if (r9 == null) goto L26;
        r9.onProgress(r8);
    L19:
        if (this.mVideoTrackTranscoder.isFinished() == true) goto L23;
        r6 = this.mVideoTrackTranscoder.getWrittenPresentationTimeUs() / this.mDurationUs;
        goto L22
    }

    private void runPipelinesForVideoAndAudio() {
        long r1 = 0;
        long r3 = 0;
    L4:
        if (this.mVideoTrackTranscoder.isFinished() == false) goto L10;
        if (this.mAudioTrackTranscoder.isFinished() == false) goto L10;
        return;
    L10:
        if (this.mVideoTrackTranscoder.stepPipeline() == false) goto L12;
    L15:
        boolean r5 = true;
    L16:
        r3 = r3 + 1;
        if (this.mDurationUs > r1) goto L19;
    L45:
        if (r5 == false) goto L46;
        r1 = 0;
        goto L4
    L46:
        r1 = 0;
        Thread.sleep(0);     // Catch: InterruptedException -> L49
        goto L4
    L19:
        if ((r3 % 50) != r1) goto L45;
        double r10 = 1.0d;
        if (this.mStartTime < 0.0f) goto L34;
        if (this.mTotalTime < 0.0f) goto L34;
        float r6 = ((this.mVideoTrackTranscoder.getWrittenPresentationTimeUs() / 1000.0f) / 1000.0f) - this.mStartTime;
        if (this.mVideoTrackTranscoder.isFinished() == false) goto L28;
        double r12 = 1.0d;
    L29:
        float r7 = ((this.mVideoTrackTranscoder.getWrittenPresentationTimeUs() / 1000.0f) / 1000.0f) - this.mStartTime;
        if (this.mAudioTrackTranscoder.isFinished() == true) goto L42;
        double r14 = r7 / this.mTotalTime;
    L41:
        r10 = Math.min(1.0d, r14);
    L42:
        float r8 = (float) ((r12 + r10) / 2.0d);
        this.mProgress = r8;
        ProgressCallback r2 = this.mProgressCallback;
        if (r2 == null) goto L45;
        r2.onProgress(r8);
        goto L45
    L28:
        r12 = Math.min(1.0d, r6 / this.mTotalTime);
    L34:
        if (this.mVideoTrackTranscoder.isFinished() == false) goto L36;
        r12 = 1.0d;
    L38:
        if (this.mAudioTrackTranscoder.isFinished() == true) goto L42;
        r14 = this.mAudioTrackTranscoder.getWrittenPresentationTimeUs() / this.mDurationUs;
        goto L41
    L36:
        r12 = Math.min(1.0d, this.mVideoTrackTranscoder.getWrittenPresentationTimeUs() / this.mDurationUs);
        goto L38
    L12:
        if (this.mAudioTrackTranscoder.stepPipeline() == true) goto L15;
        r5 = false;
        goto L16
    }

    private void setupTrackTranscoders(IMediaFormatStrategy r15) {
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();
        r0.setDataSource(this.mInputFileDescriptor);
        int r7 = Integer.parseInt(r0.extractMetadata(24));
        this.mDurationUs = Long.parseLong(r0.extractMetadata(9)) * 1000;     // Catch: NumberFormatException -> L5
    L6:
        MediaExtractorUtils.TrackResult r1 = MediaExtractorUtils.getFirstVideoAndAudioTrack(this.mExtractor);
        if (r1.mVideoTrackIndex == (-1)) goto L9;
        MediaFormat r5 = r15.createVideoOutputFormat(r1.mVideoTrackFormat);
    L11:
        if (r1.mAudioTrackIndex != (-1)) goto L13;
    L26:
        MediaFormat r11 = null;
        boolean r16 = false;
        float r2 = 0.0f;
    L27:
        if (r5 == null) goto L42;
        QueuedMuxer r12 = new QueuedMuxer(this.mMuxer, new AnonymousClass1(this));
        VideoTrackTranscoder r13 = new VideoTrackTranscoder(this.mExtractor, r1.mVideoTrackIndex, r5, r12, r7);
        this.mVideoTrackTranscoder = r13;
        r13.setCropField(this.mCropWidth, this.mCropHeight, this.mCropOffsetX, this.mCropOffsetY);
        this.mVideoTrackTranscoder.setMediaTime(this.mStartTime, this.mTotalTime);
        this.mVideoTrackTranscoder.setSnapshotPath(this.mSnapshotPath);
        this.mVideoTrackTranscoder.setSnapshotFrequency(this.mSnapshotFrequency);
        this.mVideoTrackTranscoder.setup();
        this.mExtractor.selectTrack(r1.mVideoTrackIndex);
        if (r11 == null) goto L34;
        if (r16 == true) goto L32;
        TrackTranscoder r17 = new PassThroughTrackTranscoder(this.mExtractor, r1.mAudioTrackIndex, r12, QueuedMuxer.SampleType.AUDIO);
    L33:
        this.mAudioTrackTranscoder = r17;
        this.mAudioTrackTranscoder.setDuration(r2);
        this.mAudioTrackTranscoder.setup();
        this.mAudioTrackTranscoder.setMediaTime(this.mStartTime, this.mTotalTime);
        this.mExtractor.selectTrack(r1.mAudioTrackIndex);
        goto L34
    L32:
        r17 = new AudioTrackTranscoder(this.mExtractor, r1.mAudioTrackIndex, r11, r12);
    L34:
        float r18 = this.mStartTime;
        if (r18 <= 0.0f) goto L38;
        this.mExtractor.seekTo((long) ((r18 * 1000.0f) * 1000.0f), 0);
    L38:
        if (this.mAudioTrackTranscoder != null) goto L45;
        r12.setEnabledAudio(false);
        return;
    L45:
        return;
    L42:
        throw new InvalidOutputFormatException("IMediaFormatStrategy returned pass-through for both video and audio. No transcoding is necessary.");
    L13:
        if (this.mIsNoAudio == true) goto L26;
        if (r1.mAudioTrackFormat.containsKey("durationUs") == false) goto L17;
        r2 = (r1.mAudioTrackFormat.getLong("durationUs") / 1000.0f) / 1000.0f;
    L19:
        if (r1.mAudioTrackFormat.getInteger("sample-rate") == OUTPUT_SAMPLE_RATE) goto L21;
        boolean r3 = true;
    L22:
        MediaFormat r19 = r15.createAudioOutputFormat(r1.mAudioTrackFormat);
        if (this.mStartTime <= r2) goto L25;
        r16 = r3;
        r11 = null;
        goto L27
    L25:
        r11 = r19;
        r16 = r3;
        goto L27
    L21:
        r3 = false;
        goto L22
    L17:
        r2 = 0.0f;
        goto L19
    L9:
        r5 = null;
    L5:
        this.mDurationUs = -1;
        goto L6
    }

    public double getProgress() {
        return this.mProgress;
    }

    public ProgressCallback getProgressCallback() {
        return this.mProgressCallback;
    }

    public void setCropField(int r3, int r4, int r5, int r6) {
        c.j(this, "[Transcode] setCropField width:" + r3 + " height:" + r4 + " X:" + r5 + " Y:" + r6);
        this.mCropWidth = r3;
        this.mCropHeight = r4;
        this.mCropOffsetX = r5;
        this.mCropOffsetY = r6;
    }

    public void setDataSource(FileDescriptor r1) {
        this.mInputFileDescriptor = r1;
    }

    public void setMediaTime(float r3, float r4) {
        if (r3 >= 0.0f) goto L5;
        return;
    L5:
        if (r4 < 0.0f) goto L10;
        this.mStartTime = r3;
        this.mTotalTime = r4;
        return;
    }

    public void setNoAudio(boolean r1) {
        this.mIsNoAudio = r1;
    }

    public void setProgressCallback(ProgressCallback r1) {
        this.mProgressCallback = r1;
    }

    public void setSnapshotFrequency(float r1) {
        this.mSnapshotFrequency = r1;
    }

    public void setSnapshotPath(String r1) {
        this.mSnapshotPath = r1;
    }

    public void transcodeVideo(String r6, IMediaFormatStrategy r7) throws IOException, InterruptedException {
        if (r6 == null) goto L48;
        if (this.mInputFileDescriptor == null) goto L46;
        MediaExtractor r3 = new MediaExtractor();     // Catch: Throwable -> L26
        this.mExtractor = r3;     // Catch: Throwable -> L26
        r3.setDataSource(this.mInputFileDescriptor);     // Catch: Throwable -> L26
        this.mMuxer = new MediaMuxer(r6, 0);     // Catch: Throwable -> L26
        setupTrackTranscoders(r7);     // Catch: Throwable -> L26
        runPipelines();     // Catch: Throwable -> L26
        this.mMuxer.stop();     // Catch: Throwable -> L26
        TrackTranscoder r8 = this.mVideoTrackTranscoder;     // Catch: RuntimeException -> L23
        if (r8 == null) goto L11;
        r8.release();     // Catch: RuntimeException -> L23
        this.mVideoTrackTranscoder = null;     // Catch: RuntimeException -> L23
    L11:
        TrackTranscoder r9 = this.mAudioTrackTranscoder;     // Catch: RuntimeException -> L23
        if (r9 == null) goto L14;
        r9.release();     // Catch: RuntimeException -> L23
        this.mAudioTrackTranscoder = null;     // Catch: RuntimeException -> L23
    L14:
        MediaExtractor r10 = this.mExtractor;     // Catch: RuntimeException -> L23
        if (r10 == null) goto L55;
        r10.release();     // Catch: RuntimeException -> L23
        this.mExtractor = null;     // Catch: RuntimeException -> L23
    L55:
        MediaMuxer r11 = this.mMuxer;     // Catch: RuntimeException -> L21
        if (r11 == null) goto L59;
        r11.release();     // Catch: RuntimeException -> L21
        this.mMuxer = null;     // Catch: RuntimeException -> L21
        return;
    L59:
        return;
    L21:
        Log.e(TAG, "Failed to release muxer.");
        return;
    L23:
        e = move-exception;
        throw new Error("Could not shutdown extractor, codecs and muxer pipeline.", e);
    L26:
        th = move-exception;
        TrackTranscoder r12 = this.mVideoTrackTranscoder;     // Catch: RuntimeException -> L42
        if (r12 == null) goto L30;
        r12.release();     // Catch: RuntimeException -> L42
        this.mVideoTrackTranscoder = null;     // Catch: RuntimeException -> L42
    L30:
        TrackTranscoder r13 = this.mAudioTrackTranscoder;     // Catch: RuntimeException -> L42
        if (r13 == null) goto L33;
        r13.release();     // Catch: RuntimeException -> L42
        this.mAudioTrackTranscoder = null;     // Catch: RuntimeException -> L42
    L33:
        MediaExtractor r14 = this.mExtractor;     // Catch: RuntimeException -> L42
        if (r14 == null) goto L53;
        r14.release();     // Catch: RuntimeException -> L42
        this.mExtractor = null;     // Catch: RuntimeException -> L42
    L53:
        MediaMuxer r15 = this.mMuxer;     // Catch: RuntimeException -> L40
        if (r15 == null) goto L41;
        r15.release();     // Catch: RuntimeException -> L40
        this.mMuxer = null;     // Catch: RuntimeException -> L40
    L41:
        throw th;
    L40:
        Log.e(TAG, "Failed to release muxer.");
    L42:
        e = move-exception;
        throw new Error("Could not shutdown extractor, codecs and muxer pipeline.", e);
    L46:
        throw new IllegalStateException("Data source is not set.");
    L48:
        throw new NullPointerException("Output path cannot be null.");
    }
}
