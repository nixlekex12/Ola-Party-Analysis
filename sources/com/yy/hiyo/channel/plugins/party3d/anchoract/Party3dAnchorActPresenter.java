package com.yy.hiyo.channel.plugins.party3d.anchoract;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.base.service.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.anchoract.ui.Party3DAnchorTaskEntranceView;
import com.yy.hiyo.proto.callback.f;
import com.yy.weight.YYPlaceHolderView;
import commodity.CommodityType;
import java.util.ArrayList;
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
import net.ihago.money.api.busitask.BoxRewardNotify;
import net.ihago.money.api.busitask.EntryInfo;
import net.ihago.money.api.busitask.GetRoomTaskRes;
import net.ihago.money.api.busitask.RocketInfo;
import net.ihago.money.api.busitask.TaskInfo;
import net.ihago.money.api.busitask.TaskNotify;
import net.ihago.money.api.busitask.Uri;
import net.ihago.money.api.reward.Reward;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class Party3dAnchorActPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.wallet.base.revenue.gift.event.a, e, com.yy.base.callback.a<CommodityItem> {

    @NotNull
    public static final a v = null;

    @NotNull
    private final Queue<BoxRewardNotify> h;

    @Nullable
    private ViewGroup i;
    private boolean j;
    private boolean k;

    @Nullable
    private com.yy.base.callback.a<Boolean> l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;

    @Nullable
    private RocketInfo n;

    @Nullable
    private TaskInfo o;
    private long p;
    private final long q;

    @NotNull
    private final j r;

    @NotNull
    private final j s;

    @NotNull
    private final Runnable t;

    @NotNull
    private c u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends v {
        final /* synthetic */ Party3dAnchorActPresenter c;

        b(Party3dAnchorActPresenter r1) {
            this.c = r1;
            super(0);
        }

        public static /* synthetic */ void c(Function0 r0, Party3dAnchorActPresenter r1, Boolean r2) {
            d(r0, r1, r2);
        }

        private static final void d(Function0 r2, Party3dAnchorActPresenter r3, Boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "$next");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            r2.invoke();
            m.l("Party3dAnchorActPresenter", "showEffect callback, next", new Object[0]);
            Party3dAnchorActPresenter.vf(r3, false);
            Party3dAnchorActPresenter.rf(r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v
        public void b(@NotNull final Function0<Unit> r4) {
            Intrinsics.checkNotNullParameter(r4, "next");
            BoxRewardNotify r0 = (BoxRewardNotify) Party3dAnchorActPresenter.pf(this.c).poll();
            final Party3dAnchorActPresenter r1 = this.c;
            Party3dAnchorActPresenter.sf(r1, r0, new com.yy.hiyo.channel.plugins.party3d.anchoract.c(r4, r1));
        }
    }

    public static final class c implements f<TaskNotify> {
        final /* synthetic */ Party3dAnchorActPresenter a;

        c(Party3dAnchorActPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull TaskNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("Party3dAnchorActPresenter", "onNotify uri " + r4.uri, new Object[0]);
            Integer r0 = r4.uri;
            int r1 = Uri.URI_BOX_REWARD.getValue();
            if (r0 != null) goto L6;
        L12:
            int r2 = Uri.URI_PROGRESS_CHANGE.getValue();
            if (r0 != null) goto L16;
            return;
        L16:
            if (r0.intValue() != r2) goto L22;
            Party3dAnchorActPresenter.uf(this.a, SystemClock.elapsedRealtime());
            Party3dAnchorActPresenter r3 = this.a;
            EntryInfo r5 = r4.progress.info;
            Party3dAnchorActPresenter.xf(r3, r5.rocket_info, r5.task_info);
            return;
        L22:
            return;
        L6:
            if (r0.intValue() != r1) goto L12;
            BoxRewardNotify r6 = r4.box_reward;
            if (r6 == null) goto L19;
            Party3dAnchorActPresenter r7 = this.a;
            if (r7.getChannel().M2().J1().a().getShowFootballUI() == true) goto L20;
            Party3dAnchorActPresenter.lf(r7, r6);
            return;
        L20:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.busitask";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((TaskNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class d implements com.yy.appbase.push.pushhiido.a<GetRoomTaskRes> {
        final /* synthetic */ Party3dAnchorActPresenter a;

        d(Party3dAnchorActPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable GetRoomTaskRes r4) {
            Party3dAnchorActPresenter.uf(this.a, SystemClock.elapsedRealtime());
            Party3dAnchorActPresenter r0 = this.a;
            TaskInfo r1 = null;
            if (r4 == null) goto L5;
            RocketInfo r2 = r4.rocket_info;
        L6:
            if (r4 == null) goto L8;
            r1 = r4.task_info;
        L8:
            Party3dAnchorActPresenter.xf(r0, r2, r1);
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(GetRoomTaskRes r1) {
            a(r1);
        }
    }

    static {
        v = new a(null);
    }

    public Party3dAnchorActPresenter() {
        this.h = new LinkedList();
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.q = 15000;
        this.r = k.b(new Party3dAnchorActPresenter$boxRewardView$2(this));
        this.s = k.b(new Party3dAnchorActPresenter$anchorTaskView$2(this));
        this.t = new com.yy.hiyo.channel.plugins.party3d.anchoract.a(this);
        this.u = new c(this);
    }

    private final com.yy.hiyo.channel.plugins.party3d.anchoract.ui.d Af() {
        return (com.yy.hiyo.channel.plugins.party3d.anchoract.ui.d) this.r.getValue();
    }

    private final ViewGroup Cf() {
        if (this.i != null) goto L5;
        this.i = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        ef().getBaseLayer().addView(this.i, r0);
    L5:
        ViewGroup r1 = this.i;
        Intrinsics.e(r1);
        return r1;
    }

    private static final void Df(Party3dAnchorActPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ef();
    }

    private final void Ef() {
        if (this.j == false) goto L5;
    L31:
        m.d("Party3dAnchorActPresenter", "next isDestroy %s, cid %s", new Object[]{Boolean.valueOf(this.j), l.l()});
        return;
    L5:
        if (r.e(l.l()) == true) goto L31;
        if (getChannel().M2().a().getLoadGameCompleted() == true) goto L12;
        m.l("Party3dAnchorActPresenter", "next return  game unloadcompleted", new Object[0]);
        this.m.d(getChannel().M2().a());
        return;
    L12:
        if (this.h.isEmpty() == false) goto L14;
    L29:
        m.l("Party3dAnchorActPresenter", "next mEffectQueue isEmpty or playing " + this.k, new Object[0]);
        return;
    L14:
        if (this.k == true) goto L29;
        if (zf().getIsPresenterVisible() == false) goto L29;
        if (this.h.peek() != null) goto L21;
    L27:
        Ef();
        return;
    L21:
        if (r.e(l.l()) == true) goto L27;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(l.l());
        if (r0 != null) goto L26;
        Ef();
        return;
    L26:
        this.k = true;
        r0.U2().b(new b(this));
    }

    private final void Ff(final BoxRewardNotify r5, final com.yy.base.callback.a<Boolean> r6) {
        m.l("Party3dAnchorActPresenter", "showEffect res_value " + r5, new Object[0]);
        if (r5 != null) goto L6;
        r6.onResponse(Boolean.TRUE);
        m.l("Party3dAnchorActPresenter", "showEffect return", new Object[0]);
        return;
    L6:
        this.l = r6;
        Gf(r5, new Party3dAnchorActPresenter$notifyGameBoxAnim$1(this, r6, r5));
    }

    private final void Gf(BoxRewardNotify r7, final Function1<? super List<CommodityItem>, Unit> r8) {
        com.duowan.hiyo.virtualmall.resource.b r0 = (com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class);
        List<Reward> r9 = r7.reward;
        Intrinsics.checkNotNullExpressionValue(r9, "info.reward");
        final ArrayList r1 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L6;
        Reward r2 = (Reward) r10.next();
        r1.add(new com.duowan.hiyo.virtualmall.resource.a(r2.reward_id.intValue(), r2.getReward_typeValue()));
        goto L4
    L6:
        r0.GM(r1, false, new Party3dAnchorActPresenter$obtainCommodityInfo$1(r8, r1), new Party3dAnchorActPresenter$obtainCommodityInfo$2(r1, r8));
    }

    private final void If() {
        if (Af().getParent() != null) goto L5;
        Cf().addView(Af(), new ViewGroup.LayoutParams(-1, -1));
        Af().H3();
    L5:
        Af().C3();
    }

    private final void Jf(View r2) {
        if (this.j == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        Cf().removeAllViews();
        return;
    L7:
        Cf().removeView(r2);
    }

    static /* synthetic */ void Kf(Party3dAnchorActPresenter r0, View r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.Jf(r1);
    }

    private final void Lf() {
        if (Af().getParent() != null) goto L5;
        Cf().addView(Af(), new ViewGroup.LayoutParams(-1, -1));
    L5:
        Af().H3();
    }

    private static final void Mf(Party3dAnchorActPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        m.l("Party3dAnchorActPresenter", "timeOutRunnable  realShowRewardDialog", new Object[0]);
        ((anchoract.a) ServiceManagerProxy.getService(anchoract.a.class)).aq(null);
        r3.If();
    }

    private final void Nf(RocketInfo r4, TaskInfo r5) {
        this.n = r4;
        this.o = r5;
        zf().C3(r4, r5, this.p);
    }

    public static /* synthetic */ void jf(Party3dAnchorActPresenter r0) {
        Mf(r0);
    }

    public static /* synthetic */ void kf(Party3dAnchorActPresenter r0) {
        Df(r0);
    }

    public static final /* synthetic */ void lf(Party3dAnchorActPresenter r0, BoxRewardNotify r1) {
        r0.yf(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.party3d.anchoract.ui.d mf(Party3dAnchorActPresenter r0) {
        return r0.Af();
    }

    public static final /* synthetic */ long nf(Party3dAnchorActPresenter r2) {
        return r2.q;
    }

    public static final /* synthetic */ Queue pf(Party3dAnchorActPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ Runnable qf(Party3dAnchorActPresenter r0) {
        return r0.t;
    }

    public static final /* synthetic */ void rf(Party3dAnchorActPresenter r0) {
        r0.Ef();
    }

    public static final /* synthetic */ void sf(Party3dAnchorActPresenter r0, BoxRewardNotify r1, com.yy.base.callback.a r2) {
        r0.Ff(r1, r2);
    }

    public static final /* synthetic */ void tf(Party3dAnchorActPresenter r0) {
        r0.If();
    }

    public static final /* synthetic */ void uf(Party3dAnchorActPresenter r0, long r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void vf(Party3dAnchorActPresenter r0, boolean r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void wf(Party3dAnchorActPresenter r0) {
        r0.Lf();
    }

    public static final /* synthetic */ void xf(Party3dAnchorActPresenter r0, RocketInfo r1, TaskInfo r2) {
        r0.Nf(r1, r2);
    }

    private final void yf(BoxRewardNotify r2) {
        this.h.offer(r2);
        Ef();
    }

    private final Party3DAnchorTaskEntranceView zf() {
        return (Party3DAnchorTaskEntranceView) this.s.getValue();
    }

    public final int Bf() {
        TaskInfo r0 = this.o;
        if (r0 == null) goto L5;
        Integer r1 = r0.cur_lv;
    L6:
        if (r1 != null) goto L9;
        return -1;
    L9:
        return r1.intValue();
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        TaskInfo r5 = this.o;
        if (r5 == null) goto L5;
        Nf(this.n, r5);
    L5:
        if (r4 == true) goto L8;
        ((anchoract.a) ServiceManagerProxy.getService(anchoract.a.class)).p0();
        ((anchoract.a) ServiceManagerProxy.getService(anchoract.a.class)).Uo(new d(this));
        com.yy.hiyo.proto.r.o().B(this.u);
        return;
    }

    public void Hf(@Nullable CommodityItem r13) {
        Kf(this, null, 1, null);
        com.yy.base.callback.a<Boolean> r1 = this.l;
        if (r1 == null) goto L5;
        r1.onResponse(Boolean.TRUE);
    L5:
        if (r13 != null) goto L7;
    L30:
        m.l("Party3dAnchorActPresenter", "onResponse return", new Object[0]);
        return;
    L7:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeEmpty.getValue()) goto L30;
        if (r13.getIdKey().a() != CommodityType.CommodityTypeProp.getValue()) goto L12;
    L25:
        com.yy.hiyo.wallet.base.revenue.gift.param.c r6 = ((BottomPresenter) getPresenter(BottomPresenter.class)).og();
        if (r6 == null) goto L34;
        FragmentActivity r5 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.context");
        com.yy.hiyo.wallet.base.weight.a r0 = new com.yy.hiyo.wallet.base.weight.a(r5, r6, Cf(), r13.getIcon(), false, 16, null);
    L28:
        r0.mc();
        return;
    L34:
        return;
    L12:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeCrystal.getValue()) goto L25;
        if (r13.getIdKey().a() != CommodityType.CommodityTypePersonalDecorate.getValue()) goto L17;
    L22:
        com.yy.hiyo.wallet.base.revenue.gift.param.c r7 = ((BottomPresenter) getPresenter(BottomPresenter.class)).hg();
        if (r7 == null) goto L33;
        FragmentActivity r8 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "mvpContext.context");
        r0 = new com.yy.hiyo.wallet.base.weight.a(r8, r7, Cf(), r13.getIcon(), false, 16, null);
        goto L28
    L33:
        return;
    L17:
        if (r13.getIdKey().a() == CommodityType.CommodityTypeSceneDecorate.getValue()) goto L22;
        if (r13.getIdKey().a() == CommodityType.CommodityTypeMount.getValue()) goto L22;
        if (r13.getIdKey().a() == CommodityType.CommodityTypeMakeUp.getValue()) goto L22;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void handleLoadCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L6;
        u.X(new com.yy.hiyo.channel.plugins.party3d.anchoract.b(this), 1000);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        Kf(this, null, 1, null);
        u.Z(this.t);
        this.k = false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((anchoract.a) ServiceManagerProxy.getService(anchoract.a.class)).fe();
        u.Z(this.t);
        com.yy.hiyo.proto.r.o().S(this.u);
        this.h.clear();
        this.m.a();
        Kf(this, null, 1, null);
        this.j = true;
        this.i = null;
        this.n = null;
        this.o = null;
        this.k = false;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void onFinish() {
        m.l("Party3dAnchorActPresenter", "onFinish", new Object[0]);
        Ef();
    }

    @Override // com.yy.base.callback.a
    public /* bridge */ /* synthetic */ void onResponse(CommodityItem r1) {
        Hf(r1);
    }

    public final void setVisible(boolean r4) {
        if (getChannel().M2().J1().a().getShowFootballUI() == false) goto L6;
        if (r4 == false) goto L6;
        return;
    L6:
        m.l("Party3dAnchorActPresenter", "setVisible " + r4, new Object[0]);
        zf().setIsVisible(r4);
        if (r4 == false) goto L10;
        Ef();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        ((YYPlaceHolderView) r2).c(zf());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.a
    public void v() {
    }
}
