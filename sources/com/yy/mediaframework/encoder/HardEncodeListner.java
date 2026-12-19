package com.yy.mediaframework.encoder;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface HardEncodeListner {
    void onEncodedDataAvailable(ByteBuffer r1, int r2, int r3, long r4, long r6);

    void onEncodedDataAvailableSample(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, long r5, MediaFormat r7);

    void onEncodedHeaderAvailable(ByteBuffer r1, int r2, int r3, String r4);

    void onEncodedHeaderAvailableSample(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, long r5, MediaFormat r7);

    void onEncoderFomratChanged(MediaFormat r1);

    void onError(long r1, String r3, String r4);

    void onNoEncodedDataOut();

    void onPreviewTextureAvailable(SurfaceTexture r1);
}
