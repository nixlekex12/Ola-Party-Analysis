package com.yy.mediaframework.gles;

/* JADX INFO: loaded from: classes8.dex */
public interface IEglSurfaceBase {
    void createOffscreenSurface(int r1, int r2);

    void createWindowSurface(Object r1);

    int getHeight();

    int getWidth();

    boolean isCurrent();

    void makeCurrent();

    void makeCurrentReadFrom(Object r1);

    void releaseEglSurface();

    void setPresentationTime(long r1);

    boolean swapBuffers();
}
