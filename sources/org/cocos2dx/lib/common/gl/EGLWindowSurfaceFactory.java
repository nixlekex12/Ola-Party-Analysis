package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes12.dex */
public interface EGLWindowSurfaceFactory {
    EGLSurface createWindowSurface(EGL10 r1, EGLDisplay r2, EGLConfig r3, Object r4);

    void destroySurface(EGL10 r1, EGLDisplay r2, EGLSurface r3);
}
