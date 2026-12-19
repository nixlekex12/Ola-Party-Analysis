package com.yy.mobile.framework.revenuesdk.baseapi.utils;

import java.math.BigInteger;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public static synchronized String a(String r5) {
        monitor-enter(a.class);
        String r6 = new BigInteger(1, MessageDigest.getInstance("md5").digest(r5.getBytes())).toString(16);     // Catch: Throwable -> L12
        int r1 = r6.length();     // Catch: Throwable -> L12
        int r2 = 0;
    L7:
        if (r2 >= (32 - r1)) goto L10;
        r6 = "0" + r6;     // Catch: Throwable -> L12
        r2 = r2 + 1;
        goto L7
    L10:
        monitor-exit(a.class);
        return r6;
    L12:
        th = move-exception;
        throw th;
    L15:
        throw new RuntimeException("没有md5这个算法！");     // Catch: Throwable -> L12
    }
}
