package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzann {
    private static final Pattern zza = null;

    static {
        zza = Pattern.compile("^NOTE([ \t].*)?$");
    }

    public static float zza(String r2) throws NumberFormatException {
        if (r2.endsWith("%") == false) goto L7;
        return Float.parseFloat(r2.substring(0, r2.length() - 1)) / 100.0f;
    L7:
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long zzb(String r9) throws NumberFormatException {
        int r0 = zzgd.zza;
        String[] r10 = r9.split("\\.", 2);
        int r1 = 0;
        String[] r2 = r10[0].split(":", -1);
        int r3 = r2.length;
        long r4 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r4 = (r4 * 60) + Long.parseLong(r2[r1]);
        r1 = r1 + 1;
        goto L3
    L5:
        long r5 = r4 * 1000;
        if (r10.length != 2) goto L9;
        r5 = r5 + Long.parseLong(r10[1]);
    L9:
        return r5 * 1000;
    }
}
