package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcs extends zzgbc {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzgcs(Object[] r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzfyg.zza(r3, this.zzc, "index");
        Object r4 = this.zza[(r3 + r3) + this.zzb];
        Objects.requireNonNull(r4);
        return r4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final boolean zzf() {
        return true;
    }
}
