package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzac implements Iterator {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ Iterator zzb;

    zzac(zzae r1, Iterator r2, Iterator r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza.hasNext() == false) goto L7;
        return true;
    L7:
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.zza.hasNext() == false) goto L6;
        return new zzat(((Integer) this.zza.next()).toString());
    L6:
        if (this.zzb.hasNext() == false) goto L10;
        return new zzat((String) this.zzb.next());
    L10:
        throw new NoSuchElementException();
    }
}
