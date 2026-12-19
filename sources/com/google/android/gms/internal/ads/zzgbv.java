package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgbv extends zzgdb {
    zzgbv() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        zza().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object r5) {
        if ((r5 instanceof Map.Entry) == false) goto L13;
        Map.Entry r6 = (Map.Entry) r5;
        Object r0 = r6.getKey();
        Object r2 = zzgbz.zza(zza(), r0);
        if (zzfya.zza(r2, r6.getValue()) == false) goto L14;
        if (r2 == null) goto L8;
        return true;
    L8:
        if (zza().containsKey(r0) == false) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    L13:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return zza().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(@CheckForNull Object r2) {
        if (contains(r2) == true) goto L5;
        return false;
    L5:
        if ((r2 instanceof Map.Entry) == true) goto L7;
        return false;
    L7:
        return zza().keySet().remove(((Map.Entry) r2).getKey());
    }

    @Override // com.google.android.gms.internal.ads.zzgdb, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection r1) {
        r1.getClass();
        return zzgde.zze(this, r1);
    L6:
        return zzgde.zzf(this, r1.iterator());
    }

    @Override // com.google.android.gms.internal.ads.zzgdb, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection r7) {
        r7.getClass();
        return super.retainAll(r7);
    L5:
        int r0 = r7.size();
        if (r0 >= 3) goto L9;
        zzfzz.zza(r0, "expectedSize");
        int r1 = r0 + 1;
    L12:
        HashSet r2 = new HashSet(r1);
        Iterator r8 = r7.iterator();
    L14:
        if (r8.hasNext() == false) goto L21;
        Object r3 = r8.next();
        if (contains(r3) == false) goto L14;
        if ((r3 instanceof Map.Entry) == false) goto L14;
        r2.add(((Map.Entry) r3).getKey());
        goto L14
    L21:
        return zza().keySet().retainAll(r2);
    L9:
        if (r0 >= 1073741824) goto L11;
        r1 = (int) Math.ceil(((double) r0) / 0.75d);
        goto L12
    L11:
        r1 = Integer.MAX_VALUE;
        goto L12
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zza().size();
    }

    abstract Map zza();
}
