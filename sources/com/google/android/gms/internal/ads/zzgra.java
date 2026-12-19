package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgra {
    public static final Charset zza = null;

    static {
        zza = Charset.forName("UTF-8");
    }

    public static final zzgze zza(String r4) throws GeneralSecurityException {
        byte[] r0 = new byte[r4.length()];
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L13;
        char r2 = r4.charAt(r1);
        if (r2 < '!') goto L11;
        if (r2 > '~') goto L11;
        r0[r1] = (byte) r2;
        r1 = r1 + 1;
    L11:
        throw new GeneralSecurityException("Not a printable ASCII character: " + r2);
    L13:
        return zzgze.zzb(r0);
    }

    public static final zzgze zzb(String r4) {
        byte[] r0 = new byte[r4.length()];
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L13;
        char r2 = r4.charAt(r1);
        if (r2 < '!') goto L11;
        if (r2 > '~') goto L11;
        r0[r1] = (byte) r2;
        r1 = r1 + 1;
    L11:
        throw new zzgqz("Not a printable ASCII character: " + r2);
    L13:
        return zzgze.zzb(r0);
    }

    public static boolean zzc(byte[] r4, byte[] r5) {
        if (r5.length < r4.length) goto L13;
        int r0 = 0;
    L6:
        if (r0 >= r4.length) goto L11;
        if (r5[r0] != r4[r0]) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }
}
