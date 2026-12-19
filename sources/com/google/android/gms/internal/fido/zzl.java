package com.google.android.gms.internal.fido;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedCallbacks");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        Status r5 = (Status) zzc.zza(r2, Status.CREATOR);
        PendingIntent r6 = (PendingIntent) zzc.zza(r2, PendingIntent.CREATOR);
        zzc.zzc(r2);
        zzb(r5, r6);
        return true;
    L6:
        return false;
    }
}
