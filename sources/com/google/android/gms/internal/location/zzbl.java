package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzbl extends com.google.android.gms.location.zzbr {
    final /* synthetic */ LocationSettingsRequest zza;

    zzbl(zzbm r1, GoogleApiClient r2, LocationSettingsRequest r3, String r4) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status r3) {
        return new LocationSettingsResult(r3, null);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        ((zzbe) r3).zzr(this.zza, this, null);
    }
}
