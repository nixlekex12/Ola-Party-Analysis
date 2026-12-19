package com.ycloud.common;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static boolean a(int r1) {
        if (r1 == 3) goto L7;
        if (r1 == 0) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean b(int r2) {
        if (r2 != 1) goto L5;
        return true;
    L5:
        if (r2 == 2) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean c(int r1) {
        if (r1 != 3) goto L5;
        return true;
    L5:
        return false;
    }
}
