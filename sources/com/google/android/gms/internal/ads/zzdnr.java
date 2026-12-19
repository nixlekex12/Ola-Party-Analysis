package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzdnr implements zzgfp {
    final /* synthetic */ zzdns zza;

    zzdnr(zzdns r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzbeg r0 = zzbep.zzfj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r3, "omid native display exp");
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r1) {
        zzc((List) r1);
    }

    public final void zzc(List r3) {
        zzchd r4 = (zzchd) r3.get(0);     // Catch: ClassCastException -> L7 Throwable -> L9
        if (r4 == null) goto L16;
        zzdns.zza(this.zza, r4);     // Catch: ClassCastException -> L7 Throwable -> L9
        return;
    L16:
        return;
    L9:
        e = move-exception;
        zzbeg r0 = zzbep.zzfj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L17;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "omid native display exp");
        return;
    }
}
