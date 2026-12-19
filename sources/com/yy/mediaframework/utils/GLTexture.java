package com.yy.mediaframework.utils;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes9.dex */
public class GLTexture {
    private int mTarget;
    private int mTextureHandle;

    public GLTexture() {
        this.mTarget = -1;
    }

    public void destroy() {
        int r0 = this.mTarget;
        if (r0 < 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
    L5:
        this.mTarget = -1;
    }

    public int getTextureId() {
        return this.mTextureHandle;
    }

    public void init(int r3) {
        this.mTarget = r3;
        int[] r0 = new int[1];
        GLES20.glGenTextures(1, r0, 0);
        int r4 = r0[0];
        this.mTextureHandle = r4;
        GLES20.glBindTexture(this.mTarget, r4);
        GLES20.glTexParameteri(this.mTarget, 10242, 33071);
        GLES20.glTexParameteri(this.mTarget, 10243, 33071);
        GLES20.glTexParameteri(this.mTarget, 10241, 9729);
        GLES20.glTexParameteri(this.mTarget, 10240, 9729);
    }
}
