package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
final class zzn implements zzhi {
    public final com.google.android.gms.internal.measurement.zzci zza;
    final /* synthetic */ AppMeasurementDynamiteService zzb;

    zzn(AppMeasurementDynamiteService r1, com.google.android.gms.internal.measurement.zzci r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.measurement.internal.zzhi
    public final void interceptEvent(String r7, String r8, Bundle r9, long r10) {
        this.zza.zze(r7, r8, r9, r10);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzgi r11 = this.zzb.zza;
        if (r11 == null) goto L11;
        r11.zzaz().zzk().zzb("Event interceptor threw exception", e);
        return;
    }
}
