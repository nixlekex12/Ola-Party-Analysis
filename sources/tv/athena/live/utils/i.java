package tv.athena.live.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes12.dex */
public class i {
    private static NetworkInfo a;

    private static NetworkInfo a(Context r2) {
        NetworkInfo r0 = a;
        if (r0 != null) goto L6;
    L4:
        a = b(r2);
        return a;
    L6:
        if (r0.isAvailable() == false) goto L4;
        if (r0.isConnectedOrConnecting() == false) goto L4;
        return r0;
    }

    private static NetworkInfo b(Context r2) {
        if (r2 == null) goto L13;
    L7:
        th = move-exception;
        a.c("NetUtils", "error on getActiveNetworkInfo " + th);
        return null;
    L4:
        if (c(r2) == null) goto L14;
        return c(r2).getActiveNetworkInfo();
    L14:
        return null;
    L13:
        return null;
    }

    private static ConnectivityManager c(Context r1) {
        return (ConnectivityManager) r1.getSystemService("connectivity");
    }

    public static int d(Context r7) {
        NetworkInfo r8 = a(r7);     // Catch: Throwable -> L44
        if (r8 == null) goto L49;
        int r4 = r8.getType();     // Catch: Throwable -> L44
        if (r4 != 1) goto L8;
    L42:
        return 0;
    L8:
        if (r4 == 6) goto L42;
        if (r4 != 0) goto L50;
        int r9 = r8.getSubtype();     // Catch: Throwable -> L44
        if (r9 == 7) goto L41;
        if (r9 == 3) goto L41;
        if (r9 == 14) goto L41;
        if (r9 == 5) goto L41;
        if (r9 == 6) goto L41;
        if (r9 == 12) goto L41;
        if (r9 == 8) goto L41;
        if (r9 == 10) goto L41;
        if (r9 == 15) goto L41;
        if (r9 == 9) goto L41;
        if (r9 == 1) goto L40;
        if (r9 == 4) goto L40;
        if (r9 == 2) goto L40;
        if (r9 == 11) goto L40;
        if (r9 != 13) goto L51;
        return 5;
    L51:
        return 127;
    L40:
        return 3;
    L41:
        return 4;
    L50:
        return 127;
    L49:
        return 127;
    L44:
        th = move-exception;
        a.d("NetUtils", "getNetworkType", th);
        return 127;
    }
}
