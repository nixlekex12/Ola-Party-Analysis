package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class zzn {

    @Nullable
    private final Messenger zza;

    @Nullable
    private final zzd zzb;

    zzn(IBinder r4) throws RemoteException {
        String r0 = r4.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(r0) == false) goto L7;
        this.zza = new Messenger(r4);
        this.zzb = null;
        return;
    L7:
        if ("com.google.android.gms.iid.IMessengerCompat".equals(r0) == false) goto L10;
        this.zzb = new zzd(r4);
        this.zza = null;
        return;
    L10:
        String r5 = String.valueOf(r0);
        if (r5.length() == 0) goto L13;
        String r6 = "Invalid interface descriptor: ".concat(r5);
    L14:
        Log.w("MessengerIpcClient", r6);
        throw new RemoteException();
    L13:
        r6 = new String("Invalid interface descriptor: ");
        goto L14
    }

    final void zza(Message r2) throws RemoteException {
        Messenger r0 = this.zza;
        if (r0 == null) goto L6;
        r0.send(r2);
        return;
    L6:
        zzd r1 = this.zzb;
        if (r1 == null) goto L11;
        r1.zzb(r2);
        return;
    L11:
        throw new IllegalStateException("Both messengers are null");
    }
}
