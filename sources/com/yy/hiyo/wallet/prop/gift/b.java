package com.yy.hiyo.wallet.prop.gift;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.d;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.prop.common.flash.f;
import com.yy.hiyo.wallet.prop.common.flash.p;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.s;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import com.yy.hiyo.wallet.prop.common.pannel.z;
import com.yy.hiyo.wallet.prop.gift.data.bean.GiftPanelIconMsgInfo;
import com.yy.hiyo.wallet.prop.gift.model.c;
import com.yy.hiyo.wallet.prop.gift.ui.diy.DiyGiftPresenter;
import com.yy.hiyo.wallet.prop.gift.ui.freegift.h;
import com.yy.hiyo.wallet.prop.gift.ui.mood.e;
import com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.NewComerGuidePresenter;
import com.yy.hiyo.wallet.prop.gift.ui.upgrade.UpgradeGiftPresenter;
import com.yy.hiyo.wallet.prop.handler.g;
import com.yy.hiyo.wallet.prop.handler.i;
import com.yy.mobile.framework.revenuesdk.gift.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.active.api.activity.PropOneLimit;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.pay.FreeGiftConversionNotify;
import okio.Segment;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes9.dex */
public class b extends g implements d, y, com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a, c<com.yy.hiyo.wallet.prop.gift.data.result.a> {
    private com.yy.hiyo.wallet.prop.gift.ui.luckygift.c A;
    private DiyGiftPresenter B;
    private com.yy.hiyo.wallet.prop.gift.ui.giftbox.c C;
    private UpgradeGiftPresenter D;
    private ViewGroup E;
    private ViewGroup F;
    private ViewGroup G;
    private ViewGroup H;
    private ViewGroup I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private ViewGroup f1006J;
    private ViewGroup K;
    private ViewGroup L;
    private ViewGroup M;
    private ViewGroup N;
    private ViewGroup O;
    private ViewGroup P;
    private ViewGroup Q;
    private ViewGroup R;
    private ViewGroup S;
    private com.yy.hiyo.wallet.prop.gift.model.b T;
    private z l;
    private s m;
    private int n;
    private com.yy.hiyo.wallet.prop.gift.ui.freegift.g o;
    private f p;
    private com.yy.hiyo.wallet.prop.gift.ui.flymic.d q;
    private com.yy.hiyo.wallet.prop.gift.ui.changefaceflymic.a r;
    private com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a s;
    private com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b t;
    private com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d u;
    private e v;
    private com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.c w;
    private com.yy.hiyo.wallet.prop.gift.ui.shootflymic.c x;
    private com.yy.hiyo.wallet.prop.common.publicscreen.a y;
    private com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a z;

    class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<k> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e a;
        final /* synthetic */ b b;

