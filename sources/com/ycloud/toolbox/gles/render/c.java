package com.ycloud.toolbox.gles.render;

import android.opengl.GLES20;
import com.ycloud.toolbox.gles.shaders.GLProgramManager;
import com.ycloud.toolbox.gles.shaders.GLShaders;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a {
    private static final String F = null;
    public float B;
    public float C;
    public float D;
    public float E;

    static {
        F = g.class.getSimpleName();
    }

    public c() {
        g();
    }

    private void n() {
        if (this.a != null) goto L6;
        this.a = new GLProgramManager();
        this.b = true;
    L6:
        if (this.c != null) goto L8;
    L9:
        int r0 = this.e;
        if (r0 != 3553) goto L14;
        GLProgramManager r1 = this.a;
        GLProgramManager.ProgramType r2 = GLProgramManager.ProgramType.CLIP_TEXTURE_FRAGMENT_PROGRAM;
    L12:
        this.c = r1.c(r2);
    L16:
        this.f = false;
        return;
    L14:
        if (r0 != 36197) goto L16;
        r1 = this.a;
        r2 = GLProgramManager.ProgramType.CLIP_TEXTURE_FRAGMENT_EXT_PROGRAM;
        goto L12
    L8:
        if (this.f == true) goto L9;
    }

    @Override // com.ycloud.toolbox.gles.render.b
    public void a() {
        super.a();
    }

    public void o(int r9, float[] r10, int r11, int r12, int r13, int r14) {
        p(r9, r10, r11, r12, r13, r14, true);
    }

    public void p(int r7, float[] r8, int r9, int r10, int r11, int r12, boolean r13) {
        n();
        if (this.c != null) goto L5;
        return;
    L5:
        f(r9, r10, r11, r12);
        e();
        GLES20.glViewport(this.s, this.t, this.u, this.v);
        if (r13 == false) goto L8;
        GLES20.glClearColor(this.g, this.h, this.i, this.j);
        GLES20.glClear(16640);
    L8:
        this.c.l();
        this.c.i("uModelViewProjMatrix", 1, false, this.n);
        this.c.i("uTextureMatrix", 1, false, r8);
        GLShaders.AttributeType r14 = GLShaders.AttributeType.ATTRIBUTE_POSITION;
        GLES20.glVertexAttribPointer(r14.getValue(), 2, 5126, false, 0, com.ycloud.toolbox.gles.utils.b.i);
        GLES20.glEnableVertexAttribArray(r14.getValue());
        GLShaders.AttributeType r15 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE;
        GLES20.glVertexAttribPointer(r15.getValue(), 2, 5126, false, 0, com.ycloud.toolbox.gles.utils.b.j);
        GLES20.glEnableVertexAttribArray(r15.getValue());
        this.c.f("uClipBottom", this.B);
        this.c.f("uClipLeft", this.D);
        this.c.f("uClipRight", this.E);
        this.c.f("uClipTop", this.C);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.e, r7);
        this.c.g("uInputImageTexture", 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(r14.getValue());
        GLES20.glDisableVertexAttribArray(r15.getValue());
        GLES20.glBindTexture(this.e, 0);
        this.c.j();
    }

    public void q(float r1, float r2, float r3, float r4) {
        this.B = r1;
        this.D = r3;
        this.C = r2;
        this.E = r4;
    }
}
