package com.ycloud.mediafilters;

import com.ycloud.toolbox.gles.utils.b;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class GLReshape {
    private e mFrameBuffer;
    private boolean mInited;
    protected int mOutputHeight;
    protected int mOutputWidth;
    private com.ycloud.toolbox.gles.render.e mTextureRenderer;
    private VideoModeUtils.VideoMode mVideoMode;

    public GLReshape() {
        this(VideoModeUtils.VideoMode.ScacleToFill);
    }

    public GLReshape(VideoModeUtils.VideoMode r2) {
        VideoModeUtils.VideoMode r0 = VideoModeUtils.VideoMode.AspectFill;
        this.mInited = true;
        this.mVideoMode = r2;
    }

    private boolean checkOutputChanged(int r3, int r4) {
        if (r4 == this.mOutputHeight) goto L5;
    L8:
        c.l("TAG", " sample.mTextureId log : mGLReshape checkOutputChanged mOutputWidth = " + this.mOutputWidth + " mOutputHeight = " + this.mOutputHeight + " dstWidth = " + r3 + " dstHeight = " + r4);
        deInit();
        this.mOutputWidth = r3;
        this.mOutputHeight = r4;
        init();
        return true;
    L5:
        if (r3 != this.mOutputWidth) goto L8;
        return false;
    }

    public void deInit() {
        c.j(this, "[Preprocess]ClipFilter deInit");
        e r0 = this.mFrameBuffer;
        if (r0 == null) goto L5;
        r0.d();
        this.mFrameBuffer = null;
    L5:
        com.ycloud.toolbox.gles.render.e r1 = this.mTextureRenderer;
        if (r1 == null) goto L8;
        r1.a();
        this.mTextureRenderer = null;
    L8:
        this.mInited = false;
    }

    public void init() {
        c.j(this, "[Preprocess]ClipFilter init");
        com.ycloud.toolbox.gles.render.e r0 = new com.ycloud.toolbox.gles.render.e();
        this.mTextureRenderer = r0;
        r0.m(this.mVideoMode);
        this.mFrameBuffer = new e(this.mOutputWidth, this.mOutputHeight);
        this.mInited = true;
    }

    public int render(YYMediaSample r8, int r9, int r10, boolean r11, boolean r12) {
        if (r9 != 0) goto L6;
        if (r10 != 0) goto L6;
        c.e(this, "[Preprocess]invalid encoder width or height");
        return r8.mTextureId;
    L6:
        checkOutputChanged(r9, r10);
        if (this.mInited == false) goto L9;
        this.mFrameBuffer.a();
        this.mTextureRenderer.j(r11);
        this.mTextureRenderer.i(r12);
        this.mTextureRenderer.o(r8.mTextureId, r8.mTransform, r8.mWidth, r8.mHeight, this.mOutputWidth, this.mOutputHeight);
        float[] r13 = b.g;
        float[] r14 = r8.mTransform;
        System.arraycopy(r13, 0, r14, 0, r14.length);
        this.mFrameBuffer.l();
        return this.mFrameBuffer.g();
    L9:
        return r8.mTextureId;
    }

    public int reshape(YYMediaSample r2, int r3, int r4, boolean r5, boolean r6) {
        if (r2.mWidth != r3) goto L11;
        if (r2.mHeight != r4) goto L11;
        if (r5 == true) goto L11;
        if (r6 == true) goto L11;
        return r2.mTextureId;
    L11:
        return render(r2, r3, r4, r5, r6);
    }
}
