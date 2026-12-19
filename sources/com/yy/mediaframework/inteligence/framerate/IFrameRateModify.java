package com.yy.mediaframework.inteligence.framerate;

/* JADX INFO: loaded from: classes9.dex */
public interface IFrameRateModify {
    float getLastFrameRate();

    boolean onInterceptDoFrame(long r1);

    void publishCurrentFrameRate(int r1);

    void publishCurrentResolution(int r1, int r2, int r3);

    void publishNetworkCodeRate(int r1);

    void release();

    void setLastFrameRate(float r1);
}
