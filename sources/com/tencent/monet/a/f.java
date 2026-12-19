package com.tencent.monet.a;

import android.opengl.GLES20;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static final float[] i = null;
    private static final float[] j = null;
    private int a;
    private FloatBuffer b;
    private FloatBuffer c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int[] h;

    static {
        i = new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
        j = new float[]{-1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
    }

    public f() {
        this.d = 35678;
        this.h = null;
        com.tencent.monet.e.b.f("MonetGLES20Renderer", "create MonetGLES20Render!");
    }

    public synchronized void a() {
        monitor-enter(this);
        com.tencent.monet.e.b.f("MonetGLES20Renderer", "destroy");     // Catch: Throwable -> L8
        int r0 = this.a;     // Catch: Throwable -> L8
        if (r0 <= 0) goto L6;
        GLES20.glDeleteProgram(r0);     // Catch: Throwable -> L8
        this.a = 0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void b(int r3, int r4, int r5) {
        monitor-enter(this);
        c(r3, new p(r4, r5, 0));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void c(int r3, @NonNull p r4) {
        monitor-enter(this);
        e(r3, r4, this.c, this.b);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void d(int r2, @NonNull p r3, @NonNull FloatBuffer r4) {
        monitor-enter(this);
        e(r2, r3, this.c, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void e(int r10, @NonNull p r11, @NonNull FloatBuffer r12, @NonNull FloatBuffer r13) {
        monitor-enter(this);
        int r0 = this.a;     // Catch: Throwable -> L10
        if (r0 == 0) goto L8;
        GLES20.glUseProgram(r0);     // Catch: Throwable -> L10
        GLES20.glBindFramebuffer(36160, r11.b());     // Catch: Throwable -> L10
        GLES20.glViewport(0, 0, r11.c(), r11.a());     // Catch: Throwable -> L10
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);     // Catch: Throwable -> L10
        GLES20.glClear(16640);     // Catch: Throwable -> L10
        GLES20.glActiveTexture(33984);     // Catch: Throwable -> L10
        GLES20.glBindTexture(h.d(this.d), r10);     // Catch: Throwable -> L10
        GLES20.glUniform1i(this.e, 0);     // Catch: Throwable -> L10
        GLES20.glEnableVertexAttribArray(this.g);     // Catch: Throwable -> L10
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 0, r12);     // Catch: Throwable -> L10
        GLES20.glEnableVertexAttribArray(this.f);     // Catch: Throwable -> L10
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 0, r13);     // Catch: Throwable -> L10
        GLES20.glDrawArrays(5, 0, 4);     // Catch: Throwable -> L10
        GLES20.glDisableVertexAttribArray(this.g);     // Catch: Throwable -> L10
        GLES20.glDisableVertexAttribArray(this.f);     // Catch: Throwable -> L10
        GLES20.glBindFramebuffer(36160, 0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        com.tencent.monet.e.b.g("MonetGLES20Renderer", "renderWithVertexBufferAndTextureBuffer, no init shader.");     // Catch: Throwable -> L10
        throw new IllegalStateException("no init shader.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void f(@NonNull q r5) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.a == 0) goto L8;
        com.tencent.monet.e.b.f("MonetGLES20Renderer", "initWithShader has init!");     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        com.tencent.monet.e.b.f("MonetGLES20Renderer", "initWithShader");     // Catch: Throwable -> L15
        int r0 = g.b(r5.l(), r5.b());     // Catch: Throwable -> L15
        this.a = r0;     // Catch: Throwable -> L15
        if (r0 == 0) goto L13;
        GLES20.glUseProgram(r0);     // Catch: Throwable -> L15
        this.e = GLES20.glGetUniformLocation(this.a, r5.h());     // Catch: Throwable -> L15
        this.f = GLES20.glGetAttribLocation(this.a, r5.f());     // Catch: Throwable -> L15
        this.g = GLES20.glGetAttribLocation(this.a, r5.j());     // Catch: Throwable -> L15
        float[] r1 = j;     // Catch: Throwable -> L15
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1.length * 4);     // Catch: Throwable -> L15
        r2.order(ByteOrder.nativeOrder());     // Catch: Throwable -> L15
        FloatBuffer r3 = r2.asFloatBuffer();     // Catch: Throwable -> L15
        this.c = r3;     // Catch: Throwable -> L15
        r3.put(r1);     // Catch: Throwable -> L15
        this.c.position(0);     // Catch: Throwable -> L15
        float[] r4 = i;     // Catch: Throwable -> L15
        ByteBuffer r6 = ByteBuffer.allocateDirect(r4.length * 4);     // Catch: Throwable -> L15
        r6.order(ByteOrder.nativeOrder());     // Catch: Throwable -> L15
        FloatBuffer r7 = r6.asFloatBuffer();     // Catch: Throwable -> L15
        this.b = r7;     // Catch: Throwable -> L15
        r7.put(r4);     // Catch: Throwable -> L15
        this.b.position(0);     // Catch: Throwable -> L15
        this.d = r5.d();     // Catch: Throwable -> L15
        com.tencent.monet.e.b.f("MonetGLES20Renderer", "initWithShader success, program = " + this.a);     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L13:
        com.tencent.monet.e.b.c("MonetGLES20Renderer", "program create error!");     // Catch: Throwable -> L15
        throw new IllegalStateException("gl program failed!");     // Catch: Throwable -> L15
    }
}
