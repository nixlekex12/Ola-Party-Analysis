package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzec extends zzdt {
    final /* synthetic */ Activity zza;
    final /* synthetic */ zzed zzb;

    zzec(zzed r1, Activity r2) {
        this.zzb = r1;
        this.zza = r2;
        super(r1.zza, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzb.zza))).onActivityDestroyed(ObjectWrapper.wrap(this.zza), this.zzi);
    }
}
