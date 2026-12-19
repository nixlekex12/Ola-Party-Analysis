package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbpp implements zzccp {
    final /* synthetic */ zzbpn zza;

    zzbpp(zzbps r1, zzbpn r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzccp
    public final void zza() {
        com.google.android.gms.ads.internal.util.zze.zza("Rejecting reference for JS Engine.");
        zzbeg r0 = zzbep.zzhO;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        this.zza.zzh(new IllegalStateException("Unable to create JS engine reference."), "SdkJavascriptFactory.createNewReference.FailureCallback");
        return;
    L6:
        this.zza.zzg();
    }
}
