package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzhkf implements Iterator {
    int zza;
    final /* synthetic */ zzhkg zzb;

    zzhkf(zzhkg r1) {
        this.zzb = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza >= this.zzb.zza.size()) goto L5;
        return true;
    L5:
        if (this.zzb.zzb.hasNext() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zza >= this.zzb.zza.size()) goto L6;
        zzhkg r0 = this.zzb;
        int r1 = this.zza;
        this.zza = r1 + 1;
        return r0.zza.get(r1);
    L6:
        zzhkg r2 = this.zzb;
        r2.zza.add(r2.zzb.next());
        return next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
