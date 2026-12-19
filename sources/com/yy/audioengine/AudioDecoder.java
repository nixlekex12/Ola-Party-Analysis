package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class AudioDecoder {
    private long mCodecCtx;

    public AudioDecoder(Constant.AudioCoderType r3) {
        this.mCodecCtx = nativeCreateAudioDecoder(r3.ordinal());
    }

    private native long nativeCreateAudioDecoder(int r1);

    private native byte[] nativeDecode(long r1, byte[] r3);

    private native byte[] nativeDecodeLoss(long r1);

    private native void nativeFlush(long r1);

    private native void nativeInit(long r1);

    private native void nativeUninit(long r1);

    public byte[] decode(byte[] r3) {
        return nativeDecode(this.mCodecCtx, r3);
    }

    public byte[] decodeLoss() {
        return nativeDecodeLoss(this.mCodecCtx);
    }

    public void flush() {
        nativeFlush(this.mCodecCtx);
    }

    public void init() {
        nativeInit(this.mCodecCtx);
    }

    public void uninit() {
        nativeUninit(this.mCodecCtx);
    }
}
