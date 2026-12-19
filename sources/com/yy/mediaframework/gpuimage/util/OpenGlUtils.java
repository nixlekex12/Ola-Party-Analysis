package com.yy.mediaframework.gpuimage.util;

import android.graphics.Bitmap;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class OpenGlUtils {
    public OpenGlUtils() {
    }

    public static void checkGlError(String r3) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L6;
        YMFLog.error(null, "[Util    ]", "opengl util:" + (r3 + ": glError 0x" + Integer.toHexString(r0)));
        return;
    }

    public static int loadProgram(String r6, String r7) {
        int[] r0 = new int[1];
        int r8 = loadShader(r6, 35633);
        if (r8 != 0) goto L7;
        String r9 = "Load Program, Vertex Shader Failed";
    L5:
        YMFLog.error(null, "[Util    ]", r9);
        return 0;
    L7:
        int r10 = loadShader(r7, 35632);
        if (r10 != 0) goto L10;
        r9 = "Load Program, Fragment Shader Failed";
        goto L5
    L10:
        int r4 = GLES20.glCreateProgram();
        GLES20.glAttachShader(r4, r8);
        GLES20.glAttachShader(r4, r10);
        GLES20.glLinkProgram(r4);
        GLES20.glGetProgramiv(r4, 35714, r0, 0);
        if (r0[0] > 0) goto L13;
        r9 = "Load Program, Linking Failed";
        goto L5
    L13:
        GLES20.glDeleteShader(r8);
        GLES20.glDeleteShader(r10);
        return r4;
    }

    public static int loadShader(String r3, int r4) {
        int[] r0 = new int[1];
        int r5 = GLES20.glCreateShader(r4);
        GLES20.glShaderSource(r5, r3);
        GLES20.glCompileShader(r5);
        GLES20.glGetShaderiv(r5, 35713, r0, 0);
        if (r0[0] != 0) goto L6;
        YMFLog.error(null, "[Util    ]", "Load Shader Failed, information:" + GLES20.glGetShaderInfoLog(r5));
        return 0;
    L6:
        return r5;
    }

    public static int loadTexture(Bitmap r1, int r2) {
        return loadTexture(r1, r2, true);
    }

    public static int loadTexture(Bitmap r5, int r6, boolean r7) {
        int[] r1 = new int[1];
        if (r6 != (-1)) goto L5;
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, r5, 0);
    L6:
        if (r7 == false) goto L9;
        r5.recycle();
    L9:
        return r1[0];
    L5:
        GLES20.glBindTexture(3553, r6);
        GLUtils.texSubImage2D(3553, 0, 0, 0, r5);
        r1[0] = r6;
        goto L6
    }

    public static int loadTexture(IntBuffer r23, Camera.Size r24, int r25) {
        int[] r3 = new int[1];
        if (r25 != (-1)) goto L5;
        GLES20.glGenTextures(1, r3, 0);
        GLES20.glBindTexture(3553, r3[0]);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6408, r24.width, r24.height, 0, 6408, 5121, r23);
    L7:
        return r3[0];
    L5:
        GLES20.glBindTexture(3553, r25);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, r24.width, r24.height, 6408, 5121, r23);
        r3[0] = r25;
        goto L7
    }

    public static int loadTextureAsBitmap(IntBuffer r2, Camera.Size r3, int r4) {
        return loadTexture(Bitmap.createBitmap(r2.array(), r3.width, r3.height, Bitmap.Config.ARGB_8888), r4);
    }

    public static float rnd(float r2, float r3) {
        float r4 = r3 - r2;
        return r2 + (r4 * ((float) Math.random()));
    }
}
