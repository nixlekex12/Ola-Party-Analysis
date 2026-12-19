package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.di;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.ej;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ad {
    static com.xiaomi.push.bi a(XMPushService r1, byte[] r2) {
        dq r0 = new dq();
        ee.a(r0, r2);     // Catch: ej -> L5
        return a(r.m695a(r1), r1, r0);
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return null;
    }

    static com.xiaomi.push.bi a(q r4, Context r5, dq r6) {
        com.xiaomi.push.bi r7 = new com.xiaomi.push.bi();     // Catch: NullPointerException -> L4
        r7.a(5);     // Catch: NullPointerException -> L4
        r7.c(r4.f776a);     // Catch: NullPointerException -> L4
        r7.b(a(r6));     // Catch: NullPointerException -> L4
        r7.a("SECMSG", CrashHianalyticsData.MESSAGE);     // Catch: NullPointerException -> L4
        String r0 = r4.f776a;     // Catch: NullPointerException -> L4
        r6.f418a.f347a = r0.substring(0, r0.indexOf("@"));     // Catch: NullPointerException -> L4
        r6.f418a.f351c = r0.substring(r0.indexOf("/") + 1);     // Catch: NullPointerException -> L4
        r7.a(ee.a(r6), r4.c);     // Catch: NullPointerException -> L4
        r7.a(1);     // Catch: NullPointerException -> L4
        com.xiaomi.channel.commonutils.logger.b.m189a("try send mi push message. packagename:" + r6.f423b + " action:" + r6.f416a);     // Catch: NullPointerException -> L4
        return r7;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return null;
    }

    static dq a(String r2, String r3) {
        dt r0 = new dt();
        r0.b(r3);
        r0.c("package uninstalled");
        r0.a(com.xiaomi.push.cj.i());
        r0.a(false);
        return a(r2, r3, r0, cz.i);
    }

    static <T extends ef<T, ?>> dq a(String r1, String r2, T r3, cz r4) {
        return a(r1, r2, r3, r4, true);
    }

    private static <T extends ef<T, ?>> dq a(String r4, String r5, T r6, cz r7, boolean r8) {
        byte[] r9 = ee.a(r6);
        dq r0 = new dq();
        dk r1 = new dk();
        r1.f346a = 5;
        r1.f347a = "fakeid";
        r0.a(r1);
        r0.a(ByteBuffer.wrap(r9));
        r0.a(r7);
        r0.b(r8);
        r0.b(r4);
        r0.a(false);
        r0.a(r5);
        return r0;
    }

    private static String a(dq r2) {
        di r0 = r2.f417a;
        if (r0 == null) goto L10;
        Map<String, String> r1 = r0.f337b;
        if (r1 == null) goto L10;
        String r3 = r1.get("ext_traffic_source_pkg");
        if (TextUtils.isEmpty(r3) == true) goto L10;
        return r3;
    L10:
        return r2.f423b;
    }

    static String a(String r1) {
        return r1 + ".permission.MIPUSH_RECEIVE";
    }

    static void a(XMPushService r8) {
        q r6 = r.m695a(r8.getApplicationContext());
        if (r6 == null) goto L6;
        az.b r0 = r.m695a(r8.getApplicationContext()).a(r8);
        com.xiaomi.channel.commonutils.logger.b.m189a("prepare account. " + r0.f709a);
        a(r8, r0);
        az.a().a(r0);
        bp.a(r8).a(new ae("GAID", 172800, r8, r6));
        return;
    }

    static void a(XMPushService r2, dq r3) {
        com.xiaomi.push.bt r0 = r2.m606a();
        if (r0 == null) goto L13;
        if (r0.mo385a() == false) goto L11;
        com.xiaomi.push.bi r4 = a(r.m695a(r2), r2, r3);
        if (r4 == null) goto L14;
        r0.b(r4);
        return;
    L14:
        return;
    L11:
        throw new com.xiaomi.push.cd("Don't support XMPP connection.");
    L13:
        throw new com.xiaomi.push.cd("try send msg while connection is null.");
    }

    static void a(XMPushService r1, az.b r2) {
        r2.a(null);
        r2.a(new af(r1));
    }

    static void a(XMPushService r2, String r3, byte[] r4) {
        com.xiaomi.push.bt r0 = r2.m606a();
        if (r0 == null) goto L15;
        if (r0.mo385a() == false) goto L13;
        com.xiaomi.push.bi r1 = a(r2, r4);
        if (r1 == null) goto L10;
        r0.b(r1);
        return;
    L10:
        u.a(r2, r3, r4, 70000003, "not a valid message");
        return;
    L13:
        throw new com.xiaomi.push.cd("Don't support XMPP connection.");
    L15:
        throw new com.xiaomi.push.cd("try send msg while connection is null.");
    }

    static dq b(String r2, String r3) {
        dt r0 = new dt();
        r0.b(r3);
        r0.c(df.ac.f298a);
        r0.a(aw.a());
        r0.a(false);
        return a(r2, r3, r0, cz.i);
    }

    static <T extends ef<T, ?>> dq b(String r1, String r2, T r3, cz r4) {
        return a(r1, r2, r3, r4, false);
    }
}
