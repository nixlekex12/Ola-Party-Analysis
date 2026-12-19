package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.GeofencingRequest;

/* JADX INFO: loaded from: classes3.dex */
final class zzac extends zzae {
    final /* synthetic */ GeofencingRequest zza;
    final /* synthetic */ PendingIntent zzb;

    zzac(zzaf r1, GoogleApiClient r2, GeofencingRequest r3, PendingIntent r4) {
        this.zza = r3;
        this.zzb = r4;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        ((zzbe) r3).zzq(this.zza, this.zzb, this);
    }
}
