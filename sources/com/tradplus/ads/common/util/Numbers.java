package com.tradplus.ads.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class Numbers {
    private Numbers() {
    }

    public static long convertMillisecondsToSecondsRoundedUp(long r0) {
        return Math.round(Math.ceil(r0 / 1000.0f));
    }

    public static Double parseDouble(Object r4) {
        if ((r4 instanceof Number) == false) goto L7;
        return Double.valueOf(((Number) r4).doubleValue());
    L7:
        if ((r4 instanceof String) == false) goto L13;
        return Double.valueOf((String) r4);
    L11:
        throw new ClassCastException("Unable to parse " + r4 + " as double.");
    L13:
        throw new ClassCastException("Unable to parse " + r4 + " as double.");
    }
}
