package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFNV21ToABGRFilter extends AbstractYYMediaFilter {
    private byte[] ABGRTargetData;
    private byte[] ARGB;
    private byte[] ARGBScaleData;
    private VideoLiveFilterContext mFilterContext;

    public YMFNV21ToABGRFilter(VideoLiveFilterContext r1) {
        this.mFilterContext = r1;
    }

    public boolean convertNV21ToABGR(YYMediaSample r13) {
        byte[] r0 = this.ARGB;
        if (r0 != null) goto L5;
    L6:
        this.ARGB = new byte[(r13.mHeight * r13.mWidth) * 4];
    L7:
        int r1 = r13.mWidth;
        int r2 = r13.mHeight;
        if (r13.mSwapWidthHeight == false) goto L10;
        int r3 = r1;
        int r9 = r2;
    L11:
        byte[] r4 = this.ARGBScaleData;
        if (r4 != null) goto L14;
    L15:
        this.ARGBScaleData = new byte[(r3 * r9) * 4];
    L16:
        byte[] r5 = this.ABGRTargetData;
        if (r5 != null) goto L19;
    L20:
        this.ABGRTargetData = new byte[(r3 * r9) * 4];
    L22:
        if (r13.mCameraFacing != 1) goto L24;
        int r6 = 360 - r13.mCameraRotate;
    L25:
        int r7 = ImageUtil.NV21ToARGB(r13.mDataBytes, r1, r2, this.ARGB);
        if (r7 == 0) goto L30;
        StringBuilder r14 = new StringBuilder();
        String r8 = "NV21ToARGB failed, return ";
    L28:
        r14.append(r8);
        r14.append(r7);
        YMFLog.error(this, "[Preproce]", r14.toString());
        return false;
    L30:
        r7 = ImageUtil.ARGBRatation(this.ARGB, r13.mWidth, r13.mHeight, this.ARGBScaleData, r6);
        if (r7 == 0) goto L33;
        r14 = new StringBuilder();
        r8 = "ScaleAndRatationARGB failed, return ";
        goto L28
    L33:
        int r10 = r9 * 4;
        r7 = ImageUtil.ARGBToABGR(this.ARGBScaleData, r10, this.ABGRTargetData, r10, r9, r3);
        if (r7 == 0) goto L36;
        r14 = new StringBuilder();
        r8 = "ARGBToABGR failed, return ";
        goto L28
    L36:
        r13.mWidth = r9;
        r13.mHeight = r3;
        r13.mRGBABytes = this.ABGRTargetData;
        r13.mImageFormat = 36;
        return true;
    L24:
        r6 = r13.mCameraRotate;
        goto L25
    L19:
        if (r5.length == ((r3 * r9) * 4)) goto L22;
    L14:
        if (r4.length == ((r3 * r9) * 4)) goto L16;
    L10:
        r9 = r1;
        r3 = r2;
        goto L11
    L5:
        if (r0.length == ((r13.mWidth * r13.mHeight) * 4)) goto L7;
        goto L6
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
        if (convertNV21ToABGR(r1) == true) goto L12;
        r1.decRef();
        return false;
    }
}
