package com.google.android.gms.internal.consent_sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcl {

    @Nullable
    @GuardedBy
    private static String zza;

    public static synchronized String zza(Context r2) {
        monitor-enter(zzcl.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L15;
        ContentResolver r3 = r2.getContentResolver();     // Catch: Throwable -> L18
        if (r3 != null) goto L9;
        String r4 = null;
    L10:
        if (r4 != null) goto L12;
    L13:
        r4 = "emulator";
    L14:
        zza = zzb(r4);     // Catch: Throwable -> L18
        goto L15
    L12:
        if (zzct.zza(true) == false) goto L14;
    L9:
        r4 = Settings.Secure.getString(r3, "android_id");     // Catch: Throwable -> L18
    L15:
        String r5 = zza;     // Catch: Throwable -> L18
        monitor-exit(zzcl.class);
        return r5;
    }

    private static String zzb(String r7) {
        int r1 = 0;
    L4:
        if (r1 >= 3) goto L15;
        MessageDigest r2 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L7 ArithmeticException -> L10
        r2.update(r7.getBytes());     // Catch: NoSuchAlgorithmException -> L7 ArithmeticException -> L10
        goto L8
    L6:
        return String.format("%032X", new Object[]{new BigInteger(1, r2.digest())});
    L7:
        r1 = r1 + 1;
    L8:
        return "";
    L15:
        return "";
    }
}
