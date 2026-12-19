package com.google.android.gms.common.wrappers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.internal.s;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class InstantApps {
    private static Context zza;

    @Nullable
    private static Boolean zzb;

    public InstantApps() {
    }

    @KeepForSdk
    public static synchronized boolean isInstantApp(@NonNull Context r4) {
        monitor-enter(InstantApps.class);
        Context r1 = r4.getApplicationContext();     // Catch: Throwable -> L25
        Context r2 = zza;     // Catch: Throwable -> L25
        if (r2 == null) goto L14;
        Boolean r3 = zzb;     // Catch: Throwable -> L25
        if (r3 == null) goto L14;
        if (r2 != r1) goto L14;
        boolean r5 = r3.booleanValue();     // Catch: Throwable -> L25
        monitor-exit(InstantApps.class);
        return r5;
    L14:
        zzb = null;     // Catch: Throwable -> L25
        if (PlatformVersion.isAtLeastO() == false) goto L28;
        Boolean r6 = Boolean.valueOf(s.a(r1.getPackageManager()));     // Catch: Throwable -> L25
    L17:
        zzb = r6;     // Catch: Throwable -> L25
    L22:
        zza = r1;     // Catch: Throwable -> L25
        boolean r7 = zzb.booleanValue();     // Catch: Throwable -> L25
        monitor-exit(InstantApps.class);
        return r7;
    L28:
        r4.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");     // Catch: ClassNotFoundException -> L21 Throwable -> L25
        zzb = Boolean.TRUE;     // Catch: ClassNotFoundException -> L21 Throwable -> L25
    L21:
        r6 = Boolean.FALSE;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }
}
