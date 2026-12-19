package com.yy.hiyo.channel.plugins.party3d.ad;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.wallet.base.revenue.ad.Motion3dExpandData;
import com.yy.hiyo.wallet.base.revenue.ad.Seat3dExpandData;
import commodity.CommodityType;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.ad3d.Ad3DMsg;
import net.ihago.money.api.ad3d.Ad3DUri;
import net.ihago.money.api.ad3d.MotionAdDone;
import net.ihago.money.api.ad3d.PropsAdDone;
import net.ihago.money.api.ad3d.SeatAdDone;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AdRevenuePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.base.callback.a<CommodityItem> {

    @NotNull
    public static final a q = null;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private com.yy.base.callback.a<Boolean> j;
    private boolean k;
    private boolean l;

    @NotNull
    private final Queue<PropsAdDone> m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    @Nullable
    private ViewGroup o;

    @NotNull
    private final c p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends v {
        final /* synthetic */ AdRevenuePresenter c;

        b(AdRevenuePresenter r1) {
            this.c = r1;
            super(0);
        }

        public static /* synthetic */ void c(Function0 r0, AdRevenuePresenter r1, Boolean r2) {
            d(r0, r1, r2);
        }

        private static final void d(Function0 r3, AdRevenuePresenter r4, Boolean r5) {
            Intrinsics.checkNotNullParameter(r3, "$next");
            Intrinsics.checkNotNullParameter(r4, "this$0");
            r3.invoke();
            m.l("AdRevenuePresenter", "showEffect callback, next", new Object[0]);
            AdRevenuePresenter.pf(r4, false);
            r3.invoke();
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "next");
            PropsAdDone r0 = (PropsAdDone) AdRevenuePresenter.kf(this.c).poll();
            final AdRevenuePresenter r1 = this.c;
            AdRevenuePresenter.mf(r1, r0, new d(r4, r1));
        }
    }

    public static final class c implements com.yy.hiyo.proto.callback.f<Ad3DMsg> {
        final /* synthetic */ AdRevenuePresenter a;

        c(AdRevenuePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull Ad3DMsg r13) {
            Intrinsics.checkNotNullParameter(r13, "notify");
            m.l("AdRevenuePresenter", "onNotify uri " + r13.uri, new Object[0]);
            Integer r0 = r13.uri;
            int r2 = Ad3DUri.kUriPropsAdDone.getValue();
            if (r0 != null) goto L6;
        L8:
            int r3 = Ad3DUri.kUriSeatAdDone.getValue();
            Integer r5 = null;
            if (r0 != null) goto L12;
        L35:
            int r4 = Ad3DUri.kUriMotionAdDone.getValue();
            if (r0 != null) goto L39;
            return;
        L39:
            if (r0.intValue() != r4) goto L72;
            com.yy.hiyo.wallet.base.revenue.ad.c.a.a(AdRevenuePresenter.lf(this.a), this.a.e(), null, 2, null);
            MotionAdDone r14 = r13.motion_ad_done;
            if (r14 == null) goto L61;
            AdRevenuePresenter r1 = this.a;
            Iterator<T> r6 = AdRevenuePresenter.lf(r1).getData().getMotions().iterator();
        L44:
            if (r6.hasNext() == false) goto L52;
            Object r7 = r6.next();
            Integer r8 = ((Motion3dExpandData) r7).getReward().reward_id;
            Reward r9 = r14.reward;
            if (r9 == null) goto L48;
            Integer r10 = r9.reward_id;
        L50:
            if (Intrinsics.c(r8, r10) == false) goto L44;
        L53:
            Motion3dExpandData r11 = (Motion3dExpandData) r7;
            if (r11 == null) goto L56;
            Long r12 = r14.count_down;
            Intrinsics.checkNotNullExpressionValue(r12, "motion.count_down");
            r11.setCountTimeSecond(r12.longValue());
        L57:
            h r15 = h.a;
            Reward r16 = r14.reward;
            if (r16 == null) goto L60;
            r5 = r16.reward_id;
        L60:
            r15.b(String.valueOf(r5), r1.e());
            goto L61
        L56:
            m.l("AdRevenuePresenter", "motion_ad_done is null, refresh reward_id =" + r14.reward.reward_id, new Object[0]);
            com.yy.hiyo.wallet.base.revenue.ad.c.a.a(AdRevenuePresenter.lf(r1), r1.e(), null, 2, null);
            goto L57
        L48:
            r10 = null;
            goto L50
        L52:
            r7 = null;
        L61:
            String r17 = x0.k(R.string.ad_reward_motion_get);
            String r18 = "getString(R.string.ad_reward_motion_get)";
        L34:
            Intrinsics.checkNotNullExpressionValue(r17, r18);
            tv.athena.util.toast.b.e(r17);
            return;
        L72:
            return;
        L12:
            if (r0.intValue() != r3) goto L35;
            SeatAdDone r19 = r13.seat_ad_done;
            if (r19 == null) goto L33;
            AdRevenuePresenter r20 = this.a;
            Iterator<T> r21 = AdRevenuePresenter.lf(r20).getData().getSeats().iterator();
        L17:
            if (r21.hasNext() == false) goto L27;
            Object r22 = r21.next();
            long r23 = ((Seat3dExpandData) r22).getSeatId();
            Long r24 = r19.seat_id;
            if (r24 != null) goto L22;
        L24:
            boolean r25 = false;
        L25:
            if (r25 == false) goto L17;
        L28:
            Seat3dExpandData r26 = (Seat3dExpandData) r22;
            if (r26 == null) goto L31;
            r26.setStatus((int) r19.status.longValue());
        L32:
            h.a.e(String.valueOf(r19.seat_id), r20.e());
            goto L33
        L31:
            m.l("AdRevenuePresenter", "seat3dExpandData is null, refresh seat_id =" + r19.seat_id + ", status =" + r19.status, new Object[0]);
            com.yy.hiyo.wallet.base.revenue.ad.c.a.b(AdRevenuePresenter.lf(r20), r20.e(), null, 2, null);
            goto L32
        L22:
            if (r23 != r24.longValue()) goto L24;
            r25 = true;
            goto L25
        L27:
            r22 = null;
        L33:
            r17 = x0.k(R.string.ad_reward_seat_get);
            r18 = "getString(R.string.ad_reward_seat_get)";
            goto L34
        L6:
            if (r0.intValue() != r2) goto L8;
            AdRevenuePresenter r27 = this.a;
            PropsAdDone r110 = r13.props_ad_done;
            Intrinsics.checkNotNullExpressionValue(r110, "notify.props_ad_done");
            AdRevenuePresenter.jf(r27, r110);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.ad3d";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((Ad3DMsg) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        q = new a(null);
    }

    public AdRevenuePresenter() {
        this.h = k.b(AdRevenuePresenter$service$2.INSTANCE);
        this.i = k.b(new AdRevenuePresenter$adRewardView$2(this));
        this.m = new LinkedList();
        this.n = new com.yy.base.event.kvo.helper.a(this);
        this.p = new c(this);
    }

    private final void Af(View r2) {
        if (this.k == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        tf().removeAllViews();
        return;
    L7:
        tf().removeView(r2);
    }

    static /* synthetic */ void Bf(AdRevenuePresenter r0, View r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.Af(r1);
    }

    public static final /* synthetic */ void jf(AdRevenuePresenter r0, PropsAdDone r1) {
        r0.qf(r1);
    }

    public static final /* synthetic */ Queue kf(AdRevenuePresenter r0) {
        return r0.m;
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.base.revenue.ad.c lf(AdRevenuePresenter r0) {
        return r0.sf();
    }

    public static final /* synthetic */ void mf(AdRevenuePresenter r0, PropsAdDone r1, com.yy.base.callback.a r2) {
        r0.vf(r1, r2);
    }

    public static final /* synthetic */ void nf(AdRevenuePresenter r0, CommodityItem r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ void pf(AdRevenuePresenter r0, boolean r1) {
        r0.l = r1;
    }

    private final void qf(PropsAdDone r2) {
        this.m.offer(r2);
        uf();
    }

    private final g rf() {
        return (g) this.i.getValue();
    }

    private final com.yy.hiyo.wallet.base.revenue.ad.c sf() {
        return (com.yy.hiyo.wallet.base.revenue.ad.c) this.h.getValue();
    }

    private final ViewGroup tf() {
        if (this.o != null) goto L5;
        this.o = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        ef().getBaseLayer().addView(this.o, r0);
    L5:
        ViewGroup r1 = this.o;
        Intrinsics.e(r1);
        return r1;
    }

    private final void uf() {
        if (this.k == false) goto L5;
    L29:
        m.d("AdRevenuePresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.k), l.l()});
        return;
    L5:
        if (r.e(l.l()) == true) goto L29;
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L12;
        m.l("Party3dAnchorActPresenter", "next return  game unloadcompleted", new Object[0]);
        this.n.d(getChannel().M2().a());
        return;
    L12:
        if (this.m.isEmpty() == false) goto L14;
    L27:
        m.l("Party3dAnchorActPresenter", "next mEffectQueue isEmpty or playing " + this.l, new Object[0]);
        return;
    L14:
        if (this.l == true) goto L27;
        if (this.m.peek() != null) goto L19;
    L25:
        uf();
        return;
    L19:
        if (r.e(l.l()) == true) goto L25;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(l.l());
        if (r0 != null) goto L24;
        uf();
        return;
    L24:
        this.l = true;
        r0.U2().b(new b(this));
    }

    private final void vf(PropsAdDone r5, final com.yy.base.callback.a<Boolean> r6) {
        m.l("AdRevenuePresenter", "showEffect res_value " + r5, new Object[0]);
        if (r5 != null) goto L6;
        r6.onResponse(Boolean.TRUE);
        m.l("AdRevenuePresenter", "showEffect return", new Object[0]);
        return;
    L6:
        this.j = r6;
        wf(r5, new AdRevenuePresenter$notifyGameBoxAnim$1(this, r6));
    }

    private final void wf(PropsAdDone r5, final Function1<? super List<CommodityItem>, Unit> r6) {
        com.duowan.hiyo.virtualmall.resource.b r0 = (com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class);
        final com.duowan.hiyo.virtualmall.resource.a r1 = new com.duowan.hiyo.virtualmall.resource.a(r5.reward.reward_id.intValue(), r5.reward.getReward_typeValue());
        r0.GM(kotlin.collections.r.e(r1), false, new AdRevenuePresenter$obtainCommodityInfo$1(r6, r1), new AdRevenuePresenter$obtainCommodityInfo$2(r1, r6));
    }

    private final void yf(CommodityItem r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (rf().getParent() != null) goto L7;
        tf().addView(rf(), new ViewGroup.LayoutParams(-1, -1));
    L7:
        rf().setData(r5);
        h.a.d(String.valueOf(r5.getIdKey().b()), e());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        com.yy.hiyo.wallet.base.revenue.ad.c r5 = sf();
        String r6 = e();
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
        r5.r9(r6, r0);
        zf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        sf().destroy();
        com.yy.hiyo.proto.r.o().S(this.p);
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(CommodityItem r1) {
        xf(r1);
    }

    public void xf(@Nullable CommodityItem r13) {
        h r1 = h.a;
        if (r13 == null) goto L7;
        com.duowan.hiyo.virtualmall.resource.a r3 = r13.getIdKey();
        if (r3 == null) goto L7;
        Long r4 = Long.valueOf(r3.b());
    L8:
        r1.c(String.valueOf(r4), e());
        Bf(this, null, 1, null);
        com.yy.base.callback.a<Boolean> r2 = this.j;
        if (r2 == null) goto L11;
        r2.onResponse(Boolean.TRUE);
    L11:
        if (r13 != null) goto L13;
    L36:
        m.l("AdRevenuePresenter", "onResponse return", new Object[0]);
        return;
    L13:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeEmpty.getValue()) goto L36;
        if (r13.getIdKey().a() != CommodityType.CommodityTypeProp.getValue()) goto L18;
    L31:
        com.yy.hiyo.wallet.base.revenue.gift.param.c r6 = ((BottomPresenter) getPresenter(BottomPresenter.class)).og();
        if (r6 == null) goto L40;
        FragmentActivity r5 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.context");
        com.yy.hiyo.wallet.base.weight.a r0 = new com.yy.hiyo.wallet.base.weight.a(r5, r6, tf(), r13.getIcon(), false, 16, null);
    L34:
        r0.mc();
        return;
    L40:
        return;
    L18:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeCrystal.getValue()) goto L31;
        if (r13.getIdKey().a() != CommodityType.CommodityTypePersonalDecorate.getValue()) goto L23;
    L28:
        com.yy.hiyo.wallet.base.revenue.gift.param.c r7 = ((BottomPresenter) getPresenter(BottomPresenter.class)).hg();
        if (r7 == null) goto L39;
        FragmentActivity r8 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "mvpContext.context");
        r0 = new com.yy.hiyo.wallet.base.weight.a(r8, r7, tf(), r13.getIcon(), false, 16, null);
        goto L34
    L39:
        return;
    L23:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeSceneDecorate.getValue()) goto L28;
        if (r13.getIdKey().a() == CommodityType.CommodityTypeMount.getValue()) goto L28;
        if (r13.getIdKey().a() == CommodityType.CommodityTypeMakeUp.getValue()) goto L28;
        return;
    L7:
        r4 = null;
        goto L8
    }

    public final void zf() {
        com.yy.hiyo.proto.r.o().B(this.p);
    }
}
