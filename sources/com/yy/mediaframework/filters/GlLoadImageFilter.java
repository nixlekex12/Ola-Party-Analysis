package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.GLUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class GlLoadImageFilter extends AbstractYYMediaFilter {
    private boolean mInited;
    private int mTextureId;
    private boolean mbPBOSupport;

    public GlLoadImageFilter() {
        this.mTextureId = -1;
    }

    private void init(int r11, int r12, Buffer r13) {
        this.mImageWidth = r11;
        this.mImageHeight = r12;
        YMFLog.info(this, "[Util    ]", "GlLoadImageFilter init");
        int r14 = GLUtil.genTexture(3553, this.mImageWidth, this.mImageHeight);
        this.mTextureId = r14;
        GLES20.glBindTexture(3553, r14);
        GLES20.glTexImage2D(3553, 0, 6408, this.mImageWidth, this.mImageHeight, 0, 6408, 5121, r13);
        GLES20.glBindTexture(3553, 0);
        this.mInited = true;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[Util    ]", "GlLoadImageFilter deInit");
        int r0 = this.mTextureId;
        if (r0 <= 0) goto L5;
        GLES20.glDeleteTextures(1, new int[]{r0}, 0);
        this.mTextureId = -1;
    L5:
        this.mInited = false;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r13, Object r14) {
        ByteBuffer r15 = r13.mDataByteBuffer;
        if (r15 != null) goto L5;
    L17:
        return false;
    L5:
        if (r15.remaining() == 0) goto L17;
        if (r13.mWidth == this.mImageWidth) goto L10;
    L15:
        YMFLog.info(this, "[Util    ]", "GlLoadImageFilter image size update, origWidth:" + this.mImageWidth + " origHeight:" + this.mImageHeight + " newWidth:" + r13.mWidth + " newHeight:" + r13.mHeight + " imageDataSize:" + r13.mDataByteBuffer.remaining());
        this.mImageWidth = r13.mWidth;
        this.mImageHeight = r13.mHeight;
        deInit();
        init(this.mImageWidth, this.mImageHeight, r13.mDataByteBuffer);
    L16:
        r13.mMasterTextureId = this.mTextureId;
        r13.mTextureTarget = 3553;
        float[] r16 = Constant.mtxIdentity;
        float[] r1 = r13.mMainTransformer;
        System.arraycopy(r16, 0, r1, 0, r1.length);
        r13.mDataByteBuffer = null;
        deliverToDownStream(r13);
        goto L17
    L10:
        if (r13.mHeight != this.mImageHeight) goto L15;
        if (this.mbPBOSupport == true) goto L16;
        GLES20.glBindTexture(3553, this.mTextureId);
        GLES20.glTexSubImage2D(3553, 0, 0, 0, this.mImageWidth, this.mImageHeight, 6408, 5121, r13.mDataByteBuffer);
        GLES20.glBindTexture(3553, 0);
        goto L16
    }
}
