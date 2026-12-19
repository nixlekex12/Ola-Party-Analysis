package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.ycloud.mediacodec.AudioChannel;
import com.ycloud.mediacodec.compat.MediaCodecBufferCompatWrapper;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class AudioTrackTranscoder implements TrackTranscoder {
    private static final QueuedMuxer.SampleType SAMPLE_TYPE = null;
    private MediaFormat mActualOutputFormat;
    private AudioChannel mAudioChannel;
    private final MediaCodec.BufferInfo mBufferInfo;
    private MediaCodec mDecoder;
    private MediaCodecBufferCompatWrapper mDecoderBuffers;
    private boolean mDecoderStarted;
    private MediaCodec mEncoder;
    private MediaCodecBufferCompatWrapper mEncoderBuffers;
    private boolean mEncoderStarted;
    private final MediaExtractor mExtractor;
    private final MediaFormat mInputFormat;
    private boolean mIsDecoderEOS;
    private boolean mIsEncoderEOS;
    private boolean mIsExtractorEOS;
    private final QueuedMuxer mMuxer;
    private final MediaFormat mOutputFormat;
    private float mStartTime;
    private float mTotalTime;
    private final int mTrackIndex;
    private long mWrittenPresentationTimeUs;

    static {
        SAMPLE_TYPE = QueuedMuxer.SampleType.AUDIO;
    }

    public AudioTrackTranscoder(MediaExtractor r2, int r3, MediaFormat r4, QueuedMuxer r5) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mStartTime = -1.0f;
        this.mTotalTime = -1.0f;
        this.mExtractor = r2;
        this.mTrackIndex = r3;
        this.mOutputFormat = r4;
        this.mMuxer = r5;
        this.mInputFormat = r2.getTrackFormat(r3);
    }

    private int drainDecoder(long r4) {
        if (this.mIsDecoderEOS == false) goto L5;
        return 0;
    L5:
        int r5 = this.mDecoder.dequeueOutputBuffer(this.mBufferInfo, r4);
        if (r5 != (-3)) goto L8;
    L24:
        return 1;
    L8:
        if (r5 != (-2)) goto L10;
        this.mAudioChannel.setActualDecodedFormat(this.mDecoder.getOutputFormat());
        goto L24
    L10:
        if (r5 == (-1)) goto L22;
        MediaCodec.BufferInfo r1 = this.mBufferInfo;
        if ((r1.flags & 4) == 0) goto L14;
    L19:
        this.mIsDecoderEOS = true;
        this.mAudioChannel.drainDecoderBufferAndQueue(-1, 0);
        return 2;
    L14:
        if (isValidTime(r1.presentationTimeUs, true) == false) goto L19;
        MediaCodec.BufferInfo r6 = this.mBufferInfo;
        if (r6.size <= 0) goto L25;
        this.mAudioChannel.drainDecoderBufferAndQueue(r5, r6.presentationTimeUs);
        return 2;
    L25:
        return 2;
    L22:
        return 0;
    }

    private int drainEncoder(long r9) {
        if (this.mIsEncoderEOS == false) goto L5;
        return 0;
    L5:
        int r10 = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, r9);
        if (r10 != (-3)) goto L8;
        this.mEncoderBuffers = new MediaCodecBufferCompatWrapper(this.mEncoder);
        return 1;
    L8:
        if (r10 == (-2)) goto L29;
        if (r10 != (-1)) goto L12;
        return 0;
    L12:
        if (this.mActualOutputFormat == null) goto L26;
        MediaCodec.BufferInfo r2 = this.mBufferInfo;
        int r7 = r2.flags;
        if ((r7 & 4) == 0) goto L16;
        this.mIsEncoderEOS = true;
        r2.set(0, 0, 0, r7);
    L16:
        MediaCodec.BufferInfo r11 = this.mBufferInfo;
        if ((r11.flags & 2) == 0) goto L21;
        this.mEncoder.releaseOutputBuffer(r10, false);
        return 1;
    L21:
        if (isValidTime(r11.presentationTimeUs, false) == false) goto L23;
        this.mMuxer.writeSampleData(SAMPLE_TYPE, this.mEncoderBuffers.getOutputBuffer(r10), this.mBufferInfo);
        this.mWrittenPresentationTimeUs = this.mBufferInfo.presentationTimeUs;
    L23:
        this.mEncoder.releaseOutputBuffer(r10, false);
        return 2;
    L26:
        throw new RuntimeException("Could not determine actual output format.");
    L29:
        if (this.mActualOutputFormat != null) goto L33;
        MediaFormat r12 = this.mEncoder.getOutputFormat();
        this.mActualOutputFormat = r12;
        this.mMuxer.setOutputFormat(SAMPLE_TYPE, r12);
        return 1;
    L33:
        throw new RuntimeException("Audio output format changed twice.");
    }

    private int drainExtractor(long r11) {
        int r0 = this.mExtractor.getSampleTrackIndex();
        if (this.mIsExtractorEOS == true) goto L5;
        if (r0 >= 0) goto L10;
    L12:
        int r4 = this.mDecoder.dequeueInputBuffer(r11);
        if (r4 >= 0) goto L16;
        return 0;
    L16:
        if (r0 >= 0) goto L19;
        this.mIsExtractorEOS = true;
        this.mDecoder.queueInputBuffer(r4, 0, 0, 0, 4);
        return 0;
    L19:
        int r6 = this.mExtractor.readSampleData(this.mDecoderBuffers.getInputBuffer(r4), 0);
        if ((this.mExtractor.getSampleFlags() & 1) == 0) goto L22;
        int r9 = 1;
    L23:
        this.mDecoder.queueInputBuffer(r4, 0, r6, this.mExtractor.getSampleTime(), r9);
        this.mExtractor.advance();
        return 2;
    L22:
        r9 = 0;
        goto L23
    L10:
        if (r0 == this.mTrackIndex) goto L12;
        return 0;
    L5:
        if (r0 != this.mTrackIndex) goto L7;
        this.mExtractor.advance();
    L7:
        return 0;
    }

    private boolean isValidTime(long r5, boolean r7) {
        float r0 = this.mStartTime;
        if (r0 == (-1.0f)) goto L19;
        float r3 = this.mTotalTime;
        if (r3 == (-1.0f)) goto L19;
        float r4 = r3 + r0;
        float r6 = (r5 / 1000.0f) / 1000.0f;
        if (r7 == false) goto L13;
        if (r6 > r4) goto L17;
        return true;
    L17:
        return false;
    L13:
        if (r6 >= r0) goto L15;
        return false;
    L15:
        if (r6 > r4) goto L21;
        return true;
    L21:
        return false;
    L19:
        return true;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public MediaFormat getDeterminedFormat() {
        return this.mInputFormat;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public long getWrittenPresentationTimeUs() {
        return this.mWrittenPresentationTimeUs;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public boolean isFinished() {
        return this.mIsEncoderEOS;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void release() {
        MediaCodec r0 = this.mDecoder;
        if (r0 != null) goto L5;
    L8:
        MediaCodec r1 = this.mEncoder;
        if (r1 != null) goto L11;
        return;
    L11:
        if (this.mEncoderStarted == false) goto L13;
        r1.stop();
    L13:
        this.mEncoder.release();
        this.mEncoder = null;
        return;
    L5:
        if (this.mDecoderStarted == false) goto L7;
        r0.stop();
    L7:
        this.mDecoder.release();
        this.mDecoder = null;
        goto L8
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setDuration(float r1) {
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setMediaTime(float r3, float r4) {
        if (r3 >= 0.0f) goto L5;
        return;
    L5:
        if (r4 < 0.0f) goto L10;
        this.mStartTime = r3;
        this.mTotalTime = r4;
        return;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setSnapshotFrequency(float r1) {
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setSnapshotPath(String r1) {
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setup() {
        this.mExtractor.selectTrack(this.mTrackIndex);
        MediaCodec r1 = MediaCodec.createEncoderByType(this.mOutputFormat.getString("mime"));     // Catch: IOException -> L11
        this.mEncoder = r1;     // Catch: IOException -> L11
        r1.configure(this.mOutputFormat, null, null, 1);
        this.mEncoder.start();
        this.mEncoderStarted = true;
        this.mEncoderBuffers = new MediaCodecBufferCompatWrapper(this.mEncoder);
        MediaFormat r2 = this.mExtractor.getTrackFormat(this.mTrackIndex);
        MediaCodec r0 = MediaCodec.createDecoderByType(r2.getString("mime"));     // Catch: IOException -> L8
        this.mDecoder = r0;     // Catch: IOException -> L8
        r0.configure(r2, null, null, 0);
        this.mDecoder.start();
        this.mDecoderStarted = true;
        this.mDecoderBuffers = new MediaCodecBufferCompatWrapper(this.mDecoder);
        this.mAudioChannel = new AudioChannel(this.mDecoder, this.mEncoder, this.mOutputFormat);
        return;
    L8:
        e = move-exception;
        throw new IllegalStateException(e);
    L11:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public boolean stepPipeline() {
        boolean r1 = false;
    L4:
        if (drainEncoder(0) == 0) goto L6;
        r1 = true;
    L6:
        int r4 = drainDecoder(0);
        if (r4 == 0) goto L9;
        r1 = true;
    L9:
        if (r4 == 1) goto L6;
    L11:
        if (this.mAudioChannel.feedEncoder(0) == false) goto L14;
        r1 = true;
    L14:
        if (drainExtractor(0) == 0) goto L16;
        r1 = true;
        goto L14
    L16:
        return r1;
    }
}
