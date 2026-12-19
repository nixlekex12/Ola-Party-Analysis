package org.cocos2dx.lib.common.gl;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes12.dex */
public class ComponentSizeChooser extends BaseConfigChooser {
    public int mAlphaSize;
    public int mBlueSize;
    public int mDepthSize;
    public int mGreenSize;
    public int mRedSize;
    public int mStencilSize;
    private int[] mValue;

    public ComponentSizeChooser(int r5, int r6, int r7, int r8, int r9, int r10) {
        super(new int[]{12324, r5, 12323, r6, 12322, r7, 12321, r8, 12325, r9, 12326, r10, 12344});
        this.mValue = new int[1];
        this.mRedSize = r5;
        this.mGreenSize = r6;
        this.mBlueSize = r7;
        this.mAlphaSize = r8;
        this.mDepthSize = r9;
        this.mStencilSize = r10;
    }

    private int findConfigAttrib(EGL10 r2, EGLDisplay r3, EGLConfig r4, int r5, int r6) {
        if (r2.eglGetConfigAttrib(r3, r4, r5, this.mValue) == true) goto L5;
        return r6;
    L5:
        return this.mValue[0];
    }

    @Override // org.cocos2dx.lib.common.gl.BaseConfigChooser
    public EGLConfig chooseConfig(EGL10 r13, EGLDisplay r14, EGLConfig[] r15) {
        int r0 = r15.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L18;
        EGLConfig r8 = r15[r1];
        int r9 = findConfigAttrib(r13, r14, r8, 12325, 0);
        int r2 = findConfigAttrib(r13, r14, r8, 12326, 0);
        if (r9 < this.mDepthSize) goto L17;
        if (r2 < this.mStencilSize) goto L17;
        int r10 = findConfigAttrib(r13, r14, r8, 12324, 0);
        int r11 = findConfigAttrib(r13, r14, r8, 12323, 0);
        int r12 = findConfigAttrib(r13, r14, r8, 12322, 0);
        int r3 = findConfigAttrib(r13, r14, r8, 12321, 0);
        if (r10 != this.mRedSize) goto L17;
        if (r11 != this.mGreenSize) goto L17;
        if (r12 != this.mBlueSize) goto L17;
        if (r3 != this.mAlphaSize) goto L17;
        return r8;
    L17:
        r1 = r1 + 1;
        goto L3
    L18:
        return null;
    }
}
