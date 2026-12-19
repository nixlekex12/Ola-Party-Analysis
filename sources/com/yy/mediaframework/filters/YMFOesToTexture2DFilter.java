package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.IRender;
import com.yy.mediaframework.opengles.YMFRender;
import com.yy.mediaframework.opengles.YMFTexture;

/* JADX INFO: loaded from: classes8.dex */
public class YMFOesToTexture2DFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContext;
    private boolean mInited;
    private YMFTexture mOutputTexture;
    private IRender mRender;

    public YMFOesToTexture2DFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    private void checkUpdate(YYMediaSample r8) {
        YMFTexture r0 = this.mOutputTexture;
        if (r0 != null) goto L5;
    L8:
        YMFTexture r1 = this.mOutputTexture;
        if (r1 == null) goto L11;
        r1.release();
        this.mOutputTexture = null;
    L11:
        this.mOutputTexture = new YMFTexture(3553, r8.mWidth, r8.mHeight, 6408, 33984);
        return;
    L5:
        if (r0.getWidth() != r8.mWidth) goto L8;
        if (this.mOutputTexture.getHeight() != r8.mHeight) goto L8;
    }

    private void init() {
        if (this.mRender != null) goto L5;
        YMFRender r0 = new YMFRender(4);
        this.mRender = r0;
        r0.flipVertical();
    L5:
        this.mInited = true;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        IRender r0 = this.mRender;
        if (r0 == null) goto L5;
        r0.release();
        this.mRender = null;
    L5:
        YMFTexture r1 = this.mOutputTexture;
        if (r1 == null) goto L9;
        r1.release();
        this.mOutputTexture = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r9, Object r10) {
        if (r9 != null) goto L5;
    L21:
        return false;
    L5:
        if (r9.mImageFormat != 70) goto L21;
        GlUtil.checkGlError("YMFOesToTexture2DFilter enter");
        r9.addRef();
        if (this.mInited == true) goto L10;
        init();
    L10:
        checkUpdate(r9);
        GLES20.glViewport(0, 0, r9.mWidth, r9.mHeight);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        YMFTexture r0 = new YMFTexture(r9.mMasterTextureId, 36197, r9.mWidth, r9.mHeight, 6408, 33984);
        this.mRender.prepareInputTextureTransformMatrix(r9.mMainTransformer);
        if (this.mRender.prepareInputTexture(r0) == true) goto L13;
    L19:
        GlUtil.checkGlError("YMFOesToTexture2DFilter out");
        deliverToDownStream(r9);
        r9.decRef();
        return true;
    L13:
        if (this.mRender.prepareOutputTexture(this.mOutputTexture) == false) goto L19;
        this.mRender.render();
        r9.mMasterTextureId = this.mOutputTexture.getTextureId();
        r9.mImageFormat = 69;
        r9.mTextureTarget = 3553;
        Matrix.setIdentityM(r9.mMainTransformer, 0);
        if (this.mFilterContext.isUseYuvCapture() == false) goto L19;
        if (r9.mCameraFacing != 1) goto L19;
        r9.mIsPreviewMirrorEnable = !r9.mIsPreviewMirrorEnable;
        goto L19
    }
}
