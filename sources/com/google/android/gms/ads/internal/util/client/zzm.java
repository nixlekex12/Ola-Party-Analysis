package com.google.android.gms.ads.internal.util.client;

import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzfyt;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class zzm {
    protected static final zzfyt zza = null;

    static {
        zza = zzfyt.zzb(4000);
    }

    @VisibleForTesting
    static String zzd(String r3) {
        StackTraceElement[] r0 = Thread.currentThread().getStackTrace();
        if (r0.length >= 4) goto L5;
        return r3;
    L5:
        return r3 + " @" + r0[3].getLineNumber();
    }

    public static void zze(String r2) {
        if (zzm(3) == false) goto L12;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.length() <= 4000) goto L15;
        Iterator r3 = zza.zzd(r2).iterator();
    L10:
        if (r3.hasNext() == false) goto L16;
        String r0 = (String) r3.next();
        goto L10
    L16:
        return;
    L15:
        return;
    }

    public static void zzf(String r0, Throwable r1) {
        zzm(3);
    }

    public static void zzg(String r4) {
        if (zzm(6) == true) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
    L17:
        Log.e("Ads", r4);
        return;
    L7:
        if (r4.length() <= 4000) goto L17;
        Iterator r5 = zza.zzd(r4).iterator();
        boolean r1 = true;
    L11:
        if (r5.hasNext() == false) goto L23;
        String r3 = (String) r5.next();
        if (r1 == false) goto L15;
        Log.e("Ads", r3);
    L16:
        r1 = false;
        goto L11
    L15:
        Log.e("Ads-cont", r3);
        goto L16
    }

    public static void zzh(String r1, Throwable r2) {
        if (zzm(6) == false) goto L6;
        Log.e("Ads", r1, r2);
        return;
    }

    public static void zzi(String r4) {
        if (zzm(4) == true) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
    L17:
        Log.i("Ads", r4);
        return;
    L7:
        if (r4.length() <= 4000) goto L17;
        Iterator r5 = zza.zzd(r4).iterator();
        boolean r1 = true;
    L11:
        if (r5.hasNext() == false) goto L23;
        String r3 = (String) r5.next();
        if (r1 == false) goto L15;
        Log.i("Ads", r3);
    L16:
        r1 = false;
        goto L11
    L15:
        Log.i("Ads-cont", r3);
        goto L16
    }

    public static void zzj(String r4) {
        if (zzm(5) == true) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
    L17:
        Log.w("Ads", r4);
        return;
    L7:
        if (r4.length() <= 4000) goto L17;
        Iterator r5 = zza.zzd(r4).iterator();
        boolean r1 = true;
    L11:
        if (r5.hasNext() == false) goto L23;
        String r3 = (String) r5.next();
        if (r1 == false) goto L15;
        Log.w("Ads", r3);
    L16:
        r1 = false;
        goto L11
    L15:
        Log.w("Ads-cont", r3);
        goto L16
    }

    public static void zzk(String r1, Throwable r2) {
        if (zzm(5) == false) goto L6;
        Log.w("Ads", r1, r2);
        return;
    }

    public static void zzl(String r1, @Nullable Throwable r2) {
        if (zzm(5) == false) goto L10;
        String r3 = zzd(r1);
        if (r2 == null) goto L8;
        zzk(r3, r2);
        return;
    L8:
        zzj(r3);
        return;
    }

    public static boolean zzm(int r1) {
        if (r1 < 5) goto L5;
        return true;
    L5:
        if (Log.isLoggable("Ads", r1) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
