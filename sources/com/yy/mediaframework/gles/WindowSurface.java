package com.yy.mediaframework.gles;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes8.dex */
public class WindowSurface extends EglSurfaceBase implements IWindowSurface {
    private boolean mReleaseSurface;
    private Surface mSurface;

    protected WindowSurface(EglCore r1, SurfaceTexture r2) {
        super(r1);
        createWindowSurface(r2);
    }

    protected WindowSurface(EglCore r1, Surface r2, boolean r3) {
        super(r1);
        createWindowSurface(r2);
        this.mSurface = r2;
        this.mReleaseSurface = r3;
    }

    @Override // com.yy.mediaframework.gles.IWindowSurface
    public void recreate(Object r2) {
        if ((r2 instanceof EglCore) == false) goto L11;
        Surface r0 = this.mSurface;
        if (r0 == null) goto L9;
        this.mEglCore = (EglCore) r2;
        createWindowSurface(r0);
        return;
    L9:
        throw new RuntimeException("not yet implemented for SurfaceTexture");
    L11:
        throw new RuntimeException("newEglCore is not getInstance of EglCore");
    }

    @Override // com.yy.mediaframework.gles.IWindowSurface
    public void release() {
        releaseEglSurface();
        Surface r0 = this.mSurface;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mReleaseSurface == false) goto L7;
        r0.release();
    L7:
        this.mSurface = null;
    }
}
