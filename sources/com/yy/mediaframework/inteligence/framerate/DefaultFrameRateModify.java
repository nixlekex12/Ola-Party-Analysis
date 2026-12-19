package com.yy.mediaframework.inteligence.framerate;

import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class DefaultFrameRateModify implements IFrameRateModify {
    public static final String TAG = "DefaultFrameRateModify";
    private int mConfigCodeRate;
    private int mConfigFrameRate;
    private int mCurrentFrameRate;
    private int mDropCount;
    private int mDropThreshold;
    private long mLastSecondNanos;
    private long mLastTimestampNanos;
    private int mMinCodeRate;
    private boolean mNeedIntercept;
    private int mNetworkCodeRate;
    private float mNewFrameRate;
    private float mReduceFrameWeight;
    private long mStepNanos;

    static {
    }

    public DefaultFrameRateModify() {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public float getLastFrameRate() {
        return 0.0f;
    }

    public void init(int r3, int r4, int r5, float r6) {
        this.mConfigFrameRate = r3;
        this.mConfigCodeRate = r4;
        this.mMinCodeRate = r5;
        this.mReduceFrameWeight = r6;
        this.mStepNanos = 1000000000 / ((long) r3);
        this.mDropThreshold = 0;
        this.mNetworkCodeRate = r4;
        this.mCurrentFrameRate = 0;
        YMFLog.info(this, "[Encoder ]", "init cfr:%d ccr:%d mcr:%d rfw:%f", new Object[]{Integer.valueOf(r3), Integer.valueOf(this.mConfigCodeRate), Integer.valueOf(this.mMinCodeRate), Float.valueOf(this.mReduceFrameWeight)});
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public boolean onInterceptDoFrame(long r8) {
        if (this.mNeedIntercept == true) goto L5;
        return false;
    L5:
        long r2 = this.mLastTimestampNanos;
        if (r2 == (-1)) goto L14;
        if ((r8 - r2) >= this.mStepNanos) goto L14;
        int r3 = this.mDropCount;
        if (r3 > this.mDropThreshold) goto L14;
        this.mDropCount = r3 + 1;
        return true;
    L14:
        if ((r8 - this.mLastSecondNanos) <= 1000000000) goto L16;
        YMFLog.debug(this, "[Encoder ]", "mDropCount:%d", new Object[]{Integer.valueOf(this.mDropCount)});
        this.mDropCount = 0;
        this.mLastSecondNanos = r8;
    L16:
        this.mLastTimestampNanos = r8;
        return false;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentFrameRate(int r4) {
        this.mCurrentFrameRate = r4;
        if (this.mNeedIntercept == false) goto L13;
        int r0 = (int) this.mNewFrameRate;
        if (r4 <= r0) goto L8;
        int r1 = this.mDropThreshold + 1;
    L7:
        this.mDropThreshold = r1;
    L11:
        YMFLog.info(this, "[Encoder ]", "publishCurrentFrameRate currentFrameRate:%d mDropThreshold:%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.mDropThreshold)});
        return;
    L8:
        if (r4 == r0) goto L11;
        r1 = this.mDropThreshold - 1;
        goto L7
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentResolution(int r1, int r2, int r3) {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishNetworkCodeRate(int r7) {
        this.mNetworkCodeRate = r7;
        if (r7 >= this.mMinCodeRate) goto L10;
        int r0 = this.mCurrentFrameRate;
        if (r0 == 0) goto L10;
        this.mNeedIntercept = true;
        float r1 = (r0 + this.mDropThreshold) * this.mReduceFrameWeight;
        this.mNewFrameRate = r1;
        if (r1 >= 10.0f) goto L9;
        this.mNewFrameRate = 10.0f;
    L9:
        float r3 = this.mNewFrameRate;
        this.mStepNanos = (long) (1.0E9f / r3);
        YMFLog.info(this, "[Encoder ]", "publishNetworkCodeRate nfr:%f ncr:%d sn:%d", new Object[]{Float.valueOf(r3), Integer.valueOf(r7), Long.valueOf(this.mStepNanos)});
        return;
    L10:
        this.mNeedIntercept = false;
        this.mDropThreshold = 0;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void release() {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void setLastFrameRate(float r1) {
    }
}
