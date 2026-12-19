package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSaturateFilter extends GPUImageFilter implements IFilterParams {
    private int mParamsLocation;
    float p;

    public GPUImageSaturateFilter() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", "precision highp float;\n\nvarying highp vec2 textureCoordinate;\n\nuniform sampler2D inputImageTexture;\nuniform float params; \n\nconst mat3 saturateMatrix = mat3(\n\t\t1.1102,-0.0598,-0.061,\n\t\t-0.0774,1.0826,-0.1186,\n\t\t-0.0228,-0.0228,1.1772);\n\t\t\n\nvoid main(){\n\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n     vec3 satcolor = gl_FragColor.rgb * saturateMatrix;\n     gl_FragColor.rgb = mix(gl_FragColor.rgb, satcolor, params);\n}");
        this.p = 0.1f;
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
        this.mParamsLocation = GLES20.glGetUniformLocation(getProgram(), "params");
        setDefaultLevel();
    }

    public void setDefaultLevel() {
        setFloat(this.mParamsLocation, this.p);
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L9;
        float r3 = getParamValue(r2, "3");
        this.p = r3;
        setFloat(this.mParamsLocation, r3);
        return;
    }
}
