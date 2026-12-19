package com.ycloud.api.common;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static boolean a;

    static {
    }

    public static void a() {
        com.ycloud.toolbox.log.c.l("SDKCommonCfg", "disableMemoryMode .");
        com.ycloud.common.d.d().y(false);
    }

    public static void b() {
        com.ycloud.toolbox.log.c.l("SDKCommonCfg", "enableMemoryMode .");
        com.ycloud.common.d.d().y(true);
    }

    public static boolean c() {
        com.ycloud.common.d.d().e();
        return com.ycloud.api.config.h.H;
    }

    public static boolean d() {
        com.ycloud.common.d.d().e();
        return com.ycloud.api.config.h.I;
    }

    public static void e(boolean r0) {
        a = r0;
    }

    public static boolean f() {
        return a;
    }

    public static boolean g() {
        return com.ycloud.common.d.d().s();
    }

    public static void h(boolean r1) {
        com.ycloud.common.d.d().x(r1);
    }

    public static void i(boolean r2) {
        StringBuilder r0 = new StringBuilder();
        r0.append("setRecordMode :");
        if (r2 == false) goto L5;
        String r1 = " Picture .";
    L6:
        r0.append(r1);
        com.ycloud.toolbox.log.c.l("SDKCommonCfg", r0.toString());
        com.ycloud.common.d.d().e();
        com.ycloud.api.config.h.H = r2;
        return;
    L5:
        r1 = "Video .";
        goto L6
    }
}
