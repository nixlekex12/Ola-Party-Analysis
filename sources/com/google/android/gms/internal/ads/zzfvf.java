package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvf {
    private static zzfvf zza;
    private final String zzb;
    private final SharedPreferences zzc;

    static {
    }

    private zzfvf(Context r3) {
        this.zzb = r3.getPackageName();
        this.zzc = r3.getSharedPreferences("paid_storage_sp", 0);
    }

    static zzfvf zzb(Context r1) {
        if (zza != null) goto L6;
        zza = new zzfvf(r1);
    L6:
        return zza;
    }

    final long zza(String r3, long r4) {
        return this.zzc.getLong(r3, -1);
    }

    @Nullable
    final String zzc(String r2, String r3) {
        return this.zzc.getString(r2, null);
    }

    final void zzd(String r5, Object r6) throws IOException {
        if ((r6 instanceof String) == false) goto L7;
        SharedPreferences.Editor r7 = this.zzc.edit().putString(r5, (String) r6);
    L12:
        if (r7.commit() == false) goto L16;
        return;
    L16:
        throw new IOException("Failed to store " + r5 + " for app " + this.zzb);
    L7:
        if ((r6 instanceof Long) == false) goto L10;
        r7 = this.zzc.edit().putLong(r5, ((Long) r6).longValue());
        goto L12
    L10:
        if ((r6 instanceof Boolean) == false) goto L14;
        r7 = this.zzc.edit().putBoolean(r5, ((Boolean) r6).booleanValue());
        goto L12
    L14:
        Log.e("PaidLifecycleSPHandler", "Unexpected object class " + String.valueOf(r6.getClass()) + " for app " + this.zzb);
        goto L16
    }

    final void zze(String r4) throws IOException {
        if (this.zzc.edit().remove(r4).commit() == false) goto L6;
        return;
    L6:
        throw new IOException("Failed to remove " + r4 + " for app " + this.zzb);
    }

    final boolean zzf(String r2, boolean r3) {
        return this.zzc.getBoolean(r2, true);
    }

    final boolean zzg(String r2) {
        return this.zzc.contains(r2);
    }
}
