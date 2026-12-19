package com.tradplus.ads.base.common;

/* JADX INFO: loaded from: classes4.dex */
public class AdapterCheckTimeOut {
    private long mFirstLoadTime;
    private long mTimeDelay;
    private long mValidTime;

    public AdapterCheckTimeOut(long r3) {
        this.mFirstLoadTime = 0;
        this.mValidTime = 0;
        this.mTimeDelay = r3;
    }

    public boolean checkIsTimeOut() {
        if (((System.currentTimeMillis() - this.mFirstLoadTime) + this.mTimeDelay) <= this.mValidTime) goto L5;
        return true;
    L5:
        return false;
    }

    public void setFirstLoadTime() {
        if (this.mFirstLoadTime != 0) goto L6;
        this.mFirstLoadTime = System.currentTimeMillis();
        return;
    }

    public void setValidTime(long r4) {
        if (r4 < 0) goto L7;
        this.mValidTime = r4;
        return;
    L7:
        throw new NumberFormatException("valid time must > 0!");
    }
}
