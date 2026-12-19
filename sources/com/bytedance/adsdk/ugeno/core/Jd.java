package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    private static Map<String, icD> pvs;

    static {
        pvs = new HashMap();
    }

    public static icD pvs(String r1) {
        return pvs.get(r1);
    }

    public static void pvs(List<icD> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L18;
        Iterator<icD> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        icD r0 = r4.next();
        if (r0 == null) goto L8;
        pvs.put(r0.pvs(), r0);
        goto L8
    L19:
        return;
    }
}
