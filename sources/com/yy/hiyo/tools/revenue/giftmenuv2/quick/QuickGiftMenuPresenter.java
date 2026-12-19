package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.i;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import com.yy.hiyo.festival.base.IFestivalModulePresenter;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.tools.revenue.report.ReportTrack;
import com.yy.hiyo.wallet.base.GiftChannel;
import com.yy.hiyo.wallet.base.k;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.celebration.EasyGift;
import net.ihago.room.srv.celebration.GetRoomEasyAtmosphereGiftRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class QuickGiftMenuPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.channel.cbase.context.e, com.yy.hiyo.tools.revenue.giftmenuv2.quick.a, com.yy.hiyo.wallet.base.revenue.gift.e.a, t {

    @NotNull
    public static final a s = null;
    private int h;
    private boolean i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;
    private boolean m;

    @Nullable
    private GiftProgressItemInfo n;
    private boolean o;

    @NotNull
    private b p;

    @NotNull
    private final j q;

    @NotNull
    private final j r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.push.pushhiido.a<Boolean> {
        final /* synthetic */ QuickGiftMenuPresenter a;

        b(QuickGiftMenuPresenter r1) {
            this.a = r1;
        }

        public void a(boolean r1) {
            QuickGiftMenuPresenter.lf(this.a).f();
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
            a(r1.booleanValue());
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;

        c(com.yy.appbase.callback.b<Boolean> r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.prop.bean.d r3) {
            this.a.O1(Boolean.TRUE, new Object[0]);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.prop.bean.d r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r3, @Nullable String r4) {
            this.a.W8(r3, r4, new Object[0]);
        }
    }

    public static final class d implements com.yy.appbase.callback.b<GetRoomEasyAtmosphereGiftRes> {
        final /* synthetic */ QuickGiftMenuPresenter a;

        d(QuickGiftMenuPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetRoomEasyAtmosphereGiftRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GetRoomEasyAtmosphereGiftRes r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            QuickGiftMenuPresenter r5 = this.a;
            if (r3 == null) goto L11;
            List<EasyGift> r6 = r3.gifts;
            if (r6 == null) goto L11;
            EasyGift r7 = (EasyGift) r.j0(r6);
            if (r7 == null) goto L11;
            Long r8 = r7.gift_id;
            if (r8 == null) goto L11;
            long r0 = r8.longValue();
        L12:
            QuickGiftMenuPresenter.tf(r5, (int) r0);
            QuickGiftMenuPresenter r9 = this.a;
            QuickGiftMenuPresenter.xf(r9, QuickGiftMenuPresenter.nf(r9));
            return;
        L11:
            r0 = 0;
            goto L12
        }
    }

    public static final class e implements l {
        final /* synthetic */ QuickGiftMenuPresenter a;
        final /* synthetic */ PackageGiftInfo b;

        e(QuickGiftMenuPresenter r1, PackageGiftInfo r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            QuickGiftMenuPresenter.vf(this.a, this.b);
        }
    }

    public static final class f implements l {
        final /* synthetic */ QuickGiftMenuPresenter a;

        f(QuickGiftMenuPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.bubble.l
        public void onDismiss() {
            QuickGiftMenuPresenter.uf(this.a, false);
            QuickGiftMenuPresenter.pf(this.a).D3();
        }
    }

    @SourceDebugExtension
    public static final class g implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ QuickGiftMenuPresenter a;
        final /* synthetic */ int b;

        g(QuickGiftMenuPresenter r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GiftItemInfo r5) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            k r0 = (k) ServiceManagerProxy.getService(k.class);
            if (r0 == null) goto L12;
            com.yy.hiyo.wallet.base.revenue.prop.e r1 = r0.qm(this.a.e());
            if (r1 == null) goto L12;
            com.yy.hiyo.wallet.base.revenue.gift.e r2 = r1.I();
            if (r2 == null) goto L12;
            PackageGiftInfo r3 = r2.e(this.b);
        L13:
            if (r5 == null) goto L17;
            if (r3 == null) goto L17;
            r3.setGiftItemInfo(r5);
        L17:
            if (r3 == null) goto L24;
            if (r5 == null) goto L24;
            QuickGiftMenuPresenter.sf(this.a, ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).dt().a(r5));
            ((RoomPropPresenter) this.a.getPresenter(RoomPropPresenter.class)).H0(QuickGiftMenuPresenter.mf(this.a));
            QuickGiftMenuPresenter.rf(this.a);
            QuickGiftMenuContainer r6 = QuickGiftMenuPresenter.pf(this.a);
            GiftProgressItemInfo r4 = QuickGiftMenuPresenter.kf(this.a);
            Intrinsics.e(r4);
            if (this.a.B() == 22) goto L22;
            boolean r7 = true;
        L23:
            r6.K3(r4, r3, r7);
            QuickGiftMenuPresenter.qf(this.a).start();
            return;
        L22:
            r7 = false;
        L24:
            QuickGiftMenuPresenter.jf(this.a);
            return;
        L12:
            r3 = null;
            goto L13
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r2, @Nullable String r3) {
            m.l("QuickGiftMenuPresenter", "updateData onFailed code " + r2, new Object[0]);
        }
    }

    static {
        s = new a(null);
    }

    public QuickGiftMenuPresenter() {
        this.j = kotlin.k.b(new QuickGiftMenuPresenter$quickGiftMenuContainer$2(this));
        this.k = kotlin.k.b(QuickGiftMenuPresenter$dataModel$2.INSTANCE);
        this.l = kotlin.k.b(new QuickGiftMenuPresenter$mBubbleQuickGiftGuideView$2(this));
        this.p = new b(this);
        this.q = kotlin.k.b(new QuickGiftMenuPresenter$mGiftBroadcastCallback$2(this));
        this.r = kotlin.k.b(new QuickGiftMenuPresenter$timeRunnable$2(this));
    }

    private final com.yy.hiyo.channel.cbase.tools.f Af() {
        return (com.yy.hiyo.channel.cbase.tools.f) this.q.getValue();
    }

    private final QuickGiftMenuContainer Bf() {
        return (QuickGiftMenuContainer) this.j.getValue();
    }

    private final i Cf() {
        return (i) this.r.getValue();
    }

    private final void Ff() {
        yf().c(e(), B(), new d(this));
    }

    private final void Gf() {
        if (this.n != null) goto L5;
        return;
    L5:
        com.yy.hiyo.wallet.base.e r0 = (com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class);
        GiftProgressItemInfo r1 = this.n;
        Intrinsics.e(r1);
        r0.VB(r1.getGiftItemInfo().getPropsId(), e(), 0, new QuickGiftMenuPresenter$reqGiftProgress$1(this));
    }

    private final boolean Hf(PackageGiftInfo r13) {
        if (B() == 22) goto L5;
    L14:
        return false;
    L5:
        if (this.o == true) goto L14;
        if (d1.g("key_quick_gift_guide", false) == true) goto L14;
        this.o = true;
        this.m = true;
        int[] r3 = Bf().getLocation();
        com.yy.hiyo.tools.revenue.giftmenuv2.guide.c r4 = zf();
        FacePoint r5 = new FacePoint();
        r5.setWidth(Bf().getProgressHeight());
        r5.setHeight(Bf().getProgressHeight());
        ((Point) r5).x = r3[0];
        ((Point) r5).y = (int) (((double) r3[1]) + (((double) Bf().getProgressHeight()) * 0.6d));
        RelativeLayout r6 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r6, "window.extLayer");
        BubbleStyle.ArrowDirection r7 = BubbleStyle.ArrowDirection.Up;
        e r8 = new e(this, r13);
        String r9 = x0.k(R.string.tips_quick_gift_bubble_guide1);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_quick_gift_bubble_guide1)");
        r4.g(r5, r6, r7, r8, r9, false, false);
        com.yy.hiyo.wallet.base.revenue.prop.e r10 = ((k) ServiceManagerProxy.getService(k.class)).qm(e());
        if (r10 == null) goto L12;
        r10.A(false, r13.getGiftItemInfo(), this.p);
    L12:
        Bf().L3(false);
        d1.u("key_quick_gift_guide", true);
        return true;
    }

    private final void If(PackageGiftInfo r11) {
        int[] r0 = Bf().getLocation();
        com.yy.hiyo.tools.revenue.giftmenuv2.guide.c r1 = zf();
        FacePoint r2 = new FacePoint();
        r2.setWidth(Bf().getProgressHeight());
        r2.setHeight(Bf().getProgressHeight());
        ((Point) r2).x = r0[0];
        ((Point) r2).y = (int) (((double) r0[1]) + (((double) Bf().getProgressHeight()) * 0.6d));
        RelativeLayout r3 = ef().getExtLayer();
        Intrinsics.checkNotNullExpressionValue(r3, "window.extLayer");
        BubbleStyle.ArrowDirection r4 = BubbleStyle.ArrowDirection.Up;
        f r5 = new f(this);
        String r6 = x0.k(R.string.tips_quick_gift_bubble_guide2);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_quick_gift_bubble_guide2)");
        r1.g(r2, r3, r4, r5, r6, false, false);
        com.yy.hiyo.wallet.base.revenue.prop.e r7 = ((k) ServiceManagerProxy.getService(k.class)).qm(e());
        if (r7 == null) goto L5;
        r7.A(true, r11.getGiftItemInfo(), this.p);
    L5:
        Bf().L3(true);
    }

    private final void Jf() {
        Cf().stop();
    }

    private final void Kf(int r4) {
        if (isDestroyed() == true) goto L10;
        if (r4 > 0) goto L6;
        return;
    L6:
        if (this.i == false) goto L12;
        ((k) ServiceManagerProxy.getService(k.class)).qM(GiftChannel.VOICE_ROOM_USED_CHANNEL.getChannel(), r4, new g(this, r4));
        return;
    L12:
        return;
    }

    private final void destroy() {
        this.i = false;
        z.i().t(com.yy.framework.core.e.p, this);
        Bf().onDestroy();
        Jf();
        if (isDestroyed() == true) goto L5;
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Z0(Af());
    L5:
        zf().f();
        k r0 = (k) ServiceManagerProxy.getService(k.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.wallet.base.revenue.prop.e r1 = r0.qm(e());
        if (r1 == null) goto L14;
        com.yy.hiyo.wallet.base.revenue.gift.e r2 = r1.I();
        if (r2 == null) goto L15;
        r2.b(this);
        return;
    L15:
        return;
    L14:
        return;
    }

    public static final /* synthetic */ void jf(QuickGiftMenuPresenter r0) {
        r0.destroy();
    }

    public static final /* synthetic */ GiftProgressItemInfo kf(QuickGiftMenuPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.giftmenuv2.guide.c lf(QuickGiftMenuPresenter r0) {
        return r0.zf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.tools.f mf(QuickGiftMenuPresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ int nf(QuickGiftMenuPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ QuickGiftMenuContainer pf(QuickGiftMenuPresenter r0) {
        return r0.Bf();
    }

    public static final /* synthetic */ i qf(QuickGiftMenuPresenter r0) {
        return r0.Cf();
    }

    public static final /* synthetic */ void rf(QuickGiftMenuPresenter r0) {
        r0.Gf();
    }

    public static final /* synthetic */ void sf(QuickGiftMenuPresenter r0, GiftProgressItemInfo r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void tf(QuickGiftMenuPresenter r0, int r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void uf(QuickGiftMenuPresenter r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void vf(QuickGiftMenuPresenter r0, PackageGiftInfo r1) {
        r0.If(r1);
    }

    public static final /* synthetic */ void wf(QuickGiftMenuPresenter r0) {
        r0.Jf();
    }

    public static final /* synthetic */ void xf(QuickGiftMenuPresenter r0, int r1) {
        r0.Kf(r1);
    }

    private final QuickGiftDataModel yf() {
        return (QuickGiftDataModel) this.k.getValue();
    }

    private final com.yy.hiyo.tools.revenue.giftmenuv2.guide.c zf() {
        return (com.yy.hiyo.tools.revenue.giftmenuv2.guide.c) this.l.getValue();
    }

    public final boolean Df() {
        return this.m;
    }

    public void Ef(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L13;
        z.i().p(com.yy.framework.core.e.p, this);
        k r4 = (k) ServiceManagerProxy.getService(k.class);
        if (r4 == null) goto L11;
        com.yy.hiyo.wallet.base.revenue.prop.e r5 = r4.qm(e());
        if (r5 == null) goto L11;
        com.yy.hiyo.wallet.base.revenue.gift.e r6 = r5.I();
        if (r6 == null) goto L11;
        r6.c(this);
    L11:
        Ff();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        Ef((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void Qd() {
        this.i = true;
        Kf(this.h);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.e.a
    public void be() {
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a == com.yy.framework.core.e.p) goto L5;
        return;
    L5:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L9;
        Gf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        destroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if ((r3 instanceof YYPlaceHolderView) == false) goto L8;
        YYPlaceHolderView r4 = (YYPlaceHolderView) r3;
        if (r4.f() == true) goto L8;
        r4.c(Bf());
    L8:
        if (B() != 22) goto L10;
        int r5 = ((IFestivalModulePresenter) getPresenter(IFestivalModulePresenter.class)).jf() - w0.d(50);
    L11:
        QuickGiftMenuContainer r0 = Bf();
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L16;
        ConstraintLayout.LayoutParams r2 = (ConstraintLayout.LayoutParams) r1;
        ((ViewGroup.MarginLayoutParams) r2).topMargin = r5;
        r0.setLayoutParams(r2);
        return;
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L10:
        r5 = 0;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.tools.revenue.giftmenuv2.quick.a
    public void v6(@NotNull PackageGiftInfo r19, @NotNull com.yy.appbase.callback.b<Boolean> r20) {
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r20, "callback");
        ReportTrack r2 = ReportTrack.a;
        GiftItemInfo r4 = r19.getGiftItemInfo();
        Object r5 = null;
        if (r4 == null) goto L5;
        Integer r6 = Integer.valueOf(r4.getPropsId());
    L6:
        r2.g(String.valueOf(r6), e(), B());
        int r3 = R.string.tips_quick_gift_send_error;
        if (B() != 22) goto L12;
        r3 = R.string.tips_fes_quick_gift_send_error;
        m1 r7 = getChannel().T2().g6().getSeatByIndex(9);
        if (r7 == null) goto L11;
        long r8 = r7.b;
    L40:
        if (r8 > 0) goto L44;
        ToastUtils.n(((ChannelPageContext) getMvpContext()).getContext(), x0.k(r3));
        r20.W8(-1, "no user", new Object[0]);
        return;
    L44:
        if (Hf(r19) == false) goto L46;
    L56:
        r20.W8(-2, "showing guide", new Object[0]);
        return;
    L46:
        if (this.m == true) goto L56;
        g0 r9 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r9 == null) goto L63;
        UserInfoKS r10 = r9.u3(r8);
        if (r10 == null) goto L64;
        ArrayList r11 = new ArrayList();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r12 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r12.n(r10);
        r11.add(r12);
        if (isDestroyed() == true) goto L65;
        IRevenueToolsModulePresenter r13 = (IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class);
        com.yy.hiyo.wallet.base.revenue.prop.bean.e r14 = new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r11, r19.getGiftItemInfo(), 30, 1);
        r14.p(new c(r20));
        r13.Df(r14);
        return;
    L65:
        return;
    L64:
        return;
    L63:
        return;
    L11:
        r8 = 0;
        goto L40
    L12:
        m1 r15 = getChannel().T2().g6().getSeatByIndex(1);
        if (r15 == null) goto L15;
        long r16 = r15.b;
    L17:
        if (r16 > 0) goto L38;
        com.yy.hiyo.channel.base.service.y r17 = getChannel().x();
        if (r17 == null) goto L25;
        ChannelDetailInfo r18 = r17.a1();
        if (r18 == null) goto L25;
        ChannelInfo r21 = r18.baseInfo;
        if (r21 == null) goto L25;
        long r110 = r21.ownerUid;
    L26:
        Iterator<T> r22 = getChannel().T2().d6().iterator();
    L28:
        if (r22.hasNext() == false) goto L35;
        Object r23 = r22.next();
        if (((Number) r23).longValue() != r110) goto L32;
        boolean r111 = true;
    L33:
        if (r111 == false) goto L28;
        r5 = r23;
        goto L35
    L32:
        r111 = false;
    L35:
        Long r24 = (Long) r5;
        if (r24 == null) goto L38;
        r24.longValue();
        r8 = r110;
    L25:
        r110 = 0;
    L38:
        r8 = r16;
        goto L40
    L15:
        r16 = 0;
        goto L17
    L5:
        r6 = null;
        goto L6
    }
}
