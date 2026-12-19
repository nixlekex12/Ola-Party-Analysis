package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcr {
    public static final Handler zza = null;
    public static final Executor zzb = null;

    static {
        zza = new Handler(Looper.getMainLooper());
        zzb = new zzcq("Google consent worker");
    }

    public static void zza() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method must be call on main thread.");
    }
}
