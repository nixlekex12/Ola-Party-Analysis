package com.google.android.gms.internal.location;

import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends zzw {
    final /* synthetic */ LocationRequest zza;
    final /* synthetic */ LocationListener zzb;
    final /* synthetic */ Looper zzc;

    zzs(zzz r1, GoogleApiClient r2, LocationRequest r3, LocationListener r4, Looper r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r6) throws RemoteException {
        zzx r0 = new zzx(this);
        ((zzbe) r6).zzC(zzbf.zzc(null, this.zza), ListenerHolders.createListenerHolder(this.zzb, zzbn.zza(this.zzc), LocationListener.class.getSimpleName()), r0);
    }
}
