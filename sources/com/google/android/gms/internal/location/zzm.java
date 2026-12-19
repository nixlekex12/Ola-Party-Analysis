package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationCallback;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends zzw {
    final /* synthetic */ LocationCallback zza;

    zzm(zzz r1, GoogleApiClient r2, LocationCallback r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        ((zzbe) r3).zzy(ListenerHolders.createListenerKey(this.zza, LocationCallback.class.getSimpleName()), new zzx(this));
    }
}
