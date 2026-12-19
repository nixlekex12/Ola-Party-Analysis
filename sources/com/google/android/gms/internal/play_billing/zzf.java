package com.google.android.gms.internal.play_billing;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzf extends zzi implements zzg {
    public zzf() {
        super("com.android.vending.billing.IInAppBillingServiceCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.zzi
    protected final boolean zzb(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L10;
        Bundle r5 = (Bundle) zzj.zza(r2, Bundle.CREATOR);
        int r6 = r2.dataAvail();
        if (r6 > 0) goto L9;
        zza(r5);
        r3.writeNoException();
        return true;
    L9:
        throw new BadParcelableException("Parcel data not fully consumed, unread size: " + r6);
    L10:
        return false;
    }
}
