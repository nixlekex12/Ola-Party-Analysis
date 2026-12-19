package com.ycloud.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.mediacodec.compat.MediaCodecBufferCompatWrapper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class AudioChannel {
    private MediaFormat mActualDecodedFormat;
    private final MediaCodec mDecoder;
    private final MediaCodecBufferCompatWrapper mDecoderBuffers;
    private final Queue<AudioBuffer> mEmptyBuffers;
    private final MediaFormat mEncodeFormat;
    private final MediaCodec mEncoder;
    private final MediaCodecBufferCompatWrapper mEncoderBuffers;
    private final Queue<AudioBuffer> mFilledBuffers;
    private int mInputChannelCount;
    private int mInputSampleRate;
    private int mOuputSampleRate;
    private int mOutputChannelCount;
    private final AudioBuffer mOverflowBuffer;
    private AudioRemixer mRemixer;

    /* JADX INFO: renamed from: com.ycloud.mediacodec.AudioChannel$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class AudioBuffer {
        int bufferIndex;
        ShortBuffer data;
        long presentationTimeUs;

        private AudioBuffer() {
        }

        /* synthetic */ AudioBuffer(AnonymousClass1 r1) {
            this();
        }
    }

    public AudioChannel(MediaCodec r3, MediaCodec r4, MediaFormat r5) {
        this.mEmptyBuffers = new ArrayDeque();
        this.mFilledBuffers = new ArrayDeque();
        this.mOverflowBuffer = new AudioBuffer(null);
        this.mDecoder = r3;
        this.mEncoder = r4;
        this.mEncodeFormat = r5;
        this.mDecoderBuffers = new MediaCodecBufferCompatWrapper(r3);
        this.mEncoderBuffers = new MediaCodecBufferCompatWrapper(r4);
    }

    private long drainOverflow(ShortBuffer r9) {
        ShortBuffer r0 = this.mOverflowBuffer.data;
        int r1 = r0.limit();
        int r2 = r0.remaining();
        long r3 = this.mOverflowBuffer.presentationTimeUs + sampleCountToDurationUs(r0.position(), this.mInputSampleRate, this.mOutputChannelCount);
        r9.clear();
        r0.limit(r0.position() + r9.capacity());
        r9.put(r0);
        if (r2 > r9.capacity()) goto L5;
        r0.clear().limit(0);
    L6:
        return r3;
    L5:
        r0.limit(r1);
        goto L6
    }

    private long remixAndMaybeFillOverflow(AudioBuffer r5, ShortBuffer r6) {
        ShortBuffer r0 = r5.data;
        ShortBuffer r1 = this.mOverflowBuffer.data;
        r6.clear();
        r0.clear();
        if (r0.remaining() <= r6.remaining()) goto L5;
        r0.limit(r6.capacity());
        this.mRemixer.remix(r0, r6);
        r0.limit(r0.capacity());
        long r2 = sampleCountToDurationUs(r0.position(), this.mInputSampleRate, this.mInputChannelCount);
        r1.limit(r0.remaining());
        this.mRemixer.remix(r0, r1);
        r1.flip();
        AudioBuffer r7 = this.mOverflowBuffer;
        r7.presentationTimeUs = r5.presentationTimeUs + r2;
    L7:
        return r5.presentationTimeUs;
    L5:
        this.mRemixer.remix(r0, r6);
        goto L7
    }

    private static long sampleCountToDurationUs(int r4, int r5, int r6) {
        return ((((long) r4) * 1000000) / ((long) r5)) / ((long) r6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drainDecoderBufferAndQueue(int r4, long r5) {
        if (this.mActualDecodedFormat == null) goto L21;
        ShortBuffer r1 = null;
        Object[] r2 = 0;
        if (r4 != (-1)) goto L7;
        ByteBuffer r0 = null;
    L8:
        AudioBuffer r3 = this.mEmptyBuffers.poll();
        if (r3 != null) goto L11;
        r3 = new AudioBuffer(r2 == true ? 1 : 0);
    L11:
        r3.bufferIndex = r4;
        r3.presentationTimeUs = r5;
        if (r0 == null) goto L15;
        r1 = r0.asShortBuffer();
    L15:
        r3.data = r1;
        AudioBuffer r6 = this.mOverflowBuffer;
        if (r6.data != null) goto L18;
        r6.data = ByteBuffer.allocateDirect(r0.capacity()).order(ByteOrder.nativeOrder()).asShortBuffer();
        this.mOverflowBuffer.data.clear().flip();
    L18:
        this.mFilledBuffers.add(r3);
        return;
    L7:
        r0 = this.mDecoderBuffers.getOutputBuffer(r4);
        goto L8
    L21:
        throw new RuntimeException("Buffer received before format!");
    }

    public boolean feedEncoder(long r12) {
        ShortBuffer r0 = this.mOverflowBuffer.data;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (this.mFilledBuffers.isEmpty() == false) goto L12;
        if (r1 == true) goto L12;
        return false;
    L12:
        int r5 = this.mEncoder.dequeueInputBuffer(r12);
        if (r5 >= 0) goto L15;
        return false;
    L15:
        ShortBuffer r13 = this.mEncoderBuffers.getInputBuffer(r5).asShortBuffer();
        if (r1 == false) goto L19;
        long r8 = drainOverflow(r13);
        this.mEncoder.queueInputBuffer(r5, 0, r13.position() * 2, r8, 0);
        return true;
    L19:
        AudioBuffer r14 = this.mFilledBuffers.poll();
        if (r14.bufferIndex != (-1)) goto L23;
        this.mEncoder.queueInputBuffer(r5, 0, 0, 0, 4);
        return false;
    L23:
        long r9 = remixAndMaybeFillOverflow(r14, r13);
        this.mEncoder.queueInputBuffer(r5, 0, r13.position() * 2, r9, 0);
        this.mDecoder.releaseOutputBuffer(r14.bufferIndex, false);
        this.mEmptyBuffers.add(r14);
        return true;
    L5:
        if (r0.hasRemaining() == false) goto L7;
        r1 = true;
        goto L9
    }

    public void setActualDecodedFormat(MediaFormat r5) {
        this.mActualDecodedFormat = r5;
        this.mInputSampleRate = r5.getInteger("sample-rate");
        this.mOuputSampleRate = this.mEncodeFormat.getInteger("sample-rate");
        this.mInputChannelCount = this.mActualDecodedFormat.getInteger("channel-count");
        int r6 = this.mEncodeFormat.getInteger("channel-count");
        this.mOutputChannelCount = r6;
        int r0 = this.mInputChannelCount;
        if (r0 == 1) goto L8;
        if (r0 == 2) goto L8;
        throw new UnsupportedOperationException("Input channel count (" + this.mInputChannelCount + ") not supported.");
    L8:
        if (r6 == 1) goto L13;
        if (r6 == 2) goto L13;
        throw new UnsupportedOperationException("Output channel count (" + this.mOutputChannelCount + ") not supported.");
    L13:
        if (r0 <= r6) goto L16;
        AudioRemixer r7 = AudioRemixer.DOWNMIX;
    L15:
        this.mRemixer = r7;
        this.mOverflowBuffer.presentationTimeUs = 0;
        return;
    L16:
        if (r0 >= r6) goto L18;
        r7 = AudioRemixer.UPMIX;
        goto L15
    L18:
        r7 = AudioRemixer.PASSTHROUGH;
        goto L15
    }
}
