package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class zzfzr implements Iterator {
    final Iterator zza;
    final Collection zzb;
    final /* synthetic */ zzfzs zzc;

    zzfzr(zzfzs r2) {
        this.zzc = r2;
        Collection r3 = r2.zzb;
        this.zzb = r3;
        if ((r3 instanceof List) == false) goto L5;
        Iterator r4 = ((List) r3).listIterator();
    L6:
        this.zza = r4;
        return;
    L5:
        r4 = r3.iterator();
        goto L6
    }

    zzfzr(zzfzs r1, Iterator r2) {
        this.zzc = r1;
        this.zzb = r1.zzb;
        this.zza = r2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zza();
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        zza();
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
        zzfzv r0 = this.zzc.zze;
        zzfzv.zzn(r0, zzfzv.zzd(r0) - 1);
        this.zzc.zzc();
    }

    final void zza() {
        this.zzc.zzb();
        if (this.zzc.zzb != this.zzb) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }
}
