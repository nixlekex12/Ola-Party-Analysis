package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzd extends zzi implements zze {
    public static zze zzn(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        if ((r0 instanceof zze) == false) goto L10;
        return (zze) r0;
    L10:
        return new zzc(r2);
    }
}
