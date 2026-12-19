package com.applovin.impl;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes.dex */
final class bi {
    private static final String[] j = null;
    private static final String[] k = null;
    private static final float[] l = null;
    private static final float[] m = null;
    private static final float[] n = null;
    private static final float[] o = null;
    private static final float[] p = null;
    private int a;
    private a b;
    private a c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    private static class a {
        private final int a;
        private final FloatBuffer b;
        private final FloatBuffer c;
        private final int d;

        public a(zh.b r2) {
            this.a = r2.a();
            this.b = z9.a(r2.c);
            this.c = z9.a(r2.d);
            int r3 = r2.b;
            if (r3 != 1) goto L5;
            int r4 = 5;
        L9:
            this.d = r4;
            return;
        L5:
            if (r3 == 2) goto L7;
            r4 = 4;
            goto L9
        L7:
            r4 = 6;
            goto L9
        }

        static /* synthetic */ FloatBuffer a(a r0) {
            return r0.b;
        }

        static /* synthetic */ FloatBuffer b(a r0) {
            return r0.c;
        }

        static /* synthetic */ int c(a r0) {
            return r0.d;
        }

        static /* synthetic */ int d(a r0) {
            return r0.a;
        }
    }

    static {
        j = new String[]{"uniform mat4 uMvpMatrix;", "uniform mat3 uTexMatrix;", "attribute vec4 aPosition;", "attribute vec2 aTexCoords;", "varying vec2 vTexCoords;", "void main() {", "  gl_Position = uMvpMatrix * aPosition;", "  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;", "}"};
        k = new String[]{"#extension GL_OES_EGL_image_external : require", "precision mediump float;", "uniform samplerExternalOES uTexture;", "varying vec2 vTexCoords;", "void main() {", "  gl_FragColor = texture2D(uTexture, vTexCoords);", "}"};
        l = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        m = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
        n = new float[]{1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
        o = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
        p = new float[]{0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};
    }

    bi() {
    }

    public static boolean a(zh r4) {
        zh.a r0 = r4.a;
        zh.a r5 = r4.b;
        if (r0.a() == 1) goto L5;
        return false;
    L5:
        if (r0.a(0).a == 0) goto L7;
        return false;
    L7:
        if (r5.a() == 1) goto L9;
        return false;
    L9:
        if (r5.a(0).a != 0) goto L15;
        return true;
    L15:
        return false;
    }

    void a() {
        int r0 = z9.a(j, k);
        this.d = r0;
        this.e = GLES20.glGetUniformLocation(r0, "uMvpMatrix");
        this.f = GLES20.glGetUniformLocation(this.d, "uTexMatrix");
        this.g = GLES20.glGetAttribLocation(this.d, "aPosition");
        this.h = GLES20.glGetAttribLocation(this.d, "aTexCoords");
        this.i = GLES20.glGetUniformLocation(this.d, "uTexture");
    }

    void a(int r19, float[] r20, boolean r21) {
        if (r21 == false) goto L5;
        a r1 = this.c;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        GLES20.glUseProgram(this.d);
        z9.a();
        GLES20.glEnableVertexAttribArray(this.g);
        GLES20.glEnableVertexAttribArray(this.h);
        z9.a();
        int r2 = this.a;
        if (r2 != 1) goto L14;
        if (r21 == false) goto L12;
        float[] r3 = n;
    L19:
        GLES20.glUniformMatrix3fv(this.f, 1, false, r3, 0);
        GLES20.glUniformMatrix4fv(this.e, 1, false, r20, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r19);
        GLES20.glUniform1i(this.i, 0);
        z9.a();
        GLES20.glVertexAttribPointer(this.g, 3, 5126, false, 12, a.a(r1));
        z9.a();
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 8, a.b(r1));
        z9.a();
        GLES20.glDrawArrays(a.c(r1), 0, a.d(r1));
        z9.a();
        GLES20.glDisableVertexAttribArray(this.g);
        GLES20.glDisableVertexAttribArray(this.h);
        return;
    L12:
        r3 = m;
        goto L19
    L14:
        if (r2 != 2) goto L18;
        if (r21 == false) goto L17;
        r3 = p;
        goto L19
    L17:
        r3 = o;
        goto L19
    L18:
        r3 = l;
        goto L19
    L5:
        r1 = this.b;
        goto L6
    }

    public void b(zh r4) {
        if (a(r4) == true) goto L5;
        return;
    L5:
        this.a = r4.c;
        a r0 = new a(r4.a.a(0));
        this.b = r0;
        if (r4.d == true) goto L9;
        r0 = new a(r4.b.a(0));
    L9:
        this.c = r0;
    }
}
