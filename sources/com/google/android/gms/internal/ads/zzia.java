package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class zzia {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;

    static {
        zza = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
        zzb = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");
    }

    public static long zza(@Nullable String r9, @Nullable String r10) {
        long r1 = -1;
        if (TextUtils.isEmpty(r9) == true) goto L8;
        r1 = Long.parseLong(r9);     // Catch: NumberFormatException -> L6
    L6:
        zzfk.zzc("HttpUtil", "Unexpected Content-Length [" + r9 + "]");
    L8:
        if (TextUtils.isEmpty(r10) == true) goto L29;
        Matcher r0 = zza.matcher(r10);
        if (r0.matches() == true) goto L25;
        return r1;
    L25:
        String r5 = r0.group(2);     // Catch: NumberFormatException -> L23
        r5.getClass();
        long r6 = Long.parseLong(r5);     // Catch: NumberFormatException -> L23
        String r2 = r0.group(1);     // Catch: NumberFormatException -> L23
        r2.getClass();
        long r7 = (r6 - Long.parseLong(r2)) + 1;     // Catch: NumberFormatException -> L23
        if (r1 >= 0) goto L20;
        return r7;
    L20:
        if (r1 == r7) goto L32;
        zzfk.zzf("HttpUtil", "Inconsistent headers [" + r9 + "] [" + r10 + "]");     // Catch: NumberFormatException -> L23
        return Math.max(r1, r7);
    L32:
        return r1;
    L23:
        zzfk.zzc("HttpUtil", "Unexpected Content-Range [" + r10 + "]");
        return r1;
    L29:
        return r1;
    }

    public static long zzb(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L11;
        Matcher r3 = zzb.matcher(r2);
        if (r3.matches() == false) goto L9;
        String r4 = r3.group(1);
        r4.getClass();
        return Long.parseLong(r4);
    L9:
        return -1;
    L11:
        return -1;
    }
}
