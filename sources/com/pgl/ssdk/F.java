package com.pgl.ssdk;

/* JADX INFO: loaded from: classes4.dex */
public class F {
    public static int a = -1;

    public static String a() {
        int r0 = a;
        if (r0 != 0) goto L5;
        return "https://ssdk-sg.pangle.io/ssdk/v2/r";
    L5:
        if (r0 == 1) goto L8;
        return "";
    L8:
        return "https://ssdk-va.pangle.io/ssdk/v2/r";
    }

    public static String b() {
        int r0 = a;
        if (r0 != 0) goto L5;
        return "https://ssdk-sg.pangle.io/ssdk/sd/token";
    L5:
        if (r0 == 1) goto L8;
        return "";
    L8:
        return "https://ssdk-va.pangle.io/ssdk/sd/token";
    }
}
