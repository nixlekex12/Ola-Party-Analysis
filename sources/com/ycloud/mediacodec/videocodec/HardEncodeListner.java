package com.ycloud.mediacodec.videocodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.ymrmodel.EncodeMediaSample;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface HardEncodeListner {
    void onEncodeOutputBuffer(ByteBuffer r1, MediaCodec.BufferInfo r2, long r3, long r5, MediaFormat r7, EncodeMediaSample r8);

    void onEncoderFormatChanged(MediaFormat r1);

    void onEndOfInputStream();

    void onError(long r1, String r3);
}
