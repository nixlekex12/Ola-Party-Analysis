package com.yy.mediaframework.gles;

import android.opengl.EGLContext;
import android.view.SurfaceHolder;
import com.yy.mediaframework.model.AbstractSurfaceInfo;
import com.yy.mediaframework.model.SurfaceHolderInfo;

/* JADX INFO: loaded from: classes8.dex */
public class EglFactory {
    private static IEglCore mIEglCore;

    public EglFactory() {
    }

    public static boolean android_opengl_egl_support() {
        return true;
    }

    public static IEglCore createEGL() {
        return new EglCore();
    }

    public static IEglCore createEGL(Object r1, int r2) {
        if (r1 != null) goto L4;
    L11:
        IEglCore r3 = new EglCore(r1, r2);
    L12:
        mIEglCore = r3;
        return r3;
    L4:
        if ((r1 instanceof EGLContext) == true) goto L11;
        if (r1 != null) goto L8;
    L10:
        r3 = new EglCoreKhronos();
        goto L12
    L8:
        if ((r1 instanceof javax.microedition.khronos.egl.EGLContext) == false) goto L10;
        r3 = new EglCoreKhronos((javax.microedition.khronos.egl.EGLContext) r1);
        goto L12
    }

    public static AbstractSurfaceInfo newSurfaceInfo(SurfaceHolder r1, int r2, int r3) {
        return new SurfaceHolderInfo(r1, r2, r3);
    }

    public static IWindowSurface newWindowSurface(IEglCore r1, AbstractSurfaceInfo r2, boolean r3) {
        boolean r0 = android_opengl_egl_support();
        SurfaceHolder r4 = ((SurfaceHolderInfo) r2).mSurfaceHolder;
        if (r0 == false) goto L7;
        return r1.createWindowSurface(r4.getSurface(), r3);
    L7:
        return r1.createWindowSurface(r4, r3);
    }

    public Object getEGLContext() {
        return mIEglCore.getEGLContext();
    }
}
