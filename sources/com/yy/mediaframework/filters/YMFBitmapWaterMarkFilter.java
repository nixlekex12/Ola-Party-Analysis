package com.yy.mediaframework.filters;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;
import com.yy.mediaframework.watermark.WaterMark;

/* JADX INFO: loaded from: classes8.dex */
public class YMFBitmapWaterMarkFilter extends AbstractYYMediaFilter {
    private Bitmap mBitmap;
    private Canvas mCanvas;
    private VideoLiveFilterContext mFilterContex;
    private int mFormat;
    private YMFImageBuffer mI420;
    private boolean mInited;
    private Paint mPaint;
    private YMFImageBuffer mRGBABuffer;

    public YMFBitmapWaterMarkFilter(VideoLiveFilterContext r2) {
        this.mFormat = 4;
        this.mFilterContex = r2;
    }

    private void checkUpdata(YMFImageBuffer r6) {
        YMFImageBuffer r0 = this.mRGBABuffer;
        if (r0 != null) goto L5;
    L8:
        this.mRGBABuffer = new YMFImageBuffer(r6.mWidth, r6.mHeight, 36, true);
    L9:
        Bitmap r1 = this.mBitmap;
        if (r1 != null) goto L12;
    L15:
        Bitmap r2 = this.mBitmap;
        if (r2 == null) goto L19;
        r2.recycle();
        this.mBitmap = null;
    L19:
        if (this.mCanvas == null) goto L21;
        this.mCanvas = null;
    L21:
        this.mBitmap = Bitmap.createBitmap(r6.mWidth, r6.mHeight, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        return;
    L12:
        if (r1.getWidth() != r6.mWidth) goto L15;
        if (this.mBitmap.getHeight() != r6.mHeight) goto L15;
        return;
    L5:
        if (r0.mWidth != r6.mWidth) goto L8;
        if (r0.mHeight == r6.mHeight) goto L9;
        goto L8
    }

    private boolean composeWaterMarkByI420(YYMediaSample r13) {
        if (r13.mImageFormat != 2) goto L25;
        YMFImageBuffer r0 = r13.mI420;
        if (r0 == null) goto L25;
        if (r0.mData == null) goto L25;
        r13.addRef();
        WaterMark r1 = this.mFilterContex.getWatermark();
        if (r1 != null) goto L12;
    L23:
        deliverToDownStream(r13);
        r13.decRef();
        return true;
    L12:
        if (this.mInited == true) goto L14;
        YMFImageBuffer r4 = r13.mI420;
        init(r4.mWidth, r4.mHeight);
    L14:
        checkUpdata(r13.mI420);
        byte[] r5 = r13.mI420.mData.array();
        YMFImageBuffer r6 = r13.mI420;
        int r7 = ImageUtil.I420ToABGR(r5, r6.mWidth, r6.mHeight, this.mRGBABuffer.mData.array(), YMFImageBuffer.offset(), false);
        if (r7 == 0) goto L19;
        String r2 = "I420ToABGR failed, return " + r7;
    L17:
        YMFLog.error(this, "[Preproce]", r2);
        r13.decRef();
        return false;
    L19:
        this.mRGBABuffer.mData.rewind();
        this.mBitmap.copyPixelsFromBuffer(this.mRGBABuffer.mData);
        this.mBitmap.setHasAlpha(true);
        this.mCanvas.drawBitmap(r1.bitmap, r1.offsetX, r1.offsetY, this.mPaint);
        this.mRGBABuffer.mData.rewind();
        this.mBitmap.copyPixelsToBuffer(this.mRGBABuffer.mData);
        byte[] r8 = this.mRGBABuffer.mData.array();
        YMFImageBuffer r3 = this.mRGBABuffer;
        int r9 = ImageUtil.ABGRToI420(r8, r3.mWidth, r3.mHeight, r13.mI420.mData.array(), r13.mI420.mData.arrayOffset(), false);
        if (r9 == 0) goto L22;
        r2 = "ABGRToI420 failed, return " + r9;
        goto L17
    L22:
        r13.mImageFormat = 2;
        YMFImageBuffer r10 = r13.mI420;
        YMFImageBuffer r11 = this.mRGBABuffer;
        r10.mWidth = r11.mWidth;
        r10.mHeight = r11.mHeight;
    L25:
        return false;
    }

    private boolean composeWaterMarkByRgba(YYMediaSample r12) {
        if (r12.mImageFormat != 36) goto L28;
        YMFImageBuffer r0 = r12.mRGBA;
        if (r0 == null) goto L28;
        if (r0.mData == null) goto L28;
        r12.addRef();
        WaterMark r1 = this.mFilterContex.getWatermark();
        if (r1 != null) goto L12;
    L26:
        deliverToDownStream(r12);
        r12.decRef();
        return true;
    L12:
        if (this.mInited == true) goto L14;
        YMFImageBuffer r3 = r12.mRGBA;
        init(r3.mWidth, r3.mHeight);
    L14:
        checkUpdata(r12.mRGBA);
        YMFImageBuffer r4 = this.mI420;
        if (r4 == null) goto L20;
        int r5 = r4.mWidth;
        YMFImageBuffer r6 = this.mRGBABuffer;
        if (r5 != r6.mWidth) goto L20;
        if (r4.mHeight != r6.mHeight) goto L20;
    L21:
        r12.mRGBA.mData.rewind();
        this.mBitmap.copyPixelsFromBuffer(r12.mRGBA.mData);
        this.mBitmap.setHasAlpha(true);
        this.mCanvas.drawBitmap(r1.bitmap, r1.offsetX, r1.offsetY, this.mPaint);
        this.mRGBABuffer.mData.rewind();
        this.mBitmap.copyPixelsToBuffer(this.mRGBABuffer.mData);
        byte[] r7 = this.mRGBABuffer.mData.array();
        YMFImageBuffer r2 = this.mRGBABuffer;
        int r8 = ImageUtil.ABGRToI420(r7, r2.mWidth, r2.mHeight, this.mI420.mData.array(), this.mI420.mData.arrayOffset(), false);
        if (r8 == 0) goto L25;
        YMFLog.error(this, "[Preproce]", "ABGRToI420 failed, return " + r8);
        r12.decRef();
        return false;
    L25:
        r12.mImageFormat = 2;
        YMFImageBuffer r9 = this.mI420;
        r12.mI420 = r9;
        YMFImageBuffer r10 = this.mRGBABuffer;
        r9.mWidth = r10.mWidth;
        r9.mHeight = r10.mHeight;
    L20:
        YMFImageBuffer r11 = this.mRGBABuffer;
        this.mI420 = new YMFImageBuffer(r11.mWidth, r11.mHeight, 2, true);
    L28:
        return false;
    }

    private void init(int r4, int r5) {
        if (this.mBitmap != null) goto L6;
        this.mBitmap = Bitmap.createBitmap(r4, r5, Bitmap.Config.ARGB_8888);
    L6:
        if (this.mCanvas != null) goto L9;
        this.mCanvas = new Canvas(this.mBitmap);
    L9:
        if (this.mPaint != null) goto L12;
        this.mPaint = new Paint();
    L12:
        if (this.mRGBABuffer != null) goto L14;
        this.mRGBABuffer = new YMFImageBuffer(r4, r5, 36, true);
    L14:
        this.mInited = true;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        if (this.mCanvas == null) goto L5;
        this.mCanvas = null;
    L5:
        Bitmap r0 = this.mBitmap;
        if (r0 == null) goto L9;
        r0.recycle();
        this.mBitmap = null;
    L9:
        if (this.mPaint == null) goto L12;
        this.mPaint = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        int r4 = r2.mImageFormat;
        if (r4 != 2) goto L6;
        composeWaterMarkByI420(r2);
        return true;
    L6:
        if (r4 != 36) goto L11;
        composeWaterMarkByRgba(r2);
        return true;
    L11:
        return true;
    }
}
