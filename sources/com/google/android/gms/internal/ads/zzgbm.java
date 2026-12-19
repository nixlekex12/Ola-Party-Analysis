package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbm {
    @CheckForNull
    static Object zza(Iterator r1) {
        if (r1.hasNext() == false) goto L6;
        Object r0 = r1.next();
        r1.remove();
        return r0;
    L6:
        return null;
    }

    static void zzb(Iterator r1) {
    L3:
        if (r1.hasNext() == false) goto L5;
        r1.next();
        r1.remove();
        goto L3
    }

    public static boolean zzc(Collection r2, Iterator r3) {
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.add(r3.next());
        goto L4
    L6:
        return r0;
    }
}
