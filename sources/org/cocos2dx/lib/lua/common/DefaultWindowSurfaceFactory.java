package org.cocos2dx.lib.lua.common;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.gl.EGLWindowSurfaceFactory;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultWindowSurfaceFactory implements EGLWindowSurfaceFactory {
    public DefaultWindowSurfaceFactory() {
    }

    @Override // org.cocos2dx.lib.common.gl.EGLWindowSurfaceFactory
    public EGLSurface createWindowSurface(EGL10 r3, EGLDisplay r4, EGLConfig r5, Object r6) {
        EGLSurface r1 = null;
        r1 = r3.eglCreateWindowSurface(r4, r5, r6, null);     // Catch: Exception -> L5
        Log.i("DefaultWindowSurfaceFactory", "eglCreateWindowSurface ,EGLSurface is " + r1);     // Catch: Exception -> L5
        return r1;
    L5:
        e = move-exception;
        Log.e("DefaultWindowSurfaceFactory", "eglCreateWindowSurface", e);
        return r1;
    }

    @Override // org.cocos2dx.lib.common.gl.EGLWindowSurfaceFactory
    public void destroySurface(EGL10 r3, EGLDisplay r4, EGLSurface r5) {
        Log.i("DefaultWindowSurfaceFactory", "DefaultWindowSurfaceFactory::Destroy EGLSurface");
        r3.eglDestroySurface(r4, r5);
    }
}
