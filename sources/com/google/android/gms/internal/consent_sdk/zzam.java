package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
final class zzam implements zzaw {
    private final zzag zza;
    private final zzam zzb;
    private final zzdq zzc;
    private final zzdq zzd;
    private final zzdq zze;
    private final zzdq zzf;
    private final zzdq zzg;

    /* synthetic */ zzam(zzag r12, zzbp r13, zzal r14) {
        this.zzb = this;
        this.zza = r12;
        zzdq r15 = zzdm.zzb(new zzbx(zzag.zze(r12)));
        this.zzc = r15;
        zzdn r16 = zzdo.zzb(r13);
        this.zzd = r16;
        zzdl r0 = new zzdl();
        this.zze = r0;
        zzcb r10 = new zzcb(zzag.zze(r12), r15, zzar.zza(), zzat.zza(), zzag.zzf(r12), zzag.zzh(r12), r0, zzag.zzi(r12));
        this.zzf = r10;
        zzbv r7 = new zzbv(r15, zzar.zza(), r10);
        this.zzg = r7;
        zzdl.zzb(r0, zzdm.zzb(new zzbc(zzag.zze(r12), zzag.zzg(r12), r15, zzag.zzi(r12), r16, r7)));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzaw
    public final zzbb zza() {
        return (zzbb) this.zze.zza();
    }
}
