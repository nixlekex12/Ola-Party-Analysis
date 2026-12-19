package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdz {
    public static int zza(Context r1) {
        return zzf(r1, "crash_without_write");
    }

    public static int zzb(Context r1) {
        return zzf(r1, "init_without_write");
    }

    public static void zzc(Context r1) {
        zzg(r1, "crash_without_write");
    }

    public static void zzd(Context r1) {
        zzg(r1, "init_without_write");
    }

    public static void zze(Context r2) {
        SharedPreferences r3 = r2.getSharedPreferences("admob", 0);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
    }

    private static int zzf(Context r2, String r3) {
        SharedPreferences r4 = r2.getSharedPreferences("admob", 0);
        if (r4 != null) goto L8;
        return 0;
    L8:
        return r4.getInt(r3, 0);
    L7:
        return 0;
    }

    private static void zzg(Context r2, String r3) {
        SharedPreferences r0 = r2.getSharedPreferences("admob", 0);
        if (r0 != null) goto L5;
        return;
    L5:
        int r4 = zzf(r2, r3) + 1;
        r0.edit().putInt(r3, r4).commit();
    }
}
