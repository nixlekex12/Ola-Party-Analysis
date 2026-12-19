package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzn extends zzb implements zzo {
    public zzn() {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 2) goto L6;
        Status r5 = (Status) zzc.zza(r2, Status.CREATOR);
        Bundle r6 = (Bundle) zzc.zza(r2, Bundle.CREATOR);
        zzc.zzb(r2);
        zzb(r5, r6);
        return true;
    L6:
        return false;
    }
}
