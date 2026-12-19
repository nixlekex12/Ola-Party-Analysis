package com.bytedance.sdk.component.widget.pvs;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private static volatile pvs icD;
    private volatile icD pvs;

    private pvs() {
    }

    public static pvs pvs() {
        if (icD != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        icD = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return icD;
    }

    public icD icD() {
        return this.pvs;
    }

    public void pvs(icD r1) {
        this.pvs = r1;
    }
}
