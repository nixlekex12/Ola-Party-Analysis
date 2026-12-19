package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzt extends zzfzr implements ListIterator {
    final /* synthetic */ zzfzu zzd;

    zzfzt(zzfzu r1) {
        this.zzd = r1;
        super(r1);
    }

    public zzfzt(zzfzu r2, int r3) {
        this.zzd = r2;
        super(r2, ((List) r2.zzb).listIterator(r3));
    }

    @Override // java.util.ListIterator
    public final void add(Object r3) {
        boolean r0 = this.zzd.isEmpty();
        zza();
        ((ListIterator) this.zza).add(r3);
        zzfzv r4 = this.zzd.zzf;
        zzfzv.zzn(r4, zzfzv.zzd(r4) + 1);
        if (r0 == false) goto L6;
        this.zzd.zza();
        return;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        zza();
        return ((ListIterator) this.zza).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        zza();
        return ((ListIterator) this.zza).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        zza();
        return ((ListIterator) this.zza).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        zza();
        return ((ListIterator) this.zza).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object r2) {
        zza();
        ((ListIterator) this.zza).set(r2);
    }
}
