package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzemz extends zzbrk {
    private final zzczj zza;
    private final zzdhg zzb;
    private final zzdad zzc;
    private final zzdas zzd;
    private final zzdax zze;
    private final zzdef zzf;
    private final zzdbr zzg;
    private final zzdid zzh;
    private final zzdeb zzi;
    private final zzczy zzj;

    public zzemz(zzczj r1, zzdhg r2, zzdad r3, zzdas r4, zzdax r5, zzdef r6, zzdbr r7, zzdid r8, zzdeb r9, zzczy r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zze() {
        this.zza.onAdClicked();
        this.zzb.zzdG();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzf() {
        this.zzg.zzdu(4);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzg(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzh(com.google.android.gms.ads.internal.client.zze r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzi(int r1, String r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    @Deprecated
    public final void zzj(int r8) throws RemoteException {
        zzk(new com.google.android.gms.ads.internal.client.zze(r8, "", "undefined", null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzk(com.google.android.gms.ads.internal.client.zze r3) {
        this.zzj.zza(zzfiq.zzc(8, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzl(String r8) {
        zzk(new com.google.android.gms.ads.internal.client.zze(0, r8, "undefined", null, null));
    }

    public void zzm() {
        this.zzc.zza();
        this.zzi.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzn() {
        this.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzo() {
        this.zze.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzp() {
        this.zzg.zzdr();
        this.zzi.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzq(String r2, String r3) {
        this.zzf.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzr(zzbip r1, String r2) {
    }

    public void zzs(zzbyt r1) {
    }

    public void zzt(zzbyx r1) throws RemoteException {
    }

    public void zzu() throws RemoteException {
    }

    public void zzv() {
        this.zzh.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzw() {
        this.zzh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbrl
    public final void zzx() throws RemoteException {
        this.zzh.zzc();
    }

    public void zzy() {
        this.zzh.zzd();
    }
}
