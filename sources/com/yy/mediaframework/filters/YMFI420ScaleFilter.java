package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFI420ScaleFilter extends AbstractYYMediaFilter {
    private VideoLiveFilterContext mFilterContex;
    private YMFImageBuffer mI420ScaleTarget;

    public YMFI420ScaleFilter(VideoLiveFilterContext r1) {
        this.mFilterContex = r1;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r14, Object r15) {
        if (r14.mImageFormat != 2) goto L33;
        YMFImageBuffer r16 = r14.mI420;
        if (r16 == null) goto L33;
        if (r16.mData == null) goto L33;
        r14.addRef();
        if (r14.mCameraFacing != 1) goto L12;
        boolean r17 = r14.mIsMirrorEnable;
    L13:
        int r4 = r14.mWidth;
        int r5 = r14.mEncodeWidth;
        if (r4 == r5) goto L16;
    L19:
        YMFImageBuffer r6 = this.mI420ScaleTarget;
        if (r6 != null) goto L22;
    L25:
        this.mI420ScaleTarget = new YMFImageBuffer(r14.mEncodeWidth, r14.mEncodeHeight, 2, true);
    L26:
        byte[] r7 = r14.mI420.mData.array();
        int r8 = r14.mI420.mData.arrayOffset();
        YMFImageBuffer r9 = r14.mI420;
        int r10 = ImageUtil.I420Scale(r7, r8, r9.mWidth, r9.mHeight, this.mI420ScaleTarget.mData.array(), r14.mEncodeWidth, r14.mEncodeHeight, 0, r17);
        if (r10 != 0) goto L31;
        r14.mI420 = this.mI420ScaleTarget;
        r14.mImageFormat = 2;
        r14.mWidth = r14.mEncodeWidth;
        r14.mHeight = r14.mEncodeHeight;
        r14.mDataMirror = r17;
    L29:
        deliverToDownStream(r14);
        r14.decRef();
        return true;
    L31:
        YMFLog.error(this, "[Preproce]", "I420Scale failed, return " + r10);
        r14.mI420 = null;
        r14.decRef();
        return false;
    L22:
        if (r6.mWidth != r5) goto L25;
        if (r6.mHeight == r14.mEncodeHeight) goto L26;
    L16:
        if (r14.mHeight != r14.mEncodeHeight) goto L19;
        if (r14.mIsMirrorEnable == false) goto L29;
    L12:
        r17 = false;
    L33:
        YMFLog.error(this, "[Preproce]", "invalid I420 input buffer.");
        return false;
    }
}
