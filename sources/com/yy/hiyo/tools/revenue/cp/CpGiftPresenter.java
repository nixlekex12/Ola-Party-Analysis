package com.yy.hiyo.tools.revenue.cp;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.couples.ECpType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CpGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.cp.base.a.b, com.yy.hiyo.tools.revenue.cp.d {

    @NotNull
    public static final a n = null;

    @Nullable
    private ViewGroup h;

    @Nullable
    private CpGiftInvitePanel i;

    @Nullable
    private CpGiftGuidePanel j;
    private long k;

    @NotNull
    private final Runnable l;

    @NotNull
    private final Runnable m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.d> a;
        final /* synthetic */ com.yy.hiyo.cp.base.bean.d b;

        b(com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1, com.yy.hiyo.cp.base.bean.d r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GiftItemInfo r8) {
            String r0 = null;
            if (r8 != null) goto L6;
            this.a.b(null);
            return;
        L6:
            com.yy.hiyo.wallet.base.revenue.gift.bean.f.a r1 = com.yy.hiyo.wallet.base.revenue.gift.bean.f.c();
            UserInfo r2 = this.b.c();
            if (r2 == null) goto L9;
            Long r3 = r2.uid;
        L10:
            long r4 = 0;
            if (r3 != null) goto L13;
            long r5 = 0;
        L14:
            com.yy.hiyo.wallet.base.revenue.gift.bean.f.a r6 = r1.e(r5);
            UserInfo r7 = this.b.c();
            if (r7 == null) goto L17;
            String r9 = r7.nick;
        L18:
            String r10 = "";
            if (r9 != null) goto L21;
            r9 = "";
        L21:
            com.yy.hiyo.wallet.base.revenue.gift.bean.f r11 = r6.d(r9).c();
            com.yy.hiyo.wallet.base.revenue.gift.bean.f.a r12 = com.yy.hiyo.wallet.base.revenue.gift.bean.f.c();
            UserInfo r13 = this.b.b();
            if (r13 == null) goto L24;
            Long r14 = r13.uid;
        L25:
            if (r14 == null) goto L28;
            r4 = r14.longValue();
        L28:
            com.yy.hiyo.wallet.base.revenue.gift.bean.f.a r15 = r12.e(r4);
            UserInfo r16 = this.b.b();
            if (r16 == null) goto L31;
            r0 = r16.nick;
        L31:
            if (r0 == null) goto L34;
            r10 = r0;
        L34:
            this.a.b(com.yy.hiyo.wallet.base.revenue.gift.bean.d.B().n(g.n().k(1).m((int) this.b.a()).n(r.e(r15.d(r10).c())).o(r11).i()).q(r8).k());
            return;
        L24:
            r14 = null;
            goto L25
        L17:
            r9 = null;
            goto L18
        L13:
            r5 = r3.longValue();
            goto L14
        L9:
            r3 = null;
            goto L10
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            this.a.onFailed(r2, r3);
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ CpGiftPresenter a;
        final /* synthetic */ com.yy.hiyo.cp.base.bean.e b;

        c(CpGiftPresenter r1, com.yy.hiyo.cp.base.bean.e r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GiftItemInfo r3) {
            if (r3 == null) goto L5;
            CpGiftPresenter.nf(this.a, this.b, r3);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class d implements com.yy.hiyo.tools.revenue.cp.d.a {
        final /* synthetic */ CpGiftPresenter a;
        final /* synthetic */ com.yy.hiyo.cp.base.bean.e b;

        d(CpGiftPresenter r1, com.yy.hiyo.cp.base.bean.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.tools.revenue.cp.d.a
        public void a() {
            m.l("CpGiftPresenter", "onReceiveCpInvite onCpFloatFinish", new Object[0]);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            ArrayList r1 = new ArrayList();
            UserInfo r2 = this.b.d();
            Long r3 = null;
            if (r2 == null) goto L8;
            String r4 = r2.avatar;
        L9:
            if (r4 != null) goto L11;
            r4 = "";
        L11:
            r1.add(r4);
            r1.add("https://o-static.ihago.net/ikxd/d524e6370bd70e04fef53e24d835a081/icon_cp_flag.png");
            CpGiftPresenter r5 = this.a;
            UserInfo r6 = this.b.d();
            if (r6 == null) goto L14;
            r3 = r6.uid;
        L14:
            if (r3 != null) goto L16;
            long r7 = 0;
        L17:
            CpGiftPresenter.mf(r5, r7);
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).ii(r1, r.r(new String[]{"https://o-static.ihago.net/ikxd/d524e6370bd70e04fef53e24d835a081/icon_cp_flag.png"}), 0, 5);
            return;
        L16:
            r7 = r3.longValue();
            goto L17
        L8:
            r4 = null;
            goto L9
        }
    }

    public static final class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ CpGiftPresenter a;

        e(CpGiftPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
            if (r3 == null) goto L5;
            ((RoomPropPresenter) this.a.getPresenter(RoomPropPresenter.class)).jf(r3, 3);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class f implements com.yy.hiyo.tools.revenue.cp.d.a {
        final /* synthetic */ CpGiftPresenter a;

        f(CpGiftPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.tools.revenue.cp.d.a
        public void a() {
            m.l("CpGiftPresenter", "onBecomeCp onCpFloatFinish", new Object[0]);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.C1();
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Oi(R.drawable.icon_cp_flag);
            u.X(CpGiftPresenter.lf(this.a), 60000);
        }
    }

    static {
        n = new a(null);
    }

    public CpGiftPresenter() {
        this.l = new com.yy.hiyo.tools.revenue.cp.a(this);
        this.m = new com.yy.hiyo.tools.revenue.cp.b(this);
    }

    public static /* synthetic */ void jf(CpGiftPresenter r0) {
        tf(r0);
    }

    public static /* synthetic */ void kf(CpGiftPresenter r0) {
        uf(r0);
    }

    public static final /* synthetic */ Runnable lf(CpGiftPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void mf(CpGiftPresenter r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void nf(CpGiftPresenter r0, com.yy.hiyo.cp.base.bean.e r1, GiftItemInfo r2) {
        r0.wf(r1, r2);
    }

    private final void pf(com.yy.hiyo.cp.base.bean.d r4, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r5) {
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        if (r0 == null) goto L6;
        r0.K6((int) r4.a(), new b(r5, r4));
        return;
    }

    private final ViewGroup qf() {
        if (this.h != null) goto L5;
        this.h = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        ef().getExtLayer().addView(this.h, new ViewGroup.LayoutParams(-1, -1));
    L5:
        ViewGroup r0 = this.h;
        Intrinsics.e(r0);
        return r0;
    }

    private final CpGiftInvitePanel rf() {
        if (this.i != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.i = new CpGiftInvitePanel(r1, this);
    L5:
        CpGiftInvitePanel r0 = this.i;
        Intrinsics.e(r0);
        return r0;
    }

    private final boolean sf() {
        return !com.yy.base.utils.m.o("key_cp_invite", "yyyy-MM-dd");
    }

    private static final void tf(CpGiftPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.wallet.base.revenue.gift.param.c r0 = ((BottomPresenter) r4.getPresenter(BottomPresenter.class)).zg();
        if (r0 == null) goto L6;
        r4.xf(r0, "https://o-static.ihago.net/ikxd/538ecb22451ac4c39e99b7b3b68e3d70/icon_cp_act.png", false, new f(r4));
        return;
    }

    private static final void uf(CpGiftPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((BottomPresenter) r1.getPresenter(BottomPresenter.class)).Oi(-1);
    }

    private final void vf(com.yy.hiyo.cp.base.bean.b r12) {
        IPublicScreenModulePresenter r0 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r2 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r3 = getChannel().e();
        String r4 = r12.c();
        long r5 = com.yy.appbase.account.b.n();
        int r7 = getChannel().t3().d4();
        UserInfo r1 = r12.e();
        String r8 = null;
        if (r1 == null) goto L5;
        String r6 = r1.avatar;
    L6:
        String r9 = "";
        if (r6 != null) goto L9;
        r6 = "";
    L9:
        UserInfo r10 = r12.d();
        if (r10 == null) goto L12;
        r8 = r10.avatar;
    L12:
        if (r8 == null) goto L15;
        r9 = r8;
    L15:
        BaseImMsg r13 = r2.A(r3, r4, r5, r7, r6, r9, r12.b());
        if (r0 == null) goto L21;
        j r11 = r0.pf();
        if (r11 == null) goto L22;
        r11.b8(r13);
        return;
    L22:
        return;
    L21:
        return;
    L5:
        r6 = null;
        goto L6
    }

    private final void wf(com.yy.hiyo.cp.base.bean.e r4, GiftItemInfo r5) {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        CpGiftGuidePanel r0 = new CpGiftGuidePanel(r1, this);
        this.j = r0;
        e0 r2 = ef().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r2, "window.panelLayer");
        r0.Z(r2);
        CpGiftGuidePanel r3 = this.j;
        if (r3 == null) goto L5;
        r3.Y(r4, r5);
    L5:
        com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        UserInfo r7 = r4.c();
        if (r7 == null) goto L8;
        Long r8 = r7.uid;
    L9:
        if (r8 != null) goto L11;
        long r9 = 0;
    L12:
        r6.w1(r9);
        return;
    L11:
        r9 = r8.longValue();
        goto L12
    L8:
        r8 = null;
        goto L9
    }

    private final void xf(com.yy.hiyo.wallet.base.revenue.gift.param.c r9, String r10, boolean r11, com.yy.hiyo.tools.revenue.cp.d.a r12) {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        new com.yy.hiyo.tools.revenue.cp.c(r1, r9, qf(), r10, r11, r12).lc();
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void B7(@NotNull com.yy.hiyo.cp.base.bean.d r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        com.yy.hiyo.cp.base.a.b.C1801a.e(this, r2);
        pf(r2, new e(this));
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void D7(@NotNull com.yy.hiyo.cp.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.cp.base.a.b.C1801a.c(this, r4);
        CpGiftInvitePanel r0 = this.i;
        if (r0 == null) goto L5;
        r0.W();
    L5:
        k r1 = (k) ServiceManagerProxy.getService(k.class);
        if (r1 == null) goto L9;
        r1.K6((int) r4.b(), new c(this, r4));
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.cp.d
    public void De(@Nullable com.yy.hiyo.cp.base.bean.e r7, @Nullable GiftItemInfo r8) {
        if (r7 == null) goto L16;
        if (r8 == null) goto L16;
        if (r7.c() == null) goto L16;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        UserInfo r2 = r7.c();
        if (r2 == null) goto L10;
        Long r3 = r2.uid;
    L11:
        if (r3 != null) goto L13;
        long r4 = 0;
    L14:
        r1.v1(r4);
        com.yy.appbase.kvomodule.module.c r5 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        UserInfo r9 = r7.c();
        Intrinsics.e(r9);
        Long r10 = r9.uid;
        Intrinsics.checkNotNullExpressionValue(r10, "data.receiver!!.uid");
        r0.n(r5.p(r10.longValue(), null));
        ArrayList r11 = new ArrayList();
        r11.add(r0);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).wf(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r11, r8, 28, 1));
        return;
    L13:
        r4 = r3.longValue();
        goto L14
    L10:
        r3 = null;
    L16:
        m.l("CpGiftPresenter", "sendGift return data is null", new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).XB(getChannel(), B());
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).aJ(this);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.cp.d
    public void Ve(@Nullable com.yy.hiyo.cp.base.bean.e r6) {
        if (r6 == null) goto L12;
        ShowGiftPanelParam r0 = new ShowGiftPanelParam(21);
        r0.setPropId((int) r6.b());
        Long[] r1 = new Long[1];
        UserInfo r7 = r6.d();
        if (r7 == null) goto L6;
        Long r8 = r7.uid;
    L7:
        if (r8 != null) goto L9;
        long r3 = 0;
    L10:
        r1[0] = Long.valueOf(r3);
        r0.setSelectedUid(r.r(r1));
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Bf(r0);
        return;
    L9:
        Intrinsics.checkNotNullExpressionValue(r8, "it.sender?.uid ?: 0");
        r3 = r8.longValue();
        goto L10
    L6:
        r8 = null;
        goto L7
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void c5(@NotNull com.yy.hiyo.cp.base.bean.b r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        com.yy.hiyo.cp.base.a.b.C1801a.a(this, r10);
        boolean r0 = false;
        m.l("CpGiftPresenter", "onBecomeCp", new Object[0]);
        vf(r10);
        long r1 = this.k;
        Long r3 = null;
        if (r1 <= 0) goto L13;
        UserInfo r6 = r10.e();
        if (r6 == null) goto L7;
        Long r7 = r6.uid;
    L8:
        if (r7 != null) goto L10;
        long r8 = 0;
    L12:
        if (r1 != r8) goto L13;
    L21:
        ((BottomPresenter) getPresenter(BottomPresenter.class)).ii(new ArrayList(), new ArrayList(), 0, 0);
        this.k = 0;
    L22:
        u.Z(this.l);
        u.Z(this.m);
        if (r10.a() != ECpType.CP_TYPE_PICK_ME) goto L45;
        UserInfo r2 = r10.e();
        if (r2 == null) goto L32;
        long r4 = com.yy.appbase.account.b.n();
        Long r5 = r2.uid;
        if (r5 == null) goto L32;
        if (r4 != r5.longValue()) goto L32;
        boolean r9 = true;
    L33:
        if (r9 == true) goto L43;
        UserInfo r11 = r10.d();
        if (r11 == null) goto L42;
        long r12 = com.yy.appbase.account.b.n();
        Long r13 = r11.uid;
        if (r13 == null) goto L42;
        if (r12 != r13.longValue()) goto L42;
        r0 = true;
    L42:
        if (r0 == true) goto L43;
        return;
    L43:
        u.X(this.m, 5000);
        return;
    L32:
        r9 = false;
        goto L33
    L45:
        return;
    L10:
        r8 = r7.longValue();
        goto L12
    L7:
        r7 = null;
    L13:
        long r14 = this.k;
        UserInfo r15 = r10.d();
        if (r15 == null) goto L16;
        r3 = r15.uid;
    L16:
        if (r3 != null) goto L18;
        long r16 = 0;
    L20:
        if (r14 != r16) goto L22;
    L18:
        r16 = r3.longValue();
        goto L20
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void mc(@NotNull com.yy.hiyo.cp.base.bean.cpmicprivilege.b r1) {
        com.yy.hiyo.cp.base.a.b.C1801a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        CpGiftInvitePanel r1 = this.i;
        if (r1 == null) goto L5;
        r1.W();
    L5:
        CpGiftGuidePanel r2 = this.j;
        if (r2 == null) goto L8;
        r2.X();
    L8:
        this.i = null;
        this.k = 0;
        u.Z(this.l);
        u.Z(this.m);
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).l5(this);
        ((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).m2(e());
    }

    @Override // com.yy.hiyo.cp.base.a.b
    public void r4(@NotNull com.yy.hiyo.cp.base.bean.e r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.hiyo.cp.base.a.b.C1801a.d(this, r5);
        m.l("CpGiftPresenter", "onReceiveCpInvite", new Object[0]);
        if (sf() == false) goto L8;
        CpGiftGuidePanel r0 = this.j;
        if (r0 == null) goto L7;
        r0.X();
    L7:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.y1();
        CpGiftInvitePanel r1 = rf();
        e0 r2 = ef().getPanelLayer();
        Intrinsics.checkNotNullExpressionValue(r2, "window.panelLayer");
        r1.X(r2);
        rf().setData(r5);
        return;
    L8:
        com.yy.hiyo.wallet.base.revenue.gift.param.c r3 = ((BottomPresenter) getPresenter(BottomPresenter.class)).og();
        if (r3 == null) goto L20;
        UserInfo r4 = r5.d();
        if (r4 == null) goto L13;
        String r6 = r4.avatar;
    L14:
        if (r6 != null) goto L16;
        r6 = "https://o-static.ihago.net/ikxd/d524e6370bd70e04fef53e24d835a081/icon_cp_flag.png";
    L17:
        xf(r3, r6, true, new d(this, r5));
        return;
    L16:
        Intrinsics.checkNotNullExpressionValue(r6, "data.sender?.avatar ?: CP_FLAG");
        goto L17
    L13:
        r6 = null;
        goto L14
    }
}
