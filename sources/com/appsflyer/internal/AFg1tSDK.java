package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1tSDK {
    public static int AFInAppEventType;
    public static int AFKeystoreWrapper;
    public static final Object valueOf = null;

    static {
        valueOf = new Object();
    }

    public static char[] valueOf(long r11, char[] r13, int r14) {
        int r0 = r13.length;
        char[] r1 = new char[r0];
        int r3 = 0;
        int r4 = 0;
        int r5 = 4;
    L4:
        if (r3 >= r13.length) goto L12;
        if (((r11 >>> r3) & 1) != r14) goto L8;
        if (r4 >= 4) goto L8;
    L10:
        r1[r4] = r13[r3];
        r4 = r4 + 1;
    L11:
        r3 = r3 + 1;
    L8:
        if (r5 >= r0) goto L10;
        r1[r5] = r13[r3];
        r5 = r5 + 1;
        goto L11
    L12:
        return r1;
    }
}
