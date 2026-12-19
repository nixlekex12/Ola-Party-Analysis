package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzcs extends zzdt {
    final /* synthetic */ Boolean zza;
    final /* synthetic */ zzee zzb;

    zzcs(zzee r1, Boolean r2) {
        this.zzb = r1;
        this.zza = r2;
        super(r1, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        if (this.zza == null) goto L6;
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzb))).setMeasurementEnabled(this.zza.booleanValue(), this.zzh);
        return;
    L6:
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzb))).clearMeasurementEnabled(this.zzh);
    }
}
