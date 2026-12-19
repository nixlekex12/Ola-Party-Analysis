package com.ycloud.mediafilters;

import com.ycloud.gpuimagefilter.param.x;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class TimeEffectFilter extends AbstractYYMediaFilter {
    private long mLastVideoFrameReceiveDts;
    private long mLastVideoFrameReceiveStamp;
    private long mLastVideoFrameSetDts;
    private long mLastVideoFrameSetPts;
    private float mVideoSpeed;

    public TimeEffectFilter() {
        this.mVideoSpeed = 1.0f;
    }

    public void init() {
        this.mLastVideoFrameReceiveStamp = 0;
        this.mLastVideoFrameSetPts = 0;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r8, Object r9) {
        if (x.d().e() == false) goto L10;
        float r10 = x.d().c(r8.mYYPtsMillions);
        if (this.mVideoSpeed != r10) goto L7;
    L9:
        long r0 = r8.mAndoridPtsNanos;
        float r11 = r0 - this.mLastVideoFrameReceiveStamp;
        float r2 = this.mVideoSpeed;
        long r3 = ((long) (r11 / r2)) + this.mLastVideoFrameSetPts;
        r8.mAndoridPtsNanos = r3;
        this.mLastVideoFrameSetPts = r3;
        this.mLastVideoFrameReceiveStamp = r0;
        long r1 = r8.mDtsMillions;
        long r4 = ((long) ((r1 - this.mLastVideoFrameReceiveDts) / r2)) + this.mLastVideoFrameSetDts;
        r8.mDtsMillions = r4;
        this.mLastVideoFrameSetDts = r4;
        this.mLastVideoFrameReceiveDts = r1;
        goto L10
    L7:
        if (r8.mFrameType == 2) goto L9;
        c.l("TimeEffectFilter", " speed change from " + this.mVideoSpeed + " to " + r10);
        this.mVideoSpeed = r10;
    L10:
        deliverToDownStream(r8);
        return false;
    }
}
