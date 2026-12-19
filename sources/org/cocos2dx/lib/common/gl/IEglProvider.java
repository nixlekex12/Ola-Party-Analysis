package org.cocos2dx.lib.common.gl;

/* JADX INFO: loaded from: classes12.dex */
public interface IEglProvider {
    IEglConfigChooser getEglConfigChooser();

    int getEglContextClientVersion();

    EGLContextFactory getEglContextFactory();

    EGLWindowSurfaceFactory getEglWindowSurfaceFactory();

    GLWrapper getEglWrapper();

    boolean getPreserveEGLContextOnPause();

    void setEGLContextClientVersion(int r1);

    void setEglConfigChooser(IEglConfigChooser r1);
}
