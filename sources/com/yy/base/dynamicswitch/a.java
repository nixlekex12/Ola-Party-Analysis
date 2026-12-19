package com.yy.base.dynamicswitch;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static volatile c a;

    public static c a() {
        if (a != null) goto L6;
        a = new b();
    L6:
        return a;
    }
}
