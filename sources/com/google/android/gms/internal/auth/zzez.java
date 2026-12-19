package com.google.android.gms.internal.auth;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class zzez {
    static final Charset zza = null;
    static final Charset zzb = null;
    static final Charset zzc = null;
    public static final byte[] zzd = null;
    public static final ByteBuffer zze = null;
    public static final zzei zzf = null;

    static {
        zza = Charset.forName("US-ASCII");
        zzb = Charset.forName("UTF-8");
        zzc = Charset.forName("ISO-8859-1");
        byte[] r2 = new byte[0];
        zzd = r2;
        zze = ByteBuffer.wrap(r2);
        int r1 = zzei.zza;
        zzeg r7 = new zzeg(r2, 0, 0, false, null);
        r7.zza(0);     // Catch: zzfa -> L6
        zzf = r7;
        return;
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static int zza(boolean r0) {
        if (r0 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    public static int zzb(byte[] r2) {
        int r0 = r2.length;
        int r3 = zzd(r0, r2, 0, r0);
        if (r3 != 0) goto L6;
        return 1;
    L6:
        return r3;
    }

    public static int zzc(long r2) {
        return (int) (r2 ^ (r2 >>> 32));
    }

    static int zzd(int r1, byte[] r2, int r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r1 = (r1 * 31) + r2[r5];
        r5 = r5 + 1;
        goto L3
    L5:
        return r1;
    }

    static Object zze(Object r0) {
        r0.getClass();
        return r0;
    }

    static Object zzf(Object r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    static Object zzg(Object r0, Object r1) {
        return ((zzfw) r0).zzd().zzc((zzfw) r1).zzg();
    }

    public static String zzh(byte[] r2) {
        return new String(r2, zzb);
    }

    public static boolean zzi(byte[] r0) {
        return zzhm.zzc(r0);
    }
}
