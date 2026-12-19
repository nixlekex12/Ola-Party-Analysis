package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzdw extends zzdt {
    final /* synthetic */ Bundle zza;
    final /* synthetic */ Activity zzb;
    final /* synthetic */ zzed zzc;

    zzdw(zzed r1, Bundle r2, Activity r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
        super(r1.zza, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzdt
    final void zza() throws RemoteException {
        if (this.zza == null) goto L9;
        Bundle r0 = new Bundle();
        if (this.zza.containsKey("com.google.app_measurement.screen_service") == false) goto L10;
        Object r1 = this.zza.get("com.google.app_measurement.screen_service");
        if ((r1 instanceof Bundle) == false) goto L10;
        r0.putBundle("com.google.app_measurement.screen_service", (Bundle) r1);
    L10:
        ((zzcc) Preconditions.checkNotNull(zzee.zze(this.zzc.zza))).onActivityCreated(ObjectWrapper.wrap(this.zzb), r0, this.zzi);
        return;
    L9:
        r0 = null;
        goto L10
    }
}
