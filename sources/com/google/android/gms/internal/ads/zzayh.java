package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.DisplayMetrics;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayh {
    public static final /* synthetic */ int zza = 0;
    private static final char[] zzb = null;

    static {
        zzb = "0123456789abcdef".toCharArray();
    }

    public static long zza(double r0, int r2, DisplayMetrics r3) {
        return Math.round(r0 / ((double) r3.density));
    }

    public static String zzb(byte[] r6) {
        int r0 = r6.length;
        char[] r1 = new char[r0 + r0];
        int r2 = 0;
    L4:
        if (r2 >= r6.length) goto L7;
        int r3 = r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        char[] r4 = zzb;
        int r5 = r2 + r2;
        r1[r5] = r4[r3 >>> 4];
        r1[r5 + 1] = r4[r3 & 15];
        r2 = r2 + 1;
        goto L4
    L7:
        return new String(r1);
    }

    public static boolean zzc() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean zzd(String r0) {
        if (r0 != null) goto L4;
        return true;
    L4:
        if (r0.isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean zze(DisplayMetrics r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.density == 0.0f) goto L9;
        return true;
    L9:
        return false;
    }

    public static byte[] zzf(String r7) {
        int r0 = r7.length();
        if ((r0 % 2) != 0) goto L9;
        byte[] r1 = new byte[r0 / 2];
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L7;
        r1[r2 / 2] = (byte) ((Character.digit(r7.charAt(r2), 16) << 4) + Character.digit(r7.charAt(r2 + 1), 16));
        r2 = r2 + 2;
        goto L5
    L7:
        return r1;
    L9:
        throw new IllegalArgumentException("String must be of even-length");
    }
}
