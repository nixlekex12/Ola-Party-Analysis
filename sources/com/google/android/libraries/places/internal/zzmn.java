package com.google.android.libraries.places.internal;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzmn extends AbstractSet {
    final int zza;
    final /* synthetic */ zzmo zzb;

    zzmn(zzmo r1, int r2) {
        this.zzb = r1;
        this.zza = -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r6) {
        Object[] r0 = zzmo.zzc(this.zzb);
        int r1 = zzb();
        int r2 = zza();
        if (this.zza != (-1)) goto L5;
        Comparator r3 = zzmo.zza();
    L7:
        if (Arrays.binarySearch(r0, r1, r2, r6, r3) < 0) goto L10;
        return true;
    L10:
        return false;
    L5:
        r3 = zzmq.zzb();
        goto L7
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzmm(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zza() - zzb();
    }

    final int zza() {
        return zzmo.zzb(this.zzb)[this.zza + 1];
    }

    final int zzb() {
        if (this.zza != (-1)) goto L6;
        return 0;
    L6:
        return zzmo.zzb(this.zzb)[0];
    }
}
