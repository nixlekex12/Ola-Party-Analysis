package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsResponse;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.auth.account.data.IGetAccountChangeEventsCallback");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 2) goto L6;
        Status r5 = (Status) zzc.zza(r2, Status.CREATOR);
        AccountChangeEventsResponse r6 = (AccountChangeEventsResponse) zzc.zza(r2, AccountChangeEventsResponse.CREATOR);
        zzc.zzb(r2);
        zzb(r5, r6);
        return true;
    L6:
        return false;
    }
}
