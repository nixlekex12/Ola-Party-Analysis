package com.yy.mediaframework.filters;

import com.yy.base.taskexecutor.hook.h;
import com.yy.mediaframework.model.YYMediaSample;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class FPSFlowCtrlFilter extends AbstractYYMediaFilter {
    private YYMediaSample mCurrentMediaSample;
    private Timer mFPSTimer;
    private VideoLiveFilterContext mFilterContext;
    private AtomicBoolean mInited;
    private long mLastSampleYYPtsMS;

    FPSFlowCtrlFilter(VideoLiveFilterContext r3) {
        this.mInited = new AtomicBoolean(false);
        this.mLastSampleYYPtsMS = 0;
        this.mCurrentMediaSample = null;
        this.mFilterContext = r3;
    }

    static /* synthetic */ void access$000(FPSFlowCtrlFilter r0) {
        r0.onEncodeFrame();
    }

    static /* synthetic */ VideoLiveFilterContext access$100(FPSFlowCtrlFilter r0) {
        return r0.mFilterContext;
    }

    private void onEncodeFrame() {
        YYMediaSample r0 = this.mCurrentMediaSample;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mLastSampleYYPtsMS != r0.mYYPtsMillions) goto L7;
        return;
    L7:
        if (this.mInited.get() == false) goto L13;
        YYMediaSample r1 = this.mCurrentMediaSample;
        this.mLastSampleYYPtsMS = r1.mYYPtsMillions;
        deliverToDownStream(r1);
        this.mCurrentMediaSample.decRef();
        this.mCurrentMediaSample = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        this.mInited.set(false);
        this.mFPSTimer.cancel();
        YYMediaSample r0 = this.mCurrentMediaSample;
        if (r0 == null) goto L6;
        r0.decRef();
        this.mCurrentMediaSample = null;
        return;
    }

    public void init() {
        h r0 = new h("\u200bcom.yy.mediaframework.filters.FPSFlowCtrlFilter", "com.yy.mediaframework.filters.FPSFlowCtrlFilter#init");
        this.mFPSTimer = r0;
        r0.schedule(new AnonymousClass1(this), 0, 1000 / this.mFilterContext.getVideoEncoderConfig().mFrameRate);
        this.mInited.set(true);
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        YYMediaSample r3 = this.mCurrentMediaSample;
        if (r3 == null) goto L5;
        r3.decRef();
    L5:
        this.mCurrentMediaSample = r1;
        r1.addRef();
        return false;
    }
}
