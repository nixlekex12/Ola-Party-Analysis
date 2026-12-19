package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSTBeautyFilter1 extends GPUImageFilter implements IFilterParams {
    private float mContrast;
    private int mContrastStrengthLocation;
    private int mHeightLocation;
    private int mWidthLocation;

    public GPUImageSTBeautyFilter1(String r2, float r3) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", r2);
        this.mContrast = r3;
    }

    private float getContrastValue() {
        return this.mContrast * 4.0f;
    }

    private float getParamValue(Map<String, String> r1, String r2) {
        String r3 = r1.get(r2);
        if (r3 != null) goto L8;
    L6:
        return 0.0f;
    L8:
        return Float.valueOf(r3).floatValue();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mWidthLocation = GLES20.glGetUniformLocation(getProgram(), "width");
        this.mHeightLocation = GLES20.glGetUniformLocation(getProgram(), "height");
        int r0 = GLES20.glGetUniformLocation(getProgram(), "contrast_strength");
        this.mContrastStrengthLocation = r0;
        setFloat(r0, getContrastValue());
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r3, int r4) {
        super.onOutputSizeChanged(r3, r4);
        setFloat(this.mWidthLocation, 0.004f);
        setFloat(this.mHeightLocation, (r3 * 0.004f) / r4);
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r2) {
        this.mContrast = getParamValue(r2, "1");
        setFloat(this.mContrastStrengthLocation, getContrastValue());
    }
}
