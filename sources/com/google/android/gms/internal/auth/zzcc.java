package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.appcompat.widget.j0;
import androidx.core.os.p;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcc {

    @GuardedBy
    private static UserManager zza;
    private static volatile boolean zzb;

    static {
        zzb = !zzb();
    }

    private zzcc() {
    }

    public static boolean zza(Context r8) {
        if (zzb() == true) goto L5;
    L40:
        return false;
    L5:
        if (zzb == true) goto L40;
        monitor-enter(zzcc.class);
    L37:
        th = move-exception;
        throw th;
    L10:
        if (zzb == false) goto L13;
        monitor-exit(zzcc.class);     // Catch: Throwable -> L37
        goto L40
    L13:
        int r3 = 1;
    L15:
        if (r3 > 2) goto L29;
        if (zza != null) goto L19;
        zza = (UserManager) j0.a(r8, UserManager.class);     // Catch: Throwable -> L37
    L19:
        UserManager r4 = zza;     // Catch: Throwable -> L37
        if (r4 == null) goto L21;
    L27:
        e = move-exception;
        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);     // Catch: Throwable -> L37
        zza = null;     // Catch: Throwable -> L37
        r3 = r3 + 1;     // Catch: Throwable -> L37
        goto L15
    L23:
        if (p.a(r4) == true) goto L26;
    L25:
        if (r4.isUserRunning(Process.myUserHandle()) == true) goto L29;
    L26:
        boolean r9 = true;
    L30:
        if (r9 == false) goto L32;
        zza = null;     // Catch: Throwable -> L37
    L32:
        if (r9 == false) goto L34;
        zzb = true;     // Catch: Throwable -> L37
    L34:
        monitor-exit(zzcc.class);     // Catch: Throwable -> L37
        if (r9 == true) goto L40;
        return true;
    L21:
        r9 = true;
    L29:
        r9 = false;
        goto L30
    }

    public static boolean zzb() {
        if (Build.VERSION.SDK_INT < 24) goto L6;
        return true;
    L6:
        return false;
    }
}
