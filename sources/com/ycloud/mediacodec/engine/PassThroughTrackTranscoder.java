package com.ycloud.mediacodec.engine;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class PassThroughTrackTranscoder implements TrackTranscoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private MediaFormat mActualOutputFormat;
    private ByteBuffer mBuffer;
    private final MediaCodec.BufferInfo mBufferInfo;
    private int mBufferSize;
    private float mDuration;
    private final MediaExtractor mExtractor;
    private boolean mIsEOS;
    private final QueuedMuxer mMuxer;
    private final QueuedMuxer.SampleType mSampleType;
    private float mStartTime;
    private float mTotalTime;
    private final int mTrackIndex;
    private long mWrittenPresentationTimeUs;

    static {
    }

    public PassThroughTrackTranscoder(MediaExtractor r2, int r3, QueuedMuxer r4, QueuedMuxer.SampleType r5) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mStartTime = -1.0f;
        this.mTotalTime = -1.0f;
        this.mDuration = 0.0f;
        this.mExtractor = r2;
        this.mTrackIndex = r3;
        this.mMuxer = r4;
        this.mSampleType = r5;
        MediaFormat r6 = r2.getTrackFormat(r3);
        this.mActualOutputFormat = r6;
        r4.setOutputFormat(r5, r6);
        int r7 = this.mActualOutputFormat.getInteger("max-input-size");
        this.mBufferSize = r7;
        this.mBuffer = ByteBuffer.allocateDirect(r7).order(ByteOrder.nativeOrder());
    }

    private boolean isValidTime(long r5, boolean r7) {
        float r0 = this.mStartTime;
        if (r0 == (-1.0f)) goto L19;
        float r3 = this.mTotalTime;
        if (r3 == (-1.0f)) goto L19;
        float r4 = r3 + r0;
        float r6 = (r5 / 1000.0f) / 1000.0f;
        if (r7 == false) goto L14;
        if (r6 > r4) goto L12;
        return true;
    L12:
        return false;
    L14:
        if (r6 >= r0) goto L16;
    L18:
        return false;
    L16:
        if (r6 > r4) goto L18;
        return true;
    L19:
        return true;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public MediaFormat getDeterminedFormat() {
        return this.mActualOutputFormat;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public long getWrittenPresentationTimeUs() {
        return this.mWrittenPresentationTimeUs;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public boolean isFinished() {
        return this.mIsEOS;
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void release() {
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    public void setDuration(float r1) {
        this.mDuration = 0.0f;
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
    }

    @Override // com.ycloud.mediacodec.engine.TrackTranscoder
    @SuppressLint({"Assert"})
    public boolean stepPipeline() {
        int r0 = this.mExtractor.getSampleTrackIndex();
        if (this.mIsEOS == false) goto L9;
        if (r0 != this.mTrackIndex) goto L7;
        this.mExtractor.advance();
    L7:
        return false;
    L9:
        if (r0 >= 0) goto L11;
    L25:
        this.mBuffer.clear();
        this.mBufferInfo.set(0, 0, 0, 4);
        this.mMuxer.writeSampleData(this.mSampleType, this.mBuffer, this.mBufferInfo);
        this.mIsEOS = true;
    L23:
        this.mExtractor.advance();
        return true;
    L11:
        if (isValidTime(this.mBufferInfo.presentationTimeUs, true) == false) goto L25;
        if (r0 == this.mTrackIndex) goto L16;
        return false;
    L16:
        this.mBuffer.clear();
        int r6 = this.mExtractor.readSampleData(this.mBuffer, 0);
        if ((this.mExtractor.getSampleFlags() & 1) == 0) goto L19;
        int r9 = 1;
    L20:
        this.mBufferInfo.set(0, r6, this.mExtractor.getSampleTime(), r9);
        if (isValidTime(this.mBufferInfo.presentationTimeUs, false) == false) goto L23;
        this.mMuxer.writeSampleData(this.mSampleType, this.mBuffer, this.mBufferInfo);
        this.mWrittenPresentationTimeUs = this.mBufferInfo.presentationTimeUs;
        goto L23
    L19:
        r9 = 0;
        goto L20
    }
}
