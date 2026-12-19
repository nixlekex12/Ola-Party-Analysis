package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes12.dex */
public interface EGLContextFactory {
    EGLContext createContext(EGL10 r1, EGLDisplay r2, EGLConfig r3);

    void destroyContext(EGL10 r1, EGLDisplay r2, EGLContext r3);
}
