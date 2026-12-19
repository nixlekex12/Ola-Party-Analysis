package com.ycloud.mediacodec.audiocodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface AudioEncodeListener {
    void onEncodeOutputBuffer(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, MediaFormat r5);

    void onEncoderFormatChanged(MediaFormat r1);

    void onEndOfInputStream();

    void onError(int r1, String r2);
}
