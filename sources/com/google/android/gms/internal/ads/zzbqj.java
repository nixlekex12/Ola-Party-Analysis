package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbqj implements zzccp {
    final /* synthetic */ zzccn zza;
    final /* synthetic */ zzbpn zzb;

    zzbqj(zzbql r1, zzccn r2, zzbpn r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise rejected");
        zzbpw r0 = new zzbpw("Unable to obtain a JavascriptEngine.");
        this.zza.zzd(r0);
        this.zzb.zzb();
    }
}
