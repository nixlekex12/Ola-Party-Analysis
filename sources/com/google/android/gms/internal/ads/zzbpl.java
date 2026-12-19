package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpl implements zzccr {
    final /* synthetic */ zzbpn zza;

    zzbpl(zzbpn r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzccr
    public final /* bridge */ /* synthetic */ void zza(Object r1) {
        zzbpu r2 = (zzbpu) r1;
        com.google.android.gms.ads.internal.util.zze.zza("Releasing engine reference.");
        zzbpn.zza(this.zza).zzd();
    }
}
