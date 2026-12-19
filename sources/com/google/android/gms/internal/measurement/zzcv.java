package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzcv extends zzdt {
    final /* synthetic */ zzee zza;

    zzcv(zzee r2) {
        this.zza = r2;
        super(r2, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zza))).resetAnalyticsData(this.zzh);
    }
}
