package com.yy.mediaframework.inteligence.framerate;

import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class NewFixedFrameRateModify implements IFrameRateModify {
    public static final String TAG = "NewFixedFrameRateModify";
    private int mConfigCodeRate;
    private int mConfigFrameRate;
    private int mCurrentFrameRate;
    private int mFixedFrameRate;
    private long mLastTimestampNanos;
    private boolean mNeedIntercept;
    private float mNewFrameRate;
    private long mStepNanos;

    static {
    }

    public NewFixedFrameRateModify() {
        this.mNeedIntercept = true;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public float getLastFrameRate() {
        return 0.0f;
    }

    public void init(int r5, int r6, int r7) {
        this.mConfigFrameRate = r5;
        this.mConfigCodeRate = r6;
        this.mStepNanos = 1000000000 / ((long) r5);
        this.mCurrentFrameRate = 0;
        this.mFixedFrameRate = r7;
        YMFLog.info(this, "[Encoder ]", "init cfr:%d ccr:%d ffr:%d", new Object[]{Integer.valueOf(r5), Integer.valueOf(this.mConfigCodeRate), Integer.valueOf(this.mFixedFrameRate)});
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public boolean onInterceptDoFrame(long r8) {
        if (this.mNeedIntercept == true) goto L5;
        return false;
    L5:
        long r0 = this.mStepNanos;
        long r2 = System.nanoTime();
        long r4 = this.mLastTimestampNanos;
        long r1 = r0 - (r2 - r4);
        if (r4 != (-1)) goto L8;
    L14:
        this.mLastTimestampNanos = System.nanoTime();
        return true;
    L8:
        if (r1 <= 0) goto L14;
        Thread.sleep(r1 / 1000000);     // Catch: InterruptedException -> L12
    L12:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "sleep exception:%s", new Object[]{e});
        goto L14
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentFrameRate(int r1) {
        this.mCurrentFrameRate = r1;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentResolution(int r1, int r2, int r3) {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishNetworkCodeRate(int r5) {
        float r0 = this.mFixedFrameRate;
        this.mNewFrameRate = r0;
        if (r0 >= 10.0f) goto L5;
        this.mNewFrameRate = 10.0f;
    L5:
        float r1 = this.mNewFrameRate;
        this.mStepNanos = (long) (1.0E9f / r1);
        YMFLog.info(this, "[Encoder ]", "publishNetworkCodeRate nfr:%f ncr:%d sn:%d", new Object[]{Float.valueOf(r1), Integer.valueOf(r5), Long.valueOf(this.mStepNanos)});
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void release() {
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void setLastFrameRate(float r1) {
    }
}
