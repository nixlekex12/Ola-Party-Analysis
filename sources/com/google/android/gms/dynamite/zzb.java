package com.google.android.gms.dynamite;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {

    @Nullable
    @GuardedBy
    private static ClassLoader zza;

    @Nullable
    @GuardedBy
    private static Thread zzb;

    static {
    }

    @Nullable
    public static synchronized ClassLoader zza() {
        monitor-enter(zzb.class);
    L64:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L61;
        Thread r1 = zzb;     // Catch: Throwable -> L64
        ClassLoader r2 = null;
        if (r1 != null) goto L49;
        ThreadGroup r3 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L64
        if (r3 != null) goto L12;
        r1 = null;
    L44:
        zzb = r1;     // Catch: Throwable -> L64
        if (r1 != null) goto L49;
    L57:
        zza = r2;     // Catch: Throwable -> L64
        goto L61
    L12:
        monitor-enter(Void.class);     // Catch: Throwable -> L64
        int r4 = r3.activeGroupCount();     // Catch: Throwable -> L37 SecurityException -> L39
        ThreadGroup[] r5 = new ThreadGroup[r4];     // Catch: Throwable -> L37 SecurityException -> L39
        r3.enumerate(r5);     // Catch: Throwable -> L37 SecurityException -> L39
        int r6 = 0;
        int r7 = 0;
    L14:
        if (r7 >= r4) goto L19;
        ThreadGroup r8 = r5[r7];     // Catch: Throwable -> L37 SecurityException -> L39
        if ("dynamiteLoader".equals(r8.getName()) == true) goto L20;
        r7 = r7 + 1;     // Catch: Throwable -> L37 SecurityException -> L39
    L20:
        if (r8 != null) goto L22;
        r8 = new ThreadGroup(r3, "dynamiteLoader");     // Catch: Throwable -> L37 SecurityException -> L39
    L22:
        int r9 = r8.activeCount();     // Catch: Throwable -> L37 SecurityException -> L39
        Thread[] r10 = new Thread[r9];     // Catch: Throwable -> L37 SecurityException -> L39
        r8.enumerate(r10);     // Catch: Throwable -> L37 SecurityException -> L39
    L23:
        if (r6 >= r9) goto L28;
        Thread r11 = r10[r6];     // Catch: Throwable -> L37 SecurityException -> L39
        if ("GmsDynamite".equals(r11.getName()) == true) goto L29;
        r6 = r6 + 1;
    L29:
        if (r11 == null) goto L67;
    L42:
        monitor-exit(Void.class);     // Catch: Throwable -> L37
        r1 = r11;
        goto L44
    L67:
        zza r12 = new zza(r8, "GmsDynamite");     // Catch: SecurityException -> L35 Throwable -> L37
        r12.setContextClassLoader(null);     // Catch: SecurityException -> L33 Throwable -> L37
        f.h(r12, "\u200bcom.google.android.gms.dynamite.zzb").start();     // Catch: SecurityException -> L33 Throwable -> L37
        r11 = r12;
    L33:
        SecurityException e = e;
        r11 = r12;
    L41:
        Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e.getMessage());     // Catch: Throwable -> L37
    L35:
        e = move-exception;
        e = e;
        goto L41
    L28:
        r11 = null;
        goto L29
    L19:
        r8 = null;
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L64
    L39:
        e = move-exception;
        e = e;
        r11 = null;
    L49:
        monitor-enter(r1);     // Catch: Throwable -> L64
        r2 = zzb.getContextClassLoader();     // Catch: Throwable -> L52 SecurityException -> L54
    L56:
        monitor-exit(r1);     // Catch: Throwable -> L52
    L52:
        th = move-exception;
        throw th;     // Catch: Throwable -> L64
    L54:
        e = move-exception;
        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e.getMessage());     // Catch: Throwable -> L52
    L61:
        ClassLoader r13 = zza;     // Catch: Throwable -> L64
        monitor-exit(zzb.class);
        return r13;
    }
}
