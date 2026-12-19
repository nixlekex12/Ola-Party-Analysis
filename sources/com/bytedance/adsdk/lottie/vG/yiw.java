package com.bytedance.adsdk.lottie.vG;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class yiw<T> {
    T icD;
    T pvs;

    public yiw() {
    }

    private static boolean icD(Object r0, Object r1) {
        if (r0 == r1) goto L9;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.equals(r1) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return false;
    L5:
        Pair r5 = (Pair) r4;
        if (icD(r5.first, this.pvs) == true) goto L8;
    L11:
        return false;
    L8:
        if (icD(r5.second, this.icD) == false) goto L11;
        return true;
    }

    public int hashCode() {
        T r0 = this.pvs;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        T r3 = this.icD;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return r2 ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public void pvs(T r1, T r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    public String toString() {
        return "Pair{" + this.pvs + " " + this.icD + "}";
    }
}
