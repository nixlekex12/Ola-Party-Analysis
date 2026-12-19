package com.ycloud.toolbox.gles.render;

import android.opengl.GLES20;
import com.ycloud.toolbox.gles.shaders.GLProgramManager;
import com.ycloud.toolbox.gles.shaders.GLShaders;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class g extends b {
    static {
    }

    public g() {
    }

    private void e() {
        if (this.a != null) goto L6;
        this.a = new GLProgramManager();
        this.b = true;
    L6:
        if (this.c != null) goto L8;
    L9:
        int r0 = this.e;
        if (r0 != 3553) goto L14;
        GLProgramManager r1 = this.a;
        GLProgramManager.ProgramType r2 = GLProgramManager.ProgramType.ORIGIN_TEXTURE_PROGRAM;
    L12:
        this.c = r1.c(r2);
    L16:
        this.f = false;
        return;
    L14:
        if (r0 != 36197) goto L16;
        r1 = this.a;
        r2 = GLProgramManager.ProgramType.ORIGIN_TEXTURE_EXT_PROGRAM;
        goto L12
    L8:
        if (this.f == true) goto L9;
    }

    @Override // com.ycloud.toolbox.gles.render.b
    public void a() {
        super.a();
    }

    public void f(int r10, FloatBuffer r11, int r12, FloatBuffer r13, int r14) {
        float[] r7 = com.ycloud.toolbox.gles.utils.b.g;
        h(r10, r11, r12, r13, r14, r7, r7, true);
    }

    public void g(int r10, FloatBuffer r11, int r12, FloatBuffer r13, int r14, float[] r15, float[] r16) {
        h(r10, r11, r12, r13, r14, r15, r16, true);
    }

    public void h(int r12, FloatBuffer r13, int r14, FloatBuffer r15, int r16, float[] r17, float[] r18, boolean r19) {
        e();
        if (this.c != null) goto L5;
        return;
    L5:
        if (r19 == false) goto L7;
        GLES20.glClearColor(this.g, this.h, this.i, this.j);
        GLES20.glClear(16640);
    L7:
        this.c.l();
        this.c.i("uModelViewProjMatrix", 1, false, r17);
        this.c.i("uTextureMatrix", 1, false, r18);
        GLShaders.AttributeType r1 = GLShaders.AttributeType.ATTRIBUTE_POSITION;
        GLES20.glVertexAttribPointer(r1.getValue(), r14, 5126, false, 0, r13);
        GLES20.glEnableVertexAttribArray(r1.getValue());
        GLShaders.AttributeType r2 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE;
        GLES20.glVertexAttribPointer(r2.getValue(), r16, 5126, false, 0, r15);
        GLES20.glEnableVertexAttribArray(r2.getValue());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.e, r12);
        this.c.g("uInputImageTexture", 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(r1.getValue());
        GLES20.glDisableVertexAttribArray(r2.getValue());
        GLES20.glBindTexture(this.e, 0);
        this.c.j();
    }
}
