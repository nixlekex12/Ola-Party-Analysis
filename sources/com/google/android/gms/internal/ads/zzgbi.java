package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbi {
    public static Object zza(Iterable r1, Object r2) {
        zzgcx r0 = new zzgcx((zzgcy) r1);
        if (r0.hasNext() == true) goto L5;
        return r2;
    L5:
        return r0.next();
    }

    public static boolean zzb(Iterable r2, zzfyh r3) {
        if ((r2 instanceof RandomAccess) == true) goto L5;
    L8:
        Iterator r4 = r2.iterator();
        r3.getClass();
        boolean r0 = false;
    L10:
        if (r4.hasNext() == false) goto L14;
        if (r3.zza(r4.next()) == false) goto L10;
        r4.remove();
        r0 = true;
        goto L10
    L14:
        return r0;
    L5:
        if ((r2 instanceof List) == false) goto L8;
        r3.getClass();
        return zzd((List) r2, r3);
    }

    private static void zzc(List r2, zzfyh r3, int r4, int r5) {
        int r0 = r2.size();
    L3:
        r0 = r0 - 1;
        if (r0 <= r5) goto L8;
        if (r3.zza(r2.get(r0)) == false) goto L3;
        r2.remove(r0);
    L8:
        r5 = r5 - 1;
        if (r5 < r4) goto L11;
        r2.remove(r5);
        goto L8
    }

    private static boolean zzd(List r6, zzfyh r7) {
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r1 >= r6.size()) goto L16;
        Object r3 = r6.get(r1);
        if (r7.zza(r3) == true) goto L15;
        if (r1 > r2) goto L20;
    L14:
        r2 = r2 + 1;
        goto L15
    L20:
        r6.set(r2, r3);     // Catch: IllegalArgumentException -> L10 UnsupportedOperationException -> L12
    L10:
        zzc(r6, r7, r2, r1);
        return true;
    L12:
        zzc(r6, r7, r2, r1);
        return true;
    L15:
        r1 = r1 + 1;
        goto L4
    L16:
        r6.subList(r2, r6.size()).clear();
        if (r1 == r2) goto L19;
        return true;
    L19:
        return false;
    }
}
