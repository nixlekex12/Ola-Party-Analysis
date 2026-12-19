package com.yy.mediaframework.opengles;

import android.opengl.GLES20;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes9.dex */
public abstract class YMFProgramBase implements IProgram {
    private HashMap<String, Integer> mHandleMap;
    private int mProgram;
    private YMFShader mShader;
    private YMFShaderData mShaderData;

    protected YMFProgramBase(String r2, String r3) {
        this.mHandleMap = new HashMap();
        this.mShaderData = new YMFShaderData();
        YMFShader r0 = new YMFShader(r2, r3);
        this.mShader = r0;
        if (r0.ready() == false) goto L6;
        initProgram(this.mShader);
        return;
    }

    private int getHandle(String r3, int r4) {
        if (this.mHandleMap.containsKey(r3) == false) goto L7;
        return this.mHandleMap.get(r3).intValue();
    L7:
        if (r4 != 0) goto L10;
        int r5 = GLES20.glGetAttribLocation(this.mProgram, r3);
    L13:
        if (r5 == (-1)) goto L15;
        this.mHandleMap.put(r3, Integer.valueOf(r5));
    L16:
        return r5;
    L15:
        YMFLog.error(this, "[Util    ]", "Could not get location for " + r3);
        goto L16
    L10:
        if (r4 != 1) goto L12;
        r5 = GLES20.glGetUniformLocation(this.mProgram, r3);
        goto L13
    L12:
        r5 = -1;
        goto L13
    }

    private void initProgram(YMFShader r5) {
        int r0 = GLES20.glCreateProgram();
        if (r0 == 0) goto L8;
        GLES20.glAttachShader(r0, r5.getVertexHandle());
        GLES20.glAttachShader(r0, r5.getFragmentHandle());
        GLES20.glLinkProgram(r0);
        int[] r1 = new int[1];
        GLES20.glGetProgramiv(r0, 35714, r1, 0);
        if (r1[0] == 1) goto L8;
        String r6 = GLES20.glGetProgramInfoLog(r0);
        release();
        YMFLog.error(this, "[Util    ]", "Link shader error:" + r6);
        return;
    L8:
        this.mProgram = r0;
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void clip(int r2, int r3, int r4, int r5) {
        this.mShaderData.clip(r2, r3, r4, r5);
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void drawFrame() {
        onSetAttributeValue();
        onSetUniformValue();
        GLES20.glDrawArrays(5, 0, this.mShaderData.getVertexCount());
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipHorizontal() {
        this.mShaderData.flipHorizontal(true);
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipHorizontalWater() {
        this.mShaderData.flipHorizontalWater(true);
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipReset() {
        this.mShaderData.flipReset();
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipResetWater() {
        this.mShaderData.flipResetWater();
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipVertical() {
        this.mShaderData.flipVertical(true);
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void flipVerticalWater() {
        this.mShaderData.flipVerticalWater(true);
    }

    protected FloatBuffer getTextureCoordData() {
        return this.mShaderData.getTextureCoordData();
    }

    protected int getTextureCoordStride() {
        return this.mShaderData.getTextureCoordStride();
    }

    protected float[] getTextureMatrix() {
        return this.mShaderData.getTextureMatrix();
    }

    protected FloatBuffer getVertexCoordData() {
        return this.mShaderData.getVertexCoordData();
    }

    protected int getVertexCoordStride() {
        return this.mShaderData.getVertexCoordStride();
    }

    protected float[] getVertexMatrix() {
        return this.mShaderData.getVertexMatrix();
    }

    protected FloatBuffer getWaterMarkCoordData() {
        return this.mShaderData.getWaterMarkCoordData();
    }

    protected abstract void onSetAttributeValue();

    protected abstract void onSetUniformValue();

    @Override // com.yy.mediaframework.opengles.IProgram
    public void prepareInputTextureTransformMatrix(float[] r2) {
        this.mShaderData.setInputTextureTransformMatrix(r2);
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void release() {
        YMFShader r0 = this.mShader;
        if (r0 == null) goto L5;
        r0.release();
        this.mShader = null;
    L5:
        int r1 = this.mProgram;
        if (r1 == (-1)) goto L8;
        GLES20.glDeleteProgram(r1);
        this.mProgram = -1;
    L8:
        this.mHandleMap.clear();
        this.mShaderData = null;
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void rotation(int r2) {
        this.mShaderData.setRotation(r2);
    }

    protected void setUniform1i(String r2, int r3) {
        int r4 = getHandle(r2, 1);
        if (r4 == (-1)) goto L6;
        GLES20.glUniform1i(r4, r3);
        return;
    }

    protected void setUniformMatrix4fv(String r2, int r3, boolean r4, float[] r5, int r6) {
        int r7 = getHandle(r2, 1);
        if (r7 == (-1)) goto L6;
        GLES20.glUniformMatrix4fv(r7, r3, r4, r5, r6);
        return;
    }

    protected void setVertexAttribPointer(String r8, int r9, int r10, boolean r11, int r12, Buffer r13) {
        int r1 = getHandle(r8, 0);
        if (r1 == (-1)) goto L6;
        GLES20.glEnableVertexAttribArray(r1);
        GLES20.glVertexAttribPointer(r1, r9, r10, r11, r12, r13);
        return;
    }

    @Override // com.yy.mediaframework.opengles.IProgram
    public void useProgram() {
        GLES20.glUseProgram(this.mProgram);
    }
}
