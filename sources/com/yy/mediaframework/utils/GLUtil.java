package com.yy.mediaframework.utils;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import com.yy.mediaframework.PictureInPictureDisplayInfo;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class GLUtil {
    public GLUtil() {
    }

    private static void adjustOrigin(float[] r7) {
        float r1 = r7[12] - ((r7[0] + r7[4]) * 0.5f);
        r7[12] = r1;
        float r4 = r7[13] - ((r7[1] + r7[5]) * 0.5f);
        r7[13] = r4;
        r7[12] = r1 + 0.5f;
        r7[13] = r4 + 0.5f;
    }

    public static int genTexture(int r13, int r14, int r15) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(r13, r1[0]);
        GLES20.glTexParameterf(r13, 10241, 9729.0f);
        GLES20.glTexParameterf(r13, 10240, 9729.0f);
        GLES20.glTexParameteri(r13, 10242, 33071);
        GLES20.glTexParameteri(r13, 10243, 33071);
        GLES20.glTexImage2D(r13, 0, 6408, r14, r15, 0, 6408, 5121, null);
        return r1[0];
    }

    public static int genTextureWithBitmap(Bitmap r5) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glActiveTexture(33989);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, r5, 0);
        return r1[0];
    }

    public static float[] multiplyMatrices(float[] r7, float[] r8) {
        float[] r0 = new float[16];
        Matrix.multiplyMM(r0, 0, r7, 0, r8, 0);
        return r0;
    }

    public static float[] rotateTextureMatrix(float[] r7, float r8) {
        float[] r0 = new float[16];
        Matrix.setRotateM(r0, 0, r8, 0.0f, 0.0f, -1.0f);
        adjustOrigin(r0);
        return multiplyMatrices(r7, r0);
    }

    public static void updateVertexBuffer(FloatBuffer r5, PictureInPictureDisplayInfo r6) {
        if (r6 != null) goto L5;
        YMFLog.error(null, "[Util    ]", "invalid PictureInPictureDisplayInfo");
        return;
    L5:
        r5.put(0, 1.0f - r6.scaleRatio);
        r5.put(1, (r6.bottomOffset - 1.0f) + r6.scaleRatio);
        r5.put(2, 1.0f);
        r5.put(3, (r6.bottomOffset - 1.0f) + r6.scaleRatio);
        r5.put(4, 1.0f - r6.scaleRatio);
        r5.put(5, r6.bottomOffset - 1.0f);
        r5.put(6, 1.0f);
        r5.put(7, r6.bottomOffset - 1.0f);
    }
}
