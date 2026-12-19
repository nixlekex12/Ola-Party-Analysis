package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzari;
import com.google.android.gms.internal.ads.zzarn;

/* JADX INFO: loaded from: classes2.dex */
final class zzbj implements zzari {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbn zzb;

    zzbj(zzbq r1, String r2, zzbn r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzari
    public final void zza(zzarn r3) {
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Failed to load URL: " + this.zza + "\n" + r3.toString());
        this.zzb.zza(null);
    }
}
