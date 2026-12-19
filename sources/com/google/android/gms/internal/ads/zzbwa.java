package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzbwa extends zzbvu {
    final /* synthetic */ List zza;

    zzbwa(zzbwd r1, List r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zze(String r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Error recording impression urls: ".concat(String.valueOf(r2)));
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final void zzf(List r2) {
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Recorded impression urls: ".concat(this.zza.toString()));
    }
}
