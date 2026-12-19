package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbp extends AbstractList implements RandomAccess, Serializable {
    final List zza;
    final zzfxu zzb;

    zzgbp(List r1, zzfxu r2) {
        r1.getClass();
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        List r0 = this.zza;
        return this.zzb.apply(r0.get(r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.zza.isEmpty();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r3) {
        return new zzgbo(this, this.zza.listIterator(r3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int r3) {
        List r0 = this.zza;
        return this.zzb.apply(r0.remove(r3));
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int r2, int r3) {
        this.zza.subList(r2, r3).clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
