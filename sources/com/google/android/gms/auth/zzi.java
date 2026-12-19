package com.google.android.gms.auth;

import android.os.IBinder;
import android.os.RemoteException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzi implements zzk {
    final /* synthetic */ AccountChangeEventsRequest zza;

    zzi(AccountChangeEventsRequest r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.auth.zzk
    public final /* bridge */ /* synthetic */ Object zza(IBinder r2) throws RemoteException, IOException, GoogleAuthException {
        AccountChangeEventsResponse r3 = com.google.android.gms.internal.auth.zze.zzb(r2).zzh(this.zza);
        zzl.zzd(r3);
        return r3.getEvents();
    }
}
