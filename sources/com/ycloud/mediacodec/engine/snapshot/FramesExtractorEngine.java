package com.ycloud.mediacodec.engine.snapshot;

import android.annotation.TargetApi;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import com.ycloud.mediacodec.utils.MediaExtractorUtils;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class FramesExtractorEngine {
    private static final String TAG = "FramesExtractorEngine";
    private long mDurationUs;
    private MediaExtractor mExtractor;
    private FileDescriptor mInputFileDescriptor;
    private volatile float mProgress;
    private ProgressCallback mProgressCallback;
    private VideoToImages mVideoToImages;

    public interface ProgressCallback {
        void onProgress(float r1);
    }

    static {
    }

    public FramesExtractorEngine() {
    }

    private void runPipelines() {
        if (this.mDurationUs > 0) goto L7;
        this.mProgress = -1.0f;
        ProgressCallback r1 = this.mProgressCallback;
        if (r1 == null) goto L7;
        r1.onProgress(-1.0f);
    L7:
        long r0 = 0;
    L9:
        if (this.mVideoToImages.isFinished() == true) goto L25;
        boolean r4 = this.mVideoToImages.stepPipeline();
        r0 = r0 + 1;
        if (this.mDurationUs > 0) goto L13;
    L21:
        if (r4 == true) goto L9;
        Thread.sleep(10);     // Catch: InterruptedException -> L24
        goto L9
    L13:
        if ((r0 % 10) != 0) goto L21;
        double r9 = 1.0d;
        if (this.mVideoToImages.isFinished() == true) goto L18;
        r9 = Math.min(1.0d, this.mVideoToImages.getWrittenPresentationTimeUs() / this.mDurationUs);
    L18:
        this.mProgress = (float) r9;
        ProgressCallback r5 = this.mProgressCallback;
        if (r5 == null) goto L21;
        r5.onProgress(this.mProgress);
        goto L21
    }

    private void setupTrackTranscoders() {
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();
        r0.setDataSource(this.mInputFileDescriptor);
        int r1 = Integer.parseInt(r0.extractMetadata(24));
        this.mDurationUs = Long.parseLong(r0.extractMetadata(9)) * 1000;     // Catch: NumberFormatException -> L5
    L6:
        MediaExtractorUtils.TrackResult r2 = MediaExtractorUtils.getFirstVideoAndAudioTrack(this.mExtractor);
        VideoToImages r3 = new VideoToImages(this.mExtractor, r2.mVideoTrackIndex, r1);
        this.mVideoToImages = r3;
        r3.setup();
        this.mExtractor.selectTrack(r2.mVideoTrackIndex);
        return;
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

    public void setDataSource(FileDescriptor r1) {
        this.mInputFileDescriptor = r1;
    }

    public void setProgressCallback(ProgressCallback r1) {
        this.mProgressCallback = r1;
    }

    public void transcodeVideo(String r4) throws IOException, InterruptedException {
        if (r4 == null) goto L32;
        if (this.mInputFileDescriptor == null) goto L30;
        MediaExtractor r1 = new MediaExtractor();     // Catch: Throwable -> L18
        this.mExtractor = r1;     // Catch: Throwable -> L18
        r1.setDataSource(this.mInputFileDescriptor);     // Catch: Throwable -> L18
        setupTrackTranscoders();     // Catch: Throwable -> L18
        runPipelines();     // Catch: Throwable -> L18
        VideoToImages r2 = this.mVideoToImages;     // Catch: RuntimeException -> L15
        if (r2 == null) goto L11;
        r2.release();     // Catch: RuntimeException -> L15
        this.mVideoToImages = null;     // Catch: RuntimeException -> L15
    L11:
        MediaExtractor r3 = this.mExtractor;     // Catch: RuntimeException -> L15
        if (r3 == null) goto L39;
        r3.release();     // Catch: RuntimeException -> L15
        this.mExtractor = null;     // Catch: RuntimeException -> L15
        return;
    L39:
        return;
    L15:
        e = move-exception;
        throw new Error("Could not shutdown extractor, codecs and muxer pipeline.", e);
    L18:
        th = move-exception;
        VideoToImages r5 = this.mVideoToImages;     // Catch: RuntimeException -> L26
        if (r5 == null) goto L22;
        r5.release();     // Catch: RuntimeException -> L26
        this.mVideoToImages = null;     // Catch: RuntimeException -> L26
    L22:
        MediaExtractor r6 = this.mExtractor;     // Catch: RuntimeException -> L26
        if (r6 == null) goto L25;
        r6.release();     // Catch: RuntimeException -> L26
        this.mExtractor = null;     // Catch: RuntimeException -> L26
    L25:
        throw th;
    L26:
        e = move-exception;
        throw new Error("Could not shutdown extractor, codecs and muxer pipeline.", e);
    L30:
        throw new IllegalStateException("Data source is not set.");
    L32:
        throw new NullPointerException("Output path cannot be null.");
    }
}
