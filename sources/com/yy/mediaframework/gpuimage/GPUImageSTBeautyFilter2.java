package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSTBeautyFilter2 extends GPUImageFilter {
    private int mHeightLocation;
    private int mWidthLocation;

    public GPUImageSTBeautyFilter2(String r2) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", r2);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mWidthLocation = GLES20.glGetUniformLocation(getProgram(), "width");
        this.mHeightLocation = GLES20.glGetUniformLocation(getProgram(), "height");
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r3, int r4) {
        super.onOutputSizeChanged(r3, r4);
        setFloat(this.mWidthLocation, 0.004f);
        setFloat(this.mHeightLocation, (r3 * 0.004f) / r4);
    }
}
