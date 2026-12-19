package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* JADX INFO: loaded from: classes.dex */
public class m {
    private static MonitorCrash a = null;
    private static int b = -1;
    private static int c;

    static {
    }

    public static MonitorCrash a() {
        if (a != null) goto L6;
        MonitorCrash r0 = MonitorCrash.initSDK(com.apm.insight.i.g(), "239017", 1030839, "1.3.8.nourl-alpha.19", "com.apm.insight");
        a = r0;
        r0.config().setChannel("release");
    L6:
        return a;
    }

    public static void a(Throwable r2, String r3) {
        if (com.apm.insight.i.g() != null) goto L6;
        return;
    L6:
        if (b() == true) goto L8;
        return;
    L8:
        a().reportCustomErr(r3, "INNER", r2);
    }

    private static boolean b() {
        if (b != (-1)) goto L5;
        b = 5;
    L5:
        int r0 = c;
        if (r0 >= b) goto L9;
        c = r0 + 1;
        return true;
    L9:
        return false;
    }
}
