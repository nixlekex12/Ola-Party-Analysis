package com.yy.hiyo.tools.revenue.prop.presenter;

import android.graphics.Point;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.u;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.n0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.act.ActivityPresenter;
import com.yy.hiyo.channel.component.act.rightbanner.RightBannerActivityPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyBannerActivityPresenter;
import com.yy.hiyo.channel.component.seat.SeatAnimPresenterProxy;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter;
import com.yy.hiyo.tools.revenue.argift.ArGiftPresenter;
import com.yy.hiyo.tools.revenue.argift.j;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class RoomInnerGiftPresenter extends AbsRoomPropPresenter implements j {
    private static final String x = null;
    private com.yy.hiyo.tools.revenue.prop.impl.d j;
    private com.yy.hiyo.channel.cbase.tools.h k;
    private com.yy.hiyo.channel.cbase.tools.a l;
    private Map<Long, FacePoint> m;
    private Map<Long, FacePoint> n;
    private com.yy.hiyo.wallet.base.revenue.gift.event.d o;
    private com.yy.hiyo.channel.cbase.tools.d p;
    private boolean q;
    private boolean r;
    private com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> s;
    private boolean t;
    private com.yy.hiyo.wallet.base.revenue.gift.event.b u;
    Runnable v;
    private com.yy.hiyo.channel.cbase.tools.f w;

    class a implements Runnable {
        final /* synthetic */ RoomInnerGiftPresenter a;

        a(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Nf().n();
        }
    }

    class b implements com.yy.hiyo.wallet.base.revenue.gift.event.b {
        final /* synthetic */ RoomInnerGiftPresenter a;

        b(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void g() {
            ((RightBannerActivityPresenter) this.a.getPresenter(RightBannerActivityPresenter.class)).sa(true);
            ((FamilyBannerActivityPresenter) this.a.getPresenter(FamilyBannerActivityPresenter.class)).sa(true);
            if (this.a.h.isEmpty() == true) goto L10;
            Iterator<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r0 = this.a.h.iterator();
        L6:
            if (r0.hasNext() == false) goto L16;
            WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b> r1 = r0.next();
            if (r1.get() == null) goto L6;
            r1.get().g();
            goto L6
        L16:
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.b
        public void q() {
            ((RightBannerActivityPresenter) this.a.getPresenter(RightBannerActivityPresenter.class)).sa(false);
            ((FamilyBannerActivityPresenter) this.a.getPresenter(FamilyBannerActivityPresenter.class)).sa(false);
            if (this.a.h.isEmpty() == true) goto L10;
            Iterator<WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b>> r0 = this.a.h.iterator();
        L6:
            if (r0.hasNext() == false) goto L16;
            WeakReference<com.yy.hiyo.wallet.base.revenue.gift.event.b> r1 = r0.next();
            if (r1.get() == null) goto L6;
            r1.get().q();
            goto L6
        L16:
            return;
        }
    }

    class c implements u<Map<Long, FacePoint>> {
        final /* synthetic */ RoomInnerGiftPresenter a;

        c(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable Map<Long, FacePoint> r7) {
            if (r7 == null) goto L11;
            RoomInnerGiftPresenter.Af(this.a).clear();
            Iterator<Long> r0 = r7.keySet().iterator();
        L5:
            if (r0.hasNext() == false) goto L20;
            long r1 = r0.next().longValue();
            FacePoint r3 = r7.get(Long.valueOf(r1));
            RoomInnerGiftPresenter.Af(this.a).put(Long.valueOf(r1), r3);
            if (RoomInnerGiftPresenter.Bf(this.a) == null) goto L5;
            if (RoomInnerGiftPresenter.Bf(this.a).containsKey(Long.valueOf(r1)) == false) goto L5;
            RoomInnerGiftPresenter.Bf(this.a).remove(Long.valueOf(r1));
            goto L5
        L20:
            return;
        L11:
            RoomInnerGiftPresenter.Af(this.a).clear();
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable Map<Long, FacePoint> r1) {
            a(r1);
        }
    }

    class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ RoomInnerGiftPresenter b;

        d(RoomInnerGiftPresenter r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(GiftItemInfo r4) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r4 != null) goto L5;
        L9:
            boolean r5 = false;
        L10:
            r0.O1(Boolean.valueOf(r5), new Object[0]);
            return;
        L5:
            if (r4.isForceHidden() == true) goto L9;
            if (r4.isVisible() == false) goto L9;
            r5 = true;
            goto L10
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            this.a.O1(Boolean.FALSE, new Object[0]);
        }
    }

    class e implements Runnable {
        final /* synthetic */ RoomInnerGiftPresenter a;

        class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<k> {
            final /* synthetic */ e a;

            /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.prop.presenter.RoomInnerGiftPresenter$e$a$a, reason: collision with other inner class name */
            class C2376a implements Comparator<GiftItemInfo> {
                final /* synthetic */ a a;

                C2376a(a r1) {
                    this.a = r1;
                }

                public int a(GiftItemInfo r4, GiftItemInfo r5) {
                    long r0 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r4) - com.yy.hiyo.wallet.base.revenue.gift.c.o(r5);
                    if (r0 != 0) goto L5;
                    return 0;
                L5:
                    if (r0 >= 0) goto L7;
                    return -1;
                L7:
                    return 1;
                }

                @Override // java.util.Comparator
                public /* bridge */ /* synthetic */ int compare(GiftItemInfo r1, GiftItemInfo r2) {
                    return a(r1, r2);
                }
            }

            a(e r1) {
                this.a = r1;
            }

            public void a(k r8) {
                List<GiftItemInfo> r9 = r8.b();
                if (((com.yy.hiyo.channel.cbase.context.c) this.a.a.getMvpContext()).isDestroy() == false) goto L7;
                m.d(RoomInnerGiftPresenter.Cf(), "context is destroy~!!!", new Object[0]);
                return;
            L7:
                if (r.f(r9) == true) goto L33;
                ArrayList r0 = new ArrayList(r9);
                Collections.sort(r0, new C2376a(this));
                ArrayList r10 = new ArrayList();
                Iterator r1 = r0.iterator();
            L10:
                if (r1.hasNext() == false) goto L23;
                GiftItemInfo r2 = (GiftItemInfo) r1.next();
                if (r2 == null) goto L10;
                if (r2.isForceHidden() == true) goto L10;
                long r3 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r2);
                if (r2.isVisible() == false) goto L22;
                if (r3 <= 0) goto L22;
                r10.add(r2.getStaticIcon());
            L22:
                if (r10.size() != 3) goto L10;
            L23:
                ((BottomPresenter) ((com.yy.hiyo.channel.cbase.context.c) this.a.a.getMvpContext()).getPresenter(BottomPresenter.class)).Bi(r10);
                RoomInnerGiftPresenter.Df(this.a.a, true);
                return;
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public /* bridge */ /* synthetic */ void b(k r1) {
                a(r1);
            }

            @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
            public void onFailed(int r1, String r2) {
            }
        }

        e(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.wallet.base.k r1 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class);
            if (r1 == null) goto L6;
            long r3 = this.a.Ze().baseInfo.ownerUid;
            String r2 = this.a.getChannel().e();
            com.yy.hiyo.wallet.base.revenue.prop.bean.b r6 = this.a.qf();
            r1.KH(r2, r3, this.a.pf(), r6, false, new a(this));
            return;
        }
    }

    class f implements com.yy.hiyo.channel.cbase.tools.f {
        final /* synthetic */ RoomInnerGiftPresenter a;

        f(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public void m(com.yy.hiyo.wallet.base.revenue.gift.bean.d r15) {
            if (ChannelDefine.h(this.a.getChannel().R2().yf().mode) == false) goto L15;
            if (r15 == null) goto L15;
            if (r15.p() == null) goto L15;
            if (r15.p().getType() != 17) goto L15;
            IKTVPluginPresenter r0 = (IKTVPluginPresenter) this.a.getPresenter(IKTVPluginPresenter.class);
            String r1 = r15.p().getKtvSvga();
            if (r0 == null) goto L15;
            if (TextUtils.isEmpty(r1) == true) goto L15;
            r0.vf(r1, r15.h().g(), r15.p().getPropsId());
        L15:
            if (d1.g("key_show_goden_beans_svga", false) == false) goto L17;
            return;
        L17:
            SeatPresenter r2 = (SeatPresenter) this.a.getPresenter(SeatPresenter.class);
            if (r2 == null) goto L40;
            if (r15 != null) goto L21;
            return;
        L21:
            if (r15.p() != null) goto L23;
            return;
        L23:
            if (r15.p().getType() != 10) goto L25;
            return;
        L25:
            if (r15.h() == null) goto L44;
            String r7 = "1";
            if (r15.h().g() != com.yy.appbase.account.b.n()) goto L34;
            r2.Ig(r15.h().g());
            com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "up_gift_bean_show").p("room_id", this.a.getRoomId());
            if (l.v0() == true) goto L32;
        L31:
            r7 = "2";
        L32:
            com.yy.yylite.commonbase.hiido.a r17 = r16.p("mode_key", r7);
            RoomTrack r3 = RoomTrack.INSTANCE;
            i.O(r17.p("gid", r3.getPluginId(this.a.getRoomId())).p("user_role", String.valueOf(r3.getUserRole(this.a.getRoomId()))));
            return;
        L34:
            if (this.a.getChannel().t3().d4() != 15) goto L36;
        L37:
            r2.Ig(com.yy.appbase.account.b.n());
            r16 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "up_host_gift_bean_show").p("room_id", this.a.getRoomId());
            if (l.v0() == false) goto L31;
        L36:
            if (this.a.getChannel().t3().N() == true) goto L37;
            return;
        L44:
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public /* synthetic */ void n() {
            com.yy.hiyo.channel.cbase.tools.e.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.tools.f
        public /* synthetic */ void o() {
            com.yy.hiyo.channel.cbase.tools.e.a(this);
        }
    }

    class g implements com.yy.hiyo.wallet.base.revenue.gift.event.e<k> {
        final /* synthetic */ RoomInnerGiftPresenter a;

        g(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        public void a(k r3) {
            m.l(RoomInnerGiftPresenter.Cf(), "loadGiftList succeed", new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r4, String r5) {
            m.d(RoomInnerGiftPresenter.Cf(), "loadGiftList onFail errCode: %d, msg: %s", new Object[]{Integer.valueOf(r4), r5});
        }
    }

    private class h extends com.yy.hiyo.tools.revenue.prop.b {
        final /* synthetic */ RoomInnerGiftPresenter a;

        private h(RoomInnerGiftPresenter r1) {
            this.a = r1;
        }

        /* synthetic */ h(RoomInnerGiftPresenter r1, a r2) {
            this(r1);
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public void A(int r3, String r4, long r5) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ((SeatAnimPresenterProxy) this.a.getPresenter(SeatAnimPresenterProxy.class)).mf(r3, r4, r5);
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public Point F() {
            if (RoomInnerGiftPresenter.Ef(this.a) == null) goto L7;
            return RoomInnerGiftPresenter.Ef(this.a).a();
        L7:
            return super.F();
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public synchronized Map<Long, FacePoint> N(com.yy.hiyo.wallet.base.revenue.gift.d r5, Collection<Long> r6) {
            monitor-enter(this);
            HashMap r7 = new HashMap();     // Catch: Throwable -> L19
            Iterator<Long> r8 = r6.iterator();     // Catch: Throwable -> L19
        L4:
            if (r8.hasNext() == false) goto L17;
            long r0 = r8.next().longValue();     // Catch: Throwable -> L19
            FacePoint r2 = (FacePoint) RoomInnerGiftPresenter.Af(this.a).get(Long.valueOf(r0));     // Catch: Throwable -> L19
            if (r2 == null) goto L11;
            Long r1 = Long.valueOf(r0);     // Catch: Throwable -> L19
        L9:
            r7.put(r1, r2);     // Catch: Throwable -> L19
            goto L4
        L11:
            if (RoomInnerGiftPresenter.Bf(this.a) == null) goto L15;
            r2 = (FacePoint) RoomInnerGiftPresenter.Bf(this.a).get(Long.valueOf(r0));     // Catch: Throwable -> L19
            if (r2 == null) goto L15;
            r1 = Long.valueOf(r0);     // Catch: Throwable -> L19
        L15:
            r2 = new FacePoint();     // Catch: Throwable -> L19
            ((Point) r2).x = -1;     // Catch: Throwable -> L19
            ((Point) r2).y = -1;     // Catch: Throwable -> L19
            r1 = Long.valueOf(r0);     // Catch: Throwable -> L19
            goto L9
        L17:
            monitor-exit(this);
            return r7;
        L19:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public void b(long r2, String r4) {
            if (RoomInnerGiftPresenter.Gf(this.a) == null) goto L6;
            RoomInnerGiftPresenter.Gf(this.a).b(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b
        @NonNull
        protected e0 i() {
            return this.a.getChannel();
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.yy.hiyo.mvp.base.h] */
        @Override // com.yy.hiyo.tools.revenue.prop.b
        protected com.yy.hiyo.mvp.base.h j() {
            return this.a.getMvpContext();
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public void k(ShowGiftPanelParam r2) {
            RoomInnerGiftPresenter.Ff(this.a, r2);
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public boolean n() {
            return RoomInnerGiftPresenter.If(this.a);
        }

        @Override // com.yy.hiyo.tools.revenue.prop.b, com.yy.hiyo.wallet.base.revenue.gift.event.d
        public com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> o() {
            return RoomInnerGiftPresenter.Hf(this.a);
        }
    }

    static {
        x = com.yy.hiyo.tools.revenue.prop.e.a + "RoomInnerGiftPresenter";
    }

    RoomInnerGiftPresenter() {
        this.m = new HashMap();
        this.n = null;
        this.q = false;
        this.r = true;
        this.t = false;
        this.u = new b(this);
        this.v = new e(this);
    }

    static /* synthetic */ Map Af(RoomInnerGiftPresenter r0) {
        return r0.m;
    }

    static /* synthetic */ Map Bf(RoomInnerGiftPresenter r0) {
        return r0.n;
    }

    static /* synthetic */ String Cf() {
        return x;
    }

    static /* synthetic */ boolean Df(RoomInnerGiftPresenter r0, boolean r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.tools.a Ef(RoomInnerGiftPresenter r0) {
        return r0.l;
    }

    static /* synthetic */ void Ff(RoomInnerGiftPresenter r0, ShowGiftPanelParam r1) {
        r0.Rf(r1);
    }

    static /* synthetic */ com.yy.hiyo.channel.cbase.tools.d Gf(RoomInnerGiftPresenter r0) {
        return r0.p;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e Hf(RoomInnerGiftPresenter r0) {
        return r0.s;
    }

    static /* synthetic */ boolean If(RoomInnerGiftPresenter r0) {
        return r0.t;
    }

    private void Pf() {
        com.yy.hiyo.tools.revenue.prop.impl.d r0 = Nf();
        f r1 = new f(this);
        this.w = r1;
        r0.H0(r1);
    }

    private void Qf() {
        com.yy.hiyo.channel.cbase.tools.h r0 = this.k;
        if (r0 == null) goto L6;
        r0.e5().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), new c(this));
        return;
    }

    private void Rf(ShowGiftPanelParam r3) {
        a0.a(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ((ActivityPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(ActivityPresenter.class)).pf();
        Nf().C(r3);
        com.yy.base.taskexecutor.u.Z(this.v);
        this.r = false;
        if (this.q == false) goto L6;
        d1.u("key_gift_enter_show", false);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        super.Fc(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        Wf(((TopPresenter) getPresenter(TopPresenter.class)).Df());
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf().j9(Of());
        Nf().q(this.u);
        ((ArGiftPresenter) getPresenter(ArGiftPresenter.class)).Qf(this);
        com.yy.base.taskexecutor.u.U(new a(this));
        List<Long> r4 = getChannel().T2().g6().getSeatUidsList();
        ((n0) ServiceManagerProxy.d().U(n0.class)).Nn(r4);
    }

    public void Jf(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3) {
        Nf().m(r2, r3);
    }

    public void Kf(com.yy.hiyo.wallet.base.revenue.gift.event.a r2) {
        Nf().s(r2);
    }

    public void Lf(int r3, int r4, com.yy.appbase.callback.b<Boolean> r5) {
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class)).qM(r3, r4, new d(this, r5));
    }

    public ViewGroup Mf() {
        return Nf().u();
    }

    @NonNull
    public com.yy.hiyo.tools.revenue.prop.impl.d Nf() {
        if (this.j != null) goto L6;
        this.j = new com.yy.hiyo.tools.revenue.prop.impl.d();
    L6:
        return this.j;
    }

    public com.yy.hiyo.channel.cbase.publicscreen.callback.k Of() {
        return Nf().v();
    }

    public void Sf() {
        com.yy.hiyo.wallet.base.k r1 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.d().U(com.yy.hiyo.wallet.base.k.class);
        if (r1 == null) goto L6;
        long r3 = Ze().baseInfo.ownerUid;
        String r2 = getChannel().e();
        com.yy.hiyo.wallet.base.revenue.prop.bean.b r6 = qf();
        r1.KH(r2, r3, pf(), r6, true, new g(this));
        return;
    }

    public void Tf(boolean r1) {
        this.t = r1;
    }

    public void Uf(com.yy.hiyo.channel.cbase.tools.h r1) {
        this.k = r1;
        Qf();
    }

    public void Vf(com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r1) {
        this.s = r1;
    }

    public void Wf(com.yy.hiyo.channel.cbase.tools.a r1) {
        this.l = r1;
    }

    public void Xf(int r2) {
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(r2);
        r0.setGiftCarouselAnim(this.q);
        Yf(r0);
    }

    public void Yf(ShowGiftPanelParam r1) {
        Rf(r1);
    }

    public void Zf(String r2) {
        Nf().D(r2);
    }

    public void ag(String r2) {
        Nf().E(r2);
    }

    public void bg(@NonNull Long r3, @Nullable Point r4) {
        if (r4 != null) goto L10;
        Map<Long, FacePoint> r5 = this.n;
        if (r5 != null) goto L6;
        return;
    L6:
        if (r5.containsKey(r3) == false) goto L15;
        this.n.remove(r3);
        return;
    L15:
        return;
    L10:
        if (this.n != null) goto L12;
        this.n = new HashMap();
    L12:
        FacePoint r0 = new FacePoint();
        ((Point) r0).x = r4.x;
        ((Point) r0).y = r4.y;
        this.n.put(r3, r0);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r5) {
        super.mo751if(r5);
        com.yy.base.featurelog.d.b(x, "giftEnterShow = %s", new Object[]{Boolean.valueOf(this.r)});
        boolean r6 = d1.g("key_gift_enter_show", true);
        this.r = r6;
        if (r6 == false) goto L5;
        com.yy.base.taskexecutor.u.X(this.v, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    L5:
        Pf();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter
    @NonNull
    protected com.yy.hiyo.wallet.base.revenue.gift.event.d nf() {
        if (this.o != null) goto L6;
        this.o = new h(this, null);
    L6:
        return this.o;
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.w == null) goto L5;
        Nf().Z0(this.w);
    L5:
        ((n0) ServiceManagerProxy.d().U(n0.class)).onDestroy();
        com.yy.hiyo.tools.revenue.prop.impl.d r0 = this.j;
        if (r0 == null) goto L8;
        r0.y();
    L8:
        this.l = null;
        com.yy.base.taskexecutor.u.Z(this.v);
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.tools.revenue.argift.j
    public void onPause() {
        Nf().A();
    }

    @Override // com.yy.hiyo.tools.revenue.argift.j
    public void onResume() {
        Nf().B();
    }

    @Override // com.yy.hiyo.tools.revenue.prop.presenter.AbsRoomPropPresenter
    @NonNull
    public /* bridge */ /* synthetic */ com.yy.hiyo.tools.revenue.prop.c rf() {
        return Nf();
    }
}
