package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzftm extends zzbae implements zzftn {
    public zzftm() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.zzbae
    protected final boolean zzdF(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 2: goto L9;
            case 3: goto L12;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
        r2.readString();
    L10:
        r2.readString();
    L11:
        zzbaf.zzc(r2);
        goto L12
    L6:
        r2.readInt();
        goto L11
    L7:
        r2.createByteArray();
        goto L11
    L8:
        r2.createIntArray();
        goto L11
    L9:
        IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
    L12:
        r3.writeNoException();
        return true;
    }
}
