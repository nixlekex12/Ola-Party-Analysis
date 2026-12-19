package com.google.android.libraries.places.internal;

import android.content.Context;
import android.os.Build;
import android.os.DropBoxManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgt {

    @Nullable
    @GuardedBy
    private static DropBoxManager zza;

    @GuardedBy
    private static final LinkedHashMap zzb = null;

    @Nullable
    @GuardedBy
    private static String zzc;

    static {
        zzb = new zzgs(16, 0.75f, true);
    }

    public static synchronized void zza(Context r1, boolean r2) {
        monitor-enter(zzgt.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L9;
        zza = (DropBoxManager) r1.getApplicationContext().getSystemService("dropbox");     // Catch: Throwable -> L11
        zzc = "com.google.android.libraries.places";     // Catch: Throwable -> L11
        monitor-exit(zzgt.class);
        return;
    L9:
        monitor-exit(zzgt.class);
    }

    public static synchronized void zzb(Throwable r17) {
        monitor-enter(zzgt.class);
        long r2 = Thread.currentThread().getId();     // Catch: Throwable -> L29
        int r0 = r17.hashCode();     // Catch: Throwable -> L29
        Integer r4 = (Integer) zzb.get(Long.valueOf(r2));     // Catch: Throwable -> L29
        if (r4 != null) goto L7;
    L11:
        DropBoxManager r5 = zza;     // Catch: Throwable -> L29
        if (r5 != null) goto L14;
    L27:
        monitor-exit(zzgt.class);
        return;
    L14:
        if (r5.isTagEnabled("system_app_crash") == false) goto L27;
        DropBoxManager r6 = zza;     // Catch: Throwable -> L29
        StringBuilder r7 = new StringBuilder();     // Catch: Throwable -> L29
        Object[] r8 = new Object[3];     // Catch: Throwable -> L29
        r8[0] = zzc;     // Catch: Throwable -> L29
        List r9 = zzjc.zzb('.').zzc("3.1.0");     // Catch: Throwable -> L29
        if (r9.size() == 3) goto L18;
    L17:
        long r11 = -1;
    L24:
        r8[1] = Long.valueOf(r11);     // Catch: Throwable -> L29
        r8[2] = "3.1.0";     // Catch: Throwable -> L29
        r7.append(String.format("Package: %s v%d (%s)\n", r8));     // Catch: Throwable -> L29
        r7.append(String.format("Build: %s\n", new Object[]{Build.FINGERPRINT}));     // Catch: Throwable -> L29
        r7.append("\n");     // Catch: Throwable -> L29
        r7.append(Log.getStackTraceString(r17));     // Catch: Throwable -> L29
        r6.addText("system_app_crash", r7.toString());     // Catch: Throwable -> L29
        zzb.put(Long.valueOf(r2), Integer.valueOf(r0));     // Catch: Throwable -> L29
        monitor-exit(zzgt.class);
        return;
    L18:
        long r13 = 0;
        int r10 = 0;
    L33:
        if (r10 >= r9.size()) goto L23;
        r13 = (r13 * 100) + ((long) Integer.parseInt((String) r9.get(r10)));
        r10 = r10 + 1;
        goto L33
    L23:
        r11 = r13;
        goto L24
    L7:
        if (r4.intValue() != r0) goto L11;
        monitor-exit(zzgt.class);
        return;
    L29:
        th = move-exception;
        throw th;
    }
}
