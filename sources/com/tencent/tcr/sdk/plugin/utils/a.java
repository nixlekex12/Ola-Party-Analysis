package com.tencent.tcr.sdk.plugin.utils;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    @NonNull
    public static String a() {
        StackTraceElement[] r0 = Thread.currentThread().getStackTrace();
        if (r0 != null) goto L5;
        return "";
    L5:
        int r2 = 0;
        StringBuilder r3 = new StringBuilder();
        int r4 = 3;
    L7:
        if (r4 >= r0.length) goto L17;
        if (r2 >= 10) goto L17;
        StackTraceElement r5 = r0[r4];
        if (r5 == null) goto L15;
        if (r3.length() <= 0) goto L14;
        r3.append("\n    ");
    L14:
        r3.append(r5);
        r2 = r2 + 1;
    L15:
        r4 = r4 + 1;
    L17:
        return r3.toString();
    }
}
