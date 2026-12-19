package org.twebrtc;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class GlShader {
    public int program;

    public GlShader(String r6, String r7) {
        int r8 = compileShader(35633, r6);
        int r9 = compileShader(35632, r7);
        int r0 = GLES20.glCreateProgram();
        this.program = r0;
        if (r0 == 0) goto L10;
        GLES20.glAttachShader(r0, r8);
        GLES20.glAttachShader(this.program, r9);
        GLES20.glLinkProgram(this.program);
        int[] r1 = {0};
        GLES20.glGetProgramiv(this.program, 35714, r1, 0);
        if (r1[0] != 1) goto L8;
        GLES20.glDeleteShader(r8);
        GLES20.glDeleteShader(r9);
        GlUtil.checkNoGLES2Error("Creating GlShader");
        return;
    L8:
        StringBuilder r10 = com.android.tools.r8.a.a("Could not link program: ");
        r10.append(GLES20.glGetProgramInfoLog(this.program));
        Logging.e("GlShader", r10.toString());
        throw new RuntimeException(GLES20.glGetProgramInfoLog(this.program));
    L10:
        StringBuilder r11 = com.android.tools.r8.a.a("glCreateProgram() failed. GLES20 error: ");
        r11.append(GLES20.glGetError());
        throw new RuntimeException(r11.toString());
    }

    public static int compileShader(int r4, String r5) {
        int r6 = GLES20.glCreateShader(r4);
        if (r6 == 0) goto L10;
        GLES20.glShaderSource(r6, r5);
        GLES20.glCompileShader(r6);
        int[] r1 = {0};
        GLES20.glGetShaderiv(r6, 35713, r1, 0);
        if (r1[0] != 1) goto L8;
        GlUtil.checkNoGLES2Error("compileShader");
        return r6;
    L8:
        StringBuilder r0 = com.android.tools.r8.a.a("Compile error ");
        r0.append(GLES20.glGetShaderInfoLog(r6));
        r0.append(" in shader:\n");
        r0.append(r5);
        Logging.e("GlShader", r0.toString());
        throw new RuntimeException(GLES20.glGetShaderInfoLog(r6));
    L10:
        StringBuilder r7 = com.android.tools.r8.a.a("glCreateShader() failed. GLES20 error: ");
        r7.append(GLES20.glGetError());
        throw new RuntimeException(r7.toString());
    }

    public int getAttribLocation(String r4) {
        int r0 = this.program;
        if (r0 == (-1)) goto L10;
        int r1 = GLES20.glGetAttribLocation(r0, r4);
        if (r1 < 0) goto L8;
        return r1;
    L8:
        throw new RuntimeException("Could not locate '" + r4 + "' in program");
    L10:
        throw new RuntimeException("The program has been released");
    }

    public int getUniformLocation(String r4) {
        int r0 = this.program;
        if (r0 == (-1)) goto L10;
        int r1 = GLES20.glGetUniformLocation(r0, r4);
        if (r1 < 0) goto L8;
        return r1;
    L8:
        throw new RuntimeException("Could not locate uniform '" + r4 + "' in program");
    L10:
        throw new RuntimeException("The program has been released");
    }

    public void release() {
        Logging.d("GlShader", "Deleting shader.");
        int r0 = this.program;
        if (r0 == (-1)) goto L6;
        GLES20.glDeleteProgram(r0);
        this.program = -1;
        return;
    }

    public void setVertexAttribArray(String r9, int r10, int r11, FloatBuffer r12) {
        if (this.program == (-1)) goto L7;
        int r2 = getAttribLocation(r9);
        GLES20.glEnableVertexAttribArray(r2);
        GLES20.glVertexAttribPointer(r2, r10, 5126, false, r11, r12);
        GlUtil.checkNoGLES2Error("setVertexAttribArray");
        return;
    L7:
        throw new RuntimeException("The program has been released");
    }

    public void setVertexAttribArray(String r2, int r3, FloatBuffer r4) {
        setVertexAttribArray(r2, r3, 0, r4);
    }

    public void useProgram() {
        if (this.program == (-1)) goto L14;
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        GLES20.glUseProgram(this.program);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        GlUtil.checkNoGLES2Error("glUseProgram");
        return;
    L10:
        th = move-exception;
        throw th;
    L14:
        throw new RuntimeException("The program has been released");
    }
}
