package com.yy.hiyo.channel.plugins.bocai.base;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.w1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.plugins.bocai.data.WealthDataService;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.spinach.NotPaidType;
import net.ihago.money.api.spinach.SpinachNotify;

/* JADX INFO: loaded from: classes7.dex */
public class j extends com.yy.hiyo.channel.plugins.bocai.base.a implements com.yy.hiyo.channel.plugins.bocai.ui.view.game.b, com.yy.hiyo.channel.plugins.bocai.ui.view.game.c, com.yy.hiyo.channel.plugins.bocai.data.proto.a, com.yy.hiyo.channel.plugins.bocai.ui.view.history.b.c {
    private com.yy.hiyo.channel.plugins.bocai.base.g d;
    private com.yy.hiyo.channel.plugins.bocai.data.proto.d e;
    private com.yy.hiyo.channel.cbase.context.c f;
    private boolean g;
    private com.yy.hiyo.mvp.base.j.a<SpinachNotify> h;
    private j1 i;

    class a implements com.yy.hiyo.mvp.base.j.a<SpinachNotify> {
        final /* synthetic */ j a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.bocai.base.j$a$a, reason: collision with other inner class name */
        class RunnableC1551a implements Runnable {
            final /* synthetic */ SpinachNotify a;
            final /* synthetic */ a b;

            RunnableC1551a(a r1, SpinachNotify r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.t(this.b.a) == null) goto L6;
                j.t(this.b.a).a(this.a);
                return;
            }
        }

        a(j r1) {
            this.a = r1;
        }

        public void a(SpinachNotify r4) {
            if (r4 != null) goto L7;
            com.yy.base.featurelog.d.b("FTWealth", "onHandleNotify notify null", new Object[0]);
            return;
        L7:
            if (r4.header != null) goto L11;
            com.yy.base.featurelog.d.b("FTWealth", "onHandleNotify header null", new Object[0]);
            return;
        L11:
            if (j.s(this.a) == false) goto L13;
            return;
        L13:
            u.W(new RunnableC1551a(this, r4));
        }

