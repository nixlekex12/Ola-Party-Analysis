package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSkinWhiteFilter extends GPUImageFilter implements IFilterParams {
    private float mWhite;
    private int mWhiteLocation;

    public GPUImageSkinWhiteFilter(float r3) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", " precision highp float;\n \n varying highp vec2 textureCoordinate;\n \n uniform sampler2D inputImageTexture;\n uniform float white;\n \n float logCurve(float color)\n {\n     return log(color * (white - 1.0) + 1.0) / log(white);\n }\n \n void main()\n {\n     vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     float r = logCurve(textureColor.r);\n     float g = logCurve(textureColor.g);\n     float b = logCurve(textureColor.b);\n     gl_FragColor = vec4(r, g, b, 1.0);\n }");
        this.mWhite = r3;
    }

    private float getParamValue(Map<String, String> r1, String r2) {
        String r3 = r1.get(r2);
        if (r3 != null) goto L8;
    L6:
        return 0.0f;
    L8:
        return Float.valueOf(r3).floatValue();
    }

    private float getWhite() {
        return (this.mWhite * 2.0f) + 1.05f;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        int r0 = GLES20.glGetUniformLocation(getProgram(), "white");
        this.mWhiteLocation = r0;
        setFloat(r0, getWhite());
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r2) {
        this.mWhite = getParamValue(r2, "3");
        setFloat(this.mWhiteLocation, getWhite());
    }
}
