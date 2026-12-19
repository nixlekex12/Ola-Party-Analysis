package com.yy.base.utils;

/* JADX INFO: loaded from: classes5.dex */
public class c1 {
    private static int a = -1;
    private static int b = -1;
    private static int c = -1;

    static {
    }

    public static boolean a() {
        if (d1.g("crashsvg", true) == true) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean b() {
        if (g.e() == true) goto L5;
    L7:
        return false;
    L5:
        if (d1.g("isDebugModeFromEnv", true) == true) goto L7;
        return true;
    }

    public static boolean c() {
        if (b() == false) goto L6;
        return false;
    L6:
        if (h0.a.b() == true) goto L9;
        return false;
    L9:
        if (d() == false) goto L12;
        return false;
    L12:
        if (b != (-1)) goto L15;
        boolean r0 = f("httpmetricswitch", "httpmetricpercent", "httpmetricpercentselect");
        b = r0 ? 1 : 0;
        com.yy.base.logger.m.l("HttpMetric", "SwitchOn:%d", new Object[]{Integer.valueOf(r0 ? 1 : 0)});
    L15:
        if (b != 1) goto L18;
        return true;
    L18:
        return false;
    }

    public static boolean d() {
        if (b() == false) goto L5;
        return false;
    L5:
        int r0 = a;
        if (r0 == (-1)) goto L10;
        if (r0 != 1) goto L16;
        return true;
    L16:
        return false;
    L10:
        if (r0 != (-1)) goto L13;
        boolean r1 = f("normalmetricswitch", "normalmetricpercent", "normalmetricpercentselect");
        a = r1 ? 1 : 0;
        com.yy.base.logger.m.l("NormalMetric", "SwitchOn:%d", new Object[]{Integer.valueOf(r1 ? 1 : 0)});
    L13:
        if (a != 1) goto L17;
        return true;
    L17:
        return false;
    }

    public static void e() {
        c = -1;
        b = -1;
        a = -1;
    }

    private static boolean f(String r6, String r7, String r8) {
        if (d1.g(r6, true) == true) goto L5;
        return false;
    L5:
        d1.t(r8);
        int r9 = d1.l(r7, 1000);
        if (r9 >= 1000) goto L14;
        if (r9 <= 0) goto L14;
        if ((System.currentTimeMillis() % 1000) < r9) goto L15;
        return false;
    L15:
        return true;
    L14:
        return false;
    }
}
