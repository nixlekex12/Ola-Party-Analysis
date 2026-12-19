package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzad extends zzae {
    final /* synthetic */ com.google.android.gms.location.zzbx zza;

    zzad(zzaf r1, GoogleApiClient r2, com.google.android.gms.location.zzbx r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        com.google.android.gms.location.zzbx r0 = this.zza;
        Preconditions.checkNotNull(r0, "removeGeofencingRequest can't be null.");
        Preconditions.checkNotNull(this, "ResultHolder not provided.");
        zzba r1 = new zzba(this);
        ((zzam) ((zzbe) r3).getService()).zzm(r0, r1);
    }
}
