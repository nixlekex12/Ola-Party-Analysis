package com.ycloud.toolbox.gles.render;

import android.opengl.GLES20;
import com.ycloud.toolbox.gles.shaders.GLProgramManager;
import com.ycloud.toolbox.gles.shaders.GLShaders;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class e extends a {
    private int B;
    private int C;
    private int D;
    private int E;
    private boolean F;
    private FloatBuffer G;
    private float[] H;

    static {
    }

    public e() {
        this.H = com.ycloud.toolbox.gles.utils.b.c;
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
        GLProgramManager.ProgramType r2 = GLProgramManager.ProgramType.MVP_TEXTURE_PROGRAM;
    L12:
        this.c = r1.c(r2);
    L16:
        this.f = false;
        return;
    L14:
        if (r0 != 36197) goto L16;
        r1 = this.a;
        r2 = GLProgramManager.ProgramType.MVP_TEXTURE_EXT_PROGRAM;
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
        if (this.c != null) goto L6;
        return;
    L6:
        if (this.F == false) goto L8;
        f(r11, r12, r11, r12);
    L9:
        e();
        GLES20.glViewport(this.s, this.t, this.u, this.v);
        if (r13 == false) goto L12;
        GLES20.glClearColor(this.g, this.h, this.i, this.j);
        GLES20.glClear(16640);
    L12:
        this.c.l();
        this.c.i("uModelViewProjMatrix", 1, false, this.n);
        this.c.i("uTextureMatrix", 1, false, r8);
        GLShaders.AttributeType r14 = GLShaders.AttributeType.ATTRIBUTE_POSITION;
        GLES20.glVertexAttribPointer(r14.getValue(), 2, 5126, false, 0, com.ycloud.toolbox.gles.utils.b.i);
        GLES20.glEnableVertexAttribArray(r14.getValue());
        if (this.F == false) goto L15;
        int r0 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE.getValue();
        int r1 = 2;
        int r2 = 5126;
        boolean r3 = false;
        int r4 = 0;
        FloatBuffer r5 = this.G;
    L16:
        GLES20.glVertexAttribPointer(r0, r1, r2, r3, r4, r5);
        GLShaders.AttributeType r15 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE;
        GLES20.glEnableVertexAttribArray(r15.getValue());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.e, r7);
        this.c.g("uInputImageTexture", 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(r14.getValue());
        GLES20.glDisableVertexAttribArray(r15.getValue());
        GLES20.glBindTexture(this.e, 0);
        this.c.j();
        return;
    L15:
        r0 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE.getValue();
        r1 = 2;
        r2 = 5126;
        r3 = false;
        r4 = 0;
        r5 = com.ycloud.toolbox.gles.utils.b.j;
        goto L16
    L8:
        f(r9, r10, r11, r12);
        goto L9
    }

    public void q(int r5, int r6, int r7, int r8, int r9, int r10) {
        if (this.B != r5) goto L12;
        if (this.C != r6) goto L12;
        if (this.D != r7) goto L12;
        if (this.E != r8) goto L12;
        return;
    L12:
        if (r5 != 0) goto L14;
        if (r6 != 0) goto L14;
    L15:
        this.B = r5;
        this.C = r6;
        this.D = r7;
        this.E = r8;
        float[] r1 = this.H;
        float r11 = r9;
        float r3 = r7 / r11;
        r1[0] = r3;
        int r12 = r10 - r8;
        float r13 = r10;
        float r14 = (r12 - r6) / r13;
        r1[1] = r14;
        float r15 = (r7 + r5) / r11;
        r1[2] = r15;
        r1[3] = r14;
        r1[4] = r3;
        float r16 = r12 / r13;
        r1[5] = r16;
        r1[6] = r15;
        r1[7] = r16;
        this.G = com.ycloud.toolbox.gles.utils.b.a(r1);
        return;
    L14:
        this.F = true;
        goto L15
    }
}
