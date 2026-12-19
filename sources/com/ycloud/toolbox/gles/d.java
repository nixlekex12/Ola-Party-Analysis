package com.ycloud.toolbox.gles;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.ycloud.toolbox.gles.core.f;
import com.ycloud.toolbox.gles.core.g;

/* JADX INFO: loaded from: classes5.dex */
public class d implements b {
    private static final String d = "d";
    private f a;
    private g b;
    private Object c;

    static {
    }

    public d(Object r2) {
        this.c = r2;
        this.a = com.ycloud.toolbox.gles.core.b.a();
        e(r2);
    }

    public d(Object r1, f r2) {
        this.c = r1;
        this.a = r2;
        e(r1);
    }

    private void e(Object r2) {
        g r0 = this.a.createSurfaceBase();
        this.b = r0;
        r0.createWindowSurface(r2);
    }

    @Override // com.ycloud.toolbox.gles.b
    public void a() {
        this.b.a();
    }

    @Override // com.ycloud.toolbox.gles.b
    public void b(boolean r2) {
        this.b.releaseEglSurface();
        if (r2 == false) goto L15;
        Object r3 = this.c;
        if (r3 != null) goto L7;
        return;
    L7:
        if ((r3 instanceof SurfaceHolder) == false) goto L11;
        Surface r4 = ((SurfaceHolder) r3).getSurface();
    L9:
        r4.release();
    L13:
        this.c = null;
        return;
    L11:
        if ((r3 instanceof Surface) == false) goto L13;
        r4 = (Surface) r3;
        goto L9
    }

    @Override // com.ycloud.toolbox.gles.b
    public void c(boolean r1) {
        b(r1);
        this.a.release();
    }

    @Override // com.ycloud.toolbox.gles.b
    public void d(Object r2) {
        if (r2 == null) goto L4;
        this.b.releaseEglSurface();
        this.b.createWindowSurface(r2);
        this.b.makeCurrent();
        this.c = r2;
        return;
    L4:
        com.ycloud.toolbox.log.c.e(d, "newEglCore is not getInstance of EglCore");
    }

    @Override // com.ycloud.toolbox.gles.b
    public void makeCurrent() {
        this.b.makeCurrent();
    }

    @Override // com.ycloud.toolbox.gles.b
    public void setPresentationTime(long r2) {
        this.b.setPresentationTime(r2);
    }

    @Override // com.ycloud.toolbox.gles.b
    public boolean swapBuffers() {
        return this.b.swapBuffers();
    }
}
