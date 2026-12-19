package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzhev extends AbstractList implements RandomAccess, zzhcm {
    private final zzhcm zza;

    public zzhev(zzhcm r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ zzhcm zza(zzhev r0) {
        return r0.zza;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r2) {
        return ((zzhcl) this.zza).zzg(r2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzheu(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int r2) {
        return new zzhet(this, r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final zzhcm zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final Object zze(int r2) {
        return this.zza.zze(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final List zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzi(zzhac r1) {
        throw new UnsupportedOperationException();
    }
}
