package com.yy.transvod.player.custom;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.opengles.OpenGLUtils;

/* JADX INFO: loaded from: classes10.dex */
public class DefaultTextureGLRender extends DefaultGLRender {
    private int mTextureSizeUniform;
    private int mTextureUniform;

    public DefaultTextureGLRender() {
        this.mTextureUniform = -1;
        this.mTextureSizeUniform = -1;
    }

    protected void drawRGBOESTexture(int r2) {
        onLoadGLParams();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, r2);
        OpenGLUtils.checkGlError("glBindTexture()");
        onGLDrawArrays();
        GLES20.glBindTexture(3553, 0);
        OpenGLUtils.checkGlError("glBindTexture(0)");
        onUnloadGLParams();
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected void onCalcModelViewProjectionMatrix(int r7) {
        super.onCalcModelViewProjectionMatrix(r7);
        float[] r8 = new float[DefaultGLRender.MATRIX4FV_VERTEX.length];
        Matrix.setIdentityM(r8, 0);
        Matrix.rotateM(r8, 0, 180.0f, 1.0f, 0.0f, 0.0f);
        float[] r2 = this.mFrameModelViewVertexArray;
        Matrix.multiplyMM(r2, 0, r2, 0, r8, 0);
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected void onGLDraw() {
        drawRGBOESTexture(this.mCurVideoSample.surfaceTextureId);
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected void onGLParamsChange() {
        int r0 = this.mTextureSizeUniform;
        if (r0 < 0) goto L6;
        GLES20.glUniform2f(r0, this.mSurfaceWidth, this.mSurfaceHeight);
        return;
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected void onGLRelease() {
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected String onGetFragmentShaderCode() {
        if (this.mIsSpecialMp4WithAlpha == false) goto L10;
        if (this.mSamplerFilter <= 0) goto L7;
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nprecision mediump int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nvoid main(void) {\n    vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);\n    vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n    vec3 rgb = texture2D(u_texRGB, rgbCoord).rgb;\n    vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n    gl_FragColor = vec4(rgb, alpha.r);\n}\n";
    L7:
        return "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nprecision highp int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nuniform vec2 u_textureSize;\nuniform int u_samplerFilter;\nvec3 cubicHermite(vec3 A, vec3 B, vec3 C, vec3 D, float t) {\n    float t2 = t * t;\n    float t3 = t * t * t;\n    vec3 a = -A / 2.0 + (3.0 * B) / 2.0 - (3.0 * C) / 2.0 + D / 2.0;\n    vec3 b = A - (5.0 * B) / 2.0 + 2.0 * C - D / 2.0;\n    vec3 c = -A / 2.0 + C / 2.0;\n    vec3 d = B;\n    vec3 rgb = a * t3 + b * t2 + c * t + d;\n    return rgb;\n}\nvec3 bicubic(vec2 P) {\n    vec2 c_onePixel = (1.0 / u_textureSize);\n    vec2 c_twoPixels = (2.0 / u_textureSize);\n    vec2 pixel = P * u_textureSize + 0.5;\n    vec2 frac = fract(pixel);\n    pixel = floor(pixel) / u_textureSize - vec2(c_onePixel / 2.0);\n    vec3 C01 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, 0.0)).rgb;\n    vec3 C11 = texture2D(u_texRGB, pixel + vec2(0.0, 0.0)).rgb;\n    vec3 C21 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, 0.0)).rgb;\n    vec3 C31 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, 0.0)).rgb;\n    vec3 C02 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C12 = texture2D(u_texRGB, pixel + vec2(0.0, c_onePixel.y)).rgb;\n    vec3 C22 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C32 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, c_onePixel.y)).rgb;\n    vec3 CP1X = cubicHermite(C01, C11, C21, C31, frac.x);\n    vec3 CP2X = cubicHermite(C02, C12, C22, C32, frac.x);\n    return mix(CP1X, CP2X, frac.y);\n}\nvoid main(void) {\n    vec2 rgbCoord = vec2(v_texCoord.x * 0.5, v_texCoord.y);\n    vec2 alphaCoord = vec2(rgbCoord.x + 0.5, rgbCoord.y);\n    if (u_samplerFilter == 0) {\n        vec3 rgb = texture2D(u_texRGB, rgbCoord).rgb;\n        vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    } else if (u_samplerFilter == 1) {\n        vec3 rgb = bicubic(rgbCoord).rgb;\n        vec3 alpha = texture2D(u_texRGB, alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    } else {\n        vec3 rgb = bicubic(rgbCoord).rgb;\n        vec3 alpha = bicubic(alphaCoord).rgb;\n        gl_FragColor = vec4(rgb, alpha.r);\n    }\n}\n";
    L10:
        if (this.mSamplerFilter <= 0) goto L12;
        return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nprecision mediump int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nvoid main(void) {\n    vec3 color = texture2D(u_texRGB, v_texCoord).rgb;\n    gl_FragColor = vec4(color, 1.0);\n}\n";
    L12:
        return "#extension GL_OES_EGL_image_external : require\nprecision highp float;\nprecision highp int;\nvarying vec2 v_texCoord;\nuniform samplerExternalOES u_texRGB;\nuniform vec2 u_textureSize;\nuniform int u_samplerFilter;\nvec3 cubicHermite(vec3 A, vec3 B, vec3 C, vec3 D, float t) {\n    float t2 = t * t;\n    float t3 = t * t * t;\n    vec3 a = -A / 2.0 + (3.0 * B) / 2.0 - (3.0 * C) / 2.0 + D / 2.0;\n    vec3 b = A - (5.0 * B) / 2.0 + 2.0 * C - D / 2.0;\n    vec3 c = -A / 2.0 + C / 2.0;\n    vec3 d = B;\n    vec3 rgb = a * t3 + b * t2 + c * t + d;\n    return rgb;\n}\nvec3 bicubic(vec2 P) {\n    vec2 c_onePixel = (1.0 / u_textureSize);\n    vec2 c_twoPixels = (2.0 / u_textureSize);\n    vec2 pixel = P * u_textureSize + 0.5;\n    vec2 frac = fract(pixel);\n    pixel = floor(pixel) / u_textureSize - vec2(c_onePixel / 2.0);\n    vec3 C01 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, 0.0)).rgb;\n    vec3 C11 = texture2D(u_texRGB, pixel + vec2(0.0, 0.0)).rgb;\n    vec3 C21 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, 0.0)).rgb;\n    vec3 C31 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, 0.0)).rgb;\n    vec3 C02 = texture2D(u_texRGB, pixel + vec2(-c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C12 = texture2D(u_texRGB, pixel + vec2(0.0, c_onePixel.y)).rgb;\n    vec3 C22 = texture2D(u_texRGB, pixel + vec2(c_onePixel.x, c_onePixel.y)).rgb;\n    vec3 C32 = texture2D(u_texRGB, pixel + vec2(c_twoPixels.x, c_onePixel.y)).rgb;\n    vec3 CP1X = cubicHermite(C01, C11, C21, C31, frac.x);\n    vec3 CP2X = cubicHermite(C02, C12, C22, C32, frac.x);\n    return mix(CP1X, CP2X, frac.y);\n}\nvoid main(void) {\n    vec3 color;\n    if (u_samplerFilter == 0) {\n        color = texture2D(u_texRGB, v_texCoord).rgb;\n    } else {\n        color = bicubic(v_texCoord).rgb;\n    }\n    gl_FragColor = vec4(color, 1.0);\n}\n";
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected void onGlInit() {
        int r0 = GLES20.glGetUniformLocation(getProgramId(), "u_texRGB");
        this.mTextureUniform = r0;
        GLES20.glUniform1i(r0, 0);
        if (this.mSamplerFilter <= 0) goto L6;
        this.mTextureSizeUniform = GLES20.glGetUniformLocation(getProgramId(), "u_textureSize");
        GLES20.glUniform1i(GLES20.glGetUniformLocation(getProgramId(), "u_samplerFilter"), this.mSamplerFilter);
        return;
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected boolean onIsTexturePrepare() {
        CustomVideoSample r0 = this.mCurVideoSample;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.surfaceTextureId < 0) goto L7;
        return true;
    }

    @Override // com.yy.transvod.player.custom.DefaultGLRender
    protected boolean onPrepareTexture(CustomVideoSample r4) {
        SurfaceTexture r5 = r4.surfaceTexture;
        if (r5 != null) goto L11;
        return false;
    L11:
        r5.updateTexImage();     // Catch: Exception -> L8
        r5.getTransformMatrix(getTextureTransform());
        return true;
    L8:
        e = move-exception;
        TLog.error(this, "draw : surfaceTexture.updateTexImage error" + e.getMessage());
        return false;
    }
}
