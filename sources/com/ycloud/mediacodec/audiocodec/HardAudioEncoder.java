package com.ycloud.mediacodec.audiocodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.mediacodec.compat.MediaCodecBufferCompatWrapper;
import com.ycloud.mediarecord.audio.AudioRecordWrapper;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class HardAudioEncoder implements AudioEncoder {
    private static String TAG = "HardAudioEncoder";
    private MediaFormat mActualOutputFormat;
    private MediaCodec.BufferInfo mBufferInfo;
    private boolean mDrainEncodeStart;
    private MediaCodec mEncoder;
    private MediaCodecBufferCompatWrapper mEncoderBuffers;
    private boolean mInitialized;
    private boolean mIsEncoderEOS;
    AudioEncodeListener mListener;
    private final MediaFormat mOutputFormat;
    private long mPrevOutputPTSUs;

    static {
    }

    public HardAudioEncoder(MediaFormat r3) {
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mPrevOutputPTSUs = 0;
        this.mDrainEncodeStart = false;
        this.mOutputFormat = r3;
    }

    private void deInit() {
        MediaCodec r2 = this.mEncoder;     // Catch: Throwable -> L10 Exception -> L12
        if (r2 == null) goto L6;
        r2.stop();     // Catch: Throwable -> L10 Exception -> L12
        c.l(TAG, "[Encoder] mEncoder.stop");     // Catch: Throwable -> L10 Exception -> L12
    L6:
        MediaCodec r3 = this.mEncoder;
        if (r3 == null) goto L9;
    L8:
        r3.release();
        c.l(TAG, "[Encoder] mEncoder.release");
    L9:
        this.mEncoder = null;
        this.mInitialized = false;
        return;
    L10:
        th = move-exception;
        MediaCodec r4 = this.mEncoder;
        if (r4 == null) goto L22;
        r4.release();
        c.l(TAG, "[Encoder] mEncoder.release");
    L22:
        this.mEncoder = null;
        throw th;
    L12:
        e = move-exception;
        c.e(TAG, "[exception]" + e.getMessage());     // Catch: Throwable -> L10
        r3 = this.mEncoder;
        if (r3 == null) goto L9;
        goto L9
    }

    private void drainEncoder(long r10) throws Exception {
    L2:
        int r0 = this.mEncoder.dequeueOutputBuffer(this.mBufferInfo, r10);
        if (r0 == (-1)) goto L51;
        if (r0 == (-2)) goto L8;
        if (r0 == (-3)) goto L20;
        ByteBuffer r3 = this.mEncoderBuffers.getOutputBuffer(r0);
        if (r3 == null) goto L35;
        r3.position(this.mBufferInfo.offset);
        MediaCodec.BufferInfo r1 = this.mBufferInfo;
        r3.limit(r1.offset + r1.size);
        if (this.mDrainEncodeStart == true) goto L26;
        this.mBufferInfo.presentationTimeUs = 0;
        this.mDrainEncodeStart = true;
    L26:
        MediaCodec.BufferInfo r4 = this.mBufferInfo;
        if ((r4.flags & 4) == 0) goto L29;
        r4.presentationTimeUs = this.mPrevOutputPTSUs + ((long) AudioRecordWrapper.US_PER_FRAME);
    L30:
        this.mListener.onEncodeOutputBuffer(r3, r4, r4.presentationTimeUs, this.mEncoder.getOutputFormat());
        this.mEncoder.releaseOutputBuffer(r0, false);
        if ((this.mBufferInfo.flags & 4) == 0) goto L2;
        c.b(this, "[audio] encoder end of stream!!");
        this.mIsEncoderEOS = true;
        return;
    L29:
        this.mPrevOutputPTSUs = r4.presentationTimeUs;
        goto L30
    L35:
        throw new RuntimeException("audio encoderOutputBuffer " + r0 + " was null");
    L20:
        this.mEncoderBuffers = new MediaCodecBufferCompatWrapper(this.mEncoder);
        goto L2
    L8:
        if (this.mActualOutputFormat != null) goto L17;
        MediaFormat r2 = this.mEncoder.getOutputFormat();
        this.mActualOutputFormat = r2;
        if (r2 == null) goto L14;
        AudioEncodeListener r5 = this.mListener;
        if (r5 == null) goto L2;
        r5.onEncoderFormatChanged(r2);
        goto L2
    L14:
        c.e(this, "audio encoder actual output format is null");
        throw new RuntimeException("Could not determine actual output format.");
    L17:
        throw new RuntimeException("Video output format changed twice.");
    }

    private void encodeAudioFrame(byte[] r3, long r4) throws Exception {
        if (this.mIsEncoderEOS == false) goto L5;
        c.l(TAG, "AudioEncoder EOS !!!");
    L5:
        writeInputBuffer(r3, r4);
        drainEncoder(0);
    }

    @TargetApi(18)
    private void handleStopRecording() {
        c.j(this, "[Encoder]handleStopRecording");
        if (this.mEncoder == null) goto L5;
        signalEndOfInputStream();
    L5:
        monitor-enter(this);
        drainEncoder(5000);     // Catch: Throwable -> L9 Exception -> L11
    L14:
        if (this.mIsEncoderEOS == true) goto L16;
        this.mListener.onEndOfInputStream();     // Catch: Throwable -> L9
    L16:
        this.mIsEncoderEOS = true;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        deInit();
        this.mEncoderBuffers = null;
        this.mBufferInfo = null;
        return;
    L9:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        c.e(TAG, "handleStopRecording drainEncoder error:" + e.getMessage());     // Catch: Throwable -> L9
        this.mBufferInfo.flags = 4;     // Catch: Throwable -> L9
        this.mListener.onEncodeOutputBuffer(null, this.mBufferInfo, this.mBufferInfo.presentationTimeUs, null);     // Catch: Throwable -> L9
        goto L14
    }

    private void initEncoder() throws Exception {
        if (this.mEncoder == null) goto L11;
    L9:
        this.mEncoder.configure(this.mOutputFormat, null, null, 1);
        this.mEncoder.start();
        c.j(this, "[Encoder][audio] initEncoder");
        this.mInitialized = true;
        return;
    L11:
        this.mEncoder = MediaCodec.createEncoderByType(this.mOutputFormat.getString("mime"));     // Catch: IOException -> L6
    L6:
        e = move-exception;
        c.e(this, "HardAudioEncoder.initEncoder exception: " + e.toString());
        throw new IllegalStateException(e);
    }

    private boolean isFinished() {
        return this.mIsEncoderEOS;
    }

    private void release() {
        handleStopRecording();
    }

    private void signalEndOfInputStream() {
    L9:
        int r4 = this.mEncoder.dequeueInputBuffer(-1);     // Catch: IllegalStateException -> L6
        if (r4 < 0) goto L9;
        this.mEncoderBuffers.getInputBuffer(r4).clear();     // Catch: IllegalStateException -> L6
        this.mEncoder.queueInputBuffer(r4, 0, 0, 0, 4);     // Catch: IllegalStateException -> L6
        return;
    L6:
        e = move-exception;
        c.e(this, "[Encoder][exception] signalEndOfInputStream: " + e.toString());
    }

    private void writeInputBuffer(byte[] r11, long r12) throws Exception {
    L2:
        int r4 = this.mEncoder.dequeueInputBuffer(-1);
        if (r4 < 0) goto L2;
        ByteBuffer r0 = this.mEncoderBuffers.getInputBuffer(r4);
        r0.clear();
        int r1 = r0.remaining();
        if (r1 >= r11.length) goto L8;
        c.d(TAG, " input data length is greater than buffer size !!! " + r1 + " : " + r11.length);
    L8:
        if (r1 <= r11.length) goto L10;
        r1 = r11.length;
    L10:
        int r6 = r1;
        r0.put(r11, 0, r6);
        this.mEncoder.queueInputBuffer(r4, 0, r6, r12, 0);
    }

    protected long getPTSUs(long r4) {
        long r0 = this.mPrevOutputPTSUs;
        if (r4 < r0) goto L5;
        return r4;
    L5:
        return r4 + (r0 - r4);
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void init() throws Exception {
        if (this.mInitialized == true) goto L5;
        initEncoder();
    L5:
        this.mEncoderBuffers = new MediaCodecBufferCompatWrapper(this.mEncoder);
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public int pushToEncoder(YYMediaSample r5) throws Exception {
        long r0 = r5.mAndoridPtsNanos / 1000;
        encodeAudioFrame(r5.mDataBytes, r0);
        return 1;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void releaseEncoder() {
        deInit();
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void setEncodeListener(AudioEncodeListener r1) {
        this.mListener = r1;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    @TargetApi(18)
    public void stopAudioRecord() {
        handleStopRecording();
        c.j(this, "HardAudioEncoder stopAudioRecord");
    }
}
