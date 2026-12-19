package com.bytedance.sdk.component.sUS.pvs.NB;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class NB implements Comparable<NB>, Runnable {
    private String icD;
    private int pvs;
    private String vG;

    public NB(String r4) {
        this.pvs = 5;
        this.icD = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
        this.vG = r4;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(NB r1) {
        return pvs(r1);
    }

    public int pvs() {
        return this.pvs;
    }

    public int pvs(NB r3) {
        if (pvs() >= r3.pvs()) goto L7;
        return 1;
    L7:
        if (pvs() < r3.pvs()) goto L10;
        return -1;
    L10:
        return 0;
    }

    public void pvs(int r1) {
        this.pvs = r1;
    }
}
