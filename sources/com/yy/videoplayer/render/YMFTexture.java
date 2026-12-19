package com.yy.videoplayer.render;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes10.dex */
public class YMFTexture {
    private int mFormat;
    private int mHeight;
    private int mTarget;
    private int mTextureId;
    private int mTextureUnit;
    private int mWidth;

    public YMFTexture(int r11, int r12, int r13, int r14, int r15) {
        this.mWidth = r12;
        this.mHeight = r13;
        this.mFormat = r14;
        this.mTarget = r11;
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        this.mTextureId = r1[0];
        this.mTextureUnit = r15;
        GLES20.glActiveTexture(r15);
        GLES20.glBindTexture(r11, this.mTextureId);
        GLES20.glTexParameteri(r11, 10242, 33071);
        GLES20.glTexParameteri(r11, 10243, 33071);
        GLES20.glTexParameteri(r11, 10241, 9729);
        GLES20.glTexParameteri(r11, 10240, 9729);
        GLES20.glTexImage2D(r11, 0, r14, r12, r13, 0, r14, 5121, null);
    }

    public YMFTexture(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.mWidth = r3;
        this.mHeight = r4;
        this.mFormat = r5;
        this.mTarget = r2;
        this.mTextureUnit = r6;
        if (r1 != (-1)) goto L5;
        int[] r7 = new int[1];
        GLES20.glGenTextures(1, r7, 0);
        r1 = r7[0];
    L5:
        this.mTextureId = r1;
    }

    public YMFTexture(Bitmap r1, int r2, int r3, int r4, int r5, int r6) {
        this.mWidth = r3;
        this.mHeight = r4;
        this.mFormat = r5;
        this.mTarget = r2;
        int[] r7 = new int[1];
        GLES20.glGenTextures(1, r7, 0);
        this.mTextureId = r7[0];
        this.mTextureUnit = r6;
        GLES20.glActiveTexture(r6);
        GLES20.glBindTexture(r2, this.mTextureId);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, r1, 0);
    }

    public void bind() {
        GLES20.glActiveTexture(this.mTextureUnit);
        GLES20.glBindTexture(this.mTarget, this.mTextureId);
    }

    public void bindBackgroundTexture() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mTarget, this.mTextureId);
    }

    public int getFormat() {
        return this.mFormat;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getTarget() {
        return this.mTarget;
    }

    public int getTextureId() {
        return this.mTextureId;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void release() {
        int r0 = this.mTextureId;
        if (r0 == (-1)) goto L6;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mTextureId = -1;
        this.mHeight = 0;
        this.mWidth = 0;
        return;
    }

    public void setTextureUnit(int r1) {
        this.mTextureUnit = r1;
    }

    public void unBind() {
        GLES20.glActiveTexture(this.mTextureUnit);
        GLES20.glBindTexture(this.mTarget, 0);
    }

    public void unBindBackgroundTexture() {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mTarget, 0);
    }

    public void updateTextureData(Bitmap r10) {
        if (r10 == null) goto L5;
        GLES20.glActiveTexture(this.mTextureUnit);
        GLES20.glBindTexture(3553, this.mTextureId);
        GLUtils.texSubImage2D(3553, 0, 0, 0, r10, 6408, 5121);
        return;
    }

    public void updateTextureData(Buffer r10, int r11, int r12) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r11 == this.mWidth) goto L6;
        return;
    L6:
        if (r12 == this.mHeight) goto L9;
        return;
    L9:
        if ((r11 & 3) == 0) goto L11;
        int r13 = 1;
    L12:
        GLES20.glPixelStorei(3317, r13);
        GLES20.glActiveTexture(this.mTextureUnit);
        GLES20.glBindTexture(3553, this.mTextureId);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, this.mWidth, this.mHeight, this.mFormat, 5121, r10);
        return;
    L11:
        r13 = 4;
        goto L12
    }

    public boolean validate() {
        if (this.mTextureId > 0) goto L5;
    L9:
        return false;
    L5:
        if (this.mWidth <= 0) goto L9;
        if (this.mHeight <= 0) goto L9;
        return true;
    }
}
