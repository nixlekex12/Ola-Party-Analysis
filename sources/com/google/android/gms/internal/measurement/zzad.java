package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzad implements Iterator {
    final /* synthetic */ zzae zza;
    private int zzb;

    zzad(zzae r1) {
        this.zza = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb >= this.zza.zzc()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.zzb >= this.zza.zzc()) goto L7;
        zzae r0 = this.zza;
        int r1 = this.zzb;
        this.zzb = r1 + 1;
        return r0.zze(r1);
    L7:
        throw new NoSuchElementException("Out of bounds index: " + this.zzb);
    }
}
