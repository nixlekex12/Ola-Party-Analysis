package com.yy.hiyo.wallet.prop.crystal;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.bean.k;
import com.yy.hiyo.wallet.base.revenue.gift.event.e;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.prop.common.flash.f;
import com.yy.hiyo.wallet.prop.common.pannel.GiftPanelData;
import com.yy.hiyo.wallet.prop.common.pannel.s;
import com.yy.hiyo.wallet.prop.common.pannel.y;
import com.yy.hiyo.wallet.prop.common.pannel.z;
import com.yy.hiyo.wallet.prop.crystal.guide.PropGuidePresenter;
import com.yy.hiyo.wallet.prop.gift.ui.bigeffect.d;
import com.yy.hiyo.wallet.prop.handler.g;
import com.yy.hiyo.wallet.prop.handler.i;
import com.yy.mobile.framework.revenuesdk.gift.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.active.api.activity.PropOneLimit;
import net.ihago.money.api.appconfigcenter.RoomDynamicBannerGiftAndBubble;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends g implements com.yy.hiyo.wallet.base.revenue.prop.c, y {

    @Nullable
    private z l;

    @Nullable
    private PropGuidePresenter m;

    @Nullable
    private s n;

    @Nullable
    private com.yy.hiyo.wallet.prop.common.publicscreen.a o;

    @Nullable
    private f p;

    @Nullable
    private d q;
    private int r;

    @Nullable
    private ViewGroup s;

    @Nullable
    private ViewGroup t;

    @Nullable
    private ViewGroup u;

    @Nullable
    private ViewGroup v;

    @Nullable
    private ViewGroup w;

    @Nullable
    private ViewGroup x;
    private int y;

    public static final class a implements e<k> {
        final /* synthetic */ b a;
        final /* synthetic */ e<List<GiftItemInfo>> b;

        a(b r1, e<List<GiftItemInfo>> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable k r2) {
            if (b.x0(this.a) == null) goto L7;
            z r0 = b.x0(this.a);
            Intrinsics.e(r0);
            if (r0.h() == null) goto L7;
            z r1 = b.x0(this.a);
            Intrinsics.e(r1);
            r1.h().b(r2);
        L7:
            this.a.v(this.b);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(k r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if (b.x0(this.a) == null) goto L8;
            z r0 = b.x0(this.a);
            Intrinsics.e(r0);
            if (r0.h() == null) goto L9;
            z r1 = b.x0(this.a);
            Intrinsics.e(r1);
            r1.h().onFailed(r2, r3);
            return;
        L9:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.crystal.b$b, reason: collision with other inner class name */
    public static final class C2515b implements com.yy.hiyo.wallet.prop.crystal.guide.b {
        final /* synthetic */ b a;
        final /* synthetic */ s b;
        final /* synthetic */ PropGuidePresenter c;
        final /* synthetic */ com.yy.hiyo.wallet.base.service.guide.b d;

        C2515b(b r1, s r2, PropGuidePresenter r3, com.yy.hiyo.wallet.base.service.guide.b r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void b(b r0) {
            c(r0);
        }

        private static final void c(b r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            b.B0(r1);
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void a(int r5, boolean r6) {
            if (r6 == true) goto L6;
            b.A0(this.a, r5, this.b, this.c, this.d);
        L6:
            if (r5 != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L8;
            d1.x("key_crystal_prop_guide", com.yy.appbase.account.b.n());
        L8:
            ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().nextNotify(b.w0(this.a));
            com.yy.hiyo.wallet.base.service.guide.b r7 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().getGuideNotify();
            boolean r8 = true;
            if (r7 != null) goto L11;
        L13:
            boolean r1 = false;
        L14:
            if (r1 == true) goto L21;
            if (r7 != null) goto L17;
        L19:
            r8 = false;
        L20:
            if (r8 == true) goto L21;
            return;
        L17:
            if (r7.c() != 10000) goto L19;
        L21:
            PropGuidePresenter r9 = b.z0(this.a);
            if (r9 == null) goto L24;
            r9.k();
        L24:
            final b r10 = this.a;
            u.X(new c(r10), 500);
            return;
        L11:
            if (r7.c() != GuideNotifyUri.UriGuideReceivePropShareNotify.getValue()) goto L13;
            r1 = true;
            goto L14
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void onDismiss() {
        }

        @Override // com.yy.hiyo.wallet.prop.crystal.guide.b
        public void onShow() {
            StringBuilder r0 = new StringBuilder();
            r0.append("onShow curNotifyId ");
            com.yy.hiyo.wallet.base.service.guide.b r1 = this.d;
            if (r1 == null) goto L5;
            Integer r2 = Integer.valueOf(r1.c());
        L6:
            r0.append(r2);
            boolean r3 = false;
            m.l("FTGiftHandler", r0.toString(), new Object[0]);
            if (b.w0(this.a) != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L9;
            com.yy.hiyo.wallet.prop.gift.statis.a.E0(b.y0(this.a).getBehavior().getGameId());
        L9:
            String r4 = this.a.e().getRoomId();
            com.yy.hiyo.wallet.base.service.guide.b r5 = this.d;
            if (r5 == null) goto L12;
            int r6 = r5.c();
        L13:
            com.yy.hiyo.wallet.base.service.guide.b r7 = this.d;
            if (r7 == null) goto L18;
            com.yy.hiyo.wallet.base.service.guide.a r8 = r7.b();
            if (r8 == null) goto L18;
            r3 = r8.g();
        L18:
            com.yy.hiyo.wallet.prop.gift.statis.a.d0(r4, "2", r6, r3);
            return;
        L12:
            r6 = 0;
            goto L13
        L5:
            r2 = null;
            goto L6
        }
    }

    public b(@NotNull GiftHandlerParam r2, @NotNull i r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "manager");
        super(r2, r3, 1826);
        this.y = GuideNotifyUri.UriNone.getValue();
    }

    public static final /* synthetic */ void A0(b r0, int r1, s r2, PropGuidePresenter r3, com.yy.hiyo.wallet.base.service.guide.b r4) {
        r0.E0(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void B0(b r0) {
        r0.H0();
    }

    private final ViewGroup C0(int r4) {
        ViewGroup r1 = this.s;
        Intrinsics.e(r1);
        YYFrameLayout r0 = new YYFrameLayout(r1.getContext());
        ViewGroup.LayoutParams r2 = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup r3 = this.s;
        if (r3 == null) goto L5;
        r3.addView(r0, r4, r2);
    L5:
        return r0;
    }

    private final ViewGroup D0() {
        if (this.s != null) goto L7;
        return null;
    L7:
        if (this.x != null) goto L11;
        ViewGroup r1 = this.s;
        Intrinsics.e(r1);
        this.x = new YYFrameLayout(r1.getContext());
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        ViewGroup r2 = this.s;
        if (r2 == null) goto L11;
        r2.addView(this.x, r0);
    L11:
        ViewGroup r3 = this.x;
        Intrinsics.e(r3);
        return r3;
    }

    private final void E0(int r5, s r6, PropGuidePresenter r7, com.yy.hiyo.wallet.base.service.guide.b r8) {
        boolean r1 = false;
        if (r5 != GuideNotifyUri.UriGuidePropEntryTipsNotify.getValue()) goto L5;
    L10:
        GiftPanelData r9 = r6.getData();
        if (r9 == null) goto L15;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r10 = r9.getMSelectedGift();
        if (r10 == null) goto L15;
        int r11 = r10.o();
    L16:
        if (r11 > 0) goto L18;
    L20:
        r6.j();
    L21:
        String r12 = e().getRoomId();
        if (r8 == null) goto L24;
        int r13 = r8.c();
    L25:
        if (r8 == null) goto L29;
        com.yy.hiyo.wallet.base.service.guide.a r14 = r8.b();
        if (r14 == null) goto L29;
        r1 = r14.g();
    L29:
        com.yy.hiyo.wallet.prop.gift.statis.a.c0(r12, "2", r13, r1);
        return;
    L24:
        r13 = 0;
        goto L25
    L18:
        if (r6.e().size() <= 0) goto L20;
        r7.r(r11, r6.e().get(0).p());
    L15:
        r11 = 0;
        goto L16
    L5:
        if (r5 == GuideNotifyUri.UriGuideFirstReceiveNotify.getValue()) goto L10;
        if (r5 != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L21;
        r6.a();
        com.yy.hiyo.wallet.prop.gift.statis.a.j(this.b.getBehavior().getGameId());
        goto L21
    }

    private static final void F0(b r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.H0();
    }

    private final void G0() {
        s0(this.t);
        s0(this.x);
        s0(this.u);
        s0(this.w);
        this.t = null;
        this.u = null;
        this.x = null;
        this.s = null;
        this.w = null;
    }

    private final void H0() {
        s r0 = this.n;
        if (r0 == null) goto L12;
        PropGuidePresenter r1 = this.m;
        if (r1 == null) goto L13;
        com.yy.hiyo.wallet.base.service.guide.b r7 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().getGuideNotify();
        View r2 = r0.B0();
        Intrinsics.checkNotNullExpressionValue(r2, "panel.sendPropView");
        View r3 = r0.q0();
        Intrinsics.checkNotNullExpressionValue(r3, "panel.currencyView");
        this.y = r1.u(r2, r3, r0.t0(), r0.v0(), new C2515b(this, r0, r1, r7));
        StringBuilder r4 = new StringBuilder();
        r4.append("showPropGuideGiftListViewGuideIfNeed curNotifyId ");
        r4.append(this.y);
        r4.append("  notifyId ");
        if (r7 == null) goto L9;
        Integer r5 = Integer.valueOf(r7.c());
    L10:
        r4.append(r5);
        m.l("FTGiftHandler", r4.toString(), new Object[0]);
        return;
    L9:
        r5 = null;
        goto L10
    L13:
        return;
    }

    public static /* synthetic */ void v0(b r0) {
        F0(r0);
    }

    public static final /* synthetic */ int w0(b r0) {
        return r0.y;
    }

    public static final /* synthetic */ z x0(b r0) {
        return r0.l;
    }

    public static final /* synthetic */ GiftHandlerParam y0(b r0) {
        return r0.b;
    }

    public static final /* synthetic */ PropGuidePresenter z0(b r0) {
        return r0.m;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void C(boolean r3, boolean r4, @Nullable String r5) {
        com.yy.hiyo.wallet.prop.gift.statis.a.I(a(), e().getBehavior().getGameId(), e().getBehavior().R(), r4, r5);
        if (this.b.getGiftListener() != null) goto L5;
    L7:
        u.X(new com.yy.hiyo.wallet.prop.crystal.a(this), 1000);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(false);
        return;
    L5:
        if (X0() == true) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.event.g r6 = this.b.getGiftListener();
        Intrinsics.e(r6);
        r6.d(this);
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void G() {
        z r0 = this.l;
        Intrinsics.e(r0);
        e<List<GiftItemInfo>> r1 = r0.f();
        this.c.l(this, new a(this, r1), false);
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void U() {
        super.U();
        G0();
        z r0 = this.l;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.l = null;
        f r1 = this.p;
        if (r1 == null) goto L8;
        r1.o();
    L8:
        this.p = null;
        this.r = 0;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    @Nullable
    protected e<k> Y() {
        z r0 = this.l;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.h();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void a0(@NotNull ViewGroup r9) {
        Intrinsics.checkNotNullParameter(r9, "giftLayer");
        if (r9 != this.s) goto L5;
        return;
    L5:
        G0();
        this.s = r9;
        this.t = C0(0);
        this.w = C0(1);
        this.u = C0(2);
        this.v = C0(3);
        ViewGroup r3 = this.t;
        GiftHandlerParam r4 = this.b;
        i r6 = this.c;
        if (r4.getBehavior().l() != 19) goto L8;
        boolean r7 = true;
    L9:
        this.p = new f(r3, r4, null, r6, r7);
        this.q = new d(this.w, this.b.getBehavior(), this.b.getBigEffectGiftListener());
        this.i = new com.yy.hiyo.wallet.prop.common.combo.a(this.u, this);
        ViewGroup r0 = this.v;
        Intrinsics.e(r0);
        GiftHandlerParam r1 = e();
        Intrinsics.checkNotNullExpressionValue(r1, "giftHandlerParam");
        this.m = new PropGuidePresenter(r0, r1, this);
        return;
    L8:
        r7 = false;
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.c
    @Nullable
    public com.yy.hiyo.wallet.base.revenue.gift.a b() {
        if (this.l == null) goto L20;
        com.yy.hiyo.wallet.base.revenue.gift.a r0 = new com.yy.hiyo.wallet.base.revenue.gift.a();
        ArrayList r1 = new ArrayList(8);
        z r2 = this.l;
        if (r2 == null) goto L13;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3 = r2.e();
        if (r3 == null) goto L13;
        Iterator<com.yy.hiyo.wallet.base.revenue.gift.param.b> r4 = r3.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        r1.add(Long.valueOf(r4.next().p()));
        goto L10
    L12:
        r0.d(r1);
    L13:
        s r5 = this.n;
        if (r5 == null) goto L23;
        GiftPanelData r6 = r5.a;
        if (r6 == null) goto L24;
        com.yy.hiyo.wallet.prop.common.pannel.bean.c r7 = r6.getMSelectedGift();
        if (r7 == null) goto L25;
        r0.c(r7.o());
        return r0;
    L25:
        return r0;
    L24:
        return r0;
    L23:
        return r0;
    L20:
        return null;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e, com.yy.hiyo.wallet.prop.common.pannel.y
    public void c(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.e r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r0 = r7.l();
        GiftItemInfo r1 = r7.e();
        e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2 = r7.b();
        if (r0 != null) goto L7;
    L20:
        m.d("FTGiftHandler", "sendGift %s", new Object[]{"illegal argument"});
        if ((!com.yy.base.g.f) == false) goto L26;
        if (r2 == null) goto L28;
        r2.onFailed(10001, "illegal argument");
        return;
    L28:
        return;
    L26:
        throw new IllegalArgumentException("illegal argument".toString());
    L7:
        if (r0.isEmpty() == true) goto L20;
        if (r0.get(0).c() == null) goto L20;
        if (r1 == null) goto L20;
        if (b0(r7, 1) == false) goto L18;
        z r3 = this.l;
        if (r3 == null) goto L17;
        r3.j();
    L17:
        n0(r7, true);
        return;
    L18:
        V();
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void f(int r2, int r3, @NotNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.c.f(r2, r3, r4);
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    @Nullable
    public com.yy.hiyo.wallet.base.bean.b h() {
        return this.b.getBehavior().h();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void k(@Nullable ShowGiftPanelParam r12) {
        if (r12 != null) goto L6;
        m.d("FTGiftHandler", "showGiftPanel but param is null", new Object[0]);
        return;
    L6:
        m.l("FTGiftHandler", "showGiftPanel roomId: %s, mState: %s, from: %d", new Object[]{a(), this.d, Integer.valueOf(r12.getFrom())});
        com.yy.hiyo.wallet.prop.gift.statis.a.o(a(), r12.getFrom(), r12.isGiftCarouselAnim());
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L11;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        return;
    L11:
        if (T() == true) goto L13;
        return;
    L13:
        RoomDynamicBannerGiftAndBubble r2 = ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).jm();
        if (r2 == null) goto L22;
        Boolean r3 = r2.package_first;
        String r4 = r2.url;
        if (this.f.d((int) r2.gift_id.longValue()) == null) goto L18;
    L21:
        r12.setPropId((int) r2.gift_id.longValue());
        Intrinsics.checkNotNullExpressionValue(r3, "isPackageFirst");
        r12.setSelectPropPacketTab(r3.booleanValue());
        goto L22
    L18:
        if (TextUtils.isEmpty(r4) == true) goto L21;
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r4);
        return;
    L22:
        this.r = r12.getFrom();
        V();
        ViewGroup r5 = D0();
        if (r5 != null) goto L27;
        m.d("FTGiftHandler", "showGiftPanel panel is null", new Object[0]);
        return;
    L27:
        if (this.l != null) goto L29;
        GiftPanelData r6 = new GiftPanelData();
        r6.setMHandlerParam(this.b);
        r6.setMCurrencyType(this.a);
        r6.setMPanelFrom(this.r);
        com.yy.hiyo.wallet.prop.common.pannel.ui.k r0 = new com.yy.hiyo.wallet.prop.common.pannel.ui.k(r6, r5, this);
        s r1 = new s(r6, r0, this, this.b.getShowInterceptor(), this.b.getBehavior().l(), this.f, null);
        this.n = r1;
        r1.E0(r0.getContext());
        r0.setPresenter(this.n);
        s r7 = this.n;
        Intrinsics.e(r7);
        this.l = r7.w9();
        X().g(this.l);
    L29:
        s r8 = this.n;
        Intrinsics.e(r8);
        r8.k1(this.b);
        z r9 = this.l;
        Intrinsics.e(r9);
        r9.i(r12, this.b.getGameId());
        G();
        PropGuidePresenter r13 = this.m;
        if (r13 == null) goto L33;
        r13.s();
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    @Nullable
    public PropOneLimit l(int r1) {
        return null;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void l0(int r2, @Nullable String r3) {
        super.l0(r2, r3);
        z r0 = this.l;
        if (r0 == null) goto L8;
        e<k> r1 = r0.h();
        if (r1 == null) goto L9;
        r1.onFailed(r2, r3);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void m(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r5) {
        Intrinsics.checkNotNullParameter(r5, "result");
        if ((r5 instanceof com.yy.hiyo.wallet.base.revenue.gift.bean.c) == false) goto L11;
        if (r5.A(8) == false) goto L48;
        d r0 = this.q;
        if (r0 == null) goto L49;
        r0.A(r5);
        return;
    L49:
        return;
    L48:
        return;
    L11:
        if (this.b.getGiftListener() != null) goto L13;
    L15:
        boolean r1 = true;
        if (r5.A(1) == false) goto L21;
        com.yy.hiyo.wallet.prop.common.publicscreen.a r2 = this.o;
        if (r2 == null) goto L21;
        r2.c(r5);
    L21:
        if (r5.A(4) == false) goto L23;
    L35:
        f r3 = this.p;
        if (r3 == null) goto L39;
        r3.l(r5);
    L39:
        if (r5.i() != null) goto L41;
    L43:
        r1 = false;
    L44:
        com.yy.hiyo.wallet.prop.common.combo.a r4 = this.i;
        if (r4 == null) goto L50;
        r4.f(r5, r1);
        return;
    L50:
        return;
    L41:
        if (TextUtils.isEmpty(r5.i().c()) == true) goto L43;
    L23:
        if (r5.A(8) == true) goto L27;
        if (r5.A(2) == false) goto L39;
    L27:
        if (r5.e() == null) goto L39;
        com.yy.hiyo.wallet.base.revenue.prop.bean.c r6 = r5.e();
        if (r6 == null) goto L33;
        List<com.yy.hiyo.wallet.base.revenue.prop.bean.a> r7 = r6.n;
        if (r7 == null) goto L33;
        int r8 = r7.size();
    L34:
        if (r8 <= 0) goto L39;
    L33:
        r8 = 0;
        goto L34
    L13:
        if (X0() == true) goto L15;
        com.yy.hiyo.wallet.base.revenue.gift.event.g r9 = this.b.getGiftListener();
        Intrinsics.e(r9);
        r9.e(this, r5);
        goto L15
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void m0(@Nullable k r2) {
        super.m0(r2);
        z r0 = this.l;
        if (r0 == null) goto L8;
        e<k> r1 = r0.h();
        if (r1 == null) goto L9;
        r1.b(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g, com.yy.hiyo.wallet.base.revenue.prop.e
    public void o(@Nullable ViewGroup r2) {
        super.o(r2);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().d();
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void o0(@Nullable GiftItemInfo r1, int r2, @Nullable List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, int r4, int r5, int r6) {
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public void onPanelHidden() {
        if (this.b.getGiftListener() != null) goto L5;
    L7:
        PropGuidePresenter r0 = this.m;
        if (r0 == null) goto L10;
        r0.k();
    L10:
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a().setViewVisible(true);
        return;
    L5:
        if (X0() == true) goto L7;
        com.yy.hiyo.wallet.base.revenue.gift.event.g r1 = this.b.getGiftListener();
        Intrinsics.e(r1);
        r1.c(this);
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g
    protected void p0() {
        if (this.o != null) goto L6;
        this.o = new com.yy.hiyo.wallet.prop.common.publicscreen.a(this);
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.prop.e
    public void r(@NotNull GiftPushBroMessage r2) {
        Intrinsics.checkNotNullParameter(r2, "result");
    }

    @Override // com.yy.hiyo.wallet.prop.common.pannel.y
    public int s() {
        return this.a;
    }

    @Override // com.yy.hiyo.wallet.prop.handler.g, com.yy.hiyo.wallet.base.revenue.prop.e
    public void t() {
        super.t();
        com.yy.hiyo.wallet.prop.common.publicscreen.a r0 = this.o;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.o = null;
        PropGuidePresenter r1 = this.m;
        if (r1 == null) goto L8;
        r1.j();
    L8:
        this.m = null;
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().c();
    }
}
