package com.google.android.gms.internal.ads;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzarq {
    public static final String zza = "Volley";
    public static final boolean zzb = false;
    private static final String zzc = null;

    static {
        zzb = Log.isLoggable("Volley", 2);
        zzc = zzarq.class.getName();
    }

    public zzarq() {
    }

    public static void zza(String r0, Object... r1) {
    }

    public static void zzb(String r1, Object... r2) {
        Log.e(zza, zze(r1, r2));
    }

    public static void zzc(Throwable r1, String r2, Object... r3) {
        Log.e(zza, zze(r2, r3), r1);
    }

    public static void zzd(String r0, Object... r1) {
    }

    private static String zze(String r7, Object... r8) {
        String r9 = String.format(Locale.US, r7, r8);
        StackTraceElement[] r10 = new Throwable().fillInStackTrace().getStackTrace();
        int r1 = 2;
    L4:
        if (r1 >= r10.length) goto L9;
        if (r10[r1].getClassName().equals(zzc) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        String r2 = r10[r1].getClassName();
        String r3 = r2.substring(r2.lastIndexOf(46) + 1);
        String r11 = r3.substring(r3.lastIndexOf(36) + 1) + "." + r10[r1].getMethodName();
    L11:
        return String.format(Locale.US, "[%d] %s: %s", new Object[]{Long.valueOf(Thread.currentThread().getId()), r11, r9});
    L9:
        r11 = "<unknown>";
        goto L11
    }
}
