package com.google.android.gms.cloudmessaging;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc extends ClassLoader {
    public zzc() {
    }

    @Override // java.lang.ClassLoader
    protected final Class<?> loadClass(String r3, boolean r4) throws ClassNotFoundException {
        if ("com.google.android.gms.iid.MessengerCompat".equals(r3) == false) goto L12;
        if (Log.isLoggable("CloudMessengerCompat", 3) == false) goto L7;
        return zzd.class;
    L7:
        if (Build.VERSION.SDK_INT != 23) goto L14;
        Log.isLoggable("CloudMessengerCompat", 3);
        return zzd.class;
    L14:
        return zzd.class;
    L12:
        return super.loadClass(r3, r4);
    }
}
