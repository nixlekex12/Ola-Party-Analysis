package com.google.android.gms.internal.location;

import androidx.annotation.GuardedBy;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo {
    private static final SimpleDateFormat zza = null;
    private static final SimpleDateFormat zzb = null;

    @GuardedBy
    private static final StringBuilder zzc = null;

    static {
        Locale r1 = Locale.ROOT;
        zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", r1);
        zzb = new SimpleDateFormat("MM-dd HH:mm:ss", r1);
        zzc = new StringBuilder(33);
    }

    public static void zza(long r9, StringBuilder r11) {
        if (r9 != 0) goto L7;
        String r10 = "0s";
    L5:
        r11.append(r10);
        return;
    L7:
        r11.ensureCapacity(r11.length() + 27);
        boolean r4 = false;
        if (r9 >= 0) goto L14;
        r11.append("-");
        if (r9 == Long.MIN_VALUE) goto L12;
        r9 = -r9;
        goto L14
    L12:
        r9 = Long.MAX_VALUE;
        r4 = true;
    L14:
        if (r9 < 86400000) goto L16;
        r11.append(r9 / 86400000);
        r11.append("d");
        r9 = r9 % 86400000;
    L16:
        if (true != r4) goto L20;
        r9 = 25975808;
    L20:
        if (r9 < 3600000) goto L23;
        r11.append(r9 / 3600000);
        r11.append("h");
        r9 = r9 % 3600000;
    L23:
        if (r9 < 60000) goto L26;
        r11.append(r9 / 60000);
        r11.append("m");
        r9 = r9 % 60000;
    L26:
        if (r9 < 1000) goto L29;
        r11.append(r9 / 1000);
        r11.append("s");
        r9 = r9 % 1000;
    L29:
        if (r9 <= 0) goto L31;
        r11.append(r9);
        r10 = "ms";
        goto L5
    }
}
