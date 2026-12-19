package com.yy.mediaframework.inteligence.dynamictexture;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractDynamicTexture implements IDynamicTexture {
    public AbstractDynamicTexture() {
    }

    private int genTextureId(int r15, int r16, Buffer r17) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, r15, r16, 0, 6408, 5121, r17);
        return r1[0];
    }

    public int createTexture(Bitmap r10, int r11, int r12, float r13, float r14) {
        return createTexture(r10, r11, r12, (int) ((r11 * r13) - (r10.getWidth() / 2.0f)), (int) ((r12 * r14) - (r10.getHeight() / 2.0f)));
    }

    public int createTexture(Bitmap r8, int r9, int r10, int r11, int r12) {
        int r13 = genTextureId(r9, r10, ByteBuffer.wrap(new byte[(r9 * r10) * 4]));
        GLUtils.texSubImage2D(3553, 0, r11, r12, r8, 6408, 5121);
        return r13;
    }

    public void deleteTexture(int r4) {
        if (r4 == (-1)) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r4}, 0);
        return;
    }

    public int getXVisibleoffset(int r6, int r7) {
        float r8 = (float) (1280.0d / ((double) r7));
        if (r8 > ((float) (720.0d / ((double) r6)))) goto L5;
        return 0;
    L5:
        return (int) ((r6 - (720.0f / r8)) / 2.0f);
    }

    public int getYVisibleoffset(int r5, int r6) {
        float r7 = (float) (720.0d / ((double) r5));
        if (((float) (1280.0d / ((double) r6))) < r7) goto L5;
        return 0;
    L5:
        return (int) ((r6 - (1280.0f / r7)) / 2.0f);
    }
}
