package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzl extends zzw {
    final /* synthetic */ PendingIntent zza;

    zzl(zzz r1, GoogleApiClient r2, PendingIntent r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        zzx r0 = new zzx(this);
        ((zzbe) r3).zzA(this.zza, r0);
    }
}
