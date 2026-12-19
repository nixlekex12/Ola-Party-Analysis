package com.yy.mediaframework.gpuimage;

import android.opengl.GLES20;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.gpuimage.util.Rotation;
import com.yy.mediaframework.gpuimage.util.TextureRotationUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class GPUImageFilterGroup extends GPUImageFilter {
    private boolean m2DTextureEnable;
    protected List<GPUImageFilter> mFilters;
    private int[] mFrameBufferTextures;
    private int[] mFrameBuffers;
    private final FloatBuffer mGLCubeBuffer;
    private final FloatBuffer mGLTextureBuffer;
    private final FloatBuffer mGLTextureFlipBuffer;
    protected List<GPUImageFilter> mMergedFilters;

    public GPUImageFilterGroup() {
        this(null);
    }

    public GPUImageFilterGroup(List<GPUImageFilter> r4) {
        this.mFilters = r4;
        if (r4 != null) goto L5;
        this.mFilters = new ArrayList();
    L6:
        float[] r5 = TextureRotationUtil.CUBE;
        FloatBuffer r0 = ByteBuffer.allocateDirect(r5.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLCubeBuffer = r0;
        r0.put(r5).position(0);
        float[] r6 = TextureRotationUtil.TEXTURE_NO_ROTATION;
        FloatBuffer r1 = ByteBuffer.allocateDirect(r6.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLTextureBuffer = r1;
        r1.put(r6).position(0);
        float[] r7 = TextureRotationUtil.getRotation(Rotation.NORMAL, false, true);
        FloatBuffer r2 = ByteBuffer.allocateDirect(r7.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mGLTextureFlipBuffer = r2;
        r2.put(r7).position(0);
        return;
    L5:
        updateMergedFilters();
        goto L6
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

    public void addFilter(GPUImageFilter r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mFilters.add(r2);
        updateMergedFilters();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void enable2DTextureDraw(boolean r1) {
        this.m2DTextureEnable = r1;
    }

    public List<GPUImageFilter> getFilters() {
        return this.mFilters;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public int getLastTextureID() {
        List<GPUImageFilter> r0 = this.mMergedFilters;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return this.mFrameBufferTextures[r0.size() - 1];
    }

    public List<GPUImageFilter> getMergedFilters() {
        return this.mMergedFilters;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onDestroy() {
        destroyFramebuffers();
        Iterator<GPUImageFilter> r0 = this.mFilters.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().destroy();
        goto L4
    L6:
        super.onDestroy();
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onDraw(int r16, FloatBuffer r17, FloatBuffer r18, int r19, float[] r20, boolean r21, byte[] r22) {
        runPendingOnDrawTasks();
        if (isInitialized() == true) goto L5;
        return;
    L5:
        if (this.mFrameBuffers != null) goto L7;
        return;
    L7:
        if (this.mFrameBufferTextures == null) goto L37;
        List<GPUImageFilter> r1 = this.mMergedFilters;
        if (r1 == null) goto L36;
        int r2 = r1.size();
        int r3 = r16;
        int r4 = 0;
    L12:
        if (r4 >= r2) goto L38;
        GPUImageFilter r6 = this.mMergedFilters.get(r4);
        if ((r6 instanceof GPUImageSTBeautyFilter3) == false) goto L16;
        ((GPUImageSTBeautyFilter3) r6).setMidImageTextureId(r3);
        r3 = this.mFrameBufferTextures[0];
    L16:
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[r4]);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        if (r4 != 0) goto L19;
        r6.onDraw(r3, r17, r18, 36197, r20, false, r22);
    L28:
        if (r4 >= (r2 - 1)) goto L30;
        GLES20.glBindFramebuffer(36160, 0);
        r3 = this.mFrameBufferTextures[r4];
    L30:
        r4 = r4 + 1;
        goto L12
    L19:
        int r5 = r2 - 1;
        FloatBuffer r8 = this.mGLCubeBuffer;
        if (r4 == r5) goto L22;
        r6.onDraw(r3, r8, this.mGLTextureBuffer, 3553, Constant.mtxIdentity, false, r22);
        goto L28
    L22:
        if ((r2 % 2) != 0) goto L24;
        FloatBuffer r7 = this.mGLTextureFlipBuffer;
    L25:
        r6.onDraw(r3, r8, r7, 3553, Constant.mtxIdentity, false, r22);
        goto L28
    L24:
        r7 = this.mGLTextureBuffer;
        goto L25
    L38:
        return;
    L36:
        return;
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onInit() {
        List<GPUImageFilter> r0 = this.mMergedFilters;
    L3:
        GPUImageFilter r1 = r0.get(0);
        if ((r1 instanceof GPUImageFilterGroup) == false) goto L6;
        r0 = ((GPUImageFilterGroup) r1).getMergedFilters();
        goto L3
    L6:
        r1.setFragmentShader(GPUImageSingleFilter.FStoOESFS(r1.getFragmentShader()));
        super.onInit();
        Iterator<GPUImageFilter> r2 = this.mFilters.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().init();
        goto L8
    }

    @Override // com.yy.mediaframework.gpuimage.GPUImageFilter
    public void onOutputSizeChanged(int r17, int r18) {
        super.onOutputSizeChanged(r17, r18);
        if (this.mFrameBuffers == null) goto L5;
        destroyFramebuffers();
    L5:
        int r1 = this.mFilters.size();
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L8;
        this.mFilters.get(r3).onOutputSizeChanged(r17, r18);
        r3 = r3 + 1;
        goto L6
    L8:
        List<GPUImageFilter> r2 = this.mMergedFilters;
        if (r2 != null) goto L11;
        return;
    L11:
        if (r2.size() <= 0) goto L18;
        int r4 = this.mMergedFilters.size();
        this.mFrameBuffers = new int[r4];
        this.mFrameBufferTextures = new int[r4];
        int r5 = 0;
    L13:
        if (r5 >= r4) goto L19;
        GLES20.glGenTextures(1, this.mFrameBufferTextures, r5);
        GLES20.glGenFramebuffers(1, this.mFrameBuffers, r5);
        GLES20.glBindTexture(3553, this.mFrameBufferTextures[r5]);
        GLES20.glTexImage2D(3553, 0, 6408, r17, r18, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[r5]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mFrameBufferTextures[r5], 0);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        r5 = r5 + 1;
        goto L13
    L19:
        return;
    }

    public void onPreviewDraw(int r16, FloatBuffer r17, FloatBuffer r18, byte[] r19) {
        runPendingOnDrawTasks();
        if (isInitialized() == true) goto L5;
        return;
    L5:
        if (this.mFrameBuffers != null) goto L7;
        return;
    L7:
        if (this.mFrameBufferTextures == null) goto L39;
        List<GPUImageFilter> r1 = this.mMergedFilters;
        if (r1 == null) goto L38;
        int r2 = r1.size();
        int r11 = r16;
        int r12 = 0;
    L12:
        if (r12 >= r2) goto L40;
        GPUImageFilter r3 = this.mMergedFilters.get(r12);
        int r4 = r2 - 1;
        if (r12 >= r4) goto L16;
        boolean r13 = true;
    L18:
        if (r13 == false) goto L20;
        GLES20.glBindFramebuffer(36160, this.mFrameBuffers[r12]);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
    L20:
        if (r12 != 0) goto L22;
        r3.onDraw(r11, r17, r18, 36197, Constant.mtxIdentity, false, r19);
    L30:
        if (r13 == false) goto L32;
        GLES20.glBindFramebuffer(36160, 0);
        r11 = this.mFrameBufferTextures[r12];
    L32:
        r12 = r12 + 1;
        goto L12
    L22:
        FloatBuffer r5 = this.mGLCubeBuffer;
        if (r12 == r4) goto L25;
        r3.onDraw(r11, r5, this.mGLTextureBuffer, 3553, Constant.mtxIdentity, false, r19);
        goto L30
    L25:
        if ((r2 % 2) != 0) goto L27;
        FloatBuffer r6 = this.mGLTextureFlipBuffer;
    L28:
        r3.onDraw(r11, r5, r6, 3553, Constant.mtxIdentity, false, r19);
        goto L30
    L27:
        r6 = this.mGLTextureBuffer;
        goto L28
    L16:
        r13 = false;
        goto L18
    L40:
        return;
    L38:
        return;
    }

    public void updateMergedFilters() {
        if (this.mFilters != null) goto L5;
        return;
    L5:
        List<GPUImageFilter> r0 = this.mMergedFilters;
        if (r0 != null) goto L8;
        this.mMergedFilters = new ArrayList();
    L9:
        Iterator<GPUImageFilter> r1 = this.mFilters.iterator();
    L11:
        if (r1.hasNext() == false) goto L21;
        GPUImageFilter r2 = r1.next();
        if ((r2 instanceof GPUImageFilterGroup) == true) goto L14;
        this.mMergedFilters.add(r2);
        goto L11
    L14:
        GPUImageFilterGroup r3 = (GPUImageFilterGroup) r2;
        r3.updateMergedFilters();
        List<GPUImageFilter> r4 = r3.getMergedFilters();
        if (r4 == null) goto L11;
        if (r4.isEmpty() == true) goto L11;
        this.mMergedFilters.addAll(r4);
        goto L11
    L21:
        return;
    L8:
        r0.clear();
        goto L9
    }
}
