package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkk {
    static int zza(Set r3) {
        Iterator r4 = r3.iterator();
        int r1 = 0;
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r2 = r4.next();
        if (r2 == null) goto L8;
        int r5 = r2.hashCode();
    L9:
        r1 = r1 + r5;
        goto L4
    L8:
        r5 = 0;
        goto L9
    L10:
        return r1;
    }
}
