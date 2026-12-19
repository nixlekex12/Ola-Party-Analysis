package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcp extends zzgbc {
    final /* synthetic */ zzgcq zza;

    zzgcp(zzgcq r1) {
        this.zza = r1;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        zzfyg.zza(r3, zzgcq.zzv(this.zza), "index");
        int r4 = r3 + r3;
        Object r0 = zzgcq.zzw(this.zza)[r4];
        Objects.requireNonNull(r0);
        Object r5 = zzgcq.zzw(this.zza)[r4 + 1];
        Objects.requireNonNull(r5);
        return new AbstractMap.SimpleImmutableEntry(r0, r5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzgcq.zzv(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    public final boolean zzf() {
        return true;
    }
}
