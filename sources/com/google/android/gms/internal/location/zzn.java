package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzn extends zzw {
    final /* synthetic */ boolean zza;

    zzn(zzz r1, GoogleApiClient r2, boolean r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        ((zzbe) r3).zzF(this.zza, new zzy(this));
    }
}
