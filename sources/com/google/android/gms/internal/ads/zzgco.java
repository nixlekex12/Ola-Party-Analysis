package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzgco extends zzgbc {
    static final zzgbc zza = null;
    final transient Object[] zzb;
    private final transient int zzc;

    static {
        zza = new zzgco(new Object[0], 0);
    }

    zzgco(Object[] r1, int r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzfyg.zza(r3, this.zzc, "index");
        Object r4 = this.zzb[r3];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, com.google.android.gms.internal.ads.zzgax
    final int zza(Object[] r4, int r5) {
        System.arraycopy(this.zzb, 0, r4, r5, this.zzc);
        return r5 + this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final Object[] zzg() {
        return this.zzb;
    }
}
