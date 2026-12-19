package com.bytedance.sdk.openadsdk.component.so;

/* JADX INFO: loaded from: classes2.dex */
public final class pvs {
    private long icD;
    private float pvs;

    public pvs() {
    }

    public long icD() {
        return this.icD;
    }

    public float pvs() {
        return this.pvs;
    }

    public void pvs(float r3) {
        StringBuilder r0 = new StringBuilder("setTotalTime() called with: time = [");
        r0.append(r3);
        r0.append("]");
        this.pvs = r3;
    }

    public void pvs(long r1) {
        this.icD = r1;
    }
}
