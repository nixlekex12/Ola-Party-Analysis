package com.ycloud.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface IMediaMuxer {
    int addTrack(MediaFormat r1);

    boolean isFailed();

    void release();

    void setOrientationHint(int r1);

    void start();

    void stop();

    void writeSampleData(int r1, ByteBuffer r2, MediaCodec.BufferInfo r3, long r4);
}
