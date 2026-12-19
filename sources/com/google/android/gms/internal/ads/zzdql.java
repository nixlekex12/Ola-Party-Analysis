package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdql implements zzgfp {
    final /* synthetic */ String zza;
    final /* synthetic */ Map zzb;

    zzdql(zzdqs r1, String r2, Map r3) {
        this.zza = "sendMessageToNativeJs";
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        ((zzchd) r3).zzd(this.zza, this.zzb);
    }
}
