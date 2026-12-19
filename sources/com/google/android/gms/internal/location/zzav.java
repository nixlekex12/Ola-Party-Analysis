package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzav extends zzah {
    final /* synthetic */ zzao zza;

    zzav(zzbe r1, zzao r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzb(zzaa r3) throws RemoteException {
        if (r3.getStatus().isSuccess() == true) goto L6;
        this.zza.zzb(r3.getStatus(), null);
        return;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() throws RemoteException {
        this.zza.zzb(Status.RESULT_SUCCESS, null);
    }
}
