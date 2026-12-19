package com.bytedance.sdk.component.so;

/* JADX INFO: loaded from: classes.dex */
public abstract class so implements Comparable<so>, Runnable {
    private String icD;
    private int pvs;

    public so(String r2) {
        this.pvs = 5;
        this.icD = r2;
    }

    public so(String r1, int r2) {
        if (r2 != 0) goto L6;
        r2 = 5;
    L6:
        this.pvs = r2;
        this.icD = r1;
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(so r3) {
        if (getPriority() >= r3.getPriority()) goto L7;
        return 1;
    L7:
        if (getPriority() < r3.getPriority()) goto L10;
        return -1;
    L10:
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(so r1) {
        return compareTo2(r1);
    }

    public String getName() {
        return this.icD;
    }

    public int getPriority() {
        return this.pvs;
    }

    public void setPriority(int r1) {
        this.pvs = r1;
    }
}
