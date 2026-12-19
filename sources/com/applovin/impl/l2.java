package com.applovin.impl;

import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class l2 {
    private static Method a;

    public static IBinder a(Bundle r2, String r3) {
        if (yp.a < 18) goto L7;
        return r2.getBinder(r3);
    L7:
        return b(r2, r3);
    }

    private static IBinder b(Bundle r8, String r9) {
        Method r0 = a;
        if (r0 != null) goto L20;
        Method r1 = Bundle.class.getMethod("getIBinder", new Class[]{String.class});     // Catch: NoSuchMethodException -> L6
        a = r1;     // Catch: NoSuchMethodException -> L6
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L6
        r0 = a;
    L6:
        e = e;
        String r10 = "Failed to retrieve getIBinder method";
    L8:
        kc.b("BundleUtil", r10, e);
        return null;
    L20:
        return (IBinder) r0.invoke(r8, new Object[]{r9});
    L12:
        e = e;
        r10 = "Failed to invoke getIBinder via reflection";
        goto L8
    }
}
