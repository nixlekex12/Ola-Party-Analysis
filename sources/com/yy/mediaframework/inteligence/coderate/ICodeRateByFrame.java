package com.yy.mediaframework.inteligence.coderate;

import android.os.Handler;

/* JADX INFO: loaded from: classes9.dex */
public interface ICodeRateByFrame {
    int getSuggestCodeRate();

    void init(int r1, int r2, int r3, Handler r4) throws RuntimeException;

    void publishCurrentFrameRate(int r1, int r2);

    void publishNetworkCodeRate(int r1);

    void release();
}
