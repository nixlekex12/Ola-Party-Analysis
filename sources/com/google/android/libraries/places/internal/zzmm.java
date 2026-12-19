package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzmm implements Iterator {
    final /* synthetic */ zzmn zza;
    private int zzb;

    zzmm(zzmn r1) {
        this.zza = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r0 = this.zzb;
        zzmn r1 = this.zza;
        if (r0 >= (r1.zza() - r1.zzb())) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int r0 = this.zzb;
        zzmn r1 = this.zza;
        if (r0 >= (r1.zza() - r1.zzb())) goto L7;
        zzmn r2 = this.zza;
        Object r3 = zzmo.zzc(r2.zzb)[r2.zzb() + r0];
        this.zzb = r0 + 1;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
