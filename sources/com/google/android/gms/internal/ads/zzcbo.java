package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbo implements Runnable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzccn zzb;

    zzcbo(zzcbp r1, Context r2, zzccn r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdvertisingIdClient.Info r0 = AdvertisingIdClient.getAdvertisingIdInfo(this.zza);     // Catch: GooglePlayServicesRepairableException -> L4 GooglePlayServicesNotAvailableException -> L6 Throwable -> L8 IOException -> L10
        this.zzb.zzc(r0);     // Catch: GooglePlayServicesRepairableException -> L4 GooglePlayServicesNotAvailableException -> L6 Throwable -> L8 IOException -> L10
        return;
    L8:
        e = move-exception;
        this.zzb.zzd(e);
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception while getting advertising Id info", e);
    }
}
