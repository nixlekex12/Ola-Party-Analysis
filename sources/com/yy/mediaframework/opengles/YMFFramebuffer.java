package com.yy.mediaframework.opengles;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes9.dex */
public class YMFFramebuffer {
    private int[] mFrameBuffers;

    public YMFFramebuffer() {
        int[] r1 = new int[1];
        this.mFrameBuffers = r1;
        GLES20.glGenFramebuffers(1, r1, 0);
    }

    public void attachTexture(int r5) {
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r5, 0);
    }

    public void bind() {
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
    }

    public void release() {
        int[] r0 = this.mFrameBuffers;
        if (r0 == null) goto L6;
        GLES20.glDeleteFramebuffers(1, r0, 0);
        this.mFrameBuffers[0] = -1;
        return;
    }

    public void unAttachTexture() {
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, 0, 0);
    }

    public void unBind() {
        GLES20.glBindFramebuffer(36160, 0);
    }
}
