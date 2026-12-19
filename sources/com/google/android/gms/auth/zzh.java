package com.google.android.gms.auth;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzh implements zzk {
    final /* synthetic */ String zza;
    final /* synthetic */ Bundle zzb;

    zzh(String r1, Bundle r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.auth.zzk
    public final /* bridge */ /* synthetic */ Object zza(IBinder r3) throws RemoteException, IOException, GoogleAuthException {
        Bundle r4 = com.google.android.gms.internal.auth.zze.zzb(r3).zzd(this.zza, this.zzb);
        zzl.zzd(r4);
        String r0 = r4.getString("Error");
        if (r4.getBoolean("booleanResult") == false) goto L7;
        return null;
    L7:
        throw new GoogleAuthException(r0);
    }
}
