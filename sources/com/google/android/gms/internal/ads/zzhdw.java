package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdw implements Iterator {
    private final ArrayDeque zza;
    private zzgzx zzb;

    /* synthetic */ zzhdw(zzhac r2, zzhdv r3) {
        if ((r2 instanceof zzhdy) == false) goto L7;
        zzhdy r4 = (zzhdy) r2;
        ArrayDeque r5 = new ArrayDeque(r4.zzf());
        this.zza = r5;
        r5.push(r4);
        zzgzx r6 = zzb(zzhdy.zzg(r4));
    L5:
        this.zzb = r6;
        return;
    L7:
        this.zza = null;
        r6 = (zzgzx) r2;
        goto L5
    }

    private final zzgzx zzb(zzhac r2) {
    L3:
        if ((r2 instanceof zzhdy) == false) goto L6;
        zzhdy r3 = (zzhdy) r2;
        this.zza.push(r3);
        r2 = zzhdy.zzg(r3);
        goto L3
    L6:
        return (zzgzx) r2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return zza();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public final zzgzx zza() {
        zzgzx r0 = this.zzb;
        if (r0 == null) goto L14;
    L4:
        ArrayDeque r1 = this.zza;
        zzgzx r2 = null;
        if (r1 == null) goto L11;
        if (r1.isEmpty() == true) goto L11;
        r2 = zzb(zzhdy.zzC((zzhdy) this.zza.pop()));
        if (r2.zzd() == 0) goto L4;
    L11:
        this.zzb = r2;
        return r0;
    L14:
        throw new NoSuchElementException();
    }
}
