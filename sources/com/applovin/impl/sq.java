package com.applovin.impl;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public final class sq extends GLSurfaceView implements uq {
    private final a a;

    private static final class a implements GLSurfaceView.Renderer {
        private static final float[] j = null;
        private static final float[] k = null;
        private static final float[] l = null;
        private static final String[] m = null;
        private static final FloatBuffer n = null;
        private final GLSurfaceView a;
        private final int[] b;
        private final int[] c;
        private final int[] d;
        private final int[] e;
        private final AtomicReference f;
        private final FloatBuffer[] g;
        private int h;
        private int i;

        static {
            j = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
            k = new float[]{1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
            l = new float[]{1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
            m = new String[]{"y_tex", "u_tex", "v_tex"};
            n = z9.a(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
        }

        public a(GLSurfaceView r5) {
            this.a = r5;
            this.b = new int[3];
            this.c = new int[3];
            this.d = new int[3];
            this.e = new int[3];
            this.f = new AtomicReference();
            this.g = new FloatBuffer[3];
            int r0 = 0;
        L3:
            if (r0 >= 3) goto L5;
            int[] r1 = this.d;
            this.e[r0] = -1;
            r1[r0] = -1;
            r0 = r0 + 1;
            goto L3
        }

        private void a() {
            int r2 = 0;
            GLES20.glGenTextures(3, this.b, 0);
        L3:
            if (r2 >= 3) goto L5;
            GLES20.glUniform1i(GLES20.glGetUniformLocation(this.h, m[r2]), r2);
            GLES20.glActiveTexture(33984 + r2);
            GLES20.glBindTexture(3553, this.b[r2]);
            GLES20.glTexParameterf(3553, 10241, 9729.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            r2 = r2 + 1;
            goto L3
        L5:
            z9.a();
        }

        public void a(tq r2) {
            b8.a(this.f.getAndSet(r2));
            this.a.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 r2) {
            b8.a(this.f.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 r1, int r2, int r3) {
            GLES20.glViewport(0, 0, r2, r3);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 r7, EGLConfig r8) {
            int r9 = z9.a("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.h = r9;
            GLES20.glUseProgram(r9);
            int r0 = GLES20.glGetAttribLocation(this.h, "in_pos");
            GLES20.glEnableVertexAttribArray(r0);
            GLES20.glVertexAttribPointer(r0, 2, 5126, false, 0, n);
            this.c[0] = GLES20.glGetAttribLocation(this.h, "in_tc_y");
            GLES20.glEnableVertexAttribArray(this.c[0]);
            this.c[1] = GLES20.glGetAttribLocation(this.h, "in_tc_u");
            GLES20.glEnableVertexAttribArray(this.c[1]);
            this.c[2] = GLES20.glGetAttribLocation(this.h, "in_tc_v");
            GLES20.glEnableVertexAttribArray(this.c[2]);
            z9.a();
            this.i = GLES20.glGetUniformLocation(this.h, "mColorConversion");
            z9.a();
            a();
            z9.a();
        }
    }

    public sq(Context r2) {
        this(r2, null);
    }

    public sq(Context r1, AttributeSet r2) {
        super(r1, r2);
        a r3 = new a(this);
        this.a = r3;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(r3);
        setRenderMode(0);
    }

    @Deprecated
    public uq getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(tq r2) {
        this.a.a(r2);
    }
}
