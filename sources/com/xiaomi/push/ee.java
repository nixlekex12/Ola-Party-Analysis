package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ee {
    public static short a(Context r0, dq r1) {
        return a(r0, r1.f423b);
    }

    public static short a(Context r2, String r3) {
        int r0 = 0;
        int r4 = com.xiaomi.channel.commonutils.android.a.a(r2, r3, false).a() + 0;
        if (n.b(r2) == false) goto L5;
        int r1 = 4;
    L6:
        int r5 = r4 + r1;
        if (n.a(r2) == false) goto L9;
        int r6 = 8;
    L10:
        int r7 = r5 + r6;
        if (com.xiaomi.push.service.aq.m638a(r2) == false) goto L14;
        r0 = 16;
    L14:
        return (short) (r7 + r0);
    L9:
        r6 = 0;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    public static <T extends ef<T, ?>> void a(T r4, byte[] r5) {
        if (r5 == null) goto L6;
        new ei(new ev.a(true, true, r5.length)).a(r4, r5);
        return;
    L6:
        throw new ej("the message byte is empty.");
    }

    public static <T extends ef<T, ?>> byte[] a(T r3) {
        if (r3 != null) goto L10;
        return null;
    L10:
        return new ek(new el.a()).a(r3);
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("convertThriftObjectToBytes catch TException.", e);
        return null;
    }
}
