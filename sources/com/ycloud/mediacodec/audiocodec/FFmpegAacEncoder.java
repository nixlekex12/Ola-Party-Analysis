package com.ycloud.mediacodec.audiocodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(16)
public class FFmpegAacEncoder implements AudioEncoder {
    static int _id;
    static int[] aac_sampling_freq;
    private static int kMAX_AAC_FRAME_LEN;
    static int profile;
    private byte[] mAacFrame;
    private MediaCodec.BufferInfo mBufferInfo;
    private ByteBuffer mByteBuffer;
    private boolean mHaveOutputFormat;
    AudioEncodeListener mListener;
    private long mNativePointer;
    private final MediaFormat mOutputFormat;
    private long[] mReturnInfo;

    static {
        aac_sampling_freq = new int[]{96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, JosStatusCodes.RTN_CODE_COMMON_ERROR, 0, 0, 0, 0};
        profile = 1;
        kMAX_AAC_FRAME_LEN = Segment.SHARE_MINIMUM;
    }

    public FFmpegAacEncoder(MediaFormat r2) {
        this.mAacFrame = new byte[kMAX_AAC_FRAME_LEN];
        this.mReturnInfo = new long[2];
        this.mBufferInfo = new MediaCodec.BufferInfo();
        this.mHaveOutputFormat = false;
        this.mOutputFormat = r2;
    }

    private native long create(int r1, int r2, int r3);

    private native void destroy(long r1);

    private void drainEncoder() {
    L3:
        long[] r5 = this.mReturnInfo;
        r5[0] = 0;
        pullFrame(this.mNativePointer, this.mAacFrame, kMAX_AAC_FRAME_LEN, r5);
        long[] r0 = this.mReturnInfo;
        int r12 = (int) r0[0];
        long r1 = r0[1];
        if (r12 <= 0) goto L5;
        this.mByteBuffer.position(0);
        this.mByteBuffer.limit(r12);
        this.mBufferInfo.set(0, r12, r1, 0);
        AudioEncodeListener r2 = this.mListener;
        if (r2 == null) goto L3;
        if (r1 >= 0) goto L11;
        long r19 = 0;
    L12:
        r2.onEncodeOutputBuffer(this.mByteBuffer, this.mBufferInfo, r19, this.mOutputFormat);
        goto L3
    L11:
        r19 = r1;
        goto L12
    }

    private int getSampleRateIndex(int r4) {
        int r0 = 0;
    L3:
        int[] r1 = aac_sampling_freq;
        if (r0 >= r1.length) goto L9;
        if (r1[r0] == r4) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        return r0;
    L9:
        return -1;
    }

    private native int inputFrameSize(long r1);

    private native void pullFrame(long r1, byte[] r3, int r4, long[] r5);

    private native int pushFrame(long r1, byte[] r3, int r4, long r5);

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void init() {
        if (this.mNativePointer != 0) goto L7;
        int r0 = this.mOutputFormat.getInteger("sample-rate");
        int r1 = this.mOutputFormat.getInteger("channel-count");
        this.mNativePointer = create(r0, r1, this.mOutputFormat.getInteger("bitrate"));
        this.mByteBuffer = ByteBuffer.wrap(this.mAacFrame);
        int r2 = getSampleRateIndex(r0);
        if (r2 <= 0) goto L7;
        ByteBuffer r4 = ByteBuffer.allocate(2);
        r4.put(0, (byte) (((profile + 1) << 3) | (r2 >> 1)));
        r4.put(1, (byte) (((r2 << 7) & TJ.FLAG_FORCESSE3) | (r1 << 3)));
        r4.position(0);
        r4.limit(2);
        this.mOutputFormat.setByteBuffer("csd-0", r4);
    L7:
        this.mHaveOutputFormat = false;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public int pushToEncoder(YYMediaSample r12) {
        long r9 = r12.mAndoridPtsNanos / 1000;
        if (this.mHaveOutputFormat == true) goto L9;
        AudioEncodeListener r0 = this.mListener;
        if (r0 == null) goto L7;
        r0.onEncoderFormatChanged(this.mOutputFormat);
    L7:
        this.mHaveOutputFormat = true;
    L9:
        if (pushFrame(this.mNativePointer, r12.mDataBytes, r12.mBufferSize, r9) >= 0) goto L15;
        AudioEncodeListener r13 = this.mListener;
        if (r13 == null) goto L17;
        r13.onError(-18, "audio ffmpeg encode failed!");
        return -1;
    L17:
        return -1;
    L15:
        drainEncoder();
        return 0;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void releaseEncoder() {
        destroy(this.mNativePointer);
        this.mNativePointer = 0;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void setEncodeListener(AudioEncodeListener r1) {
        this.mListener = r1;
    }

    @Override // com.ycloud.mediacodec.audiocodec.AudioEncoder
    public void stopAudioRecord() {
        if (this.mNativePointer == 0) goto L9;
        drainEncoder();
        AudioEncodeListener r5 = this.mListener;
        if (r5 == null) goto L7;
        MediaCodec.BufferInfo r7 = this.mBufferInfo;
        r7.flags = 4;
        r5.onEncodeOutputBuffer(null, r7, this.mReturnInfo[1], null);
        this.mListener.onEndOfInputStream();
    L7:
        releaseEncoder();
        return;
    }
}
