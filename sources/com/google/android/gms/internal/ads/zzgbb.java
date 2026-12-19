package com.google.android.gms.internal.ads;

import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbb extends zzgbc {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzgbc zzc;

    zzgbb(zzgbc r1, int r2, int r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zzfyg.zza(r3, this.zzb, "index");
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgbc, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return zzh(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    final boolean zzf() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgax
    @CheckForNull
    final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzgbc
    public final zzgbc zzh(int r3, int r4) {
        zzfyg.zzi(r3, r4, this.zzb);
        int r0 = this.zza;
        return this.zzc.zzh(r3 + r0, r4 + r0);
    }
}
