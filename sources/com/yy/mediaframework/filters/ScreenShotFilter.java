package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.GLUtil;

/* JADX INFO: loaded from: classes8.dex */
public class ScreenShotFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContext;
    private boolean mInited;
    private int mOffScreenFrameBuffer;
    private int mOffScreenTextureId;
    private int mTextureHeight;
    private int mTextureWidth;

    public ScreenShotFilter(VideoLiveFilterContext r2) {
        this.mOffScreenFrameBuffer = -1;
        this.mOffScreenTextureId = -1;
        this.mFilterContext = r2;
    }

    private void deInitScreenShotGlEnv() {
        int r0 = this.mOffScreenTextureId;
        if (r0 <= 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mOffScreenTextureId = -1;
    L5:
        int r1 = this.mOffScreenFrameBuffer;
        if (r1 <= 0) goto L9;
        GLES20.glDeleteFramebuffers(1, new int[]{r1}, 0);
        this.mOffScreenFrameBuffer = -1;
        return;
    }

    private void initScreenShotGlEnv(int r4, int r5) {
        this.mOffScreenTextureId = GLUtil.genTexture(3553, r4, r5);
        int[] r6 = new int[1];
        GLES20.glGenFramebuffers(1, r6, 0);
        int r7 = r6[0];
        this.mOffScreenFrameBuffer = r7;
        GLES20.glBindFramebuffer(36160, r7);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffScreenTextureId, 0);
    }

    private void takePreviewShot(YYMediaSample r6, Object r7) {
        if (this.mOffScreenTextureId != (-1)) goto L5;
    L8:
        deInitScreenShotGlEnv();
        initScreenShotGlEnv(r6.mClipWidth, r6.mClipHeight);
        this.mTextureWidth = r6.mClipWidth;
        this.mTextureHeight = r6.mClipHeight;
    L10:
        if (this.mFilterContext.getScreenShot() != null) goto L12;
        return;
    L12:
        if (this.mFilterContext.getScreenShot().getScreenState() == false) goto L21;
        GLES20.glViewport(0, 0, r6.mClipWidth, r6.mClipHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        GLES20.glBindFramebuffer(36160, this.mOffScreenFrameBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffScreenTextureId, 0);
        if (r7 != null) goto L16;
    L18:
        GLES20.glBindFramebuffer(36160, 0);
        return;
    L16:
        if ((r7 instanceof PreviewFilter) == false) goto L18;
        ((PreviewFilter) r7).drawVideo(r6, false);
        this.mFilterContext.getScreenShot().takeScreenShot(r6);
        goto L18
    L21:
        return;
    L5:
        if (this.mTextureWidth != r6.mClipWidth) goto L8;
        if (this.mTextureHeight == r6.mClipHeight) goto L10;
        goto L8
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        deInitScreenShotGlEnv();
    }

    public void init(int r2, int r3) {
        if (this.mInited == true) goto L6;
        initScreenShotGlEnv(r2, r3);
        this.mInited = true;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        r1.addRef();
        takePreviewShot(r1, r2);
        r1.decRef();
        return false;
    }
}
