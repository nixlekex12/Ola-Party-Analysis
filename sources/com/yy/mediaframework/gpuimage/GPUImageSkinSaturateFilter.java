package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSkinSaturateFilter extends GPUImageFilter implements IFilterParams {
    float mSaturate;
    private int mSaturateStrengthLocation;

    public GPUImageSkinSaturateFilter(String r2, float r3) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", r2);
        this.mSaturate = r3;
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
        int r0 = GLES20.glGetUniformLocation(getProgram(), "saturate_strength");
        this.mSaturateStrengthLocation = r0;
        setFloat(r0, this.mSaturate);
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r2) {
        float r3 = getParamValue(r2, "3");
        this.mSaturate = r3;
        setFloat(this.mSaturateStrengthLocation, r3);
    }
}
