package com.bytedance.adsdk.lottie;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class vA {
    private final Comparator<Pair<String, Float>> Jd;
    private final Set<Object> icD;
    private boolean pvs;
    private final Map<String, com.bytedance.adsdk.lottie.sUS.Jd> vG;

    public vA() {
        this.icD = new pvs();
        this.vG = new HashMap();
        this.Jd = new AnonymousClass1(this);
    }

    public void pvs(String r3, float r4) {
        if (this.pvs == true) goto L5;
        return;
    L5:
        com.bytedance.adsdk.lottie.sUS.Jd r0 = this.vG.get(r3);
        if (r0 != null) goto L8;
        r0 = new com.bytedance.adsdk.lottie.sUS.Jd();
        this.vG.put(r3, r0);
    L8:
        r0.pvs(r4);
        if (r3.equals("__container") == false) goto L14;
        Iterator<Object> r5 = this.icD.iterator();
    L12:
        if (r5.hasNext() == false) goto L16;
        r5.next();
        goto L12
    L16:
        return;
    }

    void pvs(boolean r1) {
        this.pvs = r1;
    }
}
