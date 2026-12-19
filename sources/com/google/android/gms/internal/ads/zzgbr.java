package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbr extends AbstractSequentialList implements Serializable {
    final List zza;
    final zzfxu zzb;

    zzgbr(List r1, zzfxu r2) {
        r1.getClass();
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.zza.isEmpty();
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r3) {
        return new zzgbq(this, this.zza.listIterator(r3));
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
