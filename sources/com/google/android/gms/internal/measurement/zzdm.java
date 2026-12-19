package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzdm extends zzdt {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzee zzb;

    zzdm(zzee r1, boolean r2) {
        this.zzb = r1;
        this.zza = r2;
        super(r1, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzb))).setDataCollectionEnabled(this.zza);
    }
}
