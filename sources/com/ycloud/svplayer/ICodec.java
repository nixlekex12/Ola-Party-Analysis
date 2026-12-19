package com.ycloud.svplayer;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface ICodec {
    void configure(MediaFormat r1, Surface r2, MediaCrypto r3, int r4);

    int dequeueInputBuffer(long r1);

    int dequeueOutputBuffer(MediaCodec.BufferInfo r1, long r2);

    void flush();

    MediaCodecInfo getCodecInfo();

    ByteBuffer getInputBuffer(int r1);

    ByteBuffer[] getInputBuffers();

    String getName();

    ByteBuffer getOutputBuffer(int r1);

    ByteBuffer[] getOutputBuffers();

    MediaFormat getOutputFormat();

    void queueInputBuffer(int r1, int r2, int r3, long r4, int r6);

    void release();

    void releaseOutputBuffer(int r1, boolean r2);

    void reset();

    void start();

    void stop();
}
