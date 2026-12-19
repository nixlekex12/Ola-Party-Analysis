package com.xiaomi.push.service;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class aw {
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f698a = "";

    static {
    }

    public static String a() {
        if (TextUtils.isEmpty(f698a) == false) goto L5;
        f698a = com.xiaomi.push.ad.a(4);
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append(f698a);
        long r1 = a;
        a = 1 + r1;
        r0.append(r1);
        return r0.toString();
    }

    public static String a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r2;
    L5:
        if (r2.length() < 32) goto L15;
        return "BlockId_" + r2.substring(8);
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("Exception occurred when filtering registration packet id for log. " + e);
        return "UnexpectedId";
    L15:
        return r2;
    }

    public static String b() {
        return com.xiaomi.push.ad.a(32);
    }
}
