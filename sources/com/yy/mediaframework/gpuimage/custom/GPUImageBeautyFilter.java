package com.yy.mediaframework.gpuimage.custom;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import com.yy.mediaframework.gpuimage.GPUImageFilter;
import com.yy.mediaframework.gpuimage.IFilterParams;
import com.yy.mediaframework.gpuimage.util.GLShaderProgram;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageBeautyFilter extends GPUImageFilter implements IFilterParams {
    public static String noeffectOes_fs = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTexCoord;\nuniform samplerExternalOES uTexture0;\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}";
    public static String noeffect_fs = "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture0;\n\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}";
    private String framentShader_2d;
    private IGPUProcess mGPUImageProcess;
    private GPUImageBeautyControl mGpuImageBeautyControl;
    private GLShaderProgram mNoEffectShader;
    private RotationVectorSensor mRotationVectorSensor;
    private FloatBuffer mTextureBuffer;
    private YMFVideoFrame mYMFVideoFrame;

    static {
    }

    public GPUImageBeautyFilter(RotationVectorSensor r3, GPUImageBeautyControl r4) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
        this.framentShader_2d = "precision mediump float;\nvarying vec2 vTexCoord;\nuniform sampler2D uTexture0;\n\nvoid main()\n{\n    vec4 color = texture2D(uTexture0, vTexCoord);\n    gl_FragColor = color; //vec4(color.y, color.y, color.y, 1.0);\n}";
        this.mTextureBuffer = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mYMFVideoFrame = new YMFVideoFrame();
        YMFLog.info(this, "[Beauty  ]", "GPUImageBeautyFilter construct");
        this.mRotationVectorSensor = r3;
        this.mGpuImageBeautyControl = r4;
        setGPUImageProcess();
    }

    private void drawQuad(GLShaderProgram r9, FloatBuffer r10, FloatBuffer r11) {
        r10.position(0);
        r9.setVertexAttribPointer("aPosition", 2, 5126, false, 0, r10);
        r11.position(0);
        r9.setVertexAttribPointer("aTextureCoord", 2, 5126, false, 0, r11);
        GLES20.glDrawArrays(5, 0, 4);
        r9.disableVertexAttribPointer("aPosition");
        r9.disableVertexAttribPointer("aTextureCoord");
    }

    private FloatBuffer positionTransform(FloatBuffer r11, float[] r12) {
        float[] r7 = new float[8];
        float[] r8 = new float[8];
        r11.get(r8);
        r11.position(0);
        int r13 = 0;
    L3:
        if (r13 >= 8) goto L5;
        xyTransform(r7, r13, r8, r13, r12);
        r13 = r13 + 2;
        goto L3
    L5:
        this.mTextureBuffer.put(r7).position(0);
        return this.mTextureBuffer;
    }

    private void xyTransform(float[] r5, int r6, float[] r7, int r8, float[] r9) {
        int r2 = r8 + 1;
        r5[r6] = ((r9[0] * r7[r8]) + (r9[4] * r7[r2])) + r9[12];
        r5[r6 + 1] = ((r9[1] * r7[r8]) + (r9[5] * r7[r2])) + r9[13];
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void checkTextureTypeUpdate(int r3) {
        if (this.mTextureTarget != r3) goto L5;
        return;
    L5:
        if (this.mNoEffectShader == null) goto L9;
        YMFLog.info(this, "[Beauty  ]", "checkTextureTypeUpdate " + this.mTextureTarget + ":" + r3);
        this.mNoEffectShader.destory();
        this.mTextureTarget = r3;
        GLShaderProgram r4 = new GLShaderProgram();
        this.mNoEffectShader = r4;
        r4.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", this.framentShader_2d);
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onBeautyParamChanged() {
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onDestroy() {
        YMFLog.info(this, "[Beauty  ]", "onDestroy");
        super.onDestroy();
        this.mYMFVideoFrame.mYUVCaptureBuffer = null;
        IGPUProcess r0 = this.mGPUImageProcess;
        if (r0 == null) goto L5;
        r0.onDestroy();
        return;
    L5:
        this.mNoEffectShader.destory();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onDraw(int r1, FloatBuffer r2, FloatBuffer r3, int r4, float[] r5, boolean r6, byte[] r7) {
        YMFLiveStatisticManager.getInstance().endCalcPureCap2PreProcessLatency();
        if (this.mGPUImageProcess == null) goto L13;
        FloatBuffer r8 = positionTransform(r3, r5);
        long r9 = System.currentTimeMillis();
        IGPUProcess r10 = this.mGPUImageProcess;     // Catch: Exception -> L10
        if ((r10 instanceof IYMFGpuProcess) == false) goto L8;
        YMFVideoFrame r11 = this.mYMFVideoFrame;     // Catch: Exception -> L10
        r11.mTextureId = r1;     // Catch: Exception -> L10
        r11.mTextureCoord = r8;     // Catch: Exception -> L10
        r11.mYUVCaptureBuffer = r7;     // Catch: Exception -> L10
        ((IYMFGpuProcess) r10).onDraw(r11);     // Catch: Exception -> L10
    L15:
    L12:
        YMFLiveStatisticManager.getInstance().calcPurePreProcessLatency(r9);
        VideoDataStatUtil.putBeautyTime(System.currentTimeMillis() - r9);
        return;
    L8:
        r10.onDraw(r1, r8);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        YMFLog.error(this, "[Beauty  ]", " ui code error " + e.toString());
        goto L12
    L13:
        FloatBuffer r12 = positionTransform(r3, r5);
        this.mNoEffectShader.useProgram();
        this.mNoEffectShader.setUniformTexture("uTexture0", 0, r1, this.mTextureTarget);
        drawQuad(this.mNoEffectShader, r2, r12);
        GLES20.glBindTexture(this.mTextureTarget, 0);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        YMFLog.info(this, "[Beauty  ]", "onInit");
        super.onInit();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    @TargetApi(15)
    public void onInitExt(boolean r4) {
        YMFLog.info(this, "[Beauty  ]", "onInitExt isForExternalTextureInput:" + r4);
        this.mTextureTarget = 3553;
        if (r4 == false) goto L5;
        this.mTextureTarget = 36197;
    L5:
        IGPUProcess r5 = this.mGPUImageProcess;
        if (r5 == null) goto L8;
        YMFVideoFrame r0 = this.mYMFVideoFrame;
        int r1 = this.mOutputWidth;
        r0.mWidth = r1;
        int r2 = this.mOutputHeight;
        r0.mHeight = r2;
        r5.onInit(this.mTextureTarget, r1, r2);
    L13:
        this.mIsInitialized = true;
        return;
    L8:
        GLShaderProgram r6 = new GLShaderProgram();
        this.mNoEffectShader = r6;
        if (this.mTextureTarget != 36197) goto L11;
        String r3 = noeffectOes_fs;
    L12:
        r6.setProgram("attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTexCoord;\n\nvoid main()\n{\n    gl_Position = aPosition;\n    vTexCoord = aTextureCoord.xy;\n}", r3);
        goto L13
    L11:
        r3 = noeffect_fs;
        goto L12
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r3, int r4) {
        YMFLog.info(this, "[Beauty  ]", "onOutputSizeChanged width:" + r3 + " ,height:" + r4);
        this.mOutputWidth = r3;
        this.mOutputHeight = r4;
        YMFVideoFrame r0 = this.mYMFVideoFrame;
        r0.mWidth = r3;
        r0.mHeight = r4;
        IGPUProcess r1 = this.mGPUImageProcess;
        if (r1 == null) goto L6;
        r1.onOutputSizeChanged(r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.IFilterParams
    public void setFilterParams(Map<String, String> r1) {
    }

    public void setGPUImageProcess() {
        this.mGPUImageProcess = this.mGpuImageBeautyControl.getGPUImageBeautyFilter();
    }
}
