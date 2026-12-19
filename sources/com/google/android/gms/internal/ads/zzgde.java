package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgde {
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

    public static zzgdd zzb(Set r1, Set r2) {
        zzfyg.zzc(r1, "set1");
        zzfyg.zzc(r2, "set2");
        return new zzgcy(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection, java.util.Set] */
    public static Set zzc(Set r1, zzfyh r2) {
        if ((r1 instanceof SortedSet) == false) goto L10;
        SortedSet r3 = (SortedSet) r1;
        if ((r3 instanceof zzgcz) == false) goto L7;
        zzgcz r4 = (zzgcz) r3;
        zzfyh r5 = zzfyk.zza(r4.zzb, r2);
        return new zzgda((SortedSet) r4.zza, r5);
    L7:
        r3.getClass();
        return new zzgda(r3, r2);
    L10:
        if ((r1 instanceof zzgcz) == false) goto L13;
        zzgcz r6 = (zzgcz) r1;
        zzfyh r7 = zzfyk.zza(r6.zzb, r2);
        return new zzgcz(r6.zza, r7);
    L13:
        r1.getClass();
        return new zzgcz(r1, r2);
    }

    static boolean zzd(Set r4, @CheckForNull Object r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Set) == false) goto L13;
        Set r6 = (Set) r5;
        if (r4.size() != r6.size()) goto L13;
        if (r4.containsAll(r6) == false) goto L13;
        return true;
    L13:
        return false;
    }

    static boolean zze(Set r2, Collection r3) {
        r3.getClass();
        if ((r3 instanceof zzgck) == false) goto L6;
        r3 = ((zzgck) r3).zza();
    L6:
        if ((r3 instanceof Set) == false) goto L17;
        if (r3.size() <= r2.size()) goto L17;
        Iterator r4 = r2.iterator();
        boolean r0 = false;
    L11:
        if (r4.hasNext() == false) goto L15;
        if (r3.contains(r4.next()) == false) goto L11;
        r4.remove();
        r0 = true;
        goto L11
    L15:
        return r0;
    L17:
        return zzf(r2, r3.iterator());
    }

    static boolean zzf(Set r2, Iterator r3) {
        boolean r0 = false;
    L4:
        if (r3.hasNext() == false) goto L6;
        r0 = r0 | r2.remove(r3.next());
        goto L4
    L6:
        return r0;
    }
}
