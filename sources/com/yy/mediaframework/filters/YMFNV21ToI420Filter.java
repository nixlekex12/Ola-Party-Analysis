package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFNV21ToI420Filter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContext;
    private YMFImageBuffer mI420;

    public YMFNV21ToI420Filter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    private boolean cpuConvertCropRotate(YYMediaSample r24) {
        if (r24.mImageFormat == 0) goto L6;
        YMFLog.error(this, "[Preproce]", "invalid YUVFormat, need NV21.");
        return false;
    L6:
        int r2 = r24.mClipWidth;
        int r5 = r24.mClipHeight;
        if (r24.mSwapWidthHeight == false) goto L9;
        r5 = r2;
        r2 = r5;
    L9:
        YMFImageBuffer r6 = this.mI420;
        if (r6 != null) goto L12;
    L15:
        this.mI420 = new YMFImageBuffer(r2, r5, 2, true);
    L17:
        if (r24.mCameraFacing != 1) goto L19;
        int r7 = 360 - r24.mCameraRotate;
    L20:
        byte[] r9 = r24.mDataBytes;
        int r3 = ImageUtil.ConvertToI420Ex(r9, 0, r9.length, this.mI420.mData.array(), this.mI420.mData.arrayOffset(), r24.mClipX, r24.mClipY, r24.mWidth, r24.mHeight, r24.mClipWidth, r24.mClipHeight, r7, 0);
        if (r3 == 0) goto L24;
        YMFLog.error(this, "[Preproce]", "ConvertToI420Ex failed, return " + r3);
        return false;
    L24:
        r24.mWidth = r2;
        r24.mHeight = r5;
        r24.mCliped = true;
        r24.mI420 = this.mI420;
        r24.mImageFormat = 2;
        return true;
    L19:
        r7 = r24.mCameraRotate;
        goto L20
    L12:
        if (r6.mWidth != r2) goto L15;
        if (r6.mHeight == r5) goto L17;
        goto L15
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        r1.addRef();
        if (r1.mUseGPUBeauty == false) goto L5;
    L12:
        deliverToDownStream(r1);
        r1.decRef();
        return true;
    L5:
        if (r1.mIsYUVBuffer == false) goto L12;
        if (r1.mDataBytes == null) goto L12;
        if (cpuConvertCropRotate(r1) == true) goto L12;
        r1.decRef();
        return false;
    }
}
