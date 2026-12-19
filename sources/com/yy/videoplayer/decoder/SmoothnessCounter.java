package com.yy.videoplayer.decoder;

/* JADX INFO: loaded from: classes10.dex */
public class SmoothnessCounter {
    private int mDifSquaredSum;
    private int mDifSum;
    private long mFirstRenderMilliTs;
    private int mFrameCount;
    private long mIntervalMilliTs;
    private long mPreviousRenderMilliTs;

    public SmoothnessCounter(long r1) {
        this.mIntervalMilliTs = r1;
    }

    public double ComputeCoefficientOfVariationAndReset() {
        int r0 = this.mDifSum;
        int r5 = this.mFrameCount;
        double r1 = (((double) r0) * 1.0d) / ((double) r5);
        double r3 = Math.sqrt((((((double) this.mDifSquaredSum) + (((((double) r5) * 1.0d) * r1) * r1)) - ((((double) r0) * 2.0d) * r1)) * 1.0d) / ((double) r5)) / r1;
        ResetToInitialState();
        return r3;
    }

    public long GetIntervalMilliTs() {
        return this.mIntervalMilliTs;
    }

    public boolean RenderOneFrame(long r7, long r9) {
        long r8 = this.mFirstRenderMilliTs;
        if (r8 != 0) goto L5;
        this.mPreviousRenderMilliTs = r9;
        this.mFirstRenderMilliTs = r9;
        return false;
    L5:
        this.mFrameCount++;
        long r2 = r9 - this.mPreviousRenderMilliTs;
        this.mDifSum = (int) (((long) this.mDifSum) + r2);
        this.mDifSquaredSum = (int) (((long) this.mDifSquaredSum) + (r2 * r2));
        this.mPreviousRenderMilliTs = r9;
        if ((r9 - r8) <= this.mIntervalMilliTs) goto L10;
        return true;
    L10:
        return false;
    }

    public void ResetToInitialState() {
        this.mPreviousRenderMilliTs = 0;
        this.mFirstRenderMilliTs = 0;
        this.mFrameCount = 0;
        this.mDifSum = 0;
        this.mDifSquaredSum = 0;
    }
}
