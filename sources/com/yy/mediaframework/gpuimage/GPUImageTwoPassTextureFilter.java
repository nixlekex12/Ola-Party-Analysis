package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageTwoPassTextureFilter extends GPUImageFilterGroup {
    public GPUImageTwoPassTextureFilter(String r2, String r3, String r4, String r5) {
        super(null);
        addFilter(new GPUImageFilter(r2, r3));
        addFilter(new GPUImageFilter(r4, r5));
    }

    public float getHorizontalTexelOffsetRatio() {
        return 1.0f;
    }

    public float getVerticalTexelOffsetRatio() {
        return 1.0f;
    }

    protected void initTexelOffsets() {
        float r0 = getHorizontalTexelOffsetRatio();
        GPUImageFilter r1 = this.mFilters.get(0);
        int r2 = GLES20.glGetUniformLocation(r1.getProgram(), "texelWidthOffset");
        int r4 = GLES20.glGetUniformLocation(r1.getProgram(), "texelHeightOffset");
        int r6 = GLES20.glGetUniformLocation(r1.getProgram(), "distanceNormalizationFactor");
        int r8 = GLES20.glGetUniformLocation(r1.getProgram(), "gamaVal");
        r1.setFloat(r6, r0);
        r1.setFloat(r8, 0.9f);
        int r9 = this.mOutputHeight;
        if (r9 == 0) goto L5;
        r1.setFloat(r4, 2.0f / r9);
    L5:
        r1.setFloat(r2, 0.0f);
        GPUImageFilter r3 = this.mFilters.get(1);
        int r5 = GLES20.glGetUniformLocation(r3.getProgram(), "texelWidthOffset");
        int r7 = GLES20.glGetUniformLocation(r3.getProgram(), "texelHeightOffset");
        r3.setFloat(r5, 0.0f);
        int r10 = this.mOutputWidth;
        if (r10 == 0) goto L8;
        r3.setFloat(r7, 2.0f / r10);
    L8:
        int r11 = GLES20.glGetUniformLocation(r3.getProgram(), "distanceNormalizationFactor");
        int r12 = GLES20.glGetUniformLocation(r3.getProgram(), "gamaVal");
        r3.setFloat(r11, r0);
        r3.setFloat(r12, 0.9f);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilterGroup, com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        initTexelOffsets();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilterGroup, com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r1, int r2) {
        super.onOutputSizeChanged(r1, r2);
        initTexelOffsets();
    }
}
