package com.ycloud.toolbox.gles.render;

import android.opengl.GLES20;
import com.ycloud.toolbox.gles.shaders.GLProgramManager;
import com.ycloud.toolbox.gles.shaders.GLShaders;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class h extends a {
    private static final String N = "h";
    private com.ycloud.toolbox.gles.utils.h[] B;
    private int C;
    private FloatBuffer D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float[] f869J;
    private ByteBuffer[] K;
    private boolean L;
    private boolean M;

    static {
    }

    public h() {
        this.B = new com.ycloud.toolbox.gles.utils.h[3];
        this.C = -1;
        this.f869J = new float[9];
        FloatBuffer r0 = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.D = r0;
        r0.put(com.ycloud.toolbox.gles.utils.b.e).rewind();
        g();
    }

    private void p() {
        int[] r1 = new int[1];
        GLES20.glGenBuffers(1, r1, 0);
        int r0 = r1[0];
        this.C = r0;
        GLES20.glBindBuffer(34962, r0);
        GLES20.glBufferData(34962, 64, this.D, 35044);
        com.ycloud.toolbox.gles.utils.d.a("glBufferData()");
        GLES20.glBindBuffer(34962, 0);
    }

    private void q() {
        int[] r0 = {33984, 33985, 33986};
        int r1 = 0;
    L4:
        if (r1 >= this.B.length) goto L6;
        GLES20.glActiveTexture(r0[r1]);
        this.B[r1] = new com.ycloud.toolbox.gles.utils.h();
        r1 = r1 + 1;
        goto L4
    }

    private void r() {
        int r0 = this.C;
        if (r0 == (-1)) goto L6;
        GLES20.glDeleteBuffers(1, new int[]{r0}, 0);
        this.C = -1;
        return;
    }

    private void s() {
        int r0 = 0;
    L3:
        com.ycloud.toolbox.gles.utils.h[] r1 = this.B;
        if (r0 >= r1.length) goto L9;
        com.ycloud.toolbox.gles.utils.h r2 = r1[r0];
        if (r2 == null) goto L8;
        r2.d();
    L8:
        this.B[r0] = null;
        r0 = r0 + 1;
        goto L3
    }

    private void t() {
        if (this.L == false) goto L6;
        return;
    L6:
        if (this.a != null) goto L9;
        this.a = new GLProgramManager();
        this.b = true;
    L9:
        if (this.c != null) goto L14;
        com.ycloud.toolbox.gles.utils.g r0 = this.a.c(GLProgramManager.ProgramType.YUV_PROGRAM);
        this.c = r0;
        if (r0 != null) goto L14;
        com.ycloud.toolbox.log.c.e(N, "I420 program init failed");
        return;
    L14:
        q();
        p();
        this.L = true;
    }

    private void u(float[] r7) {
        com.ycloud.toolbox.log.c.l(N, String.format("[GLYuvToRgbRenderer] frameSize:%dx%d, planeSize:%dx%d,\nVertex =\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n%.6f, %.6f, %.6f, %.6f\n", new Object[]{Integer.valueOf(this.E), Integer.valueOf(this.F), Integer.valueOf(this.G), Integer.valueOf(this.H), Float.valueOf(r7[0]), Float.valueOf(r7[1]), Float.valueOf(r7[2]), Float.valueOf(r7[3]), Float.valueOf(r7[4]), Float.valueOf(r7[5]), Float.valueOf(r7[6]), Float.valueOf(r7[7]), Float.valueOf(r7[8]), Float.valueOf(r7[9]), Float.valueOf(r7[10]), Float.valueOf(r7[11]), Float.valueOf(r7[12]), Float.valueOf(r7[13]), Float.valueOf(r7[14]), Float.valueOf(r7[15])}));
    }

    private void v(int r12, int r13, ByteBuffer r14, int r15, String r16, int r17, int r18) {
        GLES20.glActiveTexture(r15);
        GLES20.glBindTexture(3553, r18);
        if (this.M == true) goto L5;
        GLES20.glTexSubImage2D(3553, 0, 0, 0, r12, r13, 6409, 5121, r14);
    L10:
        this.c.g(r16, r17);
        return;
    L5:
        if ((r12 & 3) == 0) goto L7;
        int r1 = 1;
    L8:
        GLES20.glPixelStorei(3317, r1);
        GLES20.glTexImage2D(3553, 0, 6409, r12, r13, 0, 6409, 5121, r14);
        goto L10
    L7:
        r1 = 4;
        goto L8
    }

    private void y(int r15, int r16, ByteBuffer r17) {
        int r1 = r15 * r16;
        int r2 = r1 >> 2;
    L10:
        e = move-exception;
        com.ycloud.toolbox.log.c.l(N, "setupTextureData error:" + e.getMessage());
        return;
    L4:
        if (r17.limit() < ((r1 * 3) / 2)) goto L15;
        int r3 = r17.position() + r1;     // Catch: Exception -> L10
        r17.limit(r3);     // Catch: Exception -> L10
        if (this.K != null) goto L8;
        ByteBuffer[] r4 = new ByteBuffer[3];     // Catch: Exception -> L10
        this.K = r4;     // Catch: Exception -> L10
        r4[0] = ByteBuffer.allocateDirect(r1).order(ByteOrder.nativeOrder());     // Catch: Exception -> L10
        this.K[1] = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());     // Catch: Exception -> L10
        this.K[2] = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());     // Catch: Exception -> L10
    L8:
        this.K[0].clear();     // Catch: Exception -> L10
        this.K[0].put(r17).rewind();     // Catch: Exception -> L10
        int r5 = r3 + r2;     // Catch: Exception -> L10
        r17.limit(r5);     // Catch: Exception -> L10
        this.K[1].clear();     // Catch: Exception -> L10
        this.K[1].put(r17).rewind();     // Catch: Exception -> L10
        r17.limit(r5 + r2);     // Catch: Exception -> L10
        this.K[2].clear();     // Catch: Exception -> L10
        this.K[2].put(r17).rewind();     // Catch: Exception -> L10
        v(r15, r16, this.K[0], 33984, "uInputTextureY", 0, this.B[0].f());     // Catch: Exception -> L10
        int r0 = r15 >> 1;     // Catch: Exception -> L10
        int r13 = r16 >> 1;     // Catch: Exception -> L10
        v(r0, r13, this.K[1], 33985, "uInputTextureU", 1, this.B[1].f());     // Catch: Exception -> L10
        v(r0, r13, this.K[2], 33986, "uInputTextureV", 2, this.B[2].f());     // Catch: Exception -> L10
        this.M = false;     // Catch: Exception -> L10
        return;
    }

    private void z() {
        float[] r0 = com.ycloud.toolbox.gles.utils.b.f;
        float[] r1 = new float[r0.length];
        this.D.put(r0).rewind();
        n(r1);
        o(r1);
        this.D.put(r1).rewind();
        GLES20.glBindBuffer(34962, this.C);
        GLES20.glBufferData(34962, 64, this.D, 35044);
        com.ycloud.toolbox.gles.utils.d.a("glBufferData()");
        GLES20.glBindBuffer(34962, 0);
        u(r1);
    }

    @Override // com.ycloud.toolbox.gles.render.b
    public void a() {
        super.a();
        r();
        s();
    }

    public void n(float[] r9) {
        float r0 = this.E / this.G;
        float r1 = this.F / this.H;
        float r2 = ((float) Math.floor(((double) r0) * 100.0d)) / 100.0f;
        float r3 = ((float) Math.floor(((double) r1) * 100.0d)) / 100.0f;
        r9[2] = 0.0f;
        r9[3] = 0.0f;
        r9[6] = r2;
        r9[7] = 0.0f;
        r9[10] = 0.0f;
        r9[11] = r3;
        r9[14] = r2;
        r9[15] = r3;
    }

    public void o(float[] r4) {
        r4[0] = -0.5f;
        r4[1] = -0.5f;
        r4[4] = 0.5f;
        r4[5] = -0.5f;
        r4[8] = -0.5f;
        r4[9] = 0.5f;
        r4[12] = 0.5f;
        r4[13] = 0.5f;
    }

    public void w(int r8, int r9, int r10, int r11, ByteBuffer r12) {
        t();
        if (r10 != 0) goto L5;
        r10 = r8;
    L5:
        if (r11 != 0) goto L8;
        r11 = r9;
    L8:
        if (r8 == this.E) goto L10;
    L15:
        this.E = r8;
        this.F = r9;
        this.G = r10;
        this.H = r11;
        com.ycloud.toolbox.log.c.j(this, " GLYuvToRgbRenderer mWidth:" + this.E + ", mHeight:" + this.F + ", mPlanWidth:" + this.G + ", mPlanHeight:" + this.H);
        z();
        this.M = true;
    L16:
        f(this.G, this.H, this.E, this.F);
        e();
        GLES20.glClearColor(this.g, this.h, this.i, this.j);
        GLES20.glClear(16640);
        this.c.l();
        this.c.i("uModelViewProjMatrix", 1, false, this.n);
        this.c.g("uIsFullRange", this.I);
        this.c.h("uColorConversionMatrix", 1, false, this.f869J);
        com.ycloud.toolbox.gles.utils.d.a("setUniformMatrix3fv()");
        GLES20.glBindBuffer(34962, this.C);
        GLShaders.AttributeType r13 = GLShaders.AttributeType.ATTRIBUTE_POSITION;
        GLES20.glVertexAttribPointer(r13.getValue(), 2, 5126, false, 16, 0);
        GLES20.glEnableVertexAttribArray(r13.getValue());
        com.ycloud.toolbox.gles.utils.d.a("glEnableVertexAttribArray()");
        GLShaders.AttributeType r0 = GLShaders.AttributeType.ATTRIBUTE_TEXTURECOORDINATE;
        GLES20.glVertexAttribPointer(r0.getValue(), 2, 5126, false, 16, 8);
        GLES20.glEnableVertexAttribArray(r0.getValue());
        com.ycloud.toolbox.gles.utils.d.a("glEnableVertexAttribArray()");
        y(this.G, this.H, r12);
        com.ycloud.toolbox.gles.utils.d.a("setupTextureData()");
        GLES20.glDrawArrays(5, 0, 4);
        com.ycloud.toolbox.gles.utils.d.a("glDrawArrays()");
        GLES20.glDisableVertexAttribArray(r13.getValue());
        GLES20.glDisableVertexAttribArray(r0.getValue());
        GLES20.glBindBuffer(34962, 0);
        this.c.j();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, 0);
        GLES20.glActiveTexture(33986);
        GLES20.glBindTexture(3553, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, 0);
        return;
    L10:
        if (r9 != this.F) goto L15;
        if (r10 != this.G) goto L15;
        if (r11 == this.H) goto L16;
        goto L15
    }

    public void x(int r1, float[] r2) {
        this.I = r1;
        this.f869J = r2;
    }
}