        a(b r1, com.yy.hiyo.wallet.base.revenue.gift.event.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(k r2) {
            if (b.w0(this.b) != null) goto L5;
        L7:
            this.b.v(this.a);
            return;
        L5:
            if (b.w0(this.b).h() == null) goto L7;
            b.w0(this.b).h().b(r2);
            goto L7
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, String r3) {
            if (b.w0(this.b) != null) goto L5;
            return;
        L5:
            if (b.w0(this.b).h() == null) goto L9;
            b.w0(this.b).h().onFailed(r2, r3);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.b$b, reason: collision with other inner class name */
    class C2518b implements p {
        final /* synthetic */ b a;

        C2518b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.prop.common.flash.p
        public void a(boolean r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3) {
            if (r1 == false) goto L4;
            this.a.H(r2, 2);
            return;
        L4:
            b.x0(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.wallet.prop.common.flash.p
        public void b(boolean r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3) {
            if (r1 == true) goto L5;
            b.x0(this.a, r2, r3);
            return;
        }
    }

    public b(@NonNull GiftHandlerParam r2, @NonNull i r3) {
        super(r2, r3, 1805);
        com.yy.hiyo.wallet.prop.gift.model.b r4 = new com.yy.hiyo.wallet.prop.gift.model.b();
        this.T = r4;
        r4.l(this);
        com.yy.hiyo.wallet.prop.gift.statis.a.a = r2.getRoomId();
        com.yy.hiyo.wallet.prop.gift.statis.a.b = r2.getGameId();
    }

    private void A0() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d().U(m.class) == null) goto L9;
        ((m) ServiceManagerProxy.d().U(m.class)).NE();
        return;
    }

    private void B0() {
        z r0 = this.l;
        if (r0 == null) goto L5;
        r0.destroy();
        this.l = null;
    L5:
        f r1 = this.p;
        if (r1 == null) goto L8;
        r1.o();
        this.p = null;
    L8:
        com.yy.hiyo.wallet.prop.gift.ui.flymic.d r2 = this.q;
        if (r2 == null) goto L11;
        r2.h();
        this.q = null;
    L11:
        com.yy.hiyo.wallet.prop.gift.ui.changefaceflymic.a r3 = this.r;
        if (r3 == null) goto L14;
        r3.h();
        this.r = null;
    L14:
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d r4 = this.u;
        if (r4 == null) goto L17;
        r4.h();
        this.u = null;
    L17:
        com.yy.hiyo.wallet.prop.gift.ui.giftbox.c r5 = this.C;
        if (r5 == null) goto L20;
        r5.h();
        this.C = null;
    L20:
        e r6 = this.v;
        if (r6 == null) goto L23;
        r6.k();
        this.v = null;
    L23:
        com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.c r7 = this.w;
        if (r7 == null) goto L26;
        r7.h();
        this.w = null;
    L26:
        com.yy.hiyo.wallet.prop.gift.ui.shootflymic.c r8 = this.x;
        if (r8 == null) goto L29;
        r8.h();
        this.x = null;
    L29:
        com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a r9 = this.z;
        if (r9 == null) goto L32;
        r9.destroy();
        this.z = null;
    L32:
        com.yy.hiyo.wallet.prop.gift.ui.luckygift.c r10 = this.A;
        if (r10 == null) goto L35;
        r10.onDestroy();
        this.A = null;
    L35:
        DiyGiftPresenter r11 = this.B;
        if (r11 == null) goto L38;
        r11.h();
        this.B = null;
    L38:
        UpgradeGiftPresenter r12 = this.D;
        if (r12 == null) goto L42;
        r12.k();
        this.D = null;
        return;
    }

    private ViewGroup C0(int r4) {
        YYFrameLayout r0 = new YYFrameLayout(this.E.getContext());
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        this.E.addView(r0, r4, r1);
        return r0;
    }

    private ViewGroup D0() {
        if (this.F != null) goto L6;
        this.F = new YYFrameLayout(this.E.getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        this.E.addView(this.F, -1, r0);
    L6:
        return this.F;
    }

    private void E0(com.yy.hiyo.wallet.prop.gift.data.result.a r2) {
        if (this.t != null) goto L5;
        return;
    L5:
        if ((r2.e() instanceof GiftPanelIconMsgInfo) == false) goto L9;
        GiftPanelIconMsgInfo r3 = (GiftPanelIconMsgInfo) r2.e();
        this.t.d(r3);
        return;
    }

    private void F0(com.yy.hiyo.wallet.prop.gift.data.result.a r2) {
        if (this.t != null) goto L5;
        return;
    L5:
        if ((r2.e() instanceof com.yy.hiyo.wallet.prop.gift.data.bean.d) == false) goto L9;
        this.t.i(((com.yy.hiyo.wallet.prop.gift.data.bean.d) r2.e()).getGiftId());
        return;
    }

    private void G0(com.yy.hiyo.wallet.prop.gift.data.result.a r2) {
        if (this.t != null) goto L5;
        return;
    L5:
        if ((r2.e() instanceof com.yy.hiyo.wallet.prop.gift.data.bean.b) == false) goto L9;
        com.yy.hiyo.wallet.prop.gift.data.bean.b r3 = (com.yy.hiyo.wallet.prop.gift.data.bean.b) r2.e();
        this.t.I0(r3);
        return;
    }

    private void H0(com.yy.hiyo.wallet.prop.gift.data.result.a r2) {
        if (this.t != null) goto L5;
        return;
    L5:
        if ((r2.e() instanceof GiftPanelIconMsgInfo) == false) goto L9;
        GiftPanelIconMsgInfo r3 = (GiftPanelIconMsgInfo) r2.e();
        this.t.f(r3);
        return;
    }

    private void I0() {
        this.B = new DiyGiftPresenter(this.R, this.b.getBehavior());
    }

    private void J0() {
        ViewGroup r1 = this.G;
        GiftHandlerParam r2 = this.b;
        C2518b r3 = new C2518b(this);
        i r4 = this.c;
        if (this.b.getBehavior().l() != 19) goto L5;
        boolean r5 = true;
    L6:
        this.p = new f(r1, r2, r3, r4, r5);
        return;
    L5:
        r5 = false;
        goto L6
    }

    private void L0(@NonNull com.yy.hiyo.wallet.prop.gift.data.result.a r6) {
        com.yy.base.featurelog.d.a("FTLuckyGift", "onGiftOperationNotify : %s", new Object[]{Integer.valueOf(r6.j())});
        if (r6.j() != 7) goto L8;
        com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a r0 = this.s;
        if (r0 == null) goto L73;
        r0.b(r6.f());
        return;
    L73:
        return;
    L8:
        if (r6.j() != 1) goto L26;
        if (this.f != null) goto L12;
    L22:
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r1 = this.o;
        if (r1 == null) goto L75;
        r1.w(r6);
        return;
    L75:
        return;
    L12:
        if (r6.g() == null) goto L22;
        com.yy.hiyo.wallet.prop.common.pannel.giftpackage.a r2 = this.f;
        FreeGiftConversionNotify r3 = r6.g();
        z r4 = this.l;
        if (r4 == null) goto L16;
        List<GiftItemInfo> r5 = r4.k();
    L17:
        r2.l(r3, this, r5);
        z r7 = this.l;
        if (r7 == null) goto L22;
        if (r7.V0() == false) goto L22;
        this.l.g();
        goto L22
    L16:
        r5 = p();
        goto L17
    L26:
        if (r6.j() != 8) goto L29;
        E0(r6);
        return;
    L29:
        if (r6.j() != 9) goto L32;
        H0(r6);
        return;
    L32:
        if (r6.j() != 10) goto L35;
        G0(r6);
        return;
    L35:
        if (r6.j() != 11) goto L38;
        F0(r6);
        return;
    L38:
        if (p1.k(r6.h(), this.b.getRoomId()) == true) goto L40;
        return;
    L40:
        if (r6.j() != 2) goto L48;
        if (K0(r6.h()) == false) goto L44;
        return;
    L44:
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r8 = this.o;
        if (r8 == null) goto L82;
        r8.y(r6);
        return;
    L82:
        return;
    L48:
        if (r6.j() != 3) goto L56;
        if (K0(r6.h()) == false) goto L52;
        return;
    L52:
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r9 = this.o;
        if (r9 == null) goto L84;
        r9.x(r6);
        return;
    L84:
        return;
    L56:
        if (r6.j() != 4) goto L61;
        com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a r10 = this.z;
        if (r10 == null) goto L86;
        r10.d(r6);
        return;
    L86:
        return;
    L61:
        if (r6.j() != 5) goto L67;
        com.yy.hiyo.wallet.prop.gift.ui.luckygift.c r11 = this.A;
        if (r11 == null) goto L65;
        r11.c(r6.d());
        return;
    L65:
        com.yy.base.featurelog.d.a("FTLuckyGift", "luck gift does not init", new Object[0]);
        return;
    L67:
        if (r6.j() != 6) goto L90;
        com.yy.hiyo.wallet.prop.gift.ui.luckygift.c r12 = this.A;
        if (r12 == null) goto L71;
        r12.a(r6.c());
        return;
    L71:
        com.yy.base.featurelog.d.a("FTLuckyGift", "luck gift does not init", new Object[0]);
        return;
    }

    private void N0() {
        s0(this.G);
        this.G = null;
        s0(this.H);
        this.H = null;
        s0(this.K);
        this.K = null;
        s0(this.N);
        this.N = null;
        s0(this.F);
        this.F = null;
        s0(this.L);
        this.L = null;
        s0(this.M);
        this.M = null;
        s0(this.O);
        this.O = null;
        s0(this.P);
        this.P = null;
        s0(this.R);
        this.R = null;
        this.E = null;
    }

    private void O0() {
        com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a r0 = this.s;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public static /* synthetic */ void v0(b r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        r0.z0(r1);
    }

    static /* synthetic */ z w0(b r0) {
        return r0.l;
    }

    static /* synthetic */ void x0(b r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, int r2) {
        r0.y0(r1, r2);
    }

    private void y0(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3) {
        com.yy.hiyo.wallet.prop.gift.ui.flymic.d r0 = this.q;
        if (r0 == null) goto L6;
        r0.c(r2, r3);
        return;
    }

    private void z0(com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
        f r0 = this.p;
        if (r0 == null) goto L6;
        r0.l(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g, com.yy.hiyo.wallet.base.revenue.prop.e
    public void A(boolean r2, GiftItemInfo r3, com.yy.appbase.push.pushhiido.a<Boolean> r4) {
        this.D.p(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void C(boolean r1, boolean r2, String r3) {
        com.yy.hiyo.wallet.prop.gift.statis.a.H(a(), this.n, r1);
        if (this.b.getGiftListener() != null) goto L5;
        return;
    L5:
        if (X0() == true) goto L9;
        this.b.getGiftListener().d(this);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public void E() {
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d r0 = this.u;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        com.yy.hiyo.wallet.prop.gift.ui.giftbox.c r1 = this.C;
        if (r1 == null) goto L9;
        r1.I();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void G() {
        com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r0 = this.l.f();
        this.c.l(this, new a(this, r0), false);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public void H(com.yy.hiyo.wallet.base.revenue.gift.bean.d r3, int r4) {
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d r0 = this.u;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r4 != 3) goto L7;
        r0.B(r3);
        return;
    L7:
        r0.A(r3);
    }

    public boolean K0(String r5) {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L13;
        ChannelDetailInfo r6 = ((l) r0.U(l.class)).tm(r5).x().a1();
        if (r6 != null) goto L7;
        com.yy.base.logger.m.d("FTGiftHandler", "isAmongUs channelDetailInfo is null", new Object[0]);
    L14:
        return false;
    L7:
        if (r6.baseInfo.isAmongUs() == false) goto L9;
    L10:
        return true;
    L9:
        if (r6.baseInfo.isAmongUsUser() == true) goto L10;
        return false;
    L13:
        com.yy.base.logger.m.d("FTGiftHandler", "isAmongUs serviceManager is null", new Object[0]);
        goto L14
    }

    public void M0(com.yy.hiyo.wallet.prop.gift.data.result.a r4) {
        com.yy.base.logger.m.l("FTGiftHandler", "onFreeGiftBroadcast result: %s", new Object[]{r4});
        L0(r4);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void U() {
        super.U();
        N0();
        B0();
        this.n = 0;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected com.yy.hiyo.wallet.base.revenue.gift.event.e<k> Y() {
        z r0 = this.l;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.h();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void a0(ViewGroup r15) {
        if (r15 != this.E) goto L5;
        return;
    L5:
        N0();
        this.E = r15;
        this.H = C0(0);
        this.I = C0(1);
        this.f1006J = C0(2);
        this.G = C0(3);
        this.P = C0(4);
        this.K = C0(5);
        this.M = C0(6);
        this.N = C0(7);
        this.L = C0(8);
        this.O = C0(9);
        this.Q = C0(10);
        this.R = C0(11);
        this.S = C0(12);
        this.s = new com.yy.hiyo.wallet.prop.gift.ui.giftlevel.c(this.c);
        this.C = new com.yy.hiyo.wallet.prop.gift.ui.giftbox.c(this.K, this.b.getBehavior(), this.b.getBigEffectGiftListener(), this.b, new com.yy.hiyo.wallet.prop.gift.a(this));
        this.u = new com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d(this.K, this.b.getBehavior(), this.b.getBigEffectGiftListener());
        this.v = new e(this.N, this.b.getBehavior(), this.b.getRoomId());
        this.x = new com.yy.hiyo.wallet.prop.gift.ui.shootflymic.c(this.f1006J, this.b.getBehavior(), this.b.getRoomId(), this);
        this.w = new com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.c(this.I, this.b.getBehavior(), this.b.getRoomId(), this);
        this.r = new com.yy.hiyo.wallet.prop.gift.ui.changefaceflymic.a(this.H, this.P, this.b.getBehavior(), this.b.getRoomId(), this);
        this.q = new com.yy.hiyo.wallet.prop.gift.ui.flymic.d(this.H, this.P, this.b.getBehavior(), this.b.getRoomId(), this);
        J0();
        this.o = new h(this.M, this.b, this.c, this);
        this.i = new com.yy.hiyo.wallet.prop.common.combo.a(this.L, this);
        this.z = new com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.b(this.O, this.c, this.b, this);
        this.A = new com.yy.hiyo.wallet.prop.gift.ui.luckygift.d(this.P, this.c, this.b);
        this.t = new NewComerGuidePresenter(this.Q, this.c, this.b, this);
        this.D = new UpgradeGiftPresenter(this.S, this);
        I0();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public com.yy.hiyo.wallet.base.revenue.gift.a b() {
        if (this.l == null) goto L19;
        com.yy.hiyo.wallet.base.revenue.gift.a r0 = new com.yy.hiyo.wallet.base.revenue.gift.a();
        ArrayList r1 = new ArrayList(8);
        if (this.l.e() == null) goto L11;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r2 = this.l.e().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r1.add(Long.valueOf(r2.next().p()));
        goto L8
    L10:
        r0.d(r1);
    L11:
        s r3 = this.m;
        if (r3 != null) goto L14;
    L18:
        return r0;
    L14:
        if (r3.getData().getMSelectedGift() == null) goto L18;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r4 = this.m.getData().getMSelectedGift();
        if (r4 == null) goto L18;
        r0.c(r4.o());
        goto L18
    L19:
        return null;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e, com.yy.hiyo.wallet.prop.common.pannel.y
    public void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = r7.l();
        GiftItemInfo r1 = r7.e();
        com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2 = r7.b();
        if (r0 != null) goto L7;
    L22:
        com.yy.base.logger.m.d("FTGiftHandler", "sendGift %s", new Object[]{"illegal argument"});
        if (com.yy.base.g.f == true) goto L28;
        if (r2 == null) goto L30;
        r2.onFailed(10001, "illegal argument");
        return;
    L30:
        return;
    L28:
        throw new IllegalArgumentException("illegal argument");
    L7:
        if (r0.isEmpty() == true) goto L22;
        if (r0.get(0) == null) goto L22;
        if (r0.get(0).c() == null) goto L22;
        if (r1 == null) goto L22;
        if (b0(r7, 1) == false) goto L20;
        z r3 = this.l;
        if (r3 == null) goto L19;
        r3.j();
    L19:
        n0(r7, false);
        return;
    L20:
        V();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a
    public void d(@Nullable com.yy.hiyo.wallet.prop.gift.data.bean.b r2) {
        z r0 = this.l;
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void f(int r2, int r3, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r4) {
        this.c.f(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public com.yy.hiyo.wallet.base.bean.b h() {
        return this.b.getBehavior().h();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.a
    public void i(int r3) {
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(13);
        r0.setPropId(r3);
        r0.setSelectPropPacketTab(true);
        this.b.getBehavior().k(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.yy.hiyo.wallet.prop.common.pannel.c] */
    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void k(ShowGiftPanelParam r14) {
        boolean r1 = false;
        if (r14 != null) goto L6;
        com.yy.base.logger.m.d("FTGiftHandler", "showGiftPanel but param is null", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTGiftHandler", "showGiftPanel roomId: %s, mState: %s, from: %d", new Object[]{a(), this.d, Integer.valueOf(r14.getFrom())});
        com.yy.hiyo.wallet.prop.gift.statis.a.o(a(), r14.getFrom(), r14.isGiftCarouselAnim());
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L11;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        return;
    L11:
        if (T() == true) goto L13;
        return;
    L13:
        com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b r2 = this.t;
        if (r2 != null) goto L16;
    L22:
        RoomDynamicBannerGiftAndBubble r3 = ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).jm();
        if (r3 == null) goto L31;
        boolean r4 = r3.package_first.booleanValue();
        String r5 = r3.url;
        if (this.f.d(r3.gift_id.intValue()) == null) goto L27;
    L30:
        r14.setPropId(r3.gift_id.intValue());
        r14.setSelectPropPacketTab(r4);
        com.yy.hiyo.wallet.prop.gift.statis.a.U(r3.gift_id.intValue());
        goto L31
    L27:
        if (TextUtils.isEmpty(r5) == true) goto L30;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r5);
        return;
    L31:
        this.n = r14.getFrom();
        V();
        if (this.l != null) goto L41;
        GiftPanelData r6 = new GiftPanelData();
        r6.setMHandlerParam(this.b);
        r6.setMCurrencyType(this.a);
        r6.setMPanelFrom(this.n);
        StringBuilder r7 = new StringBuilder();
        r7.append("gift_panel_test test:");
        ABConfig<com.yy.appbase.abtest.i> r8 = com.yy.appbase.abtest.newab.d.n0;
        r7.append(r8.getTest());
        com.yy.base.logger.m.l("FTGiftHandler", r7.toString(), new Object[0]);
        if (r8.matchA() == false) goto L36;
    L39:
        r6.setUserNewUI(true);
        com.yy.hiyo.wallet.prop.common.pannel.ui.a r9 = new com.yy.hiyo.wallet.prop.common.pannel.ui.m(r6, D0(), this);
        com.yy.base.logger.m.l("FTGiftHandler", "use new gift panel", new Object[0]);
    L40:
        s r0 = new s(r6, r9, this, this.b.getShowInterceptor(), this.b.getBehavior().l(), this.f, this.B);
        this.m = r0;
        r0.E0(r9.getContext());
        r9.setPresenter(this.m);
        this.l = this.m.w9();
        X().g(this.l);
        goto L41
    L36:
        if (r8.matchB() == true) goto L39;
        r6.setUserNewUI(false);
        r9 = new com.yy.hiyo.wallet.prop.common.pannel.ui.k(r6, D0(), this);
        com.yy.base.logger.m.l("FTGiftHandler", "use old gift panel", new Object[0]);
    L41:
        this.m.k1(this.b);
        this.l.i(r14, this.b.getGameId());
        G();
        this.o.v();
        A0();
        if (r14.getUseChannel() != GiftChannel.CHESS_GAME_ROOM_USED_CHANNEL.getChannel()) goto L44;
        r1 = true;
    L44:
        com.yy.hiyo.wallet.prop.common.combo.a.d(r1);
        O0();
        com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b r15 = this.t;
        if (r15 == null) goto L48;
        r15.b();
        return;
    L48:
        return;
    L16:
        if (r2.a() == false) goto L20;
        this.t.c();
        return;
    L20:
        if (this.t.e() == false) goto L22;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public PropOneLimit l(int r2) {
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r0 = this.o;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.l(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void l0(int r2, String r3) {
        super.l0(r2, r3);
        z r0 = this.l;
        if (r0 == null) goto L6;
        r0.h().onFailed(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void m(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r7) {
        if (this.b.getGiftListener() != null) goto L5;
    L7:
        boolean r0 = true;
        if (r7.A(1) == false) goto L13;
        com.yy.hiyo.wallet.prop.common.publicscreen.a r1 = this.y;
        if (r1 == null) goto L13;
        r1.c(r7);
    L13:
        if (this.b.getBehavior().l() != 102) goto L19;
        if (d1.g("key_bocai_limit_gift_effect", false) == false) goto L19;
        com.yy.base.logger.m.l("FTGiftHandler", "onGiftBroadcast gift effect limit!", new Object[0]);
        return;
    L19:
        if (this.b.getBehavior().l() != 103) goto L27;
        if ("wangguojizhan_yuyinfang".equals(this.b.getBehavior().getGameId()) == false) goto L27;
        if (d1.g("key_wangguojizhan_limit_gift_effect", false) == false) goto L27;
        com.yy.base.logger.m.l("FTGiftHandler", "onGiftBroadcast gift effect limit!", new Object[0]);
        return;
    L27:
        if (this.b.getBehavior().l() != 104) goto L33;
        if (d1.g("key_cloud_game_limit_gift_effect", false) == false) goto L33;
        com.yy.base.logger.m.l("FTGiftHandler", "onGiftBroadcast gift effect limit!", new Object[0]);
        return;
    L33:
        if (this.b.getBehavior().B() == false) goto L39;
        if (d1.g("key_radio_cloud_game_limit_gift_effect", false) == false) goto L39;
        com.yy.base.logger.m.l("FTGiftHandler", "onGiftBroadcast gift effect limit!", new Object[0]);
        return;
    L39:
        if (this.b.getBehavior().v() == false) goto L43;
        com.yy.base.logger.m.l("FTGiftHandler", "onGiftBroadcast isHideGiftAnimc return", new Object[0]);
        return;
    L43:
        if (r7.A(2) == false) goto L56;
        if (r7.e() == null) goto L51;
        if (r7.e().n == null) goto L51;
        if (r7.e().n.size() > 0) goto L56;
    L51:
        if (this.q == null) goto L56;
        if (this.b.getBehavior().l() == 15) goto L56;
        this.q.d(r7);
    L56:
        if (r7.A(4) == false) goto L58;
    L67:
        z0(r7);
    L69:
        if (r7.i() != null) goto L71;
    L73:
        r0 = false;
    L75:
        if (r7.A(8) == true) goto L78;
        if (r0 == true) goto L78;
    L87:
        if (r7.A(256) == false) goto L92;
        com.yy.hiyo.wallet.prop.gift.ui.flymic.d r2 = this.q;
        if (r2 == null) goto L92;
        r2.d(r7);
    L92:
        if (r7.A(16) == false) goto L97;
        e r3 = this.v;
        if (r3 == null) goto L97;
        r3.h(r7);
    L97:
        if (r7.A(32) == false) goto L102;
        com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.c r4 = this.w;
        if (r4 == null) goto L102;
        r4.L(r7);
    L102:
        if (r7.A(64) == false) goto L107;
        com.yy.hiyo.wallet.prop.gift.ui.shootflymic.c r5 = this.x;
        if (r5 == null) goto L107;
        r5.J(r7);
    L107:
        if (r7.A(TJ.FLAG_FORCESSE3) == false) goto L112;
        DiyGiftPresenter r6 = this.B;
        if (r6 == null) goto L112;
        r6.H(r7);
    L112:
        if (r7.A(512) == false) goto L117;
        UpgradeGiftPresenter r8 = this.D;
        if (r8 == null) goto L117;
        r8.h(r7);
    L117:
        if (r7.A(Segment.SHARE_MINIMUM) == false) goto L121;
        com.yy.hiyo.wallet.prop.gift.ui.giftbox.c r9 = this.C;
        if (r9 == null) goto L121;
        r9.A(r7);
    L121:
        com.yy.hiyo.wallet.prop.common.combo.a r10 = this.i;
        if (r10 == null) goto L124;
        r10.f(r7, r0);
    L124:
        com.yy.hiyo.wallet.prop.gift.ui.sendgiftguide.a r11 = this.z;
        if (r11 == null) goto L128;
        r11.a(r7.h());
        return;
    L128:
        return;
    L78:
        if (r7.e() != null) goto L80;
    L83:
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d r12 = this.u;
        if (r12 == null) goto L87;
        r12.A(r7);
        goto L87
    L80:
        if (r7.e().n == null) goto L83;
        if (r7.e().n.size() > 0) goto L87;
    L71:
        if (TextUtils.isEmpty(r7.i().c()) == true) goto L73;
    L58:
        if (r7.A(8) == true) goto L62;
        if (r7.A(2) == false) goto L69;
    L62:
        if (r7.e() == null) goto L69;
        if (r7.e().n == null) goto L69;
        if (r7.e().n.size() <= 0) goto L69;
    L5:
        if (X0() == true) goto L7;
        this.b.getGiftListener().e(this, r7);
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void m0(k r2) {
        super.m0(r2);
        z r0 = this.l;
        if (r0 == null) goto L6;
        r0.h().b(r2);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g, com.yy.hiyo.wallet.base.revenue.prop.e
    public void o(@NonNull ViewGroup r1) {
        super.o(r1);
        O0();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void o0(GiftItemInfo r1, int r2, List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, int r4, int r5, int r6) {
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r7 = this.o;
        if (r7 == null) goto L6;
        r7.u(r1, r2);
    L6:
        if (this.z != null) goto L8;
        return;
    L8:
        if (r3.size() != 1) goto L12;
        this.z.c(r3.get(0), r1);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void onPanelHidden() {
        if (this.b.getGiftListener() != null) goto L5;
        return;
    L5:
        if (X0() == true) goto L9;
        this.b.getGiftListener().c(this);
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void p0() {
        if (this.y != null) goto L5;
        this.y = new com.yy.hiyo.wallet.prop.common.publicscreen.a(this);
    L5:
        this.o.t(this.M);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void r(@NonNull GiftPushBroMessage r2) {
        this.b.getBehavior().G(r2);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public int s() {
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g, com.yy.hiyo.wallet.base.revenue.prop.e
    public void t() {
        super.t();
        com.yy.hiyo.wallet.prop.common.publicscreen.a r0 = this.y;
        if (r0 == null) goto L5;
        r0.e();
        this.y = null;
    L5:
        com.yy.hiyo.wallet.prop.gift.ui.freegift.g r1 = this.o;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        com.yy.hiyo.wallet.prop.gift.ui.newcomerguide.b r2 = this.t;
        if (r2 == null) goto L11;
        r2.onDestroy();
    L11:
        com.yy.hiyo.wallet.prop.gift.model.b r3 = this.T;
        if (r3 == null) goto L15;
        r3.m(this);
        this.T = null;
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.model.c
    public /* bridge */ /* synthetic */ void u(com.yy.hiyo.wallet.prop.gift.data.result.a r1) {
        M0(r1);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public List<String> x(String r2, long r3) {
        return this.B.K(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public ViewGroup y() {
        return this.M;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.d
    public void z() {
        com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d r0 = this.u;
        if (r0 == null) goto L5;
        r0.L();
    L5:
        com.yy.hiyo.wallet.prop.gift.ui.giftbox.c r1 = this.C;
        if (r1 == null) goto L9;
        r1.L();
        return;
    }
}
