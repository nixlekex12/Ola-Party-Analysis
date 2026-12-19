package com.google.android.libraries.places.internal;

import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzjp extends zzjq {
    final transient int zza;
    final transient int zzb;
    final /* synthetic */ zzjq zzc;

    zzjp(zzjq r1, int r2, int r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.util.List
    public final Object get(int r3) {
        zziy.zza(r3, this.zzb, "index");
        return this.zzc.get(r3 + this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzjq, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return zzh(r1, r2);
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zzb() {
        return (this.zzc.zzc() + this.zza) + this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final int zzc() {
        return this.zzc.zzc() + this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    final boolean zzf() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    @CheckForNull
    final Object[] zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzjq
    public final zzjq zzh(int r3, int r4) {
        zziy.zzi(r3, r4, this.zzb);
        zzjq r0 = this.zzc;
        int r1 = this.zza;
        return r0.zzh(r3 + r1, r4 + r1);
    }
}
