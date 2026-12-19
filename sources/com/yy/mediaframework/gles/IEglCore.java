package com.yy.mediaframework.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes8.dex */
public interface IEglCore {
    IEglSurfaceBase createSurfaceBase();

    IWindowSurface createWindowSurface(SurfaceTexture r1);

    IWindowSurface createWindowSurface(Surface r1, boolean r2);

    IWindowSurface createWindowSurface(SurfaceHolder r1, boolean r2);

    Object getEGLContext();

    int getGlVersion();

    boolean isCurrent(IEglSurfaceBase r1);

    void makeCurrent(IEglSurfaceBase r1);

    void makeCurrent(IEglSurfaceBase r1, IEglSurfaceBase r2);

    void makeNothingCurrent();

    int querySurface(IEglSurfaceBase r1, int r2);

    void release();

    void setPresentationTime(IEglSurfaceBase r1, long r2);

    boolean swapBuffers(IEglSurfaceBase r1);
}
