package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzaio extends AbstractList implements RandomAccess, zzagp {
    private final zzagp zza;

    public zzaio(zzagp r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ zzagp zza(zzaio r0) {
        return r0.zza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r2) {
        return ((zzago) this.zza).zzg(r2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzain(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r2) {
        return new zzaim(this, r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final zzagp zzd() {
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final Object zze(int r2) {
        return this.zza.zze(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final List zzh() {
        return this.zza.zzh();
    }
}
