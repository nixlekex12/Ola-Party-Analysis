package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSTBeautyFilter3 extends GPUImageFilter implements IFilterParams {
    private float mContrast;
    private int mContrastStrengthLocation;
    private int mMidImageTextureLoc;
    private int mMidWareTextureId;
    private float mSmooth;
    private int mSmoothStrengthLocation;

    public GPUImageSTBeautyFilter3(String r2, float r3, float r4) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", r2);
        this.mMidWareTextureId = -1;
        this.mContrast = r3;
        this.mSmooth = r4;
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

    private float getSmoothValue() {
        return (this.mSmooth / 2.45f) + 0.2857143f;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    protected void onDrawArraysPre(int r1, FloatBuffer r2, FloatBuffer r3, int r4, float[] r5) {
        super.onDrawArraysPre(r1, r2, r3, r4, r5);
        if (this.mMidWareTextureId == (-1)) goto L6;
        GLES20.glActiveTexture(33987);
        GLES20.glBindTexture(3553, this.mMidWareTextureId);
        GLES20.glUniform1i(this.mMidImageTextureLoc, 3);
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mContrastStrengthLocation = GLES20.glGetUniformLocation(getProgram(), "contrast_strength");
        this.mSmoothStrengthLocation = GLES20.glGetUniformLocation(getProgram(), "smooth_strength");
        this.mMidImageTextureLoc = GLES20.glGetUniformLocation(getProgram(), "midImageTexture");
        setFloat(this.mContrastStrengthLocation, getContrastValue());
        setFloat(this.mSmoothStrengthLocation, getSmoothValue());
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r2) {
        this.mSmooth = getParamValue(r2, "0");
        this.mContrast = getParamValue(r2, "1");
        setFloat(this.mSmoothStrengthLocation, getSmoothValue());
        setFloat(this.mContrastStrengthLocation, getContrastValue());
    }

    public void setMidImageTextureId(int r1) {
        this.mMidWareTextureId = r1;
    }
}
