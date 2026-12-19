package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zze extends zzf {
    final /* synthetic */ PendingIntent zza;

    zze(zzg r1, GoogleApiClient r2, PendingIntent r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r2) throws RemoteException {
        ((zzbe) r2).zzv(this.zza);
        setResult(Status.RESULT_SUCCESS);
    }
}
