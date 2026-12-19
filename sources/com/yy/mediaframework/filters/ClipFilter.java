package com.yy.mediaframework.filters;

import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class ClipFilter extends AbstractYYMediaFilter {
    private int mLastSampleHeight;
    private int mLastSampleWidth;
    public PreviewFilter mPreviewFilter;

    public ClipFilter() {
    }

    private boolean checkOutputChanged(YYMediaSample r12, int r13, int r14) {
        int r0 = r12.mEncodeWidth;
        if (r0 == 0) goto L5;
    L8:
        double r3 = (((double) this.mOutputWidth) * 1.0d) / ((double) this.mOutputHeight);
        double r7 = (((double) r0) * 1.0d) / ((double) r12.mEncodeHeight);
        if (Math.abs(r3 - r7) <= 0.01d) goto L11;
    L15:
        YMFLog.info(this, "[Encoder ]", "input size(width:%d height:%d), encode size(width:%d height:%d)", new Object[]{Integer.valueOf(r13), Integer.valueOf(r14), Integer.valueOf(r12.mEncodeWidth), Integer.valueOf(r12.mEncodeHeight)});
        StringBuilder r15 = new StringBuilder();
        r15.append("checkOutputChanged, origOutputWidth:");
        r15.append(this.mOutputWidth);
        r15.append(",origOutputHeight:");
        r15.append(this.mOutputHeight);
        double r1 = r13;
        double r9 = r14;
        if (((1.0d * r1) / r9) <= r7) goto L18;
        this.mOutputHeight = r14;
        this.mOutputWidth = (int) (r9 * r7);
    L19:
        this.mLastSampleWidth = r13;
        this.mLastSampleHeight = r14;
        r15.append(", newOutputWidth:");
        r15.append(this.mOutputWidth);
        r15.append(" newOutputHeight:");
        r15.append(this.mOutputHeight);
        YMFLog.info(this, "[Encoder ]", r15.toString());
        return true;
    L18:
        this.mOutputWidth = r13;
        this.mOutputHeight = (int) (r1 / r7);
        goto L19
    L11:
        if (r13 != this.mLastSampleWidth) goto L15;
        if (r14 != this.mLastSampleHeight) goto L15;
        return false;
    L5:
        if (r12.mEncodeHeight != 0) goto L8;
        YMFLog.error(this, "[Encoder ]", "invalid encoder width or height");
        return false;
    }

    private boolean checkOutputChanged(YYMediaSample r12, int r13, int r14, int r15) {
        int r0 = r12.mEncodeWidth;
        if (r0 == 0) goto L5;
    L8:
        double r3 = (((double) this.mOutputWidth) * 1.0d) / ((double) this.mOutputHeight);
        double r7 = (((double) r0) * 1.0d) / ((double) r12.mEncodeHeight);
        if (Math.abs(r3 - r7) <= 0.01d) goto L11;
    L15:
        YMFLog.info(this, "[Encoder ]", "input size(width:%d height:%d), encode size(width:%d height:%d), scaleMode:%d", new Object[]{Integer.valueOf(r13), Integer.valueOf(r14), Integer.valueOf(r12.mEncodeWidth), Integer.valueOf(r12.mEncodeHeight), Integer.valueOf(r15)});
        StringBuilder r16 = new StringBuilder();
        r16.append("checkOutputChanged, origOutputWidth:");
        r16.append(this.mOutputWidth);
        r16.append(",origOutputHeight:");
        r16.append(this.mOutputHeight);
        double r1 = r13;
        double r9 = r14;
        double r5 = (1.0d * r1) / r9;
        if (r15 != 0) goto L21;
        if (r5 > r7) goto L23;
    L22:
        this.mOutputHeight = r14;
        this.mOutputWidth = (int) (r9 * r7);
    L24:
        this.mLastSampleWidth = r13;
        this.mLastSampleHeight = r14;
        r16.append(", newOutputWidth:");
        r16.append(this.mOutputWidth);
        r16.append(" newOutputHeight:");
        r16.append(this.mOutputHeight);
        YMFLog.info(this, "[Encoder ]", r16.toString());
        return true;
    L23:
        this.mOutputWidth = r13;
        this.mOutputHeight = (int) (r1 / r7);
        goto L24
    L21:
        if (r5 <= r7) goto L23;
    L11:
        if (r13 != this.mLastSampleWidth) goto L15;
        if (r14 != this.mLastSampleHeight) goto L15;
        return false;
    L5:
        if (r12.mEncodeHeight != 0) goto L8;
        YMFLog.error(this, "[Encoder ]", "invalid encoder width or height");
        return false;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r3, Object r4) {
        r3.addRef();
        if (r3.mIsYUVBuffer == false) goto L10;
        if (r3.mSwapWidthHeight == false) goto L7;
        checkOutputChanged(r3, r3.mHeight, r3.mWidth);
        r3.mClipWidth = this.mOutputHeight;
        int r5 = this.mOutputWidth;
    L8:
        r3.mClipHeight = r5;
        r3.mClipX = ((r3.mWidth - r3.mClipWidth) / 2) & (-2);
        r3.mClipY = ((r3.mHeight - r3.mClipHeight) / 2) & (-2);
    L14:
        r3.mClipWidth &= -4;
        r3.mClipHeight &= -4;
        deliverToDownStream(r3);
        r3.decRef();
        return false;
    L7:
        checkOutputChanged(r3, r3.mWidth, r3.mHeight);
        r3.mClipWidth = this.mOutputWidth;
        r5 = this.mOutputHeight;
        goto L8
    L10:
        if (r3.mUseExternalVideoFrame == true) goto L12;
        checkOutputChanged(r3, r3.mWidth, r3.mHeight);
    L13:
        r3.mClipWidth = this.mOutputWidth;
        r3.mClipHeight = this.mOutputHeight;
        goto L14
    L12:
        checkOutputChanged(r3, r3.mWidth, r3.mHeight, r3.mExternalFrameScaleMode);
        goto L13
    }

    public void setPreviewFilter(PreviewFilter r1) {
        this.mPreviewFilter = r1;
    }
}
