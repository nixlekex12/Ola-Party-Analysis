package com.ycloud.toolbox.gles.render;

import com.ycloud.toolbox.gles.shaders.GLProgramManager;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    protected GLProgramManager a;
    protected boolean b;
    protected com.ycloud.toolbox.gles.utils.g c;
    protected boolean d;
    protected int e;
    protected boolean f;
    protected float g;
    protected float h;
    protected float i;
    protected float j;

    static {
    }

    public b() {
        this.e = 3553;
    }

    protected void a() {
        if (this.b == false) goto L8;
        GLProgramManager r0 = this.a;
        if (r0 == null) goto L9;
        r0.b();
        this.a = null;
        return;
    L9:
        return;
    }

    public int b() {
        return this.e;
    }

    public void c(float r1, float r2, float r3, float r4) {
        this.g = r1;
        this.h = r2;
        this.i = r3;
        this.j = r4;
    }

    public void d(int r2) {
        if (this.e == r2) goto L6;
        this.e = r2;
        this.f = true;
        return;
    }
}
