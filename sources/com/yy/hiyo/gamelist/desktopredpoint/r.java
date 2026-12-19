package com.yy.hiyo.gamelist.desktopredpoint;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class r {
    private boolean a;
    private com.yy.hiyo.gamelist.desktopredpoint.b b;
    private com.yy.hiyo.gamelist.desktopredpoint.a c;
    private final com.yy.framework.core.t d;

    class a implements com.yy.framework.core.t {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(com.yy.framework.core.y r3) {
            int r0 = r3.a;
            if (r0 != com.yy.framework.core.e.e) goto L11;
            Object r4 = r3.b;
            if ((r4 instanceof Boolean) == true) goto L7;
            return;
        L7:
            if (((Boolean) r4).booleanValue() == true) goto L9;
            r.g(this.a).b();
            r.g(this.a).g();
            com.yy.base.env.l.R = 1;
            return;
        L9:
            r.g(this.a).h();
            r.g(this.a).d();
            return;
        L11:
            if (r0 != com.yy.appbase.notify.a.v0) goto L16;
            Object r5 = r3.b;
            if ((r5 instanceof JSONObject) == false) goto L22;
            r.h(this.a, (JSONObject) r5);
            return;
        L22:
            return;
        L16:
            if (r0 != com.yy.framework.core.a0.W) goto L24;
            r.g(this.a).b();
            return;
        }
    }

    private static class b {
        private static final r a = null;

        static {
            a = new r(null);
        }

        static /* synthetic */ r a() {
            return a;
        }
    }

    private r() {
        this.d = new a(this);
        com.yy.base.taskexecutor.u.U(new l(this));
    }

    /* synthetic */ r(a r1) {
        this();
    }

    public static /* synthetic */ void a(r r0) {
        r0.n();
    }

    public static /* synthetic */ void b(r r0, int r1) {
        r0.r(r1);
    }

    public static /* synthetic */ void c(r r0, int r1) {
        r0.p(r1);
    }

    public static /* synthetic */ void d(r r0) {
        r0.j();
    }

    public static /* synthetic */ void e(r r0) {
        r0.o();
    }

    public static /* synthetic */ void f(r r0, JSONObject r1) {
        r0.q(r1);
    }

    static /* synthetic */ com.yy.hiyo.gamelist.desktopredpoint.b g(r r0) {
        return r0.b;
    }

    static /* synthetic */ void h(r r0, JSONObject r1) {
        r0.k(r1);
    }

    public static r i() {
        return b.a();
    }

    private void j() {
        com.yy.base.logger.m.l("UnReadHandler", "handle init: " + this.a + " mIUnReadHandler: " + this.c, new Object[0]);
        if (this.a == false) goto L11;
        if ((this.c instanceof e) == false) goto L8;
        return;
    L8:
        if (m() == true) goto L11;
        return;
    L11:
        if (m() == false) goto L14;
        this.c = new e(this.b);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this.d);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.v0, this.d);
    L16:
        this.a = true;
        this.b.e();
        this.c.b();
        return;
    L14:
        if (this.c != null) goto L16;
        this.c = new h(this.b);
        goto L16
    }

    private void k(JSONObject r2) {
        this.c.a(r2);
    }

    private boolean m() {
        if (com.yy.base.env.l.O == false) goto L6;
        return true;
    L6:
        return false;
    }

    private /* synthetic */ void n() {
        this.b = new a0();
        com.yy.framework.core.z.i().p(com.yy.framework.core.a0.W, this.d);
    }

    private /* synthetic */ void o() {
        com.yy.base.logger.m.l("UnReadHandler", "onAlarmRedPoint", new Object[0]);
        this.b.c();
    }

    private /* synthetic */ void p(int r4) {
        com.yy.base.logger.m.l("UnReadHandler", "onFixedUnreadChange: " + r4, new Object[0]);
        this.b.a(UnreadType.FIXED, r4);
    }

    private /* synthetic */ void q(JSONObject r1) {
        j();
        k(r1);
    }

    private /* synthetic */ void r(int r4) {
        com.yy.base.logger.m.l("UnReadHandler", "onUpdateFixedUnread: " + r4, new Object[0]);
        this.b.i(UnreadType.FIXED, r4);
    }

    public void l() {
        com.yy.base.logger.m.l("UnReadHandler", "call init", new Object[0]);
        com.yy.base.taskexecutor.u.U(new o(this));
    }

    public void s() {
        com.yy.base.taskexecutor.u.U(new q(this));
    }

    public void t(final int r2) {
        com.yy.base.taskexecutor.u.U(new m(this, r2));
    }

    public void u(@Nullable final JSONObject r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        com.yy.base.taskexecutor.u.U(new p(this, r2));
    }

    public void v(final int r2) {
        com.yy.base.taskexecutor.u.U(new n(this, r2));
    }
}
