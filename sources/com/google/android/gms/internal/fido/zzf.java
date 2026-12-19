package com.google.android.gms.internal.fido;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzf extends zzb implements zzg {
    public zzf() {
        super("com.google.android.gms.fido.fido2.api.ICredentialListCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    protected final boolean zza(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        ArrayList r6 = zzc.zzb(r3);
        zzc.zzc(r3);
        zzb(r6);
    L10:
        r4.writeNoException();
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        Status r7 = (Status) zzc.zza(r3, Status.CREATOR);
        zzc.zzc(r3);
        zzc(r7);
        goto L10
    }
}
