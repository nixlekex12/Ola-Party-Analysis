package com.yy.hiyo.proto;

/* JADX INFO: loaded from: classes9.dex */
public class o {
    private static volatile a a;

    public interface a {
        String getPcid();
    }

    public static String a() {
        if (a != null) goto L7;
        return "";
    L7:
        return a.getPcid();
    }

    public static void b(a r0) {
        a = r0;
    }
}
