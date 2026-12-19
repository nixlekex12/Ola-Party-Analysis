package com.ycloud.toolbox.gles;

import com.ycloud.toolbox.gles.core.f;
import com.ycloud.toolbox.gles.core.g;

/* JADX INFO: loaded from: classes5.dex */
public class c implements a {
    private f a;
    private g b;

    static {
    }

    public c() {
        this(10, 10);
    }

    public c(int r2, int r3) {
        this.a = com.ycloud.toolbox.gles.core.b.a();
        c(r2, r3);
    }

    public c(Object r1, int r2) {
        this.a = com.ycloud.toolbox.gles.core.b.b(r1, r2);
        c(10, 10);
    }

    private void c(int r2, int r3) {
        g r0 = this.a.createSurfaceBase();
        this.b = r0;
        r0.createOffscreenSurface(r2, r3);
    }

    @Override // com.ycloud.toolbox.gles.a
    public f a() {
        return this.a;
    }

    public void b() {
        this.b.releaseEglSurface();
    }

    @Override // com.ycloud.toolbox.gles.a
    public void makeCurrent() {
        this.b.makeCurrent();
    }

    @Override // com.ycloud.toolbox.gles.a
    public void release() {
        b();
        this.a.release();
    }

    @Override // com.ycloud.toolbox.gles.a
    public void setPresentationTime(long r2) {
        this.b.setPresentationTime(r2);
    }

    @Override // com.ycloud.toolbox.gles.a
    public boolean swapBuffers() {
        return this.b.swapBuffers();
    }
}
