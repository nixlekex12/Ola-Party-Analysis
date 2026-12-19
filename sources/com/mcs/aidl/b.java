package com.mcs.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends Binder implements c {
    public static c Z(IBinder r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        IInterface r0 = r2.queryLocalInterface("com.mcs.aidl.IMcsSdkService");
        if (r0 == null) goto L12;
        if ((r0 instanceof c) == false) goto L12;
        return (c) r0;
    L12:
        return new a(r2);
    }
}
