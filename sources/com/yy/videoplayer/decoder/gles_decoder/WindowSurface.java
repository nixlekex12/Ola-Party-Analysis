package com.yy.videoplayer.decoder.gles_decoder;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes10.dex */
public class WindowSurface extends EglSurfaceBase {
    private boolean mReleaseSurface;
    private Surface mSurface;

    public WindowSurface(EglCore r1, SurfaceTexture r2) {
        super(r1);
        createWindowSurface(r2);
    }

    public WindowSurface(EglCore r1, Surface r2, boolean r3) {
        super(r1);
        createWindowSurface(r2);
        this.mSurface = r2;
        this.mReleaseSurface = r3;
    }

    public void recreate(EglCore r2) {
        Surface r0 = this.mSurface;
        if (r0 == null) goto L7;
        this.mEglCore = r2;
        createWindowSurface(r0);
        return;
    L7:
        throw new RuntimeException("not yet implemented for SurfaceTexture");
    }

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
