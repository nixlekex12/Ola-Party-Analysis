package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioEncoder {
    private long mCodecCtx;

    public AudioEncoder(Constant.AudioCoderType r3) {
        this.mCodecCtx = nativeCreateAudioEncoder(r3.ordinal());
    }

    private native long nativeCreateAudioEncoder(int r1);

    private native byte[] nativeEncode(long r1, byte[] r3);

    private native byte[] nativeEncodeLoss(long r1);

    private native void nativeFlush(long r1);

    private native long nativeGetEncoderBytes(long r1);

    private native void nativeInit(long r1);

    private native void nativeSetBitRate(long r1, long r3);

    private native void nativeSetComplexity(long r1, long r3);

    private native void nativeUninit(long r1);

    public byte[] encode(byte[] r3) {
        return nativeEncode(this.mCodecCtx, r3);
    }

    public byte[] encodeLoss() {
        return nativeEncodeLoss(this.mCodecCtx);
    }

    public void flush() {
        nativeFlush(this.mCodecCtx);
    }

    public long getEncoderBytes() {
        return nativeGetEncoderBytes(this.mCodecCtx);
    }

    public void init() {
        nativeInit(this.mCodecCtx);
    }

    public void setBitRate(long r3) {
        nativeSetBitRate(this.mCodecCtx, r3);
    }

    public void setComplexity(long r3) {
        nativeSetComplexity(this.mCodecCtx, r3);
    }

    public void uninit() {
        nativeUninit(this.mCodecCtx);
    }
}
