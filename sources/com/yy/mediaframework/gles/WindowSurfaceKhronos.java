package com.yy.mediaframework.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes8.dex */
public class WindowSurfaceKhronos extends EglSurfaceBaseKhronos implements IWindowSurface {
    private boolean mReleaseSurface;
    private SurfaceHolder mSurfaceHolder;

    protected WindowSurfaceKhronos(EglCoreKhronos r1, SurfaceTexture r2) {
        super(r1);
        createWindowSurface(r2);
    }

    protected WindowSurfaceKhronos(EglCoreKhronos r1, Surface r2) {
        super(r1);
        createWindowSurface(r2);
    }

    protected WindowSurfaceKhronos(EglCoreKhronos r1, SurfaceHolder r2, boolean r3) {
        super(r1);
        createWindowSurface(r2);
        this.mSurfaceHolder = r2;
        this.mReleaseSurface = r3;
    }

    @Override // com.yy.mediaframework.gles.IWindowSurface
    public void recreate(Object r2) {
        if ((r2 instanceof EglCoreKhronos) == false) goto L11;
        SurfaceHolder r0 = this.mSurfaceHolder;
        if (r0 == null) goto L9;
        this.mEglCore = (EglCoreKhronos) r2;
        createWindowSurface(r0);
        return;
    L9:
        throw new RuntimeException("not yet implemented for SurfaceTexture");
    L11:
        throw new RuntimeException("newEglCore is not getInstance of EglCoreKhronos");
    }

    @Override // com.yy.mediaframework.gles.IWindowSurface
    public void release() {
        releaseEglSurface();
        SurfaceHolder r0 = this.mSurfaceHolder;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mReleaseSurface == false) goto L7;
        r0.getSurface().release();
    L7:
        this.mSurfaceHolder = null;
    }
}
