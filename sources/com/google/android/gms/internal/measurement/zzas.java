package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzas implements Iterator {
    final /* synthetic */ zzat zza;
    private int zzb;

    zzas(zzat r1) {
        this.zza = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb >= zzat.zzb(this.zza).length()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int r0 = this.zzb;
        zzat r1 = this.zza;
        if (r0 >= zzat.zzb(r1).length()) goto L7;
        String r2 = zzat.zzb(r1);
        this.zzb = r0 + 1;
        return new zzat(String.valueOf(r2.charAt(r0)));
    L7:
        throw new NoSuchElementException();
    }
}
