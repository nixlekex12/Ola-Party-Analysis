package com.tradplus.ads.base.common;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class Util {
    private Util() {
    }

    public static int parseToInteger(String r0) {
        return Integer.parseInt(r0);
    L4:
        return 0;
    }

    public static void printLongStringLog(String r6, String r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.length() == 0) goto L20;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.length() != 0) goto L10;
        return;
    L10:
        if (r7.length() > 3072) goto L14;
        Log.i(r6, r7);
        return;
    L14:
        if (r7.length() <= 3072) goto L16;
        String r1 = r7.substring(0, 3072);
        r7 = r7.replace(r1, "");
        Log.i(r6, r1);
        goto L14
    L16:
        Log.i(r6, r7);
        return;
    }
}
