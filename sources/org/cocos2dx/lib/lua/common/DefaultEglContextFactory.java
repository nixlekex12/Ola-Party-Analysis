package org.cocos2dx.lib.lua.common;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import org.cocos2dx.lib.Log;
import org.cocos2dx.lib.common.Utils;
import org.cocos2dx.lib.common.gl.EGLContextFactory;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultEglContextFactory implements EGLContextFactory {
    private int mEGLContextClientVersion;

    public DefaultEglContextFactory() {
        this.mEGLContextClientVersion = 2;
    }

    @Override // org.cocos2dx.lib.common.gl.EGLContextFactory
    public EGLContext createContext(EGL10 r5, EGLDisplay r6, EGLConfig r7) {
        int r1 = this.mEGLContextClientVersion;
        int[] r0 = {12440, r1, 12344};
        EGLContext r2 = EGL10.EGL_NO_CONTEXT;
        if (r1 != 0) goto L7;
        r0 = null;
    L7:
        return r5.eglCreateContext(r6, r7, r2, r0);
    }

    @Override // org.cocos2dx.lib.common.gl.EGLContextFactory
    public void destroyContext(EGL10 r3, EGLDisplay r4, EGLContext r5) {
        if (r3.eglDestroyContext(r4, r5) == true) goto L6;
        Log.e("DefaultEglContextFactory", "display:" + r4 + " context: " + r5);
        StringBuilder r6 = new StringBuilder();
        r6.append("tid=");
        r6.append(Thread.currentThread().getId());
        Log.i("DefaultEglContextFactory", r6.toString());
        Utils.throwEglException("destroyContext", r3.eglGetError());
        return;
    }

    public void setEGLContextClientVersion(int r1) {
        this.mEGLContextClientVersion = r1;
    }
}
