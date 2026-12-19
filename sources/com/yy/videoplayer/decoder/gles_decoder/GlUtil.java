package com.yy.videoplayer.decoder.gles_decoder;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes10.dex */
public class GlUtil {
    public static final float[] IDENTITY_MATRIX = null;

    static {
        float[] r0 = new float[16];
        IDENTITY_MATRIX = r0;
        Matrix.setIdentityM(r0, 0);
    }

    private GlUtil() {
    }

    public static void checkGlError(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 != 0) goto L5;
        return;
    L5:
        String r3 = r2 + ": glError 0x" + Integer.toHexString(r0);
        n.c(null, "[Util    ]", r3);
        throw new RuntimeException(r3);
    }

    public static int checkGlErrorNoException(String r3) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L5;
        n.c(null, "[Util    ]", r3 + ": glError 0x" + Integer.toHexString(r0));
    L5:
        return r0;
    }

    public static void checkLocation(int r2, String r3) {
        if (r2 < 0) goto L5;
        return;
    L5:
        throw new RuntimeException("Unable to locate '" + r3 + "' in program");
    }

    public static FloatBuffer createFloatBuffer(float[] r2) {
        ByteBuffer r0 = ByteBuffer.allocateDirect(r2.length * 4);
        r0.order(ByteOrder.nativeOrder());
        FloatBuffer r1 = r0.asFloatBuffer();
        r1.put(r2);
        r1.position(0);
        return r1;
    }

    public static int createImageTexture(ByteBuffer r11, int r12, int r13, int r14) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        int r0 = r1[0];
        checkGlError("glGenTextures");
        GLES20.glBindTexture(3553, r0);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        checkGlError("loadImageTexture");
        GLES20.glTexImage2D(3553, 0, r14, r12, r13, 0, r14, 5121, r11);
        checkGlError("loadImageTexture");
        return r0;
    }

    public static int createProgram(String r5, String r6) {
        int r7 = loadShader(35633, r5);
        if (r7 != 0) goto L5;
        return 0;
    L5:
        int r8 = loadShader(35632, r6);
        if (r8 != 0) goto L8;
        return 0;
    L8:
        int r1 = GLES20.glCreateProgram();
        checkGlError("glCreateProgram");
        if (r1 != 0) goto L11;
        n.c(null, "[Util    ]", "Could not create program");
    L11:
        GLES20.glAttachShader(r1, r7);
        checkGlError("glAttachShader");
        GLES20.glAttachShader(r1, r8);
        checkGlError("glAttachShader");
        GLES20.glLinkProgram(r1);
        int[] r9 = new int[1];
        GLES20.glGetProgramiv(r1, 35714, r9, 0);
        if (r9[0] == 1) goto L15;
        n.c(null, "[Util    ]", "Could not link program:" + GLES20.glGetProgramInfoLog(r1));
        GLES20.glDeleteProgram(r1);
        return 0;
    L15:
        return r1;
    }

    public static String getGpuVendor() {
        return GLES20.glGetString(7937);
    }

    public static int loadShader(int r3, String r4) {
        int r0 = GLES20.glCreateShader(r3);
        checkGlError("glCreateShader type:" + r3);
        GLES20.glShaderSource(r0, r4);
        GLES20.glCompileShader(r0);
        int[] r5 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r5, 0);
        if (r5[0] != 0) goto L6;
        n.c(null, "[Util    ]", "Could not compile shader " + r3 + ":");
        n.c(null, "[Util    ]", GLES20.glGetShaderInfoLog(r0));
        GLES20.glDeleteShader(r0);
        return 0;
    L6:
        return r0;
    }

    public static void logVersionInfo() {
        n.e(null, "[Util    ]", "vendor  :" + GLES20.glGetString(7936));
        n.e(null, "[Util    ]", "renderer:" + GLES20.glGetString(7937));
        n.e(null, "[Util    ]", "version :" + GLES20.glGetString(7938));
    }
}
