package com.bytedance.sdk.component.icD.pvs;

/* JADX INFO: loaded from: classes.dex */
public final class sUS {
    private final String[] pvs;

    public sUS(String[] r1) {
        this.pvs = r1;
    }

    public String icD(int r2) {
        return this.pvs[(r2 * 2) + 1];
    }

    public int pvs() {
        return this.pvs.length / 2;
    }

    public String pvs(int r2) {
        return this.pvs[r2 * 2];
    }
}
