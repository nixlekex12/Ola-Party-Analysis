package com.yy.mediaframework.filters;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.YMFTexture;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class YMFCaptureReplaceImageFilter extends AbstractYYMediaFilter {
    private boolean mBitmapChanged;
    private YMFTexture mBitmapTexture;
    private VideoLiveFilterContext mFilterContext;
    private YMFImageBuffer mI420;
    private YMFImageBuffer mImageBuffer;
    private YMFImageBuffer mNV21;
    private Bitmap mReplaceBitmap;
    private int mRotateAngle;

    public YMFCaptureReplaceImageFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    private void replaceImage(YYMediaSample r3) {
        if (r3.mMasterTextureId <= 0) goto L9;
        if (r3.mTextureTarget != 3553) goto L9;
        replaceTextrue(r3);
        return;
    L9:
        if (r3.mImageFormat != 0) goto L12;
        replaceYUV(r3);
        return;
    }

    private void replaceTextrue(YYMediaSample r9) {
        int r4 = this.mReplaceBitmap.getWidth();
        int r5 = this.mReplaceBitmap.getHeight();
        YMFTexture r0 = this.mBitmapTexture;
        if (r0 != null) goto L5;
    L10:
        YMFTexture r1 = this.mBitmapTexture;
        if (r1 == null) goto L13;
        r1.release();
        this.mBitmapTexture = null;
    L13:
        this.mBitmapTexture = new YMFTexture(this.mReplaceBitmap, 3553, r4, r5, 6408, 33984);
        GlUtil.checkGlError("replaceTextrue");
        this.mBitmapChanged = false;
    L14:
        r9.mMasterTextureId = this.mBitmapTexture.getTextureId();
        r9.mTextureTarget = this.mBitmapTexture.getTarget();
        r9.mWidth = this.mBitmapTexture.getWidth();
        r9.mHeight = this.mBitmapTexture.getHeight();
        return;
    L5:
        if (r0.getWidth() != r4) goto L10;
        if (this.mBitmapTexture.getHeight() != r5) goto L10;
        if (this.mBitmapChanged == false) goto L14;
        goto L10
    }

    private void replaceYUV(YYMediaSample r12) {
        r12.mSwapWidthHeight = false;
        r12.mCameraRotate = 0;
        r12.mCameraFacing = 0;
        int r1 = this.mReplaceBitmap.getWidth();
        int r2 = this.mReplaceBitmap.getHeight();
        YMFImageBuffer r3 = this.mImageBuffer;
        if (r3 != null) goto L5;
    L8:
        YMFImageBuffer r4 = new YMFImageBuffer(r1, r2, 36, false);
        this.mImageBuffer = r4;
        r4.mData = ByteBuffer.allocateDirect(this.mReplaceBitmap.getByteCount());
    L37:
        this.mImageBuffer.mData.rewind();     // Catch: Exception -> L34
        this.mReplaceBitmap.copyPixelsToBuffer(this.mImageBuffer.mData);     // Catch: Exception -> L34
        this.mImageBuffer.mData.rewind();     // Catch: Exception -> L34
        YMFImageBuffer r5 = this.mI420;
        if (r5 != null) goto L13;
    L16:
        this.mI420 = new YMFImageBuffer(r1, r2, 2, true);
    L17:
        byte[] r6 = this.mImageBuffer.mData.array();
        YMFImageBuffer r7 = this.mImageBuffer;
        int r8 = ImageUtil.ABGRToI420(r6, r7.mWidth, r7.mHeight, this.mI420.mData.array(), this.mI420.mData.arrayOffset(), false);
        if (r8 == 0) goto L21;
        YMFLog.error(this, "[Preproce]", " ABGRToI420 failed, return " + r8);
        r12.decRef();
        return;
    L21:
        YMFImageBuffer r9 = this.mNV21;
        if (r9 != null) goto L24;
    L27:
        this.mNV21 = new YMFImageBuffer(r1, r2, 0, true);
    L28:
        ImageUtil.I420ToNV21(this.mI420.mData.array(), this.mNV21.mData.array(), r1, r2, false);
        if (r8 == 0) goto L32;
        YMFLog.error(this, "[Preproce]", " I420ToNV21 failed, return " + r8);
        r12.decRef();
        return;
    L32:
        r12.mDataBytes = this.mNV21.mData.array();
        r12.mImageFormat = 0;
        r12.mWidth = r1;
        r12.mHeight = r2;
        return;
    L24:
        if (r9.mWidth != r1) goto L27;
        if (r9.mHeight == r2) goto L28;
    L13:
        if (r5.mWidth != r1) goto L16;
        if (r5.mHeight == r2) goto L17;
    L34:
        e = move-exception;
        YMFLog.error(this, "YMFCaptureReplaceImageFilter", "Exception: " + e.getMessage());
        return;
    L5:
        if (r3.mWidth != r1) goto L8;
        if (r3.mHeight == r2) goto L37;
        goto L8
    }

    private Bitmap rotateBitmap(Bitmap r8, float r9) {
        Matrix r5 = new Matrix();
        r5.postRotate(r9);
        int r10 = r8.getWidth();
        int r0 = r8.getHeight();
        int r2 = 0;
        if ((r8.getHeight() % 2) != 0) goto L9;
        if ((r8.getWidth() % 2) != 0) goto L9;
        int r3 = r10;
        int r4 = r0;
        int r1 = 0;
    L24:
        Bitmap r11 = Bitmap.createBitmap(r8, r1, r2, r3, r4, r5, false);
        if (r8.isRecycled() == true) goto L27;
        r8.recycle();
    L27:
        return r11;
    L9:
        if ((r8.getWidth() % 2) == 0) goto L11;
        int r12 = 1;
    L13:
        if ((r8.getWidth() % 2) == 0) goto L15;
        int r6 = r8.getWidth() - 1;
    L17:
        if ((r8.getHeight() % 2) == 0) goto L20;
        r2 = 1;
    L20:
        if ((r8.getHeight() % 2) == 0) goto L22;
        int r7 = r8.getHeight() - 1;
    L23:
        r4 = r7;
        r3 = r6;
        r1 = r12;
        goto L24
    L22:
        r7 = r8.getHeight();
        goto L23
    L15:
        r6 = r8.getWidth();
        goto L17
    L11:
        r12 = 0;
        goto L13
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[Preview ]", "setReplaceBitmap deInit... ");
        YMFTexture r0 = this.mBitmapTexture;
        if (r0 == null) goto L5;
        r0.release();
        this.mBitmapTexture = null;
    L5:
        Bitmap r1 = this.mReplaceBitmap;
        if (r1 != null) goto L8;
    L10:
        this.mReplaceBitmap = null;
        this.mRotateAngle = 0;
        this.mBitmapChanged = false;
        return;
    L8:
        if (r1.isRecycled() == true) goto L10;
        this.mReplaceBitmap.recycle();
        goto L10
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        if (r1 != null) goto L5;
        return false;
    L5:
        r1.addRef();
        if (this.mReplaceBitmap == null) goto L8;
        replaceImage(r1);
    L8:
        deliverToDownStream(r1);
        r1.decRef();
        return true;
    }

    public void setReplaceBitmap(Bitmap r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setReplaceBitmap, bitmap==null? ");
        if (r3 != null) goto L5;
        String r1 = "y";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[Preview ]", r0.toString());
        Bitmap r2 = this.mReplaceBitmap;
        if (r2 != null) goto L9;
    L11:
        this.mReplaceBitmap = null;
        if (r3 != null) goto L14;
    L16:
        this.mRotateAngle = 0;
        this.mBitmapChanged = true;
        return;
    L14:
        if (r3.isRecycled() == true) goto L16;
        this.mReplaceBitmap = r3.copy(Bitmap.Config.ARGB_8888, false);
        goto L16
    L9:
        if (r2.isRecycled() == true) goto L11;
        this.mReplaceBitmap.recycle();
        goto L11
    L5:
        r1 = "n";
        goto L6
    }
}
