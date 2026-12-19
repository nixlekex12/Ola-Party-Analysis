package com.bytedance.sdk.component.so;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class yiw<V> extends FutureTask<V> implements Comparable<yiw<V>> {
    private int icD;
    private int pvs;

    public yiw(Runnable r1, V r2, int r3, int r4) {
        super(r1, r2);
        if (r3 != (-1)) goto L6;
        r3 = 5;
    L6:
        this.pvs = r3;
        this.icD = r4;
    }

    public yiw(Callable<V> r1, int r2, int r3) {
        super(r1);
        if (r2 != (-1)) goto L6;
        r2 = 5;
    L6:
        this.pvs = r2;
        this.icD = r3;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r1) {
        return pvs((yiw) r1);
    }

    public int pvs() {
        return this.pvs;
    }

    public int pvs(yiw r3) {
        if (pvs() >= r3.pvs()) goto L7;
        return 1;
    L7:
        if (pvs() <= r3.pvs()) goto L10;
        return -1;
    L10:
        return 0;
    }
}
