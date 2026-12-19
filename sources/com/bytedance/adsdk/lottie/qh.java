package com.bytedance.adsdk.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qh<V> {
    private final Throwable icD;
    private final V pvs;

    public qh(V r1) {
        this.pvs = r1;
    }

    public qh(Throwable r1) {
        this.icD = r1;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof qh) == true) goto L8;
        return false;
    L8:
        qh r6 = (qh) r5;
        if (pvs() == null) goto L14;
        if (pvs().equals(r6.pvs()) == false) goto L14;
        return true;
    L14:
        if (icD() != null) goto L16;
    L19:
        return false;
    L16:
        if (r6.icD() == null) goto L19;
        return icD().toString().equals(icD().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{pvs(), icD()});
    }

    public Throwable icD() {
        return this.icD;
    }

    public V pvs() {
        return this.pvs;
    }
}
