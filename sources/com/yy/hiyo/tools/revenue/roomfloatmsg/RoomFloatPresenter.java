package com.yy.hiyo.tools.revenue.roomfloatmsg;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.roomfloat.JumpType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ChannelNotifyInterceptorConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.t1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.e1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRoomFloatPresenter;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.module.recommend.base.bean.r0;
import com.yy.hiyo.proto.t;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.webservice.WebEnvSettings;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.money.api.appconfigcenter.ActivityType;
import net.ihago.money.api.floatingmsg.AllRoomOnlineMsgBroadCast;
import net.ihago.money.api.floatingmsg.MoneyFloatingMsgNotify;
import net.ihago.money.api.floatingmsg.MsgBroadCastUri;
import net.ihago.money.api.floatingmsg.MsgItem;
import net.ihago.money.api.floatingmsg.RoomIdOnlineMsgBroadCast;
import net.ihago.money.api.floatingmsg.StyleType;
import net.ihago.money.api.toastmsg.MoneyToastMsgNotify;
import net.ihago.money.api.toastmsg.ToastMsgUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class RoomFloatPresenter extends IRoomFloatPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.tools.revenue.roomfloatmsg.a {

    @NotNull
    private static final a p = null;
    private boolean h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d i;

    @NotNull
    private final PriorityBlockingQueue<com.yy.appbase.roomfloat.a> j;

    @NotNull
    private final j k;

    @Nullable
    private final ChannelNotifyInterceptorConfig l;

    @NotNull
    private final Runnable m;

    @NotNull
    private c n;

    @NotNull
    private g o;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[JumpType.values().length];
            r0[JumpType.JUMP_URL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[JumpType.NewWinH5.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[JumpType.FullH5.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[JumpType.GiftPanel.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[JumpType.RechargeWin.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[JumpType.SendGift.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[JumpType.CPGift.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<MoneyFloatingMsgNotify> {
        final /* synthetic */ RoomFloatPresenter a;

        c(RoomFloatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MoneyFloatingMsgNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (com.yy.base.utils.g.e() == false) goto L6;
            m.l("RoomFloatPresenter", "onNotify " + t.h(r4.header) + ", " + r4.uri, new Object[0]);
        L6:
            if (this.a.Ze().baseInfo.isAmongUs() == false) goto L8;
            return;
        L8:
            if (this.a.Ze().baseInfo.isAmongUsUser() == false) goto L10;
            return;
        L10:
            if (this.a.getChannel().s3().Wc() == true) goto L34;
            MsgBroadCastUri r0 = r4.uri;
            if (r0 != MsgBroadCastUri.kUriAllRoomOnline) goto L20;
            AllRoomOnlineMsgBroadCast r5 = r4.all_room_msg;
            if (r5 == null) goto L28;
            List<MsgItem> r6 = r5.items;
            if (r6 == null) goto L29;
        L18:
            RoomFloatPresenter.mf(this.a, r6);
            return;
        L29:
            return;
        L28:
            return;
        L20:
            if (r0 != MsgBroadCastUri.kUriRoomIdOnline) goto L31;
            RoomIdOnlineMsgBroadCast r7 = r4.roomid_msg;
            if (r7 == null) goto L32;
            r6 = r7.items;
            if (r6 != null) goto L18;
            return;
        L32:
            return;
        L31:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.floatingmsg";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MoneyFloatingMsgNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d implements d1.k {
        d() {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r1) {
        }
    }

    public static final class e implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ RoomFloatPresenter a;
        final /* synthetic */ com.yy.appbase.roomfloat.a b;

        e(RoomFloatPresenter r1, com.yy.appbase.roomfloat.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GiftItemInfo r3) {
            RoomFloatPresenter.nf(this.a, this.b, r3);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class f implements a0 {
        final /* synthetic */ RoomFloatPresenter a;
        final /* synthetic */ com.yy.appbase.roomfloat.a b;
        final /* synthetic */ int c;

        public static final class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
            final /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.e a;
            final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.param.b b;
            final /* synthetic */ int c;
            final /* synthetic */ com.yy.appbase.roomfloat.a d;

            a(com.yy.hiyo.wallet.base.revenue.prop.e r1, com.yy.hiyo.wallet.base.revenue.gift.param.b r2, int r3, com.yy.appbase.roomfloat.a r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            public void a(@Nullable GiftItemInfo r7) {
                if (r7 != null) goto L5;
                m.l("RoomFloatPresenter", "sendGift onSucceed gift == null", new Object[0]);
                return;
            L5:
                com.yy.hiyo.wallet.base.revenue.prop.e r0 = this.a;
                if (r0 == null) goto L9;
                r0.c(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r.e(this.b), r7, this.c, (int) this.d.o()));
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

        f(RoomFloatPresenter r1, com.yy.appbase.roomfloat.a r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r7, @Nullable List<UserInfoKS> r8) {
            com.yy.hiyo.wallet.base.revenue.gift.param.b r0 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
            com.yy.hiyo.wallet.base.revenue.prop.e r1 = null;
            if (r8 == null) goto L5;
            UserInfoKS r9 = r8.get(0);
        L6:
            r0.n(r9);
            com.yy.hiyo.channel.cbase.context.c r10 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r10 == null) goto L23;
            e0 r11 = r10.getChannel();
            if (r11 == null) goto L24;
            String r12 = r11.e();
            if (r12 == null) goto L25;
            com.yy.appbase.roomfloat.a r2 = this.b;
            int r3 = this.c;
            c0 r4 = ServiceManagerProxy.d();
            if (r4 == null) goto L17;
            k r5 = (k) r4.U(k.class);
            if (r5 == null) goto L17;
            r1 = r5.qm(r12);
        L17:
            c0 r13 = ServiceManagerProxy.d();
            if (r13 == null) goto L26;
            k r14 = (k) r13.U(k.class);
            if (r14 == null) goto L27;
            r14.K6((int) r2.p(), new a(r1, r0, r3, r2));
            return;
        L27:
            return;
        L26:
            return;
        L25:
            return;
        L24:
            return;
        L23:
            return;
        L5:
            r9 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class g implements com.yy.hiyo.proto.callback.f<MoneyToastMsgNotify> {
        final /* synthetic */ RoomFloatPresenter a;

        g(RoomFloatPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MoneyToastMsgNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            if (com.yy.base.utils.g.e() == false) goto L6;
            m.l("RoomFloatPresenter", "onNotify " + t.h(r5.header) + ", " + r5.uri, new Object[0]);
        L6:
            if (r5.uri != ToastMsgUri.kUriToastMsg) goto L21;
            Boolean r0 = r5.toast.all_room;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.toast.all_room");
            if (r0.booleanValue() == true) goto L18;
            String r1 = r5.toast.room_id;
            com.yy.hiyo.channel.cbase.context.c r2 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r2 == null) goto L14;
            e0 r3 = r2.getChannel();
            if (r3 == null) goto L14;
            String r4 = r3.e();
        L16:
            if (Intrinsics.c(r1, r4) == true) goto L18;
            return;
        L14:
            r4 = null;
        L18:
            if (TextUtils.isEmpty(r5.toast.body_msg) == true) goto L23;
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), r5.toast.body_msg, 0);
            return;
        L23:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.toastmsg";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MoneyToastMsgNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        p = new a(null);
    }

    public RoomFloatPresenter() {
        this.j = new PriorityBlockingQueue();
        this.k = kotlin.k.b(RoomFloatPresenter$floatMsgViewFactory$2.INSTANCE);
        this.m = new com.yy.hiyo.tools.revenue.roomfloatmsg.b(this);
        this.n = new c(this);
        this.o = new g(this);
    }

    private final void Af(com.yy.appbase.roomfloat.a r4) {
        if (r4 == null) goto L5;
        u.Z(this.m);
        u.X(this.m, 20000);
        qf(r4);
        return;
    }

    private final void Bf() {
        com.yy.hiyo.proto.r.o().B(this.n);
        com.yy.hiyo.proto.r.o().B(this.o);
    }

    private final void Cf() {
        m.l("RoomFloatPresenter", "remove", new Object[0]);
        if (this.i == null) goto L11;
        AbsChannelWindow r1 = ef();
        if (r1 == null) goto L9;
        RelativeLayout r2 = r1.getExtLayer();
        if (r2 == null) goto L9;
        r2.removeView(this.i);
    L9:
        this.i = null;
        this.h = false;
        return;
    }

    private final void Df(com.yy.appbase.roomfloat.a r5, int r6) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r5.y(), new f(this, r5, r6));
    }

    static /* synthetic */ void Ef(RoomFloatPresenter r0, com.yy.appbase.roomfloat.a r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 20;
    L5:
        r0.Df(r1, r2);
    }

    private final void Ff(com.yy.appbase.roomfloat.a r6, GiftItemInfo r7) {
        int r1 = 0;
        if (r7 != null) goto L6;
        m.l("RoomFloatPresenter", "sendPackageGift return " + r6, new Object[0]);
        return;
    L6:
        k r2 = (k) ServiceManagerProxy.getService(k.class);
        if (r2 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r3 = r2.qm(e());
        if (r3 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.gift.e r4 = r3.I();
        if (r4 == null) goto L13;
        PackageGiftInfo r5 = r4.d((int) r6.p());
    L14:
        if (r5 == null) goto L17;
        r1 = r5.getCount();
    L17:
        if (r1 <= 0) goto L19;
    L18:
        Df(r6, 20);
        return;
    L19:
        boolean r8 = ChannelDefine.a(B());
        BalanceKvoInfo r0 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf();
        if (r8 == false) goto L22;
        long r9 = r0.getCrystalAmount();
    L24:
        if (r9 >= com.yy.hiyo.wallet.base.revenue.gift.c.o(r7)) goto L18;
        yf();
        return;
    L22:
        r9 = r0.getDiamondAmount();
    L13:
        r5 = null;
        goto L14
    }

    private final void Gf(int r3, int r4, boolean r5) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        if (r4 <= 0) goto L7;
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(r3);
        r1.setSelectPropPacketTab(r5);
        r1.setPropId(r4);
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r1);
        return;
    L7:
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).yf(r3);
    }

    private final void Hf() {
        com.yy.hiyo.proto.r.o().S(this.n);
        com.yy.hiyo.proto.r.o().S(this.o);
    }

    public static /* synthetic */ void lf(RoomFloatPresenter r0) {
        wf(r0);
    }

    public static final /* synthetic */ void mf(RoomFloatPresenter r0, List r1) {
        r0.pf(r1);
    }

    public static final /* synthetic */ void nf(RoomFloatPresenter r0, com.yy.appbase.roomfloat.a r1, GiftItemInfo r2) {
        r0.Ff(r1, r2);
    }

    private final void pf(List<MsgItem> r8) {
        Iterator<MsgItem> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L17;
        MsgItem r0 = r9.next();
        Integer r1 = r0.from_act_type;
        int r2 = ActivityType.OrderBox.getValue();
        if (r1 == null) goto L16;
        if (r1.intValue() != r2) goto L16;
        Long r3 = r0.from_uid;
        long r4 = com.yy.appbase.account.b.n();
        if (r3 == null) goto L16;
        if (r3.longValue() != r4) goto L16;
        m.l("RoomFloatPresenter", "addFloatMsgItems 发奖工具，发奖人不显示悬浮条", new Object[0]);
    L16:
        IRoomFloatPresenter.kf(this, com.yy.appbase.roomfloat.a.w.a(r0), false, 2, null);
        goto L4
    }

    private final void qf(com.yy.appbase.roomfloat.a r8) {
        if (this.i == null) goto L5;
        return;
    L5:
        if (rf(r8) == false) goto L9;
        m.l("RoomFloatPresenter", "addView filterMsg return", new Object[0]);
        return;
    L9:
        if ((r8 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.b) == false) goto L11;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_fans_group_direct_float_show"));
    L11:
        com.yy.hiyo.tools.revenue.roomfloatmsg.ui.e0 r1 = tf();
        Activity r4 = getChannel().getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.context");
        String r5 = getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d r2 = r1.a(r4, this, r8, r5);
        this.i = r2;
        Intrinsics.e(r2);
        r2.setDuration(r8.f());
        m.l("RoomFloatPresenter", "addView mFloatView", new Object[0]);
        RelativeLayout r3 = ef().getExtLayer();
        if (r3 == null) goto L14;
        r3.addView(this.i, 0, new ViewGroup.LayoutParams(-1, -2));
    L14:
        com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d r6 = this.i;
        if ((r6 instanceof View) == true) goto L18;
        r6 = null;
    L18:
        if (r6 == null) goto L24;
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
        if (r7 == null) goto L23;
        RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) r7;
        r9.addRule(12);
        r6.setLayoutParams(r9);
        goto L24
    L23:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L24:
        this.h = true;
        if ((r8 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.c) == false) goto L28;
        com.yy.hiyo.channel.anchorfansclub.a.a.h();
        return;
    L28:
        if ((r8 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.b) == false) goto L33;
        if (((com.yy.hiyo.channel.anchorfansclub.floatmsg.b) r8).e0() == false) goto L33;
        com.yy.hiyo.channel.anchorfansclub.a.a.k();
        return;
    L33:
        if (r8.x() == StyleType.StyleThemeRoomOpen.getValue()) goto L35;
        return;
    L35:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IChatModulePresenter.class) == false) goto L42;
        ((IChatModulePresenter) getPresenter(IChatModulePresenter.class)).mf();
        return;
    }

    private final boolean rf(com.yy.appbase.roomfloat.a r7) {
        if ((r7 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.f) == false) goto L10;
        com.yy.hiyo.channel.anchorfansclub.floatmsg.f r8 = (com.yy.hiyo.channel.anchorfansclub.floatmsg.f) r7;
        if (r8.d0() <= 0) goto L10;
        if (s1.k() <= r8.d0()) goto L10;
        m.l("RoomFloatPresenter", "filterMsg  已过期 " + r8.d0(), new Object[0]);
        return true;
    L10:
        return false;
    }

    private final ChannelNotifyInterceptorConfig sf() {
        ChannelNotifyInterceptorConfig r0 = this.l;
        if (r0 == null) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_NOTIFY_INTERCEPTOR);
        if ((r1 instanceof ChannelNotifyInterceptorConfig) == true) goto L10;
        return null;
    L10:
        return (ChannelNotifyInterceptorConfig) r1;
    }

    private final com.yy.hiyo.tools.revenue.roomfloatmsg.ui.e0 tf() {
        return (com.yy.hiyo.tools.revenue.roomfloatmsg.ui.e0) this.k.getValue();
    }

    private final void uf(com.yy.appbase.roomfloat.a r10) {
        m.l("RoomFloatPresenter", "handleJump %s", new Object[]{r10});
        switch(b.a[r10.s().ordinal()]) {
            case 1: goto L34;
            case 2: goto L23;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L56;
        };
    L5:
        RoomPropPresenter r0 = (RoomPropPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(RoomPropPresenter.class);
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(11);
        r1.setPropId((int) r10.p());
        r1.setSelectedUid(r.r(new Long[]{Long.valueOf(r10.i())}));
        r0.Bf(r1);
        return;
    L6:
        Ef(this, r10, 0, 2, null);
        return;
    L7:
        yf();
        return;
    L8:
        ((RoomPropPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(RoomPropPresenter.class)).Af(11);
        return;
    L9:
        String r11 = r10.t();
        if (r11 != null) goto L12;
        return;
    L12:
        if (h.P(r11, "http", false, 2, null) == false) goto L15;
        zf(r11);
        return;
    L15:
        if (TextUtils.isEmpty(r11) == true) goto L18;
        r11 = t1.a(r11, "in_ddl_source", InnerDLSource.BOTTOM_FROM_DIALOG.getValue());
    L18:
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L47;
        i0 r3 = (i0) r2.U(i0.class);
        if (r3 == null) goto L48;
    L22:
        r3.nO(r11);
        return;
    L48:
        return;
    L47:
        return;
    L23:
        r11 = r10.t();
        if (r11 != null) goto L26;
        return;
    L26:
        if (TextUtils.isEmpty(r11) == true) goto L29;
        r11 = t1.a(r11, "in_ddl_source", InnerDLSource.BOTTOM_FROM_DIALOG.getValue());
    L29:
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L51;
        r3 = (i0) r4.U(i0.class);
        if (r3 != null) goto L22;
        return;
    L51:
        return;
    L34:
        r11 = r10.t();
        if (r11 == null) goto L53;
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L54;
        r3 = (i0) r5.U(i0.class);
        if (r3 != null) goto L22;
        return;
    L54:
        return;
    L53:
        return;
    }

    private final boolean vf() {
        ChannelNotifyInterceptorConfig r0 = sf();
        if (r0 == null) goto L12;
        ChannelNotifyInterceptorConfig.Config r1 = r0.a("net.ihago.money.api.floatingmsg");
        if (r1 == null) goto L12;
        if (r1.getBlackPluginType().contains(Integer.valueOf(B())) == true) goto L10;
        r1 = null;
    L10:
        if (r1 == null) goto L12;
        return r1.getRemoveUi();
    L12:
        return false;
    }

    private static final void wf(RoomFloatPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.d("RoomFloatPresenter", "timeout to play effect", new Object[0]);
        r3.onFinish();
    }

    private final void xf() {
        if (this.j.isEmpty() == false) goto L7;
        u.Z(this.m);
        return;
    L7:
        if (this.h == false) goto L9;
        return;
    L9:
        Af(this.j.poll());
    }

    private final void yf() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", cf());
        r1.putString("gameId", cf());
        r1.putString("roomId", e());
        r1.putInt("plugin_type", getChannel().R2().yf().mode);
        r1.putBoolean("is_on_seat", getChannel().T2().W8());
        r1.putBoolean("crystal_tab", getChannel().R2().yf().isParty3D());
        r1.putInt("fromType", 106);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    private final void zf(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = true;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L8;
        h0 r5 = (h0) r4.U(h0.class);
        if (r5 == null) goto L9;
        r5.loadUrl(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Bf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.radio.IRoomFloatPresenter
    public void jf(@NotNull com.yy.appbase.roomfloat.a r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "floatMsgInfo");
        if (vf() == false) goto L7;
        if (r3 == true) goto L7;
        m.l("RoomFloatPresenter", "配置移除掉底部浮层, msgId: " + r2.u(), new Object[0]);
        return;
    L7:
        this.j.offer(r2);
        xf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Hf();
        Cf();
        u.Z(this.m);
        this.j.clear();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.a
    public void onFinish() {
        m.l("RoomFloatPresenter", "onFinish", new Object[0]);
        Cf();
        xf();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.a
    public void z9(@NotNull com.yy.appbase.roomfloat.a r18) {
        Intrinsics.checkNotNullParameter(r18, "floatMsgInfo");
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.b) == false) goto L10;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_fans_group_direct_float_click"));
        com.yy.hiyo.channel.anchorfansclub.floatmsg.b r5 = (com.yy.hiyo.channel.anchorfansclub.floatmsg.b) r18;
        if (r5.e0() == false) goto L10;
        if (r5.d0() <= 0) goto L10;
        Gf(23, r5.d0(), r5.f0());
        com.yy.hiyo.channel.anchorfansclub.a.a.d();
        return;
    L10:
        int r7 = 0;
        RelationInfo r8 = null;
        com.yy.hiyo.wallet.base.revenue.prop.e r9 = null;
        r9 = null;
        r8 = null;
        if ((r18 instanceof com.yy.hiyo.wallet.base.giftbox.f) == false) goto L32;
        com.yy.hiyo.channel.cbase.context.c r4 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r4 == null) goto L88;
        e0 r6 = r4.getChannel();
        if (r6 == null) goto L88;
        String r10 = r6.e();
        if (r10 == null) goto L88;
        c0 r11 = ServiceManagerProxy.d();
        if (r11 == null) goto L23;
        k r2 = (k) r11.U(k.class);
        if (r2 == null) goto L23;
        r9 = r2.qm(r10);
    L23:
        com.yy.hiyo.wallet.base.giftbox.f r3 = (com.yy.hiyo.wallet.base.giftbox.f) r18;
        List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r12 = r3.e0();
        if (r12 == null) goto L88;
        GiftItemInfo r13 = r3.d0();
        Integer r14 = r3.c0();
        if (r14 == null) goto L28;
        r7 = r14.intValue();
    L28:
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r15 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r12, r13, 8, r7);
        if (r9 == null) goto L88;
        r9.c(r15);
    L88:
        if (r18.x() == StyleType.StyleThemeRoomOpen.getValue()) goto L90;
        return;
    L90:
        if (((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).Eb(IChatModulePresenter.class) == false) goto L94;
        ((IChatModulePresenter) getPresenter(IChatModulePresenter.class)).lf();
        return;
    L94:
        return;
    L32:
        if ((r18 instanceof r0) == false) goto L49;
        c0 r16 = ServiceManagerProxy.d();
        if (r16 == null) goto L38;
        com.yy.hiyo.relation.base.a r17 = (com.yy.hiyo.relation.base.a) r16.U(com.yy.hiyo.relation.base.a.class);
        if (r17 == null) goto L38;
        r8 = r17.zE(r18.i());
    L38:
        if (r8 != null) goto L40;
    L42:
        if (r7 == 0) goto L88;
        c0 r19 = ServiceManagerProxy.d();
        if (r19 == null) goto L88;
        com.yy.hiyo.relation.base.a r20 = (com.yy.hiyo.relation.base.a) r19.U(com.yy.hiyo.relation.base.a.class);
        if (r20 == null) goto L88;
        com.yy.hiyo.relation.base.a.C2277a.b(r20, r8.getUid(), com.yy.hiyo.channel.utils.e.a(getChannel()).getValue(), null, null, 12, null);
        goto L88
    L40:
        if (r8.isFollow() == true) goto L42;
        r7 = 1;
        goto L42
    L49:
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.d) == false) goto L55;
        getChannel().y3().tm(((com.yy.hiyo.channel.anchorfansclub.floatmsg.d) r18).c0().cid).t3().kg("0", new d());
        com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d r21 = this.i;
        if (r21 == null) goto L53;
        r21.exit();
    L53:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60041647").p("function_id", "join_club_foatinglayer_click"));
        goto L88
    L55:
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.c) == false) goto L61;
        com.yy.hiyo.channel.anchorfansclub.b r22 = (com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class);
        if (r22 == null) goto L59;
        Long r23 = ((com.yy.hiyo.channel.anchorfansclub.floatmsg.c) r18).c0().anchor_uid;
        Intrinsics.checkNotNullExpressionValue(r23, "floatMsgInfo.msg.anchor_uid");
        r22.yq(r23.longValue());
    L59:
        com.yy.hiyo.channel.anchorfansclub.a.a.a();
        goto L88
    L61:
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.f) == false) goto L64;
        ((k) ServiceManagerProxy.getService(k.class)).K6((int) r18.p(), new e(this, r18));
        goto L88
    L64:
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.e) == false) goto L67;
        ((TopPresenter) getPresenter(TopPresenter.class)).ag();
        goto L88
    L67:
        if ((r18 instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.a) == false) goto L86;
        com.yy.hiyo.channel.anchorfansclub.floatmsg.a r24 = (com.yy.hiyo.channel.anchorfansclub.floatmsg.a) r18;
        if ((r24.d0() instanceof com.yy.hiyo.channel.plugins.family.base.c) == false) goto L71;
        Object r25 = r24.d0();
        Intrinsics.f(r25, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.family.base.FamilyInfo");
        String r26 = ((com.yy.hiyo.channel.plugins.family.base.c) r25).b();
    L73:
        if (TextUtils.isEmpty(r26) == false) goto L75;
        return;
    L75:
        l r27 = (l) ServiceManagerProxy.c().U(l.class);
        if (r27 == null) goto L78;
        com.yy.hiyo.channel.base.service.j r28 = r27.tm(r26);
    L79:
        if (r28 == null) goto L83;
        d1 r29 = r28.t3();
        if (r29 == null) goto L83;
        r29.i2("0", "", "", null);
    L83:
        com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d r30 = this.i;
        if (r30 == null) goto L88;
        r30.exit();
        goto L88
    L78:
        r28 = null;
        goto L79
    L71:
        r26 = "";
        goto L73
    L86:
        uf(r18);
        goto L88
    }
}
