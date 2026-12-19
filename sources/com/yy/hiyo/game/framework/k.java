package com.yy.hiyo.game.framework;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes8.dex */
public class k {

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.q(com.yy.base.g.b, this.a, 1);
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            throw new RuntimeException(this.a);
        }
    }

    public static void a(String r0, String r1, Object... r2) {
        m.o();
    }

    public static void b(String r3, String r4) {
        f(r3, r4, new Object[]{""});
    }

    public static void c(String r1, String r2, boolean r3) {
        f(r1, "", new Object[]{r2});
    }

    public static void d(String r1, String r2, boolean r3, boolean r4) {
        if (p1.E(r2) == false) goto L5;
        return;
    L5:
        m.d(r1, r2, new Object[0]);
        if (com.yy.base.g.f == false) goto L15;
        if (r4 == false) goto L12;
        a r5 = new a("即将主动抛出的崩溃，反馈给开发处理：" + r2);
        if (u.O() == false) goto L11;
        r5.run();
        goto L12
    L11:
        u.W(r5);
    L12:
        if (r3 == false) goto L16;
        u.X(new b(r2), 2000);
        return;
    L16:
        return;
    }

    public static void e(String r1, String r2, boolean r3, boolean r4, Object... r5) {
        if (p1.E(r2) == true) goto L10;
        String r6 = p1.p(r2, r5);
        if (p1.E(r6) == true) goto L8;
        r2 = r6;
    L8:
        d(r1, r2, r3, r4);
        return;
    }

    public static void f(String r1, String r2, Object... r3) {
        e(r1, r2, false, false, r3);
    }

    public static void g(String r0, Throwable r1) {
        m.e(r0, r1);
    }

    public static void h(String r0, String r1, Object... r2) {
        m.l(r0, r1, r2);
    }

    public static void i(String r0, String r1, Object... r2) {
        m.w(r0, r1, r2);
    }
}
