package com.yy.gslbsdk.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static String a(String r3) {
        String r0 = "";
        BufferedReader r1 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(r3).getInputStream()));     // Catch: Throwable -> L9
    L4:
        String r4 = r1.readLine();     // Catch: Throwable -> L9
        if (r4 == null) goto L7;
        r0 = r0 + r4;     // Catch: Throwable -> L9
        goto L4
    L7:
        r1.close();     // Catch: Throwable -> L9
    L11:
        return r0;
    L9:
        th = move-exception;
        e.c("RuntimeTools", th);
        goto L11
    }
}
