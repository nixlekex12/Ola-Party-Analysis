package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzepp {
    private final zzdme zza;
    private final zzepc zzb;
    private final zzczo zzc;

    public zzepp(zzdme r2, zzdvc r3) {
        this.zza = r2;
        final zzepc r0 = new zzepc(r3);
        this.zzb = r0;
        final zzboi r4 = r2.zzg();
        this.zzc = new zzepo(r0, r4);
    }

    public final zzczo zza() {
        return this.zzc;
    }

    public final zzdaz zzb() {
        return this.zzb;
    }

    public final zzdjy zzc() {
        zzepc r1 = this.zzb;
        return new zzdjy(this.zza, r1.zzg());
    }

    public final zzepc zzd() {
        return this.zzb;
    }

    public final void zze(com.google.android.gms.ads.internal.client.zzbh r2) {
        this.zzb.zzj(r2);
    }
}
