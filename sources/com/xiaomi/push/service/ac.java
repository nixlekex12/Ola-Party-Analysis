package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.dq;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ac {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f669a;

    public interface a {
        Map<String, String> a(Context r1, dq r2);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m619a(Context r1, dq r2);

        boolean a(Context r1, dq r2, boolean r3);
    }

    public interface b {
        void a(dq r1);

        void a(String r1);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean m620a(dq r1);
    }

    public static Map<String, String> a(Context r1, dq r2) {
        a r0 = a;
        if (r0 == null) goto L8;
        if (r2 == null) goto L8;
        return r0.a(r1, r2);
    L8:
        com.xiaomi.channel.commonutils.logger.b.m189a("pepa listener or container is null");
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m617a(Context r1, dq r2) {
        a r0 = a;
        if (r0 == null) goto L7;
        if (r2 == null) goto L7;
        r0.m619a(r1, r2);
        return;
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("handle msg wrong");
    }

    public static void a(dq r1) {
        b r0 = f669a;
        if (r0 == null) goto L7;
        if (r1 == null) goto L7;
        r0.a(r1);
        return;
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("pepa clearMessage is null");
    }

    public static void a(String r1) {
        b r0 = f669a;
        if (r0 == null) goto L7;
        if (r1 == null) goto L7;
        r0.a(r1);
        return;
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("pepa clearMessage is null");
    }

    public static boolean a(Context r1, dq r2, boolean r3) {
        a r0 = a;
        if (r0 == null) goto L7;
        if (r2 == null) goto L7;
        return r0.a(r1, r2, r3);
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("pepa judement listener or container is null");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m618a(dq r1) {
        b r0 = f669a;
        if (r0 == null) goto L7;
        if (r1 == null) goto L7;
        return r0.m620a(r1);
    L7:
        com.xiaomi.channel.commonutils.logger.b.m189a("pepa handleReceiveMessage is null");
        return false;
    }
}
