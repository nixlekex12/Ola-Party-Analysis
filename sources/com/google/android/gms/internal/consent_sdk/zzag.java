package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
final class zzag extends zza {
    private final zzag zza;
    private final zzdq zzb;
    private final zzdq zzc;
    private final zzdq zzd;
    private final zzdq zze;
    private final zzdq zzf;
    private final zzdq zzg;
    private final zzdq zzh;
    private final zzdq zzi;
    private final zzdq zzj;
    private final zzdq zzk;
    private final zzdq zzl;

    /* synthetic */ zzag(Application r12, zzaf r13) {
        this.zza = this;
        zzdn r1 = zzdo.zzb(r12);
        this.zzb = r1;
        zzdq r14 = zzdm.zzb(new zzaq(r1));
        this.zzc = r14;
        zzdq r2 = zzdm.zzb(zzac.zza());
        this.zzd = r2;
        zzae r15 = new zzae(this);
        this.zze = r15;
        zzdq r16 = zzdm.zzb(new zzbo(r15, zzat.zza()));
        this.zzf = r16;
        zzo r7 = new zzo(r1, r14);
        this.zzg = r7;
        zzdq r9 = zzdm.zzb(new zzf(zzat.zza()));
        this.zzh = r9;
        zzao r3 = new zzao(r1, r14, zzat.zza());
        this.zzi = r3;
        zzaa r8 = new zzaa(r9, r3, r14);
        this.zzj = r8;
        zzv r10 = new zzv(r1, r2, zzar.zza(), zzat.zza(), r14, r16, r7, r8, r9);
        this.zzk = r10;
        this.zzl = zzdm.zzb(new zzk(r14, r10, r16));
    }

    static /* bridge */ /* synthetic */ zzag zzd(zzag r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzdq zze(zzag r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzdq zzf(zzag r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzdq zzg(zzag r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzdq zzh(zzag r0) {
        return r0.zzi;
    }

    static /* bridge */ /* synthetic */ zzdq zzi(zzag r0) {
        return r0.zzc;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zza
    public final zzj zzb() {
        return (zzj) this.zzl.zza();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zza
    public final zzbn zzc() {
        return (zzbn) this.zzf.zza();
    }
}
