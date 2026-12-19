package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbae;
import com.google.android.gms.internal.ads.zzbaf;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdi extends zzbae implements zzdj {
    public zzdi() {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r3, Parcel r4, Parcel r5, int r6) throws RemoteException {
        if (r3 != 1) goto L6;
        String r7 = r4.readString();
        IObjectWrapper r0 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r4.readStrongBinder());
        zzbaf.zzc(r4);
        zze(r7, r0, r1);
        r5.writeNoException();
        return true;
    L6:
        return false;
    }
}
