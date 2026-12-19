package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public interface ThunderVideoFrameConsumer {
    void consumeByteArrayFrame(byte[] r1, int r2, int r3, int r4, int r5, long r6);

    void consumeTextureFrame(int r1, int r2, int r3, int r4, int r5, long r6, float[] r8);

    void consumeVideoFrame(ThunderExternalVideoFrame r1);
}
