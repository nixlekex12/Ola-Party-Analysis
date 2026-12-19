package com.bytedance.sdk.component.sUS.pvs.Jd.icD;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private int icD;
    private int pvs;

    pvs(int r1, int r2, long r3) {
        if (r2 < r1) goto L7;
        this.pvs = r1;
        this.icD = r2;
        return;
    L7:
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static pvs Jd() {
        return new pvs(1, 100, -1);
    }

    public static pvs NB() {
        return new pvs(3, 100, 172800000);
    }

    public static pvs vG() {
        return new pvs(1, 100, 172800000);
    }

    public int icD() {
        return this.icD;
    }

    public int pvs() {
        return this.pvs;
    }
}
