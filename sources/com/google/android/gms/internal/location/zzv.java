package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationListener;

/* JADX INFO: loaded from: classes3.dex */
final class zzv extends zzw {
    final /* synthetic */ LocationListener zza;

    zzv(zzz r1, GoogleApiClient r2, LocationListener r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r3) throws RemoteException {
        ((zzbe) r3).zzz(ListenerHolders.createListenerKey(this.zza, LocationListener.class.getSimpleName()), new zzx(this));
    }
}
