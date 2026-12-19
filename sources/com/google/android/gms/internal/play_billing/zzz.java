package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzz {
    public static Object zza(Iterable r0, Object r1) {
        Iterator r2 = r0.iterator();
        if (r2.hasNext() == true) goto L5;
        return null;
    L5:
        return r2.next();
    }
}
