package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzcy extends zzdt {
    final /* synthetic */ String zza;
    final /* synthetic */ zzee zzb;

    zzcy(zzee r1, String r2) {
        this.zzb = r1;
        this.zza = r2;
        super(r1, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzb))).beginAdUnitExposure(this.zza, this.zzi);
    }
}
