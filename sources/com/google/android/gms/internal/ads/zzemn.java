package com.google.android.gms.internal.ads;

import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzemn extends zzbyr {
    final /* synthetic */ zzdbr zza;
    final /* synthetic */ zzczj zzb;
    final /* synthetic */ zzdas zzc;
    final /* synthetic */ zzdhr zzd;

    zzemn(zzemo r1, zzdbr r2, zzczj r3, zzdas r4, zzdhr r5) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zze(IObjectWrapper r1) {
        this.zzb.onAdClicked();
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzf(IObjectWrapper r2) {
        this.zza.zzdu(4);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzg(IObjectWrapper r1, int r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzh(IObjectWrapper r1) {
        this.zzc.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzi(IObjectWrapper r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzj(IObjectWrapper r1) {
        this.zza.zzdr();
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzk(IObjectWrapper r1, int r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzl(IObjectWrapper r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzm(IObjectWrapper r1, zzbyt r2) {
        this.zzd.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzn(IObjectWrapper r1) {
        this.zzc.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzbys
    public final void zzo(IObjectWrapper r1) {
        this.zzd.zzc();
    }
}
