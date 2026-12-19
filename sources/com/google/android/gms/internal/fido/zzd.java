package com.google.android.gms.internal.fido;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzd extends zzb implements zze {
    public zzd() {
        super("com.google.android.gms.fido.fido2.api.IBooleanCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean zza(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        boolean r7 = false;
        if (r3 != 1) goto L5;
        int r8 = zzc.zza;
        int r9 = r4.readInt();
        zzc.zzc(r4);
        if (r9 == 0) goto L11;
        r7 = true;
    L11:
        zzb(r7);
    L12:
        r5.writeNoException();
        return true;
    L5:
        if (r3 == 2) goto L7;
        return false;
    L7:
        Status r10 = (Status) zzc.zza(r4, Status.CREATOR);
        zzc.zzc(r4);
        zzc(r10);
        goto L12
    }
}
