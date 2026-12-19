package com.yy.mediaframework.gpuimage.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.opengl.GLES20;
import android.opengl.GLUtils;

/* JADX INFO: loaded from: classes8.dex */
public class GLTexture {
    private int mFormat;
    private int mHeight;
    private int mTarget;
    private int mTextureID;
    private int mWidth;

    public GLTexture(int r2) {
        this.mTextureID = -1;
        this.mFormat = 6408;
        this.mTarget = r2;
    }

    public void bindFBO(int r5) {
        GLES20.glBindFramebuffer(36160, r5);
        GLES20.glBindTexture(this.mTarget, this.mTextureID);
        GLES20.glFramebufferTexture2D(36160, 36064, this.mTarget, this.mTextureID, 0);
    }

    public void create(int r13, int r14, int r15) {
        destory();
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        int r0 = r1[0];
        this.mTextureID = r0;
        GLES20.glBindTexture(this.mTarget, r0);
        GLES20.glTexParameteri(this.mTarget, 10242, 33071);
        GLES20.glTexParameteri(this.mTarget, 10243, 33071);
        GLES20.glTexParameteri(this.mTarget, 10241, 9729);
        GLES20.glTexParameteri(this.mTarget, 10240, 9729);
        GLES20.glTexImage2D(this.mTarget, 0, r15, r13, r14, 0, r15, 5121, null);
        this.mWidth = r13;
        this.mHeight = r14;
        this.mFormat = r15;
    }

    public void destory() {
        int r0 = this.mTextureID;
        if (r0 == (-1)) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mTextureID = -1;
        this.mHeight = 0;
        this.mWidth = 0;
        return;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getTarget() {
        return this.mTarget;
    }

    public int getTextureId() {
        return this.mTextureID;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void loadTextures(Context r2, int r3) {
        Bitmap r4 = BitmapFactory.decodeResource(r2.getResources(), r3);
        this.mWidth = r4.getWidth();
        this.mHeight = r4.getHeight();
        GLES20.glBindTexture(3553, this.mTextureID);
        GLUtils.texImage2D(3553, 0, r4, 0);
        GLES20.glBindTexture(this.mTarget, this.mTextureID);
        GLES20.glTexParameteri(this.mTarget, 10242, 33071);
        GLES20.glTexParameteri(this.mTarget, 10243, 33071);
        GLES20.glTexParameteri(this.mTarget, 10241, 9729);
        GLES20.glTexParameteri(this.mTarget, 10240, 9729);
    }

    public void setTextureId(int r1) {
        this.mTextureID = r1;
    }
}
