package com.yy.transvod.player.opengles;

import android.opengl.GLES20;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes10.dex */
final class GLProgram {
    private static final String TAG = "GLProgram";
    private int mFrameType;
    private int mModelViewUniform;
    private int mPositionLoc;
    private int mProgramId;
    private int mProjectionUniform;
    private int mSamplerFilterUniform;
    private int mTexCoordLoc;
    private int mTextureSizeUniform;
    private int mTextureTransformUniform;
    private int[] mTextureUniform;

    static {
    }

    GLProgram() {
        this.mProgramId = -1;
        this.mPositionLoc = -1;
        this.mTexCoordLoc = -1;
        this.mModelViewUniform = -1;
        this.mProjectionUniform = -1;
        this.mTextureTransformUniform = -1;
        this.mTextureSizeUniform = -1;
        this.mSamplerFilterUniform = -1;
        this.mTextureUniform = new int[3];
    }

    private void setupVertex(int r8) {
        GLES20.glBindBuffer(34962, r8);
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 16, 0);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 16, 8);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
    }

    private void setupVertex(Buffer r10) {
        GLES20.glUseProgram(this.mProgramId);
        r10.rewind();
        GLES20.glVertexAttribPointer(this.mPositionLoc, 2, 5126, false, 16, r10);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mPositionLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
        r10.position(2);
        GLES20.glVertexAttribPointer(this.mTexCoordLoc, 2, 5126, false, 16, r10);
        OpenGLUtils.checkGlError("glVertexAttribPointer()");
        GLES20.glEnableVertexAttribArray(this.mTexCoordLoc);
        OpenGLUtils.checkGlError("glEnableVertexAttribArray()");
    }

    public void create(String r3, String r4, int r5, int r6) {
        int r7 = OpenGLUtils.createProgram(r3, r4);
        this.mProgramId = r7;
        if (r7 <= 0) goto L21;
        this.mFrameType = r5;
        GLES20.glUseProgram(r7);
        this.mPositionLoc = GLES20.glGetAttribLocation(this.mProgramId, "a_position");
        this.mTexCoordLoc = GLES20.glGetAttribLocation(this.mProgramId, "a_texCoord");
        this.mModelViewUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_modelView");
        this.mProjectionUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_projection");
        this.mTextureTransformUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_textureTransform");
        int r8 = this.mFrameType;
        if (r8 != 2) goto L8;
        this.mTextureUniform[0] = GLES20.glGetUniformLocation(this.mProgramId, "u_texY");
        this.mTextureUniform[1] = GLES20.glGetUniformLocation(this.mProgramId, "u_texU");
        this.mTextureUniform[2] = GLES20.glGetUniformLocation(this.mProgramId, "u_texV");
        GLES20.glUniform1i(this.mTextureUniform[0], 0);
        GLES20.glUniform1i(this.mTextureUniform[1], 1);
        GLES20.glUniform1i(this.mTextureUniform[2], 2);
    L18:
        GLES20.glUseProgram(0);
        return;
    L8:
        if (r8 != 3) goto L11;
        this.mTextureUniform[0] = GLES20.glGetUniformLocation(this.mProgramId, "u_texY");
        this.mTextureUniform[1] = GLES20.glGetUniformLocation(this.mProgramId, "u_texUV");
        GLES20.glUniform1i(this.mTextureUniform[0], 0);
        GLES20.glUniform1i(this.mTextureUniform[1], 1);
        goto L18
    L11:
        if (r8 != 4) goto L14;
        this.mTextureUniform[0] = GLES20.glGetUniformLocation(this.mProgramId, "u_texRGB");
        GLES20.glUniform1i(this.mTextureUniform[0], 0);
        goto L18
    L14:
        if (r8 != 8) goto L18;
        this.mTextureUniform[0] = GLES20.glGetUniformLocation(this.mProgramId, "u_texRGB");
        GLES20.glUniform1i(this.mTextureUniform[0], 0);
        if (r6 <= 0) goto L18;
        this.mTextureSizeUniform = GLES20.glGetUniformLocation(this.mProgramId, "u_textureSize");
        int r9 = GLES20.glGetUniformLocation(this.mProgramId, "u_samplerFilter");
        this.mSamplerFilterUniform = r9;
        GLES20.glUniform1i(r9, r6);
        goto L18
    L21:
        throw new RuntimeException("OpenGLUtils.createProgram() failed.");
    }

    public void destroy() {
        this.mProgramId = OpenGLUtils.safeDeleteProgram(this.mProgramId);
    }

    public void execute() {
        GLES20.glDrawArrays(5, 0, 4);
        OpenGLUtils.checkGlError("glDrawArrays()");
        GLES20.glDisableVertexAttribArray(this.mPositionLoc);
        GLES20.glDisableVertexAttribArray(this.mTexCoordLoc);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glUseProgram(0);
    }

    public void setTextureSize(float r3, float r4) {
        if (this.mTextureSizeUniform >= 0) goto L5;
        return;
    L5:
        if (this.mFrameType != 8) goto L9;
        GLES20.glUseProgram(this.mProgramId);
        GLES20.glUniform2f(this.mTextureSizeUniform, r3, r4);
        return;
    }

    public void setup(int r2) {
        GLES20.glUseProgram(this.mProgramId);
        setupVertex(r2);
    }

    public void setup(Buffer r2) {
        GLES20.glUseProgram(this.mProgramId);
        setupVertex(r2);
    }

    public void setupModelView(float[] r4) {
        int r0 = this.mModelViewUniform;
        if (r0 < 0) goto L6;
        GLES20.glUniformMatrix4fv(r0, 1, false, r4, 0);
        return;
    }

    public void setupProjection(float[] r4) {
        int r0 = this.mProjectionUniform;
        if (r0 < 0) goto L6;
        GLES20.glUniformMatrix4fv(r0, 1, false, r4, 0);
        return;
    }

    public void setupTextureTransform(float[] r4) {
        int r0 = this.mTextureTransformUniform;
        if (r0 < 0) goto L6;
        GLES20.glUniformMatrix4fv(r0, 1, false, r4, 0);
        return;
    }
}
