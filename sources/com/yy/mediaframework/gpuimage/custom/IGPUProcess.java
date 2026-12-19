package com.yy.mediaframework.gpuimage.custom;

import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public interface IGPUProcess {
    void onDestroy();

    void onDraw(int r1, FloatBuffer r2);

    void onInit(int r1, int r2, int r3);

    void onOutputSizeChanged(int r1, int r2);
}
