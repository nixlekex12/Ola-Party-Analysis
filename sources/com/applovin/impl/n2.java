package com.applovin.impl;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class n2 {
    public static SparseArray a(m2.a r3, SparseArray r4, SparseArray r5) {
        if (r4 != null) goto L4;
        return r5;
    L4:
        SparseArray r6 = new SparseArray(r4.size());
        int r0 = 0;
    L6:
        if (r0 >= r4.size()) goto L8;
        r6.put(r4.keyAt(r0), r3.a((Bundle) r4.valueAt(r0)));
        r0 = r0 + 1;
        goto L6
    L8:
        return r6;
    }

    public static ab a(m2.a r3, List r4) {
        ab.a r0 = ab.f();
        int r1 = 0;
    L4:
        if (r1 >= r4.size()) goto L7;
        r0.b(r3.a((Bundle) a1.a((Bundle) r4.get(r1))));
        r1 = r1 + 1;
        goto L4
    L7:
        return r0.a();
    }

    public static m2 a(m2.a r0, Bundle r1) {
        if (r1 != null) goto L5;
        return null;
    L5:
        return r0.a(r1);
    }

    public static List a(m2.a r0, List r1, List r2) {
        if (r1 != null) goto L5;
        return r2;
    L5:
        return a(r0, r1);
    }

    public static void a(Bundle r1) {
        if (r1 == null) goto L5;
        r1.setClassLoader((ClassLoader) yp.a(n2.class.getClassLoader()));
        return;
    }
}
