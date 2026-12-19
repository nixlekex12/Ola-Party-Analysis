package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r2, Parcel r3, Parcel r4, int r5) throws RemoteException {
        if (r2 != 1) goto L5;
        ProxyResponse r6 = (ProxyResponse) zzc.zza(r3, ProxyResponse.CREATOR);
        zzc.zzb(r3);
        zzb(r6);
    L10:
        r4.writeNoException();
        return true;
    L5:
        if (r2 == 2) goto L8;
        return false;
    L8:
        String r7 = r3.readString();
        zzc.zzb(r3);
        zzc(r7);
        goto L10
    }
}
