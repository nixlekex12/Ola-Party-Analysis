package com.yy.transvod.player.opengles;

import android.opengl.GLES20;
import com.yy.transvod.player.log.TLog;

/* JADX INFO: loaded from: classes10.dex */
public final class OpenGLUtils {
    private static final String TAG = "OpenGLUtils";
    public static boolean glSupport30;

    static {
    }

    public OpenGLUtils() {
    }

    public static void checkGlError(String r3) {
    L2:
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L5;
        TLog.error(TAG, String.format("%s failed. glError() = 0x%04x", new Object[]{r3, Integer.valueOf(r0)}));
        goto L2
    }

    public static int createBuffer() {
        int[] r1 = new int[1];
        GLES20.glGenBuffers(1, r1, 0);
        checkGlError("glGenBuffers()");
        return r1[0];
    }

    public static int createFramebuffer() {
        int[] r1 = new int[1];
        GLES20.glGenFramebuffers(1, r1, 0);
        checkGlError("glGenFramebuffers()");
        return r1[0];
    }

    public static int createProgram(String r4, String r5) {
        int[] r0 = new int[1];
        int r6 = loadShader(r4, 35633);
        if (r6 > 0) goto L6;
        checkGlError("loadShader(GL_VERTEX_SHADER)");
        return -1;
    L6:
        int r7 = loadShader(r5, 35632);
        if (r7 > 0) goto L10;
        checkGlError("loadShader(GL_FRAGMENT_SHADER)");
        safeDeleteShader(r6);
        return -1;
    L10:
        int r1 = GLES20.glCreateProgram();
        checkGlError("glCreateProgram()");
        GLES20.glAttachShader(r1, r6);
        GLES20.glAttachShader(r1, r7);
        GLES20.glLinkProgram(r1);
        GLES20.glGetProgramiv(r1, 35714, r0, 0);
        if (r0[0] > 0) goto L13;
        TLog.error(TAG, "glLinkProgram() failed.\n" + GLES20.glGetProgramInfoLog(r1));
        r1 = safeDeleteProgram(r1);
    L13:
        GLES20.glDeleteShader(r6);
        GLES20.glDeleteShader(r7);
        return r1;
    }

    public static int createRenderbuffer() {
        int[] r1 = new int[1];
        GLES20.glGenRenderbuffers(1, r1, 0);
        checkGlError("glGenRenderbuffers()");
        return r1[0];
    }

    public static int createTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        checkGlError("glGenTextures()");
        return r1[0];
    }

    public static int float2int(float r1) {
        return (int) (r1 + 0.5f);
    }

    public static float getThreePositionFloat(float r1) {
        return ((int) (r1 * 1000.0f)) / 1000.0f;
    }

    public static boolean glVersionGreaterThan(char r4, char r5) {
        String r0 = GLES20.glGetString(7938);
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = r0.indexOf(46);
        if (r2 == (-1)) goto L16;
        if (r2 <= 0) goto L16;
        int r3 = r0.charAt(r2 - 1) - r4;
        int r1 = r0.charAt(r2 + 1) - r5;
        if (r3 >= 0) goto L11;
        return false;
    L11:
        if (r3 != 0) goto L15;
        if (r1 <= 0) goto L17;
        return true;
    L17:
        return false;
    L15:
        return true;
    L16:
        return false;
    }

    public static boolean isGlSupport30() {
        return glSupport30;
    }

    private static int loadShader(String r3, int r4) {
        int[] r1 = new int[1];
        int r5 = GLES20.glCreateShader(r4);
        GLES20.glShaderSource(r5, r3);
        GLES20.glCompileShader(r5);
        GLES20.glGetShaderiv(r5, 35713, r1, 0);
        if (r1[0] == 1) goto L6;
        TLog.error(TAG, "glCompileShader() failed.\n" + GLES20.glGetShaderInfoLog(r5));
        return -1;
    L6:
        return r5;
    }

    public static int safeDeleteBuffer(int r3) {
        if (r3 <= 0) goto L6;
        GLES20.glDeleteBuffers(1, new int[]{r3}, 0);
        checkGlError("glDeleteBuffers()");
        return -1;
    L6:
        return -1;
    }

    public static int safeDeleteFrameBuffer(int r3) {
        if (r3 <= 0) goto L6;
        GLES20.glDeleteFramebuffers(1, new int[]{r3}, 0);
        checkGlError("glDeleteFramebuffers()");
        return -1;
    L6:
        return -1;
    }

    public static int safeDeleteProgram(int r0) {
        if (r0 <= 0) goto L6;
        GLES20.glDeleteProgram(r0);
        checkGlError("glDeleteProgram()");
        return -1;
    L6:
        return -1;
    }

    public static int safeDeleteRenderBuffer(int r3) {
        if (r3 <= 0) goto L6;
        GLES20.glDeleteRenderbuffers(1, new int[]{r3}, 0);
        checkGlError("glDeleteRenderbuffers()");
        return -1;
    L6:
        return -1;
    }

    public static int safeDeleteShader(int r0) {
        if (r0 <= 0) goto L6;
        GLES20.glDeleteShader(r0);
        checkGlError("glDeleteShader()");
        return -1;
    L6:
        return -1;
    }

    public static int safeDeleteTexture(int r3) {
        if (r3 <= 0) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);
        checkGlError("glDeleteTextures()");
        return -1;
    L6:
        return -1;
    }
}
