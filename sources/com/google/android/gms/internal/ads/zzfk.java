package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfk {
    private static final Object zza = null;

    @GuardedBy
    private static final zzfj zzb = null;

    static {
        zza = new Object();
        zzb = zzfj.zza;
    }

    @Pure
    public static String zza(String r3, @Nullable Throwable r4) {
        if (r4 != null) goto L4;
        String r5 = null;
    L17:
        if (TextUtils.isEmpty(r5) == false) goto L19;
        return r3;
    L19:
        return r3 + "\n  " + r5.replace("\n", "\n  ") + "\n";
    L4:
        Object r0 = zza;
        monitor-enter(r0);
        Throwable r1 = r4;
    L7:
        if (r1 == null) goto L14;
    L20:
        th = move-exception;
        throw th;
    L9:
        if ((r1 instanceof UnknownHostException) == true) goto L10;
        r1 = r1.getCause();     // Catch: Throwable -> L20
        goto L7
    L10:
        r5 = "UnknownHostException (no network)";
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L20
        goto L17
    L14:
        r5 = Log.getStackTraceString(r4).trim().replace("\t", "    ");     // Catch: Throwable -> L20
        goto L11
    }

    @Pure
    public static void zzb(@Size String r0, String r1) {
        Object r2 = zza;
        monitor-enter(r2);
        monitor-exit(r2);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void zzc(@Size String r2, String r3) {
        Object r0 = zza;
        monitor-enter(r0);
        Log.e(r2, zza(r3, null));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void zzd(@Size String r1, String r2, @Nullable Throwable r3) {
        Object r0 = zza;
        monitor-enter(r0);
        Log.e(r1, zza(r2, r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void zze(@Size String r2, String r3) {
        Object r0 = zza;
        monitor-enter(r0);
        Log.i(r2, zza(r3, null));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void zzf(@Size String r2, String r3) {
        Object r0 = zza;
        monitor-enter(r0);
        Log.w(r2, zza(r3, null));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Pure
    public static void zzg(@Size String r1, String r2, @Nullable Throwable r3) {
        Object r0 = zza;
        monitor-enter(r0);
        Log.w(r1, zza(r2, r3));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
