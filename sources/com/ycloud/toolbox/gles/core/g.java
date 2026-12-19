package com.ycloud.toolbox.gles.core;

/* JADX INFO: loaded from: classes5.dex */
public interface g {
    void a();

    void createOffscreenSurface(int r1, int r2);

    void createWindowSurface(Object r1);

    void makeCurrent();

    void releaseEglSurface();

    void setPresentationTime(long r1);

    boolean swapBuffers();
}
