package com.huawei.hms.push;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w {
    public static final char[] a = null;

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static String a(byte[] r2) {
        if (r2 != null) goto L6;
        return "";
    L6:
        return new String(r2, x.a);
    }
}
