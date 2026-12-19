package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzar implements Iterator {
    final /* synthetic */ zzat zza;
    private int zzb;

    zzar(zzat r1) {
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
        if (r0 >= zzat.zzb(this.zza).length()) goto L7;
        this.zzb = r0 + 1;
        return new zzat(String.valueOf(r0));
    L7:
        throw new NoSuchElementException();
    }
}
