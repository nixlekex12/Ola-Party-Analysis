package com.applovin.impl;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class cs {
    private static long a(Map r0, String r1) {
        if (r0 != null) goto L10;
        return -9223372036854775807L;
    L10:
        String r2 = (String) r0.get(r1);     // Catch: NumberFormatException -> L9
        if (r2 == null) goto L12;
        return Long.parseLong(r2);
    L12:
        return -9223372036854775807L;
    L13:
        return -9223372036854775807L;
    }

    public static Pair a(x6 r4) {
        Map r5 = r4.d();
        if (r5 != null) goto L7;
        return null;
    L7:
        return new Pair(Long.valueOf(a(r5, "LicenseDurationRemaining")), Long.valueOf(a(r5, "PlaybackDurationRemaining")));
    }
}
