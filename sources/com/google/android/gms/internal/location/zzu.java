package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes3.dex */
final class zzu extends zzw {
    final /* synthetic */ LocationRequest zza;
    final /* synthetic */ PendingIntent zzb;

    zzu(zzz r1, GoogleApiClient r2, LocationRequest r3, PendingIntent r4) {
        this.zza = r3;
        this.zzb = r4;
        super(r2);
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    protected final /* bridge */ /* synthetic */ void doExecute(Api.AnyClient r4) throws RemoteException {
        zzx r0 = new zzx(this);
        ((zzbe) r4).zzD(zzbf.zzc(null, this.zza), this.zzb, r0);
    }
}
