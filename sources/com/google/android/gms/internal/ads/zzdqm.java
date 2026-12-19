package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzdqm implements zzgfp {
    final /* synthetic */ zzfgt zza;
    final /* synthetic */ zzfgw zzb;
    final /* synthetic */ zzcqd zzc;
    final /* synthetic */ zzdqs zzd;

    zzdqm(zzdqs r1, zzfgt r2, zzfgw r3, zzcqd r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzchd r5 = (zzchd) r4;
        r5.zzW(this.zza, this.zzb);
        zzciv r6 = r5.zzN();
        zzbeg r0 = zzbep.zzke;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        if (r6 == null) goto L8;
        zzcqd r1 = this.zzc;
        zzdqs r2 = this.zzd;
        r6.zzI(r1, zzdqs.zzd(r2), zzdqs.zze(r2));
        zzcqd r3 = this.zzc;
        zzdqs r7 = this.zzd;
        r6.zzK(r3, zzdqs.zzd(r7), zzdqs.zzc(r7));
        return;
    L8:
        return;
    }
}
