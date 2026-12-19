package com.zing.zalo.zalosdk.auth.internal;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes10.dex */
class i {
    private static String a(String r0, byte[] r1) {
        return a(MessageDigest.getInstance(r0), r1);
    L4:
        return null;
    }

    private static String a(MessageDigest r5, byte[] r6) {
        r5.update(r6);
        byte[] r7 = r5.digest();
        StringBuilder r8 = new StringBuilder();
        int r0 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L6;
        byte r3 = r7[r2];
        r8.append(Integer.toHexString((r3 >> 4) & 15));
        r8.append(Integer.toHexString((r3 >> 0) & 15));
        r2 = r2 + 1;
        goto L3
    L6:
        return r8.toString();
    }

    static String a(byte[] r1) {
        return a("SHA-1", r1);
    }
}