        @Override // com.yy.hiyo.mvp.base.j.a
        public /* bridge */ /* synthetic */ void h0(SpinachNotify r1) {
            a(r1);
        }
    }

    class b implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.p {
        final /* synthetic */ String a;
        final /* synthetic */ j b;

        b(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.p
        public void a(String r5, long r6, long r8, com.yy.hiyo.channel.plugins.bocai.data.bean.d r10, List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r11, int r12, int r13) {
            if (j.s(this.b) == false) goto L5;
            return;
        L5:
            j.u(this.b, r5);
            WealthDataService r7 = WealthDataService.INSTANCE;
            r7.getWealthDataModel().w(r8);
            r7.getWealthDataModel().r(r11);
            r7.getWealthDataModel().p(r10);
            r7.getWealthDataModel().t(r13);
            int r9 = j.v(this.b, r12);
            r7.getWealthDataModel().s(r9);
            com.yy.base.featurelog.d.b("FTWealth", "getInfo, status:%s", new Object[]{Integer.valueOf(r9)});
            if (r9 == 0) goto L49;
            com.yy.hiyo.channel.plugins.bocai.data.model.a r14 = r7.getWealthDataModel();
            if (r9 != 6) goto L11;
            r14.v(0);
            return;
        L11:
            r14.v(r6);
            com.yy.hiyo.channel.plugins.bocai.base.d r15 = this.b.a;
            if (r15 == null) goto L14;
            r15.s1().show(j.v(this.b, r12));
        L14:
            ArrayList r16 = new ArrayList();
            if (r11 != null) goto L17;
        L28:
            boolean r17 = false;
        L29:
            if (r17 == true) goto L31;
            WealthDataService.INSTANCE.getWealthDataModel().z(false);
        L31:
            WealthDataService.INSTANCE.getWealthDataModel().q(r16);
            if (r9 != 2) goto L36;
            j r18 = this.b;
            com.yy.hiyo.channel.plugins.bocai.base.d r19 = r18.a;
            if (r19 == null) goto L46;
            r19.q1(j.w(r18));
            return;
        L46:
            return;
        L36:
            com.yy.hiyo.channel.plugins.bocai.base.d r20 = this.b.a;
            if (r20 == null) goto L48;
            r20.k1(r16);
            return;
        L48:
            return;
        L17:
            if (r11.size() <= 0) goto L28;
            Iterator<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r21 = r11.iterator();
            r17 = false;
        L20:
            if (r21.hasNext() == false) goto L29;
            com.yy.hiyo.channel.plugins.bocai.data.bean.a r110 = r21.next();
            if (r110 == null) goto L20;
            if (r110.f() != com.yy.appbase.account.b.n()) goto L27;
            com.yy.base.featurelog.d.b("FTWealth", "self in game", new Object[0]);
            WealthDataService.INSTANCE.getWealthDataModel().z(true);
            r17 = true;
        L27:
            r16.add(Long.valueOf(r110.f()));
            goto L20
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.p
        public void b(long r1, String r3) {
            if (j.s(this.b) == false) goto L5;
            return;
        L5:
            j.u(this.b, this.a);
            ToastUtils.l(j.w(this.b).getContext(), R.string.check_network_and_retry);
        }
    }

    class c implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.q {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.q
        public void b(long r1, String r3) {
            ToastUtils.q(j.w(this.a).getContext(), x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.q
        public void c(String r3, List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r4) {
            j r0 = this.a;
            com.yy.hiyo.channel.plugins.bocai.base.d r1 = r0.a;
            if (r1 == null) goto L6;
            r1.o1(r4, r3, r0);
            return;
        }
    }

    class d implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ j a;

        d(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r5, String r7) {
            com.yy.hiyo.channel.plugins.bocai.base.b.h(this.a.b, r5 + "");
            WealthDataService r8 = WealthDataService.INSTANCE;
            r8.getWealthDataModel().u(false);
            if (r5 != 3) goto L6;
            ToastUtils.q(j.w(this.a).getContext(), x0.k(R.string.tips_wealth_already), 0);
            r8.getWealthDataModel().z(true);
            return;
        L6:
            if (r5 != 7) goto L9;
            j.x(this.a);
            return;
        L9:
            if (r5 != 6) goto L12;
            FragmentActivity r6 = j.w(this.a).getContext();
            int r9 = R.string.tips_wealth_no_join;
        L11:
            ToastUtils.q(r6, x0.k(r9), 0);
            return;
        L12:
            r6 = j.w(this.a).getContext();
            if (r5 != 10001) goto L15;
            r9 = R.string.short_tips_mora_not_same_region;
            goto L11
        L15:
            r9 = R.string.check_network_and_retry;
            goto L11
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r1, long r2) {
            com.yy.hiyo.channel.plugins.bocai.base.b.h(r1, "1");
            WealthDataService r3 = WealthDataService.INSTANCE;
            r3.getWealthDataModel().u(false);
            r3.getWealthDataModel().z(true);
        }
    }

    class e implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ j a;

        e(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r1, String r3) {
            WealthDataService.INSTANCE.getWealthDataModel().A(false);
            ToastUtils.q(j.w(this.a).getContext(), x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r1, long r2) {
            WealthDataService r3 = WealthDataService.INSTANCE;
            r3.getWealthDataModel().A(false);
            r3.getWealthDataModel().s(4);
            com.yy.hiyo.channel.plugins.bocai.base.d r4 = this.a.a;
            if (r4 == null) goto L6;
            r4.s1().show(4);
            return;
        }
    }

    class f implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ j a;

        f(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r1, String r3) {
            WealthDataService.INSTANCE.getWealthDataModel().u(false);
            ToastUtils.q(j.w(this.a).getContext(), x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r1, long r2) {
            WealthDataService r3 = WealthDataService.INSTANCE;
            r3.getWealthDataModel().u(false);
            r3.getWealthDataModel().z(false);
        }
    }

    class g implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.s {
        final /* synthetic */ j a;

        g(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void b(long r1, String r3) {
            ToastUtils.q(j.w(this.a).getContext(), x0.k(R.string.check_network_and_retry), 0);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.s
        public void c(String r1, long r2) {
            j.y(this.a);
        }
    }

    class h implements com.yy.hiyo.channel.plugins.bocai.data.proto.c.q {
        final /* synthetic */ j a;

        h(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.q
        public void b(long r1, String r3) {
            ToastUtils.l(j.w(this.a).getContext(), R.string.check_network_and_retry);
        }

        @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.c.q
        public void c(String r2, List<com.yy.hiyo.channel.plugins.bocai.data.bean.b> r3) {
            com.yy.hiyo.channel.plugins.bocai.base.d r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.a(r3, r2);
            return;
        }
    }

    class i implements j1 {
        final /* synthetic */ j a;

        i(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.j1
        public void onSeatUpdate(List<m1> r2) {
            if (WealthDataService.INSTANCE.getWealthDataModel().d() != 1) goto L8;
            com.yy.hiyo.channel.plugins.bocai.base.d r3 = this.a.a;
            if (r3 == null) goto L9;
            r3.s1().l1(1);
            return;
        L9:
            return;
        }
    }

    public j(com.yy.hiyo.channel.cbase.context.c r2) {
        this.h = new a(this);
        this.i = new i(this);
        this.e = new com.yy.hiyo.channel.plugins.bocai.data.proto.d(this);
        this.d = new com.yy.hiyo.channel.plugins.bocai.base.g();
        this.f = r2;
        A();
        D();
        this.f.getChannel().T2().o2(this.i);
    }

    private void A() {
        DyResLoader r0 = DyResLoader.a;
        r0.c(com.yy.hiyo.channel.plugins.bocai.e.a, null);
        r0.c(com.yy.hiyo.channel.plugins.bocai.e.g, null);
        r0.c(com.yy.hiyo.channel.plugins.bocai.e.h, null);
        r0.c(com.yy.hiyo.channel.plugins.bocai.e.b, null);
    }

    private int B(int r3) {
        if (1 != r3) goto L6;
        return 1;
    L6:
        if (4 != r3) goto L9;
        return 3;
    L9:
        if (3 != r3) goto L11;
        return 2;
    L11:
        if (2 != r3) goto L14;
        return 6;
    L14:
        return 0;
    }

    private void C(String r3) {
        WealthDataService.INSTANCE.getProtoServiceManager().e(r3, new b(this, r3));
    }

    private void D() {
        k r2 = (k) ServiceManagerProxy.d().U(k.class);
        String r3 = this.b;
        long r4 = com.yy.appbase.account.b.n();
        GiftChannel r1 = GiftChannel.USER_ALL_CHANNEL;
        r2.KH(r3, r4, r1.getChannel(), null, true, null);
        ((k) ServiceManagerProxy.d().U(k.class)).Yw(r1.getChannel(), 1805, com.yy.appbase.account.b.n(), null);
    }

    private void E() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        r0.getWealthDataModel().u(true);
        long r1 = r0.getWealthDataModel().g();
        r0.getProtoServiceManager().f(this.b, r1, new d(this));
    }

    private static /* synthetic */ void F(com.yy.hiyo.user.base.freeze.a r1) {
        r1.LA(1);
    }

    private /* synthetic */ void G(w1 r5) {
        com.yy.base.featurelog.d.b("FTWealth", "data:%s", new Object[]{r5});
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.a() != 0) goto L9;
        E();
        return;
    }

    private void H(String r3) {
        if (this.g == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.plugins.bocai.base.g r0 = this.d;
        if (r0 == null) goto L11;
        com.yy.hiyo.mvp.base.j.a<SpinachNotify> r1 = this.h;
        if (r1 == null) goto L12;
        r0.a(r1);
        this.d.k(r3);
        r.o().B(this.d);
        return;
    L12:
        return;
    }

    private void J() {
        com.yy.hiyo.channel.plugins.bocai.base.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.p1();
        return;
    }

    private void K() {
        com.yy.hiyo.channel.plugins.bocai.base.g r0 = this.d;
        if (r0 == null) goto L7;
        com.yy.hiyo.mvp.base.j.a<SpinachNotify> r1 = this.h;
        if (r1 == null) goto L7;
        r0.b(r1);
        r.o().S(this.d);
    L7:
        this.f.getChannel().T2().Q6(this.i);
    }

    public static /* synthetic */ void q(com.yy.hiyo.user.base.freeze.a r0) {
        F(r0);
    }

    public static /* synthetic */ void r(j r0, w1 r1) {
        r0.G(r1);
    }

    static /* synthetic */ boolean s(j r0) {
        return r0.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.bocai.data.proto.d t(j r0) {
        return r0.e;
    }

    static /* synthetic */ void u(j r0, String r1) {
        r0.H(r1);
    }

    static /* synthetic */ int v(j r0, int r1) {
        return r0.B(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.context.c w(j r0) {
        return r0.f;
    }

    static /* synthetic */ void x(j r0) {
        r0.J();
    }

    static /* synthetic */ void y(j r0) {
        r0.z();
    }

    private void z() {
        com.yy.hiyo.channel.cbase.context.c r0 = this.f;
        if (r0 == null) goto L5;
        ((ProxyPresenter) r0.getPresenter(ProxyPresenter.class)).mf(null);
    L5:
        WealthDataService r1 = WealthDataService.INSTANCE;
        r1.getWealthDataModel().s(6);
        r1.getWealthDataModel().z(false);
        K();
        com.yy.hiyo.channel.plugins.bocai.base.d r2 = this.a;
        if (r2 == null) goto L9;
        r2.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.c
    public void I() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        r0.getWealthDataModel().A(true);
        long r1 = r0.getWealthDataModel().g();
        r0.getProtoServiceManager().h(this.b, r1, new e(this));
        com.yy.hiyo.channel.plugins.bocai.base.b.j(r0.getWealthDataModel().i());
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.c
    public void a() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        if (r0.getWealthDataModel().n(com.yy.appbase.account.b.n()) == false) goto L5;
        E();
    L10:
        com.yy.hiyo.channel.plugins.bocai.base.b.g(r0.getWealthDataModel().i());
        return;
    L5:
        if (r0.getWealthDataModel().m() == false) goto L8;
        com.yy.base.featurelog.d.b("FTWealth", "onReadyClick full seat", new Object[0]);
        ToastUtils.l(this.f.getContext(), R.string.tips_wealth_full_seat);
        return;
    L8:
        ((SeatPresenter) this.f.getPresenter(SeatPresenter.class)).a9(-1, new com.yy.hiyo.channel.plugins.bocai.base.h(this));
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.c
    public void b() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        r0.getWealthDataModel().u(true);
        long r1 = r0.getWealthDataModel().g();
        r0.getProtoServiceManager().a(this.b, r1, new f(this));
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.b
    public void c() {
        WealthDataService r0 = WealthDataService.INSTANCE;
        long r1 = r0.getWealthDataModel().g();
        r0.getProtoServiceManager().b(this.b, r1, new g(this));
        com.yy.hiyo.channel.plugins.bocai.base.b.d(r0.getWealthDataModel().i());
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.history.b.c
    public void d(String r8) {
        WealthDataService.INSTANCE.getProtoServiceManager().d(com.yy.appbase.account.b.n(), r8, 20, new h(this));
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.b
    public void e() {
        com.yy.hiyo.channel.plugins.bocai.base.b.c(this.b);
        WealthDataService.INSTANCE.getProtoServiceManager().d(com.yy.appbase.account.b.n(), "", 20, new c(this));
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void f(String r1, long r2, long r4, int r6) {
        if (r6 != NotPaidType.NotPaidTypeNoEnoughMoney.getValue()) goto L6;
        J();
        return;
    L6:
        if (r6 != NotPaidType.NotPaidTypePaidFail.getValue()) goto L9;
        ToastUtils.l(this.f.getContext(), R.string.tips_wealth_take_off);
        return;
    L9:
        if (r6 != NotPaidType.NotPaidTypeFreeze.getValue()) goto L14;
        ServiceManagerProxy.c().d(com.yy.hiyo.user.base.freeze.a.class, new com.yy.hiyo.channel.plugins.bocai.base.i());
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void g(String r7, long r8, List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r10, long r11) {
        WealthDataService r9 = WealthDataService.INSTANCE;
        r9.getWealthDataModel().w(r11);
        SeatData r12 = r9.getWealthDataModel().j();
        ArrayList r13 = new ArrayList();
        if (r12 == null) goto L19;
        List<Long> r14 = r12.getSeatUidsList();
        if (r14 == null) goto L19;
        if (r10 == null) goto L19;
        Iterator<Long> r15 = r14.iterator();
    L9:
        if (r15.hasNext() == false) goto L19;
        long r16 = r15.next().longValue();
        int r0 = r10.size();
        int r1 = 0;
    L11:
        if (r1 >= r0) goto L9;
        com.yy.hiyo.channel.plugins.bocai.data.bean.a r2 = r10.get(r1);
        if (r2 == null) goto L18;
        if (r2.f() != r16) goto L18;
        r13.add(r2);
    L18:
        r1 = r1 + 1;
    L19:
        com.yy.base.featurelog.d.b("FTWealth", "onNotifyResult:%s", new Object[]{r13});
        WealthDataService r17 = WealthDataService.INSTANCE;
        r17.getWealthDataModel().r(r13);
        r17.getWealthDataModel().s(2);
        com.yy.hiyo.channel.plugins.bocai.base.d r18 = this.a;
        if (r18 == null) goto L22;
        r18.s1().show(2);
    L22:
        com.yy.hiyo.channel.plugins.bocai.base.d r19 = this.a;
        if (r19 == null) goto L33;
        r19.n1();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void h(String r1, long r2, long r4, List<Long> r6) {
        WealthDataService.INSTANCE.getWealthDataModel().q(r6);
        com.yy.hiyo.channel.plugins.bocai.base.d r3 = this.a;
        if (r3 == null) goto L6;
        r3.k1(r6);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void i(String r1, long r2) {
        z();
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void j(String r3, long r4, com.yy.hiyo.channel.plugins.bocai.data.bean.d r6) {
        WealthDataService r5 = WealthDataService.INSTANCE;
        r5.getWealthDataModel().B(null);
        r5.getWealthDataModel().v(r4);
        r5.getWealthDataModel().p(r6);
        r5.getWealthDataModel().z(false);
        r5.getWealthDataModel().q(null);
        r5.getWealthDataModel().s(1);
        com.yy.hiyo.channel.plugins.bocai.base.d r7 = this.a;
        if (r7 == null) goto L5;
        r7.s1().show(1);
    L5:
        com.yy.hiyo.channel.plugins.bocai.base.d r8 = this.a;
        if (r8 == null) goto L9;
        r8.k1(null);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void k(String r1, long r2, long r4, List<Long> r6) {
        WealthDataService.INSTANCE.getWealthDataModel().q(r6);
        com.yy.hiyo.channel.plugins.bocai.base.d r3 = this.a;
        if (r3 == null) goto L6;
        r3.k1(r6);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.ui.view.game.b
    public void l() {
        com.yy.hiyo.channel.plugins.bocai.base.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.r1();
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.data.proto.a
    public void m(String r3, long r4, com.yy.hiyo.channel.plugins.bocai.data.bean.d r6) {
        if (ServiceManagerProxy.d() != null) goto L5;
    L7:
        WealthDataService r5 = WealthDataService.INSTANCE;
        r5.getWealthDataModel().B(null);
        r5.getWealthDataModel().v(r4);
        r5.getWealthDataModel().p(r6);
        r5.getWealthDataModel().z(false);
        r5.getWealthDataModel().s(3);
        com.yy.hiyo.channel.plugins.bocai.base.d r7 = this.a;
        if (r7 == null) goto L11;
        r7.k1(null);
        this.a.s1().show(3);
        return;
    L11:
        return;
    L5:
        if (ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class) == null) goto L7;
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).ra("wealth_open");
        ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).ra("wealth_winner");
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.a
    public void n(com.yy.hiyo.channel.cbase.context.c r1, com.yy.hiyo.channel.plugins.voiceroom.b r2, FrameLayout r3, com.yy.hiyo.channel.plugins.bocai.base.d r4) {
        this.a = r4;
        r4.m1(r1, r3, r2);
        this.a.s1().e(this);
        this.a.s1().d(this);
        this.c = r2;
        this.f = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.a
    public void o(String r1) {
        this.b = r1;
        C(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.bocai.base.a
    public void p() {
        com.yy.base.featurelog.d.b("FTWealth", "WealthPlayManager onDestroy", new Object[0]);
        this.g = true;
        com.yy.hiyo.channel.plugins.bocai.base.d r0 = this.a;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        K();
    }
}
