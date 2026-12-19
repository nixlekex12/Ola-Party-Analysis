package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YMFImageBuffer;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.ImageUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFABGRScaleFilter extends AbstractYYMediaFilter {
    private int mClipH;
    private int mClipW;
    private int mClipX;
    private int mClipY;
    private VideoLiveFilterContext mFilterContex;
    private byte[] mRGBAConvert;
    private YMFImageBuffer mRGBAScale;
    private int mScaleH;
    private int mScaleW;

    public YMFABGRScaleFilter(VideoLiveFilterContext r1) {
        this.mFilterContex = r1;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r22, Object r23) {
        if (r22.mImageFormat == 36) goto L5;
        return false;
    L5:
        if (r22.mRGBABytes == null) goto L66;
        r22.addRef();
        boolean r5 = true;
        if (r22.mCameraFacing == 1) goto L10;
    L12:
        boolean r2 = false;
    L13:
        int r6 = r22.mWidth;
        int r7 = r22.mEncodeWidth;
        if (r6 != r7) goto L34;
        int r8 = r22.mHeight;
        int r9 = r22.mEncodeHeight;
        if (r8 != r9) goto L34;
        if (r2 == true) goto L34;
        YMFImageBuffer r10 = this.mRGBAScale;
        if (r10 != null) goto L22;
    L25:
        this.mRGBAScale = new YMFImageBuffer(r22.mEncodeWidth, r22.mEncodeHeight, 36, true);
    L26:
        this.mRGBAScale.mData.put(r22.mRGBABytes, 0, (r22.mEncodeWidth * r22.mEncodeHeight) * 4);
        YMFImageBuffer r11 = this.mRGBAScale;
        r22.mRGBA = r11;
        r22.mCliped = true;
        if (r2 == true) goto L29;
        r5 = r22.mDataMirror;
    L33:
        r22.mDataMirror = r5;
        r22.mImageFormat = 36;
        r11.mWidth = r22.mEncodeWidth;
        r11.mHeight = r22.mEncodeHeight;
    L63:
        deliverToDownStream(r22);
    L53:
        r22.decRef();
        return false;
    L29:
        if (r22.mDataMirror == false) goto L33;
        r5 = false;
        goto L33
    L22:
        if (r10.mWidth != r7) goto L25;
        if (r10.mHeight == r9) goto L26;
    L34:
        YMFImageBuffer r12 = this.mRGBAScale;
        if (r12 != null) goto L37;
    L40:
        this.mRGBAScale = new YMFImageBuffer(r22.mEncodeWidth, r22.mEncodeHeight, 36, true);
    L41:
        int r13 = r22.mEncodeWidth;
        int r14 = r22.mHeight;
        int r15 = r13 * r14;
        int r16 = r22.mEncodeHeight;
        int r17 = r22.mWidth;
        if (r15 <= (r16 * r17)) goto L44;
        int r3 = (int) ((((((double) r13) * 1.0d) / ((double) r17)) * ((double) r14)) + 0.5d);
        this.mScaleH = r3;
        this.mScaleW = r13;
        this.mClipX = 0;
        int r4 = (r3 - r16) / 2;
    L45:
        this.mClipY = r4;
        this.mClipH = r16;
        this.mClipW = r13;
        byte[] r18 = this.mRGBAConvert;
        if (r18 != null) goto L48;
    L49:
        this.mRGBAConvert = new byte[(this.mScaleW * this.mScaleH) * 4];
    L50:
        this.mRGBAScale.mData.rewind();
        int r19 = ImageUtil.ABGRScaleClip(r22.mRGBABytes, r22.mWidth, r22.mHeight, this.mRGBAConvert, this.mScaleW, this.mScaleH, this.mClipX, this.mClipY, this.mClipW, this.mClipH, this.mRGBAScale.mData.array(), YMFImageBuffer.offset(), 1, r2);
        if (r19 == 0) goto L55;
        YMFLog.error(this, "[Preproce]", "ABGRScaleClip failed, return " + r19);
        goto L53
    L55:
        YMFImageBuffer r20 = this.mRGBAScale;
        r22.mRGBA = r20;
        r22.mCliped = true;
        if (r2 == true) goto L58;
        r5 = r22.mDataMirror;
    L62:
        r22.mDataMirror = r5;
        r22.mImageFormat = 36;
        r20.mWidth = r22.mEncodeWidth;
        r20.mHeight = r22.mEncodeHeight;
        goto L63
    L58:
        if (r22.mDataMirror == false) goto L62;
        r5 = false;
        goto L62
    L48:
        if (r18.length == ((this.mScaleW * this.mScaleH) * 4)) goto L50;
    L44:
        this.mScaleH = r16;
        int r21 = (int) ((((((double) r16) * 1.0d) / ((double) r14)) * ((double) r17)) + 0.5d);
        this.mScaleW = r21;
        this.mClipX = (r21 - r13) / 2;
        r4 = 0;
        goto L45
    L37:
        if (r12.mWidth != r7) goto L40;
        if (r12.mHeight == r22.mEncodeHeight) goto L41;
    L10:
        if (r22.mIsMirrorEnable == r22.mDataMirror) goto L12;
        r2 = true;
        goto L13
    L66:
        return false;
    }
}
