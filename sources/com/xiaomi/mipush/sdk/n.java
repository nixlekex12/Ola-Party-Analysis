package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class n {
    private static volatile n a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f67a;

    private n(Context r1) {
        this.f67a = r1.getApplicationContext();
    }

    private static n a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(n.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new n(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(n.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    public static void a(Context r2, dq r3) {
        a(r2).a(r3, 0, true);
    }

    public static void a(Context r1, dq r2, boolean r3) {
        a(r1).a(r2, 1, r3);
    }

    private void a(dq r12, int r13, boolean r14) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(this.f67a) == false) goto L5;
        return;
    L5:
        if (com.xiaomi.channel.commonutils.android.f.m179a() == false) goto L15;
        if (r12 != null) goto L8;
        return;
    L8:
        if (r12.f416a == cz.e) goto L10;
        return;
    L10:
        if (r12.m495a() == null) goto L18;
        if (r14 == false) goto L19;
        com.xiaomi.channel.commonutils.logger.b.m189a("click to start activity result:" + String.valueOf(r13));
        dt r1 = new dt(r12.m495a().m464a(), false);
        r1.c(df.ae.f298a);
        r1.b(r12.m496a());
        r1.d(r12.f423b);
        HashMap r15 = new HashMap();
        r1.f435a = r15;
        r15.put("result", String.valueOf(r13));
        ag.a(this.f67a).a(r1, cz.i, false, false, null, true, r12.f423b, r12.f419a, true, false);
        return;
    L19:
        return;
    L18:
        return;
    }

    public static void b(Context r1, dq r2, boolean r3) {
        a(r1).a(r2, 2, r3);
    }

    public static void c(Context r1, dq r2, boolean r3) {
        a(r1).a(r2, 3, r3);
    }

    public static void d(Context r1, dq r2, boolean r3) {
        a(r1).a(r2, 4, r3);
    }

    public static void e(Context r2, dq r3, boolean r4) {
        a r0 = a.m195a(r2);
        if (TextUtils.isEmpty(r0.m203c()) == false) goto L5;
    L11:
        n r5 = a(r2);
        int r1 = 6;
    L12:
        r5.a(r3, r1, r4);
        return;
    L5:
        if (TextUtils.isEmpty(r0.d()) == true) goto L11;
        boolean r6 = r0.m207f();
        r5 = a(r2);
        if (r6 == false) goto L10;
        r1 = 7;
        goto L12
    L10:
        r1 = 5;
        goto L12
    }
}
