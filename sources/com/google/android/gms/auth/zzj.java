package com.google.android.gms.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzby;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzj implements zzk {
    final /* synthetic */ String zza;

    zzj(String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.auth.zzk
    public final /* bridge */ /* synthetic */ Object zza(IBinder r5) throws RemoteException, IOException, GoogleAuthException {
        Bundle r6 = com.google.android.gms.internal.auth.zze.zzb(r5).zzg(this.zza);
        zzl.zzd(r6);
        String r0 = r6.getString("Error");
        Intent r7 = (Intent) r6.getParcelable("userRecoveryIntent");
        zzby r1 = zzby.zza(r0);
        if (zzby.zzc.equals(r1) == false) goto L7;
        return Boolean.TRUE;
    L7:
        if (zzby.zzb(r1) == false) goto L11;
        zzl.zzc().w("isUserRecoverableError status: ".concat(String.valueOf(r1)), new Object[0]);
        throw new UserRecoverableAuthException(r0, r7);
    L11:
        throw new GoogleAuthException(r0);
    }
}
