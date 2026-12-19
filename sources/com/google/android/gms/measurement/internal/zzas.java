package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzas implements Iterator {
    final Iterator zza;
    final /* synthetic */ zzat zzb;

    zzas(zzat r1) {
        this.zzb = r1;
        this.zza = zzat.zzb(r1).keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return zza();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public final String zza() {
        return (String) this.zza.next();
    }
}
