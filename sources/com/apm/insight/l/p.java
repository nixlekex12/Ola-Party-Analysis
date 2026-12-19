package com.apm.insight.l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: com.apm.insight.l.p$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[com.apm.insight.k.e.b.values().length];
            a = r0;
            r0[com.apm.insight.k.e.b.e.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            a[com.apm.insight.k.e.b.c.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            a[com.apm.insight.k.e.b.d.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            a[com.apm.insight.k.e.b.f.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            a[com.apm.insight.k.e.b.b.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            a[com.apm.insight.k.e.b.g.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    public static String a(Context r0) {
        return a(c(r0));
    }

    public static String a(com.apm.insight.k.e.b r2) {
        switch(AnonymousClass1.a[r2.ordinal()]) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            default: goto L17;
        };     // Catch: Exception -> L14
    L6:
        String r3 = "5g";
    L13:
        return r3;
    L7:
        r3 = "mobile";
        goto L13
    L8:
        r3 = "4g";
        goto L13
    L9:
        r3 = "3g";
        goto L13
    L10:
        r3 = "2g";
        goto L13
    L11:
        r3 = "wifi";
        goto L13
    L17:
        return "";
    L18:
        return "";
    }

    public static boolean b(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L12
        if (r3 != null) goto L6;
        return false;
    L6:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L12
        if (r4 == null) goto L15;
        if (r4.isAvailable() == false) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    L17:
        return false;
    }

    private static com.apm.insight.k.e.b c(Context r2) {
        ConnectivityManager r0 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Throwable -> L38
        if (r0 == null) goto L5;
        NetworkInfo r1 = r0.getActiveNetworkInfo();     // Catch: Throwable -> L38
        if (r1 == null) goto L37;
        if (r1.isAvailable() == false) goto L37;
        int r3 = r1.getType();     // Catch: Throwable -> L38
        if (1 == r3) goto L14;
        if (r3 != 0) goto L35;
        int r4 = ((TelephonyManager) r2.getSystemService("phone")).getNetworkType();     // Catch: Throwable -> L38
        if (r4 == 3) goto L33;
        if (r4 == 20) goto L31;
        if (r4 == 5) goto L33;
        if (r4 == 6) goto L33;
        switch(r4) {
            case 8: goto L33;
            case 9: goto L33;
            case 10: goto L33;
            default: goto L25;
        };     // Catch: Throwable -> L38
    L25:
        switch(r4) {
            case 12: goto L33;
            case 13: goto L29;
            case 14: goto L33;
            case 15: goto L33;
            default: goto L27;
        };     // Catch: Throwable -> L38
    L27:
        return com.apm.insight.k.e.b.b;
    L29:
        return com.apm.insight.k.e.b.f;
    L31:
        return com.apm.insight.k.e.b.g;
    L33:
        return com.apm.insight.k.e.b.d;
    L35:
        return com.apm.insight.k.e.b.b;
    L14:
        return com.apm.insight.k.e.b.e;
    L37:
        return com.apm.insight.k.e.b.a;
    L5:
        return com.apm.insight.k.e.b.a;
    L39:
        return com.apm.insight.k.e.b.b;
    }
}
