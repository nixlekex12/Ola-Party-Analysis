package com.yy.hiyo.moduleloader.wrapper;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.moduleloader.p;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    static /* synthetic */ class a {
    }

    private static class b {
        private static final d a = null;

        static {
            a = new d(null);
        }

        static /* synthetic */ d a() {
            return a;
        }
    }

    private d() {
    }

    /* synthetic */ d(a r1) {
        this();
    }

    public static /* synthetic */ void a(com.yy.hiyo.push.base.e r0, long r1) {
        h(r0, r1);
    }

    public static /* synthetic */ com.yy.hiyo.push.base.c b() {
        return f();
    }

    public static /* synthetic */ void c() {
        g();
    }

    public static d d() {
        return b.a();
    }

    private static /* synthetic */ com.yy.hiyo.push.base.c f() {
        return p.b().a();
    }

    private static /* synthetic */ void g() {
        com.yy.hiyo.push.base.g.d().mo790getPushHelper().init();
    }

    private static /* synthetic */ void h(com.yy.hiyo.push.base.e r1, long r2) {
        com.yy.hiyo.push.base.g.d().mo790getPushHelper().b();
        com.yy.hiyo.push.base.g.d().setUnReadHandler(r1);
        if (com.yy.base.g.d == false) goto L6;
        u.r(new c(), r2);
        return;
    }

    public void e(final long r2, Class r4, final com.yy.hiyo.push.base.e r5) {
        com.yy.hiyo.push.base.g.e(new com.yy.hiyo.moduleloader.wrapper.a());
        com.yy.hiyo.push.base.g.g(r4);
        u.q(new com.yy.hiyo.moduleloader.wrapper.b(r5, r2));
    }
}
