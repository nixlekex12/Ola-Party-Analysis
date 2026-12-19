package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzd extends zzf {
    final /* synthetic */ long zza;
    final /* synthetic */ PendingIntent zzb;

    zzd(zzg r1, GoogleApiClient r2, long r3, PendingIntent r5) {
        this.zza = r3;
        this.zzb = r5;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r8) throws RemoteException {
        zzbe r9 = (zzbe) r8;
        long r0 = this.zza;
        PendingIntent r2 = this.zzb;
        Preconditions.checkNotNull(r2);
        if (r0 < 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.checkArgument(r4, "detectionIntervalMillis must be >= 0");
        ((zzam) r9.getService()).zzr(r0, true, r2);
        setResult(Status.RESULT_SUCCESS);
        return;
    L5:
        r4 = false;
        goto L6
    }
}
