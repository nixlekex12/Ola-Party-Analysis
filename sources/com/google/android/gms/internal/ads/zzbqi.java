package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbqi implements zzccr {
    final /* synthetic */ zzbpn zza;
    final /* synthetic */ Object zzb;
    final /* synthetic */ zzccn zzc;
    final /* synthetic */ zzbql zzd;

    zzbqi(zzbql r1, zzbpn r2, Object r3, zzccn r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzccr
    public final /* bridge */ /* synthetic */ void zza(Object r5) {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise fulfilled");
        Object r0 = this.zzb;
        zzccn r1 = this.zzc;
        zzbql r2 = this.zzd;
        zzbpn r3 = this.zza;
        zzbql.zzd(r2, r3, (zzbpu) r5, r0, r1);
    }
}
