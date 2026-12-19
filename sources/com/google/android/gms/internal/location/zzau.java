package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.tasks.OnTokenCanceledListener;

/* JADX INFO: loaded from: classes3.dex */
final class zzau extends LocationCallback {
    final /* synthetic */ zzao zza;
    final /* synthetic */ OnTokenCanceledListener zzb;

    zzau(zzbe r1, zzao r2, OnTokenCanceledListener r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationAvailability(LocationAvailability r1) {
    }

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult r3) {
        this.zza.zzb(Status.RESULT_SUCCESS, r3.getLastLocation());     // Catch: RemoteException -> L5
        this.zzb.onCanceled();
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
