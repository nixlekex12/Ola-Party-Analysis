package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseConfigChooser implements IEglConfigChooser {
    public int[] mConfigSpec;
    private int mEGLContextClientVersion;

    public BaseConfigChooser(int[] r2) {
        this.mEGLContextClientVersion = 2;
        this.mConfigSpec = filterConfigSpec(r2);
    }

    private int[] filterConfigSpec(int[] r6) {
        int r0 = this.mEGLContextClientVersion;
        if (r0 != 2) goto L5;
    L7:
        int r1 = r6.length;
        int[] r2 = new int[r1 + 2];
        int r3 = r1 - 1;
        System.arraycopy(r6, 0, r2, 0, r3);
        r2[r3] = 12352;
        if (this.mEGLContextClientVersion != 2) goto L10;
        r2[r1] = 4;
    L11:
        r2[r1 + 1] = 12344;
        return r2;
    L10:
        r2[r1] = 64;
        goto L11
    L5:
        if (r0 == 3) goto L7;
        return r6;
    }

    @Override // org.cocos2dx.lib.common.gl.IEglConfigChooser
    public EGLConfig chooseConfig(EGL10 r8, EGLDisplay r9, int r10) {
        int[] r11 = new int[1];
        if (r8.eglChooseConfig(r9, this.mConfigSpec, null, 0, r11) == false) goto L18;
        int r4 = r11[0];
        if (r4 <= 0) goto L16;
        EGLConfig[] r6 = new EGLConfig[r4];
        if (r8.eglChooseConfig(r9, this.mConfigSpec, r6, r4, r11) == false) goto L14;
        EGLConfig r12 = chooseConfig(r8, r9, r6);
        if (r12 == null) goto L12;
        return r12;
    L12:
        throw new IllegalArgumentException("No config chosen");
    L14:
        throw new IllegalArgumentException("eglChooseConfig#2 failed");
    L16:
        throw new IllegalArgumentException("No configs match configSpec");
    L18:
        throw new IllegalArgumentException("eglChooseConfig failed");
    }

    public abstract EGLConfig chooseConfig(EGL10 r1, EGLDisplay r2, EGLConfig[] r3);

    public void setEGLContextClientVersion(int r1) {
        this.mEGLContextClientVersion = r1;
    }
}
