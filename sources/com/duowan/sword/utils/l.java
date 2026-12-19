package com.duowan.sword.utils;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static String a() {
        StringBuilder r0 = new StringBuilder();
        StackTraceElement[] r1 = Looper.getMainLooper().getThread().getStackTrace();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L6;
        r0.append(r1[r3].toString());
        r0.append("\n");
        r3 = r3 + 1;
        goto L3
    L6:
        return r0.toString();
    }
}
