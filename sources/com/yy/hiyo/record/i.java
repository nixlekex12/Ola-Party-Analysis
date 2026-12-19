package com.yy.hiyo.record;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes9.dex */
public class i {
    private static final com.bumptech.glide.util.h<String, String> a = null;

    static {
        a = new com.bumptech.glide.util.h(1000);
    }

    private static String a(byte[] r5) {
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L10;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L8;
        r0.append('0');
    L8:
        r0.append(r2);
        r1 = r1 + 1;
        goto L4
    L10:
        return r0.toString();
    }

    public static String b(String r3) {
        com.bumptech.glide.util.h<String, String> r0 = a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0.f(r3) == false) goto L18;
        String r4 = r0.h(r3);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r4;
    L18:
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L11 Throwable -> L15
        r1.update(r3.getBytes());     // Catch: NoSuchAlgorithmException -> L11 Throwable -> L15
        String r2 = a(r1.digest());     // Catch: NoSuchAlgorithmException -> L11 Throwable -> L15
    L12:
        a.m(r3, r2);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L11:
        r2 = String.valueOf(r3.hashCode());     // Catch: Throwable -> L15
        goto L12
    }
}
