package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.IRender;
import com.yy.mediaframework.opengles.YMFRender;
import com.yy.mediaframework.opengles.YMFTexture;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFNV21ToTextureFilter extends AbstractYYMediaFilter {
    private int mCameraFacing;
    private VideoLiveFilterContext mFilterContext;
    private boolean mInited;
    private YMFImageBuffer mNv21Buffer;
    private IRender mNv21Render;
    private int mRotateAngle;
    private YMFTexture mYuvTargetTexture;

    public YMFNV21ToTextureFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    private void checkUpdate(YYMediaSample r14) {
        int r0 = this.mImageWidth;
        int r1 = r14.mWidth;
        if (r0 == r1) goto L5;
    L8:
        this.mImageWidth = r1;
        this.mImageHeight = r14.mHeight;
        YMFTexture r2 = this.mYuvTargetTexture;
        if (r2 == null) goto L12;
        r2.release();
        this.mYuvTargetTexture = null;
    L12:
        if (r14.mSwapWidthHeight == false) goto L14;
        YMFTexture r3 = new YMFTexture(3553, this.mImageHeight, this.mImageWidth, 6408, 33984);
    L15:
        this.mYuvTargetTexture = r3;
    L16:
        int r4 = this.mCameraFacing;
        int r5 = r14.mCameraFacing;
        if (r4 == r5) goto L19;
    L20:
        setRenderParam(r5, r14.mCameraRotate, r14.mWidth, r14.mHeight);
        return;
    L19:
        if (this.mRotateAngle != r14.mCameraRotate) goto L20;
        return;
    L14:
        r3 = new YMFTexture(3553, this.mImageWidth, this.mImageHeight, 6408, 33984);
        goto L15
    L5:
        if (this.mImageHeight != r14.mHeight) goto L8;
        if (this.mRotateAngle == r14.mCameraRotate) goto L16;
        goto L8
    }

    private void init(int r9, int r10, int r11, int r12, int r13, boolean r14) {
        this.mImageWidth = r9;
        this.mImageHeight = r10;
        this.mNv21Render = new YMFRender(YMFRender.imageFormatToProgramType(r11));
        setRenderParam(r13, r12, r9, r10);
        if (r14 == false) goto L5;
        YMFTexture r6 = new YMFTexture(3553, r10, r9, 6408, 33984);
    L6:
        this.mYuvTargetTexture = r6;
        this.mInited = true;
        return;
    L5:
        r6 = new YMFTexture(3553, r9, r10, 6408, 33984);
        goto L6
    }

    private boolean renderNv21ToTexture(YYMediaSample r7) {
        if (r7.mDataBytes != null) goto L5;
    L27:
        YMFLog.error(this, "[Preproce]", " need NV21 input. ");
        return false;
    L5:
        if (r7.mImageFormat != 0) goto L27;
        GlUtil.checkGlError("YMFNV21ToTextureFilter renderNv21ToTexture enter ");
        if (r7.mSwapWidthHeight == false) goto L10;
        int r0 = r7.mHeight;
        int r2 = r7.mWidth;
    L11:
        GLES20.glViewport(0, 0, r0, r2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        YMFImageBuffer r1 = this.mNv21Buffer;
        if (r1 != null) goto L14;
    L17:
        this.mNv21Buffer = new YMFImageBuffer(r7.mWidth, r7.mHeight, 0, true);
    L18:
        System.arraycopy(r7.mDataBytes, 0, this.mNv21Buffer.mData.array(), this.mNv21Buffer.mData.arrayOffset(), r7.mDataBytes.length);
        if (this.mNv21Render.prepareInputImageData(this.mNv21Buffer) == true) goto L21;
    L25:
        GlUtil.checkGlError("YMFNV21ToTextureFilter renderNv21ToTexture out");
        return true;
    L21:
        if (this.mNv21Render.prepareOutputTexture(this.mYuvTargetTexture) == false) goto L25;
        this.mNv21Render.render();
        r7.mMasterTextureId = this.mYuvTargetTexture.getTextureId();
        r7.mTextureTarget = 3553;
        r7.mImageFormat = 69;
        Matrix.setIdentityM(r7.mMainTransformer, 0);
        if (r7.mSwapWidthHeight == false) goto L25;
        YMFImageBuffer r3 = this.mNv21Buffer;
        r7.mWidth = r3.mHeight;
        r7.mHeight = r3.mWidth;
        int r4 = r7.mClipWidth;
        r7.mClipWidth = r7.mClipHeight;
        r7.mClipHeight = r4;
        r7.mSwapWidthHeight = false;
        goto L25
    L14:
        if (r1.mWidth != r7.mWidth) goto L17;
        if (r1.mHeight == r7.mHeight) goto L18;
    L10:
        r0 = r7.mWidth;
        r2 = r7.mHeight;
        goto L11
    }

    private void setRenderParam(int r4, int r5, int r6, int r7) {
        if (r4 != 1) goto L5;
        int r1 = (360 - r5) % 360;
    L6:
        this.mNv21Render.rotate(r1);
        this.mRotateAngle = r5;
        this.mCameraFacing = r4;
        this.mNv21Render.flipReset();
        if (this.mFilterContext.isYuvTextureMode() == false) goto L17;
        if (r4 != 1) goto L10;
        this.mNv21Render.flipVertical();
        this.mNv21Render.flipHorizontal();
    L10:
        if (r4 == 0) goto L12;
    L14:
        if (r4 != 0) goto L22;
        if (r5 != 0) goto L23;
    L19:
        this.mNv21Render.flipVertical();
        return;
    L23:
        return;
    L22:
        return;
    L12:
        if (r5 != 90) goto L14;
        this.mNv21Render.flipHorizontal();
        goto L14
    L17:
        if (r4 != 1) goto L24;
        if (r6 > r7) goto L19;
        this.mNv21Render.flipHorizontal();
        return;
    L24:
        return;
    L5:
        r1 = r5 % 360;
        goto L6
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[Preproce]", "deInit start.");
        super.deInit();
        if (this.mNv21Buffer == null) goto L5;
        this.mNv21Buffer = null;
    L5:
        YMFTexture r1 = this.mYuvTargetTexture;
        if (r1 == null) goto L8;
        r1.release();
        this.mYuvTargetTexture = null;
    L8:
        IRender r2 = this.mNv21Render;
        if (r2 == null) goto L11;
        r2.release();
    L11:
        YMFLog.info(this, "[Preproce]", "deInit done.");
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r8, Object r9) {
        r8.addRef();
        if (this.mInited == true) goto L5;
        init(r8.mWidth, r8.mHeight, r8.mImageFormat, r8.mCameraRotate, r8.mCameraFacing, r8.mSwapWidthHeight);
    L5:
        checkUpdate(r8);
        if (renderNv21ToTexture(r8) == false) goto L8;
        deliverToDownStream(r8);
    L8:
        r8.decRef();
        return true;
    }
}
