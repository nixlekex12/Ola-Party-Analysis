package com.yy.hiyo.module.handlefileIntent;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.app.ServiceManager;
import com.yy.hiyo.im.r;
import com.yy.hiyo.im.session.base.interfaces.IChatSession;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class n implements b {
    private c0 a;
    private c b;
    private ArrayList<o> c;
    private p d;
    private com.yy.hiyo.module.handlefileIntent.dialog.c e;
    private final com.yy.base.event.kvo.helper.a f;

    class a implements u<List<?>> {
        final /* synthetic */ t a;
        final /* synthetic */ n b;

        a(n r1, t r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(@Nullable List<?> r10) {
            if (r10 == null) goto L16;
            Iterator<?> r11 = r10.iterator();
        L6:
            if (r11.hasNext() == false) goto L16;
            IChatSession r1 = (IChatSession) r11.next();
            if (r1.g() != 0) goto L6;
            List<String> r2 = r1.e();
            if (r2 != null) goto L12;
        L14:
            String r3 = "";
        L15:
            n.i(this.b).add(new o(r1.getTitle(), r3, r1.getUid(), "*"));
            goto L6
        L12:
            if (r2.size() <= 0) goto L14;
            r3 = String.valueOf(r2.get(0));
        L16:
            this.a.o(this);
            n.j(this.b).a();
            FriendInfoList r12 = ((com.yy.hiyo.relation.base.friend.a) ServiceManager.v().U(com.yy.hiyo.relation.base.friend.a.class)).Yh(false);
            if (com.yy.base.g.f == false) goto L19;
            com.yy.base.logger.m.l("vanda", "getFriendList = " + r12.getUidList(), new Object[0]);
        L19:
            n.k(this.b, r12.getFriendList());
            n.j(this.b).d(r12);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<?> r1) {
            a(r1);
        }
    }

    n(c r2, p r3) {
        this.c = new ArrayList();
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.a = ServiceManagerProxy.d();
        this.b = r2;
        this.d = r3;
    }

    public static /* synthetic */ void d(n r0, o r1, String r2) {
        r0.p(r1, r2);
    }

    public static /* synthetic */ void e(n r0, String r1, o r2) {
        r0.r(r1, r2);
    }

    public static /* synthetic */ void f(g r0, o r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void g(n r0, o r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void h(n r0, o r1, String r2) {
        r0.s(r1, r2);
    }

    static /* synthetic */ ArrayList i(n r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.base.event.kvo.helper.a j(n r0) {
        return r0.f;
    }

    static /* synthetic */ void k(n r0, List r1) {
        r0.x(r1);
    }

    private void n(final o r4) {
        if (this.a != null) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.u.r(new k(this, r4), 300);
    }

    private /* synthetic */ void o(o r4) {
        com.yy.appbase.im.b r0 = new com.yy.appbase.im.b(r4.f, 0);
        ((r) this.a.U(r.class)).cJ(r0);
        v.r().e(f.b, Boolean.FALSE);
    }

    private /* synthetic */ void p(o r2, String r3) {
        u(r2, (g) this.d, r3);
    }

    private static /* synthetic */ void q(g r17, o r18) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r0 = com.yy.hiyo.im.n.a.v(r17.a(), "", true, r17.a() + System.currentTimeMillis(), r18.f, r18.b(), r18.d(), 0, 0, 0, null, 0, false, null, false);
        if (ServiceManagerProxy.d() == null) goto L6;
        ((r) ServiceManagerProxy.d().U(r.class)).wx().c((com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null);
        return;
    }

    private /* synthetic */ void r(String r9, o r10) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r11 = com.yy.hiyo.im.n.a.J(r9, r10.f, r10.b(), r10.d(), null, false);
        ((r) this.a.U(r.class)).wx().c((com.yy.hiyo.im.base.m) r11.first, (ImMessageDBBean) r11.second, null);
    }

    private /* synthetic */ void s(o r2, String r3) {
        v(r2, (q) this.d, r3);
    }

    private void u(final o r4, final g r5, String r6) {
        com.yy.hiyo.camera.base.c.a.i();
        if (com.yy.base.g.f == false) goto L6;
        com.yy.base.logger.m.l("vanda", "sendImageMsg text = " + r6, new Object[0]);
    L6:
        if (this.a == null) goto L9;
        com.yy.base.taskexecutor.u.q(new m(r5, r4));
        w(r4, r6);
        n(r4);
        return;
    }

    private void v(o r1, q r2, String r3) {
        w(r1, r2.a());
        w(r1, r3);
        n(r1);
    }

    private void w(final o r2, final String r3) {
        if (p1.G(r3) == true) goto L5;
        return;
    L5:
        if (this.a == null) goto L9;
        com.yy.base.taskexecutor.u.q(new l(this, r3, r2));
        return;
    }

    private void x(List<com.yy.hiyo.relation.base.friend.data.a> r10) {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.relation.base.friend.data.a> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L9;
        com.yy.hiyo.relation.base.friend.data.a r1 = r11.next();
        if (com.yy.base.g.f == false) goto L8;
        com.yy.base.logger.m.l("vanda", "getFriendListDetail = " + r1.toString(), new Object[0]);
    L8:
        UserInfoKS r2 = r1.a();
        r0.add(new o(r2.nick, r2.avatar, r2.uid, ""));
        goto L4
    L9:
        Collections.sort(r0, new h());
        this.c.addAll(r0);
        this.b.h5(this.c);
    }

    @Override // com.yy.hiyo.module.handlefileIntent.b
    public void a(final o r4) {
        com.yy.hiyo.module.handlefileIntent.dialog.c r0 = new com.yy.hiyo.module.handlefileIntent.dialog.c(r4, this.d, new i(this, r4));
        this.e = r0;
        r0.i(this.b.getContextD());
    }

    @Override // com.yy.hiyo.module.handlefileIntent.b
    public void b(final o r4) {
        com.yy.hiyo.camera.base.c.a.e();
        com.yy.hiyo.module.handlefileIntent.dialog.c r0 = new com.yy.hiyo.module.handlefileIntent.dialog.c(r4, this.d, new j(this, r4));
        this.e = r0;
        r0.i(this.b.getContextD());
    }

    @Override // com.yy.hiyo.module.handlefileIntent.b
    public boolean c() {
        return this.d instanceof g;
    }

    public void l() {
        com.yy.hiyo.module.handlefileIntent.dialog.c r0 = this.e;
        if (r0 == null) goto L6;
        r0.c();
        return;
    }

    public void m() {
        this.f.a();
    }

    @KvoMethodAnnotation(name = "friendList", sourceClass = FriendInfoList.class, thread = 1)
    public void onFriendsList(com.yy.base.event.kvo.b r1) {
        x(((FriendInfoList) r1.t()).getFriendList());
    }

    public void t() {
        this.c.clear();
        t<List<?>> r0 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).f0();
        r0.k(new a(this, r0));
    }
}
