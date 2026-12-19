package com.ycloud.toolbox.gles.render;

import android.opengl.GLES20;
import com.ycloud.toolbox.gles.shaders.GLProgramManager;
import com.ycloud.toolbox.gles.shaders.GLShaders;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class d extends b {
    private static final String k = null;

    static {
        k = g.class.getSimpleName();
    }

    public d() {
    }

    private void e() {
        if (this.a != null) goto L6;
        this.a = new GLProgramManager();
        this.b = true;
    L6:
        if (this.c != null) goto L9;
        this.c = this.a.c(GLProgramManager.ProgramType.FADE_BLEND_PROGRAM);
        this.f = false;
        return;
    }

    @Override // com.ycloud.toolbox.gles.render.b
    public void a() {
        super.a();
    }

    public void f(int r8, int r9, float r10, FloatBuffer r11, int r12, FloatBuffer r13, int r14) {
        e();
        if (this.c != null) goto L5;
        return;
    L5:
        GLES20.glClearColor(this.g, this.h, this.i, this.j);
        GLES20.glClear(16640);
        this.c.l();
        GLShaders.AttributeType r0 = GLShaders.AttributeType.ATTRIBUTE_POSITION;
        GLES20.glVertexAttribPointer(r0.getValue(), r12, 5126, false, 0, r11);
        GLES20.glEnableVertexAttribArray(r0.getValue());
        GLShaders.AttributeType r15 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE;
        GLES20.glVertexAttribPointer(r15.getValue(), r14, 5126, false, 0, r13);
        GLES20.glEnableVertexAttribArray(r15.getValue());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.e, r8);
        this.c.g("uInputImageTexture", 0);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(this.e, r9);
        this.c.g("uInputImageTexture2", 1);
        this.c.i("uTextureMatrix", 1, false, com.ycloud.toolbox.gles.utils.b.g);
        this.c.f("uTweenFactor", r10);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(r0.getValue());
        GLES20.glDisableVertexAttribArray(r15.getValue());
        GLES20.glBindTexture(this.e, 0);
        this.c.j();
    }
}
