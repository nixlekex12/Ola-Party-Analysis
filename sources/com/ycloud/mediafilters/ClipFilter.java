package com.ycloud.mediafilters;

import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class ClipFilter extends AbstractYYMediaFilter {
    private boolean mInited;
    private int mLastSampleHeight;
    private int mLastSampleWidth;

    public ClipFilter() {
        this.mInited = true;
    }

    private boolean checkOutputChanged(YYMediaSample r11) {
        int r0 = r11.mEncodeWidth;
        if (r0 == 0) goto L5;
    L8:
        double r2 = (((double) this.mOutputWidth) * 1.0d) / ((double) this.mOutputHeight);
        double r6 = (((double) r0) * 1.0d) / ((double) r11.mEncodeHeight);
        if (Math.abs(r2 - r6) <= 0.001d) goto L11;
    L15:
        c.k(this, "[Preprocess]input size(%d x %d), encode size(%d x %d)", new Object[]{Integer.valueOf(r11.mWidth), Integer.valueOf(r11.mHeight), Integer.valueOf(r11.mEncodeWidth), Integer.valueOf(r11.mEncodeHeight)});
        StringBuilder r1 = new StringBuilder();
        r1.append("checkOutputChanged, origOutputWidth=");
        r1.append(this.mOutputWidth);
        r1.append(",origOutputHeight=");
        r1.append(this.mOutputHeight);
        int r3 = r11.mWidth;
        int r12 = r11.mHeight;
        if (((((double) r3) * 1.0d) / ((double) r12)) <= r6) goto L18;
        this.mOutputHeight = r12;
        this.mOutputWidth = (int) (((double) r12) * r6);
    L19:
        this.mLastSampleWidth = r3;
        this.mLastSampleHeight = r12;
        r1.append(", newOutputWidth=");
        r1.append(this.mOutputWidth);
        r1.append(" newOutputHeight=");
        r1.append(this.mOutputHeight);
        c.j(this, "[Preprocess]" + r1.toString());
        return true;
    L18:
        this.mOutputWidth = r3;
        this.mOutputHeight = (int) (((double) r3) / r6);
        goto L19
    L11:
        if (r11.mWidth != this.mLastSampleWidth) goto L15;
        if (r11.mHeight != this.mLastSampleHeight) goto L15;
        return false;
    L5:
        if (r11.mEncodeHeight != 0) goto L8;
        c.e(this, "[Preprocess]invalid encoder width or height");
        return false;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        c.j(this, "[Preprocess]ClipFilter deInit");
        this.mInited = false;
    }

    public void init() {
        c.j(this, "[Preprocess]ClipFilter init");
        this.mInited = true;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        checkOutputChanged(r1);
        if (this.mInited == false) goto L5;
        r1.mClipWidth = this.mOutputWidth;
        r1.mClipHeight = this.mOutputHeight;
        this.mLastSampleWidth = r1.mWidth;
        this.mLastSampleHeight = r1.mHeight;
    L5:
        deliverToDownStream(r1);
        return false;
    }
}
