package com.xiaomi.push.service;

import com.xiaomi.push.dt;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f755a;

    public interface a {
        boolean a(dt r1);
    }

    public interface b {
    }

    public static void a(b r0) {
        f755a = r0;
    }

    public static boolean a(dt r2) {
        if (a == null) goto L13;
        if (r2 == null) goto L13;
        if (com.xiaomi.channel.commonutils.android.f.m180a(com.xiaomi.channel.commonutils.android.j.m184a()) == true) goto L12;
        String r3 = "rc app not permission to cpra";
    L9:
        com.xiaomi.channel.commonutils.logger.b.m189a(r3);
        return false;
    L12:
        return a.a(r2);
    L13:
        r3 = "rc params is null, not cpra";
        goto L9
    }
}
