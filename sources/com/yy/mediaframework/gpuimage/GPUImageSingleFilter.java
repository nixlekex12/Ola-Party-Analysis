package com.yy.mediaframework.gpuimage;

import android.annotation.TargetApi;
import android.opengl.GLES20;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.gpuimage.util.Rotation;
import com.yy.mediaframework.gpuimage.util.TextureRotationUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageSingleFilter extends GPUImageFilter {
    private boolean m2DTextureEnable;
    private GPUImageFilter mFilter;
    private int[] mFrameBufferTextures;
    private int[] mFrameBuffers;
    protected int mGLProgId;
    private FloatBuffer mGLTextureFlipBuffer;
    private boolean mIsInitialized;

    public GPUImageSingleFilter() {
        this(new GPUImageFilter("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nuniform mat4 uTexMatrix;\nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (uTexMatrix * inputTextureCoordinate).xy;\n}", FStoOESFS("varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}")));
    }

    public GPUImageSingleFilter(GPUImageFilter r4) {
        if ((r4 instanceof GPUImageFilterGroup) == true) goto L7;
        this.mFilter = r4;
        float[] r5 = TextureRotationUtil.getRotation(Rotation.NORMAL, false, true);
        FloatBuffer r0 = ByteBuffer.allocateDirect(r5.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLTextureFlipBuffer = r0;
        r0.put(r5).position(0);
        return;
    L7:
        throw new RuntimeException("GPUImageSingleFilter can't wrap GPUImageFilterGroup");
    }

    public static String FStoOESFS(String r2) {
        if (r2.startsWith("#extension GL_OES_EGL_image_external : require") == false) goto L5;
        return r2;
    L5:
        return "#extension GL_OES_EGL_image_external : require\n".concat(r2.replace("sampler2D inputImageTexture;", "samplerExternalOES inputImageTexture;"));
    }

    private void destroyFramebuffers() {
        int[] r0 = this.mFrameBufferTextures;
        if (r0 == null) goto L5;
        GLES20.glDeleteTextures(r0.length, r0, 0);
        this.mFrameBufferTextures = null;
    L5:
        int[] r1 = this.mFrameBuffers;
        if (r1 == null) goto L9;
        GLES20.glDeleteFramebuffers(r1.length, r1, 0);
        this.mFrameBuffers = null;
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void checkTextureTypeUpdate(int r2) {
        this.mFilter.checkTextureTypeUpdate(r2);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void enable2DTextureDraw(boolean r1) {
        this.m2DTextureEnable = r1;
    }

    public GPUImageFilter getGPUImageFilter() {
        return this.mFilter;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public int getLastTextureID() {
        return this.mFrameBufferTextures[0];
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onDestroy() {
        destroyFramebuffers();
        this.mFilter.destroy();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    @TargetApi(15)
    public void onDraw(int r16, FloatBuffer r17, FloatBuffer r18, int r19, float[] r20, boolean r21, byte[] r22) {
        GlUtil.checkGlError("glFramebufferRenderbuffer");
        runPendingOnDrawTasks();
        GlUtil.checkGlError("glFramebufferRenderbuffer");
        if (isInitialized() == false) goto L15;
        int[] r2 = this.mFrameBuffers;
        if (r2 != null) goto L7;
        return;
    L7:
        if (this.mFrameBufferTextures == null) goto L17;
        GLES20.glBindFramebuffer(36160, r2[0]);
        GLES20.glClear(16640);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GlUtil.checkGlError("glFramebufferRenderbuffer");
        if (this.m2DTextureEnable == false) goto L12;
        this.mFilter.onDraw(r16, r17, r18, 3553, r20, r21, r22);
    L13:
        GlUtil.checkGlError("glFramebufferRenderbuffer end of filter drawing");
        return;
    L12:
        this.mFilter.onDraw(r16, r17, r18, 36197, r20, r21, r22);
        goto L13
    L17:
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onImageSizeChanged(int r2, int r3) {
        this.mFilter.onImageSizeChanged(r2, r3);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        this.mFilter.initForExternalTextureInput(!this.m2DTextureEnable);
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r13, int r14) {
        super.onOutputSizeChanged(r13, r14);
        this.mFilter.onOutputSizeChanged(r13, r14);
        if (this.mFrameBuffers == null) goto L5;
        destroyFramebuffers();
    L5:
        int[] r1 = new int[1];
        this.mFrameBuffers = r1;
        this.mFrameBufferTextures = new int[1];
        GLES20.glGenFramebuffers(1, r1, 0);
        GLES20.glGenTextures(1, this.mFrameBufferTextures, 0);
        GLES20.glBindTexture(3553, this.mFrameBufferTextures[0]);
        GLES20.glTexImage2D(3553, 0, 6408, r13, r14, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mFrameBufferTextures[0], 0);
        int r15 = GLES20.glCheckFramebufferStatus(36160);
        if (r15 != 36053) goto L10;
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return;
    L10:
        throw new RuntimeException("Framebuffer not complete, status=" + r15);
    }
}
