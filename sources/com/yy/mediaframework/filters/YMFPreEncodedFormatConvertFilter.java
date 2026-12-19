package com.yy.mediaframework.filters;

import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.MediaCodecUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFPreEncodedFormatConvertFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContex;
    private YMFImageBuffer mI420;
    private YMFImageBuffer mNV12;
    private int mTargetEncodedFormat;

    public YMFPreEncodedFormatConvertFilter(VideoLiveFilterContext r2) {
        this.mTargetEncodedFormat = 2;
        this.mFilterContex = r2;
    }

    public boolean converI420ToNV12(YYMediaSample r9) {
        YMFImageBuffer r0 = this.mNV12;
        if (r0 == null) goto L8;
        int r2 = r0.mWidth;
        YMFImageBuffer r3 = r9.mI420;
        if (r2 != r3.mWidth) goto L8;
        if (r0.mHeight != r3.mHeight) goto L8;
    L9:
        byte[] r4 = r9.mI420.mData.array();
        int r5 = r9.mI420.mData.arrayOffset();
        YMFImageBuffer r1 = r9.mI420;
        int r6 = ImageUtil.I420ToNV12(r4, r5, r1.mWidth, r1.mHeight, this.mNV12.mData.array(), false);
        if (r6 == 0) goto L13;
        YMFLog.error(this, "[Preproce]", " I420ToNV12 failed, return " + r6);
        r9.decRef();
        return false;
    L13:
        r9.mNV12 = this.mNV12;
        r9.mImageFormat = 1;
        return true;
    L8:
        YMFImageBuffer r7 = r9.mI420;
        this.mNV12 = new YMFImageBuffer(r7.mWidth, r7.mHeight, 1, true);
        goto L9
    }

    public boolean converRgbaToI420(YYMediaSample r10) {
        YMFImageBuffer r0 = this.mI420;
        if (r0 == null) goto L8;
        int r3 = r0.mWidth;
        YMFImageBuffer r4 = r10.mRGBA;
        if (r3 != r4.mWidth) goto L8;
        if (r0.mHeight != r4.mHeight) goto L8;
    L9:
        byte[] r5 = r10.mRGBA.mData.array();
        YMFImageBuffer r1 = r10.mRGBA;
        int r2 = ImageUtil.ABGRToI420(r5, r1.mWidth, r1.mHeight, this.mI420.mData.array(), this.mI420.mData.arrayOffset(), false);
        if (r2 == 0) goto L13;
        YMFLog.error(this, "[Preproce]", " ABGRToI420 failed, return " + r2);
        r10.decRef();
        return false;
    L13:
        r10.mI420 = this.mI420;
        r10.mImageFormat = 2;
        return true;
    L8:
        YMFImageBuffer r6 = r10.mRGBA;
        this.mI420 = new YMFImageBuffer(r6.mWidth, r6.mHeight, 2, true);
        goto L9
    }

    public boolean converRgbaToNV12(YYMediaSample r9) {
        converRgbaToI420(r9);
        YMFImageBuffer r0 = this.mNV12;
        if (r0 == null) goto L8;
        int r2 = r0.mWidth;
        YMFImageBuffer r3 = r9.mI420;
        if (r2 != r3.mWidth) goto L8;
        if (r0.mHeight != r3.mHeight) goto L8;
    L9:
        byte[] r4 = this.mI420.mData.array();
        int r5 = this.mI420.mData.arrayOffset();
        YMFImageBuffer r1 = this.mI420;
        int r6 = ImageUtil.I420ToNV12(r4, r5, r1.mWidth, r1.mHeight, this.mNV12.mData.array(), false);
        if (r6 == 0) goto L13;
        YMFLog.error(this, "[Preproce]", " I420ToNV12 failed, return " + r6);
        r9.decRef();
        return false;
    L13:
        r9.mNV12 = this.mNV12;
        r9.mImageFormat = 1;
        return true;
    L8:
        YMFImageBuffer r7 = r9.mI420;
        this.mNV12 = new YMFImageBuffer(r7.mWidth, r7.mHeight, 1, true);
        goto L9
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        VideoEncoderType r6 = this.mFilterContex.getVideoEncoderConfig().mEncodeType;
        VideoEncoderType r0 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r6 == r0) goto L10;
        int r7 = MediaCodecUtil.instance().getColorFormat(this.mFilterContex.getVideoEncoderConfig().mEncodeType);
        if (r7 <= 0) goto L13;
        if (MediaCodecUtil.isSemiPlanar(r7) == false) goto L13;
        this.mTargetEncodedFormat = 1;
    L13:
        if (r4.mImageFormat != this.mTargetEncodedFormat) goto L16;
        return false;
    L16:
        r4.addRef();
        int r8 = this.mTargetEncodedFormat;
        if (r8 == 2) goto L19;
        if (r8 != 1) goto L39;
        int r9 = r4.mImageFormat;
        if (r9 != 36) goto L33;
        YMFImageBuffer r1 = r4.mRGBA;
        if (r1 == null) goto L33;
        if (r1.mData == null) goto L33;
        converRgbaToNV12(r4);
    L33:
        if (r9 != 2) goto L39;
        YMFImageBuffer r10 = r4.mI420;
        if (r10 == null) goto L39;
        if (r10.mData == null) goto L39;
        converI420ToNV12(r4);
    L39:
        deliverToDownStream(r4);
        r4.decRef();
        return true;
    L19:
        if (r4.mImageFormat != 36) goto L39;
        YMFImageBuffer r11 = r4.mRGBA;
        if (r11 == null) goto L39;
        if (r11.mData == null) goto L39;
        converRgbaToI420(r4);
        goto L39
    L10:
        if (this.mFilterContex.getVideoEncoderConfig().mEncodeType != r0) goto L13;
        this.mTargetEncodedFormat = 2;
        goto L13
    }
}
