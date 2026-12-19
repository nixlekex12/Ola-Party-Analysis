package com.yy.hiyo.tools.revenue.giftact;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.alphaplayer.AlphaVideoPlayer;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import com.yy.hiyo.wallet.base.service.guide.PropGuideData;
import com.yy.weight.bubble.BubbleRelativeLayout;
import com.yy.weight.bubble.RelativePos;
import com.yy.yylite.commonbase.hiido.i;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.giftguide.EggMsg;
import net.ihago.money.api.giftguide.GiftGuideMsg;
import net.ihago.money.api.giftguide.GiftGuideUri;
import net.ihago.money.api.giftguide.Resource;
import net.ihago.money.api.giftguide.ResourceType;
import net.ihago.money.api.giftguide.ReturnMsg;
import net.ihago.money.api.giftguide.SendMsg;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftActNotifyPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.wallet.base.revenue.gift.event.a {

    @NotNull
    public static final a u = null;

    @Nullable
    private com.yy.weight.bubble.g h;
    private BubbleRelativeLayout i;
    private YYTextView j;
    private View k;

    @NotNull
    private final Queue<EggMsg> l;

    @Nullable
    private ViewGroup m;
    private boolean n;
    private boolean o;

    @Nullable
    private AlphaVideoPlayer p;

    @Nullable
    private com.yy.base.callback.a<Boolean> q;

    @NotNull
    private final j r;

    @NotNull
    private final j s;

    @NotNull
    private c t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends v {
        final /* synthetic */ GiftActNotifyPresenter c;

        b(GiftActNotifyPresenter r1) {
            this.c = r1;
            super(0);
        }

        public static /* synthetic */ void c(Function0 r0, GiftActNotifyPresenter r1, Boolean r2) {
            d(r0, r1, r2);
        }

        private static final void d(Function0 r2, GiftActNotifyPresenter r3, Boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "$nextCallback");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            r2.invoke();
            m.l("RoomNotifyPresenter", "showEffect callback, next", new Object[0]);
            GiftActNotifyPresenter.uf(r3, false);
            GiftActNotifyPresenter.rf(r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "nextCallback");
            EggMsg r0 = (EggMsg) GiftActNotifyPresenter.nf(this.c).poll();
            final GiftActNotifyPresenter r1 = this.c;
            GiftActNotifyPresenter.wf(r1, r0, new com.yy.hiyo.tools.revenue.giftact.d(r4, r1));
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<GiftGuideMsg> {
        final /* synthetic */ GiftActNotifyPresenter a;

        public static final class a implements a0 {
            final /* synthetic */ GiftActNotifyPresenter a;
            final /* synthetic */ View b;
            final /* synthetic */ ReturnMsg c;

            a(GiftActNotifyPresenter r1, View r2, ReturnMsg r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.service.callback.a0
            public void a(int r2, @Nullable String r3, @Nullable String r4) {
                m.l("RoomNotifyPresenter", "onNotify onFail id " + r2 + " msg " + r3, new Object[0]);
            }

            @Override // com.yy.appbase.service.callback.a0
            public void b(int r3, @Nullable List<UserInfoKS> r4) {
                if (r4 == null) goto L7;
                UserInfoKS r5 = (UserInfoKS) r.j0(r4);
                if (r5 == null) goto L8;
                GiftActNotifyPresenter.vf(this.a, this.b, this.c, r5);
                return;
            L8:
                return;
            }

            @Override // com.yy.appbase.service.callback.a0
            public /* synthetic */ int id() {
                return z.a(this);
            }
        }

        c(GiftActNotifyPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GiftGuideMsg r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            m.l("RoomNotifyPresenter", "onNotify uri " + r7.uri, new Object[0]);
            Integer r1 = r7.uri;
            int r3 = GiftGuideUri.kUriEgg.getValue();
            if (r1 != null) goto L6;
        L10:
            int r4 = GiftGuideUri.kUriReturn.getValue();
            if (r1 != null) goto L14;
        L24:
            int r0 = GiftGuideUri.kUriSend.getValue();
            if (r1 != null) goto L28;
            return;
        L28:
            if (r1.intValue() != r0) goto L38;
            SendMsg r8 = r7.send_msg;
            if (r8 == null) goto L39;
            GiftActNotifyPresenter r2 = this.a;
            ((RoomFloatPresenter) r2.getPresenter(RoomFloatPresenter.class)).jf(com.yy.hiyo.channel.anchorfansclub.floatmsg.f.z.a(r8, r2.getChannel().getOwnerUid()), true);
            return;
        L39:
            return;
        L38:
            return;
        L14:
            if (r1.intValue() != r4) goto L24;
            ReturnMsg r9 = r7.return_msg;
            if (r9 == null) goto L35;
            GiftActNotifyPresenter r5 = this.a;
            View r6 = ((BottomPresenter) r5.getPresenter(BottomPresenter.class)).ng();
            if (r6 != null) goto L20;
            return;
        L20:
            if (((BottomPresenter) r5.getPresenter(BottomPresenter.class)).Cg() == 0) goto L23;
            m.l("RoomNotifyPresenter", "onNotify return, getGiftBox is invisible", new Object[0]);
            return;
        L23:
            com.yy.appbase.kvomodule.module.c r10 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
            Long r11 = r9.uid;
            Intrinsics.checkNotNullExpressionValue(r11, "msg.uid");
            r10.p(r11.longValue(), new a(r5, r6, r9));
            return;
        L35:
            return;
        L6:
            if (r1.intValue() != r3) goto L10;
            EggMsg r12 = r7.egg_msg;
            if (r12.res == null) goto L33;
            GiftActNotifyPresenter r13 = this.a;
            Intrinsics.checkNotNullExpressionValue(r12, "notify.egg_msg");
            GiftActNotifyPresenter.mf(r13, r12);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.giftguide";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((GiftGuideMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ GiftActNotifyPresenter a;
        final /* synthetic */ ReturnMsg b;
        final /* synthetic */ UserInfoKS c;

        d(GiftActNotifyPresenter r1, ReturnMsg r2, UserInfoKS r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable GiftItemInfo r4) {
            GiftActNotifyPresenter.tf(this.a, r4, this.b, this.c);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class e extends com.yy.hiyo.video.base.player.g {
        final /* synthetic */ GiftActNotifyPresenter a;

        e(GiftActNotifyPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void k(GiftActNotifyPresenter r0) {
            l(r0);
        }

        private static final void l(GiftActNotifyPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            GiftActNotifyPresenter.sf(r1);
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void c(@NotNull com.yy.hiyo.video.base.player.b r4) {
            Intrinsics.checkNotNullParameter(r4, "player");
            m.l("RoomNotifyPresenter", "onPlayComplete " + com.yy.base.g.a(), new Object[0]);
            int r5 = com.yy.base.g.a();
            if (r5 != 2) goto L5;
            long r0 = 100;
        L9:
            final GiftActNotifyPresenter r6 = this.a;
            u.X(new com.yy.hiyo.tools.revenue.giftact.e(r6), r0);
            return;
        L5:
            if (r5 == 3) goto L7;
            r0 = 150;
            goto L9
        L7:
            r0 = 10;
            goto L9
        }

        @Override // com.yy.hiyo.video.base.player.g, com.yy.hiyo.video.base.player.a
        public void f(@NotNull com.yy.hiyo.video.base.player.b r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "player");
            m.l("RoomNotifyPresenter", "onPlayerError what: %d, extra: %d", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4)});
            GiftActNotifyPresenter.sf(this.a);
        }
    }

    static {
        u = new a(null);
    }

    public GiftActNotifyPresenter() {
        this.l = new LinkedList();
        this.r = k.b(new GiftActNotifyPresenter$videoContainer$2(this));
        this.s = k.b(new GiftActNotifyPresenter$svgaView$2(this));
        this.t = new c(this);
    }

    private final ViewGroup Af() {
        if (this.m != null) goto L5;
        this.m = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        ef().getBaseLayer().addView(this.m, r0);
    L5:
        ViewGroup r1 = this.m;
        Intrinsics.e(r1);
        return r1;
    }

    private final void Bf(View r3, ReturnMsg r4, UserInfoKS r5) {
        BubbleRelativeLayout r6 = null;
        View r7 = View.inflate(r3.getContext(), R.layout.bubble_send_gift_guide, null);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(view.context, R.…le_send_gift_guide, null)");
        this.k = r7;
        if (r7 != null) goto L5;
        Intrinsics.x("contentView");
        r7 = null;
    L5:
        View r8 = r7.findViewById(R.id.create_bubble);
        Intrinsics.checkNotNullExpressionValue(r8, "contentView.findViewById(R.id.create_bubble)");
        this.i = (BubbleRelativeLayout) r8;
        View r9 = this.k;
        if (r9 != null) goto L8;
        Intrinsics.x("contentView");
        r9 = null;
    L8:
        View r10 = r9.findViewById(R.id.create_bubble_tv);
        Intrinsics.checkNotNullExpressionValue(r10, "contentView.findViewById(R.id.create_bubble_tv)");
        this.j = (YYTextView) r10;
        View r11 = this.k;
        if (r11 != null) goto L11;
        Intrinsics.x("contentView");
        r11 = null;
    L11:
        View r12 = r11.findViewById(R.id.tv_btn);
        Intrinsics.checkNotNullExpressionValue(r12, "contentView.findViewById(R.id.tv_btn)");
        YYTextView r13 = (YYTextView) r12;
        YYTextView r0 = this.j;
        if (r0 != null) goto L14;
        Intrinsics.x("textView");
        r0 = null;
    L14:
        FontUtils.d(r0, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        FontUtils.d(r13, FontUtils.b(FontUtils.FontType.ROBOTO_BOLD));
        BubbleRelativeLayout r14 = this.i;
        if (r14 != null) goto L17;
        Intrinsics.x("bubbleView");
        r14 = null;
    L17:
        r14.setFillColor(-1);
        BubbleRelativeLayout r15 = this.i;
        if (r15 != null) goto L20;
        Intrinsics.x("bubbleView");
        r15 = null;
    L20:
        r15.setCornerRadius(w0.d(3.0f));
        View r1 = this.k;
        if (r1 != null) goto L23;
        Intrinsics.x("contentView");
        r1 = null;
    L23:
        BubbleRelativeLayout r16 = this.i;
        if (r16 != null) goto L26;
        Intrinsics.x("bubbleView");
    L27:
        com.yy.weight.bubble.g r17 = new com.yy.weight.bubble.g(r1, r6);
        this.h = r17;
        r17.k(5000);
        return;
    L26:
        r6 = r16;
        goto L27
    }

    private final void Cf() {
        if (this.n == false) goto L5;
    L25:
        m.d("RoomNotifyPresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.n), l.l()});
        return;
    L5:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L25;
        if (this.l.isEmpty() == false) goto L10;
    L23:
        m.l("RoomNotifyPresenter", "next mEffectQueue isEmpty or playing " + this.o, new Object[0]);
        return;
    L10:
        if (this.o == true) goto L23;
        if (this.l.peek() != null) goto L15;
    L21:
        Cf();
        return;
    L15:
        if (com.yy.base.utils.r.e(l.l()) == true) goto L21;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(l.l());
        if (r0 != null) goto L20;
        Cf();
        return;
    L20:
        this.o = true;
        r0.U2().b(new b(this));
    }

    private final void Df() {
        Af().removeAllViews();
        AlphaVideoPlayer r0 = this.p;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.p = null;
        com.yy.base.callback.a<Boolean> r1 = this.q;
        if (r1 == null) goto L9;
        r1.onResponse(Boolean.TRUE);
        return;
    }

    private final void Ef() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", cf());
        r1.putString("gameId", cf());
        r1.putString("roomId", e());
        r1.putInt("plugin_type", getChannel().R2().yf().mode);
        r1.putBoolean("is_on_seat", getChannel().T2().W8());
        r1.putBoolean("crystal_tab", getChannel().R2().yf().isParty3D());
        r1.putInt("fromType", 1017);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        com.yy.framework.core.v.r().v(r0);
    }

    private final void Ff(final View r2) {
        if (this.n == false) goto L5;
        return;
    L5:
        u.W(new com.yy.hiyo.tools.revenue.giftact.a(r2, this));
    }

    static /* synthetic */ void Gf(GiftActNotifyPresenter r0, View r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.Ff(r1);
    }

    private static final void Hf(View r1, GiftActNotifyPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 != null) goto L5;
        r2.Af().removeAllViews();
        return;
    L5:
        r2.Af().removeView(r1);
    }

    private final void If(GiftItemInfo r4, int r5, UserInfoKS r6) {
        String r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e();
        if (r0 == null) goto L14;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        com.yy.hiyo.wallet.base.k r2 = (com.yy.hiyo.wallet.base.k) r1.U(com.yy.hiyo.wallet.base.k.class);
        if (r2 == null) goto L9;
        com.yy.hiyo.wallet.base.revenue.prop.e r3 = r2.qm(r0);
    L10:
        com.yy.hiyo.wallet.base.revenue.gift.param.b r7 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r7.n(r6);
        if (r3 == null) goto L15;
        r3.c(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r.e(r7), r4, r5, 1));
        return;
    L15:
        return;
    L9:
        r3 = null;
        goto L10
    }

    private final void Jf(GiftItemInfo r13, ReturnMsg r14, UserInfoKS r15) {
        if (r13 != null) goto L6;
        m.l("RoomNotifyPresenter", "sendPackageGift return " + r14, new Object[0]);
        return;
    L6:
        com.yy.hiyo.wallet.base.k r4 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        if (r4 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r5 = r4.qm(e());
        if (r5 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.gift.e r6 = r5.I();
        if (r6 == null) goto L13;
        PackageGiftInfo r7 = r6.d((int) r14.props_id.longValue());
    L14:
        if (r7 == null) goto L16;
        int r8 = r7.getCount();
    L18:
        if (r8 <= 0) goto L21;
        If(r13, LocationRequest.PRIORITY_LOW_POWER, r15);
        return;
    L21:
        if (ChannelDefine.a(B()) == false) goto L23;
        long r9 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getCrystalAmount();
    L24:
        long r10 = 0;
        if (r9 < com.yy.hiyo.wallet.base.revenue.gift.c.o(r13)) goto L33;
        ShowGiftPanelParam r1 = new ShowGiftPanelParam(LocationRequest.PRIORITY_LOW_POWER);
        r1.setPropId((int) r14.props_id.longValue());
        Long[] r16 = new Long[1];
        Long r17 = r14.uid;
        if (r17 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue(r17, "info.uid ?: 0");
        r10 = r17.longValue();
    L30:
        r16[0] = Long.valueOf(r10);
        r1.setSelectedUid(r.r(r16));
        PropGuideData r18 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a();
        com.yy.hiyo.wallet.base.service.guide.b r19 = new com.yy.hiyo.wallet.base.service.guide.b(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 0, null, 4, null);
    L31:
        r18.addNotify(r19);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Bf(r1);
        return;
    L33:
        if (r9 <= 10) goto L39;
        r1 = new ShowGiftPanelParam(LocationRequest.PRIORITY_LOW_POWER);
        Long[] r110 = new Long[1];
        Long r111 = r14.uid;
        if (r111 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue(r111, "info.uid ?: 0");
        r10 = r111.longValue();
    L38:
        r110[0] = Long.valueOf(r10);
        r1.setSelectedUid(r.r(r110));
        r18 = ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.c().U(com.yy.hiyo.wallet.base.k.class)).F6().a();
        r19 = new com.yy.hiyo.wallet.base.service.guide.b(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 0, null, 4, null);
        goto L31
    L39:
        Ef();
        return;
    L23:
        r9 = ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getDiamondAmount();
        goto L24
    L16:
        r8 = 0;
    L13:
        r7 = null;
        goto L14
    }

    private final void Kf(ReturnMsg r4, UserInfoKS r5) {
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).K6((int) r4.props_id.longValue(), new d(this, r4, r5));
    }

    private final void Lf(View r13, final ReturnMsg r14, final UserInfoKS r15) {
        if (Intrinsics.c(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getEnv().k2().f(), ef()) == true) goto L6;
        m.l("RoomNotifyPresenter", "showPopWindow return", new Object[0]);
        return;
    L6:
        Bf(r13, r14, r15);
        m.l("RoomNotifyPresenter", "showPopWindow", new Object[0]);
        RelativePos r0 = new RelativePos(0, 1);
        SpannableStringBuilder r1 = new SpannableStringBuilder("{{mg}}  {{txt}}  " + r14.body);
        Activity r3 = getChannel().getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "channel.context");
        BubbleRelativeLayout r4 = this.i;
        View r10 = null;
        if (r4 != null) goto L9;
        Intrinsics.x("bubbleView");
        r4 = null;
    L9:
        Resources r5 = r4.getResources();
        Intrinsics.checkNotNullExpressionValue(r5, "bubbleView.resources");
        com.yy.weight.utils.f r9 = new com.yy.weight.utils.f(r3, r5);
        String r6 = r15.avatar;
        Intrinsics.checkNotNullExpressionValue(r6, "user.avatar");
        YYTextView r7 = this.j;
        if (r7 != null) goto L12;
        Intrinsics.x("textView");
        YYTextView r8 = null;
    L13:
        r9.m("{{mg}}", r1, r6, r8, true);
        String r11 = r15.nick;
        Intrinsics.checkNotNullExpressionValue(r11, "user.nick");
        r9.r("{{txt}}", r11, "#ff9f00", r1);
        YYTextView r12 = this.j;
        if (r12 != null) goto L16;
        Intrinsics.x("textView");
        r12 = null;
    L16:
        r12.setText(r1);
        com.yy.weight.bubble.g r2 = this.h;
        if (r2 == null) goto L19;
        r2.s(r13, r0, 0, 0);
    L19:
        com.yy.weight.bubble.g r16 = this.h;
        if (r16 == null) goto L22;
        r16.setOnDismissListener(new com.yy.hiyo.tools.revenue.giftact.b(this));
    L22:
        com.yy.weight.bubble.g r17 = this.h;
        if (r17 == null) goto L25;
        r17.n(ef());
    L25:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "return_gift_guide_tips_show"));
        View r18 = this.k;
        if (r18 != null) goto L28;
        Intrinsics.x("contentView");
    L29:
        r10.setOnClickListener(new com.yy.hiyo.tools.revenue.giftact.c(this, r14, r15));
        return;
    L28:
        r10 = r18;
        goto L29
    L12:
        r8 = r7;
        goto L13
    }

    private static final void Mf(GiftActNotifyPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h = null;
    }

    private static final void Nf(GiftActNotifyPresenter r2, ReturnMsg r3, UserInfoKS r4, View r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$msg");
        Intrinsics.checkNotNullParameter(r4, "$user");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "return_gift_guide_tips_click"));
        r2.Kf(r3, r4);
        com.yy.weight.bubble.g r6 = r2.h;
        if (r6 == null) goto L6;
        r6.dismiss();
        return;
    }

    private final void Of(EggMsg r7, com.yy.base.callback.a<Boolean> r8) {
        StringBuilder r0 = new StringBuilder();
        r0.append("showSvga res_value ");
        String r1 = null;
        if (r7 == null) goto L7;
        Resource r2 = r7.res;
        if (r2 == null) goto L7;
        String r3 = r2.res_value;
    L8:
        r0.append(r3);
        m.l("RoomNotifyPresenter", r0.toString(), new Object[0]);
        if (r7 == null) goto L11;
        Resource r4 = r7.res;
    L12:
        if (r4 != null) goto L16;
        r8.onResponse(Boolean.TRUE);
        m.l("RoomNotifyPresenter", "showSvga return", new Object[0]);
        return;
    L16:
        if (((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).Yc() == false) goto L19;
        m.l("RoomNotifyPresenter", "in dress page now", new Object[0]);
        return;
    L19:
        this.q = r8;
        if (r7 == null) goto L24;
        Resource r5 = r7.res;
        if (r5 == null) goto L24;
        Integer r6 = r5.res_type;
    L25:
        int r9 = ResourceType.kResTypeSvga.getValue();
        if (r6 != null) goto L29;
    L41:
        int r10 = ResourceType.kResTypeMp4.getValue();
        if (r6 != null) goto L45;
    L47:
        r8.onResponse(Boolean.TRUE);
        return;
    L45:
        if (r6.intValue() != r10) goto L47;
        Pf(r7, r8);
        return;
    L29:
        if (r6.intValue() != r9) goto L41;
        if (yf().getParent() != null) goto L33;
        Af().addView(yf(), new ViewGroup.LayoutParams(-1, -1));
    L33:
        YYSvgaImageView r11 = yf();
        Resource r12 = r7.res;
        if (r12 == null) goto L36;
        String r13 = r12.res_value;
    L37:
        com.yy.framework.core.ui.svga.i.m(r11, r13, true);
        StringBuilder r14 = new StringBuilder();
        r14.append("showSvga load svga ");
        Resource r15 = r7.res;
        if (r15 == null) goto L40;
        r1 = r15.res_value;
    L40:
        r14.append(r1);
        m.l("RoomNotifyPresenter", r14.toString(), new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "egg_effect_show").p("prop_id", String.valueOf(r7.props_id)));
        return;
    L36:
        r13 = null;
    L24:
        r6 = null;
        goto L25
    L11:
        r4 = null;
    L7:
        r3 = null;
        goto L8
    }

    private final void Pf(EggMsg r6, com.yy.base.callback.a<Boolean> r7) {
        if (this.p == null) goto L7;
        m.d("RoomNotifyPresenter", "showVideo last play is not finish?", new Object[0]);
        AlphaVideoPlayer r8 = this.p;
        if (r8 == null) goto L7;
        r8.destroy();
    L7:
        this.p = new AlphaVideoPlayer(null, 1, null);
        if (zf().getParent() != null) goto L10;
        Af().addView(zf(), new ViewGroup.LayoutParams(-1, -1));
    L10:
        m.l("RoomNotifyPresenter", "showVideo load " + r6.res.res_value, new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "egg_effect_show").p("prop_id", String.valueOf(r6.props_id)));
        AlphaVideoPlayer r9 = this.p;
        if (r9 == null) goto L14;
        YYFrameLayout r0 = zf();
        String r10 = r6.res.res_value;
        Intrinsics.checkNotNullExpressionValue(r10, "playInfo.res.res_value");
        r9.G(r0, r10, false, new e(this));
        return;
    }

    public static /* synthetic */ void jf(View r0, GiftActNotifyPresenter r1) {
        Hf(r0, r1);
    }

    public static /* synthetic */ void kf(GiftActNotifyPresenter r0) {
        Mf(r0);
    }

    public static /* synthetic */ void lf(GiftActNotifyPresenter r0, ReturnMsg r1, UserInfoKS r2, View r3) {
        Nf(r0, r1, r2, r3);
    }

    public static final /* synthetic */ void mf(GiftActNotifyPresenter r0, EggMsg r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ Queue nf(GiftActNotifyPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.yy.base.callback.a pf(GiftActNotifyPresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ ViewGroup qf(GiftActNotifyPresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ void rf(GiftActNotifyPresenter r0) {
        r0.Cf();
    }

    public static final /* synthetic */ void sf(GiftActNotifyPresenter r0) {
        r0.Df();
    }

    public static final /* synthetic */ void tf(GiftActNotifyPresenter r0, GiftItemInfo r1, ReturnMsg r2, UserInfoKS r3) {
        r0.Jf(r1, r2, r3);
    }

    public static final /* synthetic */ void uf(GiftActNotifyPresenter r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void vf(GiftActNotifyPresenter r0, View r1, ReturnMsg r2, UserInfoKS r3) {
        r0.Lf(r1, r2, r3);
    }

    public static final /* synthetic */ void wf(GiftActNotifyPresenter r0, EggMsg r1, com.yy.base.callback.a r2) {
        r0.Of(r1, r2);
    }

    private final void xf(EggMsg r2) {
        this.l.offer(r2);
        Cf();
    }

    private final YYSvgaImageView yf() {
        return (YYSvgaImageView) this.s.getValue();
    }

    private final YYFrameLayout zf() {
        return (YYFrameLayout) this.r.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        com.yy.hiyo.proto.r.o().B(this.t);
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).kf(this);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.proto.r.o().S(this.t);
        this.l.clear();
        this.n = true;
        this.m = null;
        AlphaVideoPlayer r2 = this.p;
        if (r2 == null) goto L5;
        r2.destroy();
    L5:
        this.p = null;
        Gf(this, null, 1, null);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void onFinish() {
        m.l("RoomNotifyPresenter", "onFinish", new Object[0]);
        Cf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void v() {
    }
}
