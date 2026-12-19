package com.bytedance.adsdk.lottie.vG;

import com.bytedance.adsdk.lottie.Ju;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NB {
    private static final NB pvs = null;
    private final Ju<String, com.bytedance.adsdk.lottie.sUS> icD;

    static {
        pvs = new NB();
    }

    NB() {
        this.icD = new Ju(20);
    }

    public static NB pvs() {
        return pvs;
    }

    public com.bytedance.adsdk.lottie.sUS pvs(String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return this.icD.pvs(r2);
    }

    public void pvs(String r2, com.bytedance.adsdk.lottie.sUS r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.icD.pvs(r2, r3);
    }
}
