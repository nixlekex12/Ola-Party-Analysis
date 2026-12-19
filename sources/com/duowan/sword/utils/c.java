package com.duowan.sword.utils;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static com.google.gson.e a;

    static {
        if (a != null) goto L6;
        a = new com.google.gson.e();
        return;
    }

    public static <T> T a(String r1, Class<T> r2) {
        com.google.gson.e r0 = a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return (T) r0.l(r1, r2);
    }
}
