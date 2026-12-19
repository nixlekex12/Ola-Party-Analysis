package com.yy.mediaframework.gles;

import android.annotation.TargetApi;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class GlUtil {
    public static final float[] IDENTITY_MATRIX = null;

    static {
        float[] r0 = new float[16];
        IDENTITY_MATRIX = r0;
        Matrix.setIdentityM(r0, 0);
    }

    private GlUtil() {
    }

    private static float addDistance(float r1, float r2) {
        if (r1 != 0.0f) goto L6;
        return r2;
    L6:
        return 1.0f - r2;
    }

    public static FloatBuffer adjustDualCameraSlaveTexture(YYMediaSample r4, int r5, int r6) {
        int r0 = 16;
        int r1 = 9;
        if (r5 < r6) goto L9;
        if (r5 <= r6) goto L7;
        r0 = 9;
        r1 = 16;
        goto L9
    L7:
        r0 = 0;
        r1 = 0;
    L9:
        if ((r5 * r0) == (r6 * r1)) goto L15;
        FloatBuffer r7 = adjustSlaveTexture(r1, r0, r5, r6);
        if (r4.mOrientation == 1) goto L13;
        return r7;
    L13:
        if (r4.mOrginalCameraFacing != r4.mCameraFacing) goto L19;
        return r7;
    L19:
        return setFlipY(r7);
    L15:
        return null;
    }

    public static FloatBuffer adjustSlaveTexture(int r5, int r6, int r7, int r8) {
        if (r7 == 0) goto L34;
        if (r8 == 0) goto L34;
        if (r5 == 0) goto L34;
        if (r6 == 0) goto L34;
        float r0 = (r7 * 1.0f) / r8;
        float r9 = (r5 * 1.0f) / r6;
        float r4 = 0.0f;
        if (r7 != 720) goto L14;
        if (r8 != 1280) goto L14;
        if (r0 >= r9) goto L31;
        float r10 = 1.0f - (r0 / r9);
    L13:
        float r11 = r10 * 0.5f;
    L32:
        float r12 = 1.0f - r4;
        float r1 = 1.0f - r11;
        return createFloatBuffer(new float[]{r4, r11, r12, r11, r4, r1, r12, r1});
    L31:
        r11 = 0.0f;
    L14:
        if (r7 != 1280) goto L21;
        if (r8 != 720) goto L21;
        if (r0 <= r9) goto L31;
        float r13 = 1.0f - (r9 / r0);
    L19:
        r4 = r13 * 0.5f;
    L21:
        if (r7 != 480) goto L26;
        if (r8 != 640) goto L26;
        if (r0 <= r9) goto L31;
        r13 = 1.0f - r0;
    L26:
        if (r7 != 640) goto L31;
        if (r8 != 480) goto L31;
        if (r0 >= r9) goto L31;
        r10 = 1.0f - (1.0f / r0);
    L34:
        YMFLog.warn(null, "[Util    ]", "invalid size, return default texture coordinations");
        return null;
    }

    public static FloatBuffer adjustTexture(FloatBuffer r2, float r3, float r4, float r5, float r6) {
        float r0 = Math.max(r5 / r3, r6 / r4);
        float r7 = (1.0f - (1.0f / (Math.round(r3 * r0) / r5))) / 2.0f;
        float r8 = (1.0f - (1.0f / (Math.round(r4 * r0) / r6))) / 2.0f;
        float[] r9 = {addDistance(r2.get(0), r7), addDistance(r2.get(1), r8), addDistance(r2.get(2), r7), addDistance(r2.get(3), r8), addDistance(r2.get(4), r7), addDistance(r2.get(5), r8), addDistance(r2.get(6), r7), addDistance(r2.get(7), r8)};
        YMFLog.info(null, "[Util    ]", "adjustTexture, textureCords:" + Arrays.toString(r9));
        return createFloatBuffer(r9);
    }

    public static FloatBuffer adjustTextureArea(RectF r12, int r13, int r14, boolean r15) {
        float r1 = r14;
        float r0 = r12.top / r1;
        float r2 = r12.bottom / r1;
        float r3 = r13;
        float r4 = r12.left / r3;
        float r16 = r12.right / r3;
        YMFLog.info(null, "[Util    ]", "screenWidth:" + r13 + ", screenHeight:" + r14);
        if (r15 == false) goto L5;
        float[] r17 = {r4, r0, r16, r0, r4, r2, r16, r2};
    L6:
        YMFLog.info(null, "[Util    ]", "adjustTextureArea textureCords:" + Arrays.toString(r17));
        return createFloatBuffer(r17);
    L5:
        r17 = new float[]{r4, r2, r16, r2, r4, r0, r16, r0};
        goto L6
    }

    public static void checkGlError(String r2) {
        int r0 = GLES20.glGetError();
        if (r0 == 0) goto L6;
        YMFLog.error(null, "[Util    ]", r2 + ": glError 0x" + Integer.toHexString(r0));
        return;
    }

    public static void checkLocation(int r2, String r3) {
        if (r2 < 0) goto L5;
        return;
    L5:
        throw new RuntimeException("Unable to locate '" + r3 + "' in program");
    }

    public static FloatBuffer clip(FloatBuffer r6, int r7, int r8, int r9, int r10, int r11) {
        if (r6 != null) goto L5;
        YMFLog.error("GlUtil", "[Render  ]", "vertexSrcCoordinate null");
        return null;
    L5:
        float[] r1 = new float[8];
        float r12 = r7 / r8;
        float r13 = r9 / r10;
        r6.get(r1, 0, 8);
        if (r11 == 1) goto L8;
        if (r11 == 0) goto L13;
    L17:
        return createFloatBuffer(r1);
    L13:
        if (r12 >= r13) goto L15;
        float r14 = r12 / r13;
        r1[0] = r1[0] * r14;
        r1[2] = r1[2] * r14;
        r1[4] = r1[4] * r14;
        r1[6] = r1[6] * r14;
        goto L17
    L15:
        float r15 = r13 / r12;
        r1[1] = r1[1] * r15;
        r1[3] = r1[3] * r15;
        r1[5] = r1[5] * r15;
        r1[7] = r1[7] * r15;
        goto L17
    L8:
        if (r12 >= r13) goto L10;
        float r16 = r13 / r12;
        r1[1] = r1[1] * r16;
        r1[3] = r1[3] * r16;
        r1[5] = r1[5] * r16;
        r1[7] = r1[7] * r16;
        goto L17
    L10:
        float r17 = r12 / r13;
        r1[0] = r1[0] * r17;
        r1[2] = r1[2] * r17;
        r1[4] = r1[4] * r17;
        r1[6] = r1[6] * r17;
        goto L17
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

    public static int createOESTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(36197, r1[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return r1[0];
    }

    public static int createProgram(String r7, String r8) {
        int r9 = loadShader(35633, r7);
        int r0 = 0;
        if (r9 != 0) goto L5;
        return 0;
    L5:
        int r10 = loadShader(35632, r8);
        if (r10 != 0) goto L8;
        return 0;
    L8:
        int r1 = GLES20.glCreateProgram();
        checkGlError("glCreateProgram");
        if (r1 != 0) goto L11;
        YMFLog.error(null, "[Util    ]", "Could not create program");
    L11:
        GLES20.glAttachShader(r1, r9);
        checkGlError("glAttachShader");
        GLES20.glAttachShader(r1, r10);
        checkGlError("glAttachShader");
        GLES20.glLinkProgram(r1);
        int[] r5 = new int[1];
        GLES20.glGetProgramiv(r1, 35714, r5, 0);
        if (r5[0] == 1) goto L14;
        YMFLog.error(null, "[Util    ]", "Could not link program:" + GLES20.glGetProgramInfoLog(r1));
        GLES20.glDeleteProgram(r1);
    L15:
        GLES20.glDeleteShader(r9);
        GLES20.glDeleteShader(r10);
        return r0;
    L14:
        r0 = r1;
        goto L15
    }

    public static int createTexture(int r14, int r15) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, r14, r15, 0, 6408, 5121, null);
        return r1[0];
    }

    public static String getGpuVendor() {
        return GLES20.glGetString(7937);
    }

    public static int loadShader(int r4, String r5) {
        int r0 = GLES20.glCreateShader(r4);
        checkGlError("glCreateShader type:" + r4);
        GLES20.glShaderSource(r0, r5);
        GLES20.glCompileShader(r0);
        int[] r6 = new int[1];
        GLES20.glGetShaderiv(r0, 35713, r6, 0);
        if (r6[0] != 0) goto L6;
        YMFLog.error(null, "[Util    ]", "Could not compile shader " + r4 + ":" + GLES20.glGetShaderInfoLog(r0));
        GLES20.glDeleteShader(r0);
        return 0;
    L6:
        return r0;
    }

    @TargetApi(18)
    public static void logVersionInfo() {
        YMFLog.info(null, "[Util    ]", "vendor  :" + GLES20.glGetString(7936));
        YMFLog.info(null, "[Util    ]", "renderer:" + GLES20.glGetString(7937));
        YMFLog.info(null, "[Util    ]", "version :" + GLES20.glGetString(7938));
    }

    public static FloatBuffer setFlipX(FloatBuffer r6) {
        return createFloatBuffer(new float[]{r6.get(2), r6.get(3), r6.get(0), r6.get(1), r6.get(6), r6.get(7), r6.get(4), r6.get(5)});
    }

    public static FloatBuffer setFlipY(FloatBuffer r10) {
        return createFloatBuffer(new float[]{r10.get(4), r10.get(5), r10.get(6), r10.get(7), r10.get(0), r10.get(1), r10.get(2), r10.get(3)});
    }

    public String getGPUInfo() {
        String r0 = GLES20.glGetString(7938);
        String r1 = GLES20.glGetString(7936);
        String r2 = GLES20.glGetString(7937);
        IntBuffer r3 = IntBuffer.allocate(1);
        GLES20.glGetIntegerv(34930, r3);
        int r5 = r3.get(0);
        GLES20.glGetIntegerv(3379, r3);
        String r4 = r0 + ": " + r1 + ": " + r2 + ": " + r5 + ": " + r3.get(0);
        YMFLog.info(null, "[Util    ]", r4);
        return r4;
    }
}
