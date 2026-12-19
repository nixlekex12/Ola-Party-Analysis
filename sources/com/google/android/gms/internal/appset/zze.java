package com.google.android.gms.internal.appset;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zze extends zzb implements zzf {
    public zze() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // com.google.android.gms.internal.appset.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        zzb((Status) zzc.zza(r2, Status.CREATOR), (com.google.android.gms.appset.zzc) zzc.zza(r2, com.google.android.gms.appset.zzc.CREATOR));
        return true;
    L6:
        return false;
    }
}
