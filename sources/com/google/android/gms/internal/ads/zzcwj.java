package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcwj implements zzdaz, com.google.android.gms.ads.internal.client.zza, zzdcg, zzdaf, zzczl, zzdes {
    private final Clock zza;
    private final zzcbr zzb;

    public zzcwj(Clock r1, zzcbr r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        this.zzb.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
        this.zzb.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r4) {
        Clock r5 = this.zza;
        this.zzb.zzk(r5.elapsedRealtime());
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(zzbyh r1, String r2, String r3) {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
    }

    public final String zzg() {
        return this.zzb.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzh() {
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzi(zzbdv.zzb r1) {
        this.zzb.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(zzbdv.zzb r1) {
    }

    public final void zzk(com.google.android.gms.ads.internal.client.zzl r2) {
        this.zzb.zzj(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzl(boolean r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzm(zzbdv.zzb r1) {
        this.zzb.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzn(boolean r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        this.zzb.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        this.zzb.zzh(true);
    }
}
