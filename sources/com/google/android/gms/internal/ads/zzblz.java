package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblz implements com.google.android.gms.ads.internal.overlay.zzy {
    boolean zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zza zzc;
    final /* synthetic */ Map zzd;
    final /* synthetic */ Map zze;

    zzblz(zzbmb r1, boolean r2, com.google.android.gms.ads.internal.client.zza r3, Map r4, Map r5) {
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzy
    public final void zza(boolean r4) {
        if (this.zza == true) goto L10;
        if (r4 == true) goto L6;
    L8:
        this.zza = true;
        this.zzd.put((String) this.zze.get("event_id"), Boolean.valueOf(r4));
        com.google.android.gms.ads.internal.client.zza r5 = this.zzc;
        zzbok r6 = (zzbok) r5;
        r6.zzd("openIntentAsync", this.zzd);
        return;
    L6:
        if (this.zzb == false) goto L8;
        ((zzdhi) this.zzc).zzdG();
        goto L8
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzy
    public final void zzb(int r1) {
    }
}
