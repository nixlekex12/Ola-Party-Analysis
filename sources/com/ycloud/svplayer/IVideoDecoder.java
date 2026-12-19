package com.ycloud.svplayer;

/* JADX INFO: loaded from: classes5.dex */
public interface IVideoDecoder {
    void decodeFrame();

    void dismissFrame(FrameInfo r1);

    long getCurrentTimeUs();

    int getVideoHeight();

    int getVideoRotation();

    int getVideoWidth();

    void reinitCodec(MediaExtractor r1, int r2);

    void release();

    void releaseFrame(FrameInfo r1);

    void renderFrame();

    void renderFrame(FrameInfo r1);
}
