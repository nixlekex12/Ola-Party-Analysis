package com.ycloud.mediafilters;

import com.ycloud.toolbox.gles.utils.b;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class GlCliper {
    private e mFrameBuffer;
    private boolean mInited;
    protected int mOutputHeight;
    protected int mOutputWidth;
    private com.ycloud.toolbox.gles.render.e mTextureRenderer;
    private boolean mVerticalFlip;

    public GlCliper() {
        this.mInited = true;
    }

    private boolean checkOutputChanged(YYMediaSample r2, int r3, int r4, boolean r5) {
        if (r3 != 0) goto L8;
        if (r4 != 0) goto L8;
        c.e(this, "[Preprocess]invalid encoder width or height");
        return false;
    L8:
        if (r4 == this.mOutputHeight) goto L10;
    L14:
        deInit();
        this.mOutputWidth = r3;
        this.mOutputHeight = r4;
        this.mVerticalFlip = r5;
        init();
        if (this.mVerticalFlip == false) goto L17;
        this.mTextureRenderer.j(true);
    L17:
        return true;
    L10:
        if (r3 != this.mOutputWidth) goto L14;
        if (this.mVerticalFlip != r5) goto L14;
        return false;
    }

    public void clip(YYMediaSample r8, int r9, int r10, boolean r11) {
        if (r8.mWidth == r9) goto L5;
    L9:
        checkOutputChanged(r8, r9, r10, r11);
        if (this.mInited == false) goto L13;
        this.mFrameBuffer.a();
        this.mTextureRenderer.o(r8.mTextureId, r8.mTransform, r8.mWidth, r8.mHeight, this.mOutputWidth, this.mOutputHeight);
        r8.mWidth = this.mOutputWidth;
        r8.mHeight = this.mOutputHeight;
        r8.mTextureId = this.mFrameBuffer.g();
        float[] r12 = b.g;
        float[] r13 = r8.mTransform;
        System.arraycopy(r12, 0, r13, 0, r13.length);
        this.mFrameBuffer.l();
        r8.mClipWidth = this.mOutputWidth;
        r8.mClipHeight = this.mOutputHeight;
        return;
    L13:
        return;
    L5:
        if (r8.mHeight != r10) goto L9;
        if (r11 != this.mVerticalFlip) goto L9;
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
        this.mVerticalFlip = false;
        this.mInited = false;
    }

    public void init() {
        c.j(this, "[Preprocess]ClipFilter init");
        this.mTextureRenderer = new com.ycloud.toolbox.gles.render.e();
        e r0 = new e(this.mOutputWidth, this.mOutputHeight);
        this.mFrameBuffer = r0;
        r0.l();
        this.mInited = true;
    }
}
