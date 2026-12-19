package com.yy.hiyo.channel.plugins.general.seat.voiceseat;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.g2;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.base.service.p1;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.hiyo.channel.plugins.general.bottombar.BasicBottomPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelGroupVoiceSeatViewWrapper extends com.yy.hiyo.channel.plugins.general.seat.c implements com.yy.hiyo.channel.component.seat.b {

    @NotNull
    public static final a x = null;
    private static final int y = 0;

    @NotNull
    private final com.yy.hiyo.channel.component.seat.k.a d;

    @Nullable
    private View f;

    @Nullable
    private CustomRecyclerView g;

    @Nullable
    private me.drakeet.multitype.f h;

    @Nullable
    private YYTextView i;

    @Nullable
    private RecycleImageView j;

    @Nullable
    private CommonStatusLayout k;

    @Nullable
    private SmartRefreshLayout l;

    @Nullable
    private YYView m;

    @Nullable
    private YYView n;

    @Nullable
    private YYTextView o;

    @Nullable
    private YYRecyclerView p;

    @Nullable
    private me.drakeet.multitype.f q;

    @NotNull
    private final List<g2> r;

    @Nullable
    private YYConstraintLayout s;

    @Nullable
    private com.yy.hiyo.highlight.a t;

    @NotNull
    private final List<com.yy.hiyo.highlight.parameter.b> u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        private int a;
        private int b;

        b(Context r2, ChannelGroupVoiceSeatViewWrapper r3) {
            this.a = w0.d(4.0f);
            this.b = (w0.j(r2) - (ChannelGroupVoiceSeatViewWrapper.s() * 4)) / 10;
            CustomRecyclerView r4 = ChannelGroupVoiceSeatViewWrapper.u(r3);
            if (r4 == null) goto L6;
            int r5 = this.b;
            r4.setPadding(r5, 0, r5, 0);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.top = this.a;
            int r6 = this.b;
            r2.left = r6;
            r2.right = r6;
            r2.bottom = 0;
        }
    }

    public static final class c extends RecyclerView.l {
        private int a;
        private int b;

        c(Context r2, ChannelGroupVoiceSeatViewWrapper r3) {
            this.a = w0.d(4.0f);
            this.b = (w0.j(r2) - (ChannelGroupVoiceSeatViewWrapper.s() * 4)) / 10;
            YYRecyclerView r4 = ChannelGroupVoiceSeatViewWrapper.v(r3);
            if (r4 == null) goto L6;
            int r5 = this.b;
            r4.setPadding(r5, 0, r5, 0);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.top = this.a;
            int r6 = this.b;
            r2.left = r6;
            r2.right = r6;
            r2.bottom = 0;
        }
    }

    public static final class d extends GridLayoutManager.b {
        final /* synthetic */ int a;

        d(int r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            int r0 = this.a;
            if (r0 != 1) goto L7;
            return 6;
        L7:
            if (r0 != 2) goto L9;
            return 3;
        L9:
            if (r4 > 2) goto L11;
            return 2;
        L11:
            return 3;
        }
    }

    static {
        x = new a(null);
        y = x0.d(R.dimen.seat_item_size);
    }

    public ChannelGroupVoiceSeatViewWrapper(@NotNull final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull com.yy.hiyo.channel.component.seat.k.a r3) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        this.d = r3;
        this.r = new ArrayList();
        this.u = new ArrayList();
        this.v = kotlin.k.b(new ChannelGroupVoiceSeatViewWrapper$mBinder$2(this));
        this.w = kotlin.k.b(new ChannelGroupVoiceSeatViewWrapper$groupPlayService$2(r2));
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f();
        this.h = r4;
        r4.setHasStableIds(true);
        me.drakeet.multitype.f r5 = new me.drakeet.multitype.f();
        this.q = r5;
        r5.setHasStableIds(true);
        G();
    }

    private final void A(CustomRecyclerView r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getChildCount() <= 0) goto L15;
        int r0 = 0;
        int r1 = r5.getChildCount();
    L6:
        if (r0 >= r1) goto L16;
        RecyclerView.a0 r2 = r5.getChildViewHolder(r5.getChildAt(r0));
        if ((r2 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L10;
        ((com.yy.hiyo.channel.component.seat.holder.h) r2).destroy();
    L10:
        r0 = r0 + 1;
        goto L6
    L16:
        return;
    }

    private final View C() {
        YYRecyclerView r0 = this.p;
        if (r0 == null) goto L7;
        RecyclerView.m r1 = r0.getLayoutManager();
        if (r1 == null) goto L7;
        int r2 = r1.getChildCount();
    L9:
        if (r2 <= 0) goto L18;
        YYRecyclerView r3 = this.p;
        if (r3 == null) goto L19;
        RecyclerView.m r4 = r3.getLayoutManager();
        if (r4 == null) goto L20;
        View r5 = r4.getChildAt(0);
        if (r5 != null) goto L17;
        return null;
    L17:
        return r5.findViewById(R.id.ivBg);
    L20:
        return null;
    L19:
        return null;
    L18:
        return null;
    L7:
        r2 = 0;
        goto L9
    }

    private final o0 D() {
        return (o0) this.w.getValue();
    }

    private final com.yy.base.event.kvo.helper.a E() {
        return (com.yy.base.event.kvo.helper.a) this.v.getValue();
    }

    private final void G() {
        E().d(D().a());
        if ((c().getContext() instanceof Activity) == false) goto L6;
        com.yy.hiyo.highlight.a.C1941a r0 = com.yy.hiyo.highlight.a.b;
        FragmentActivity r1 = c().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "pageContext.context");
        this.t = r0.a(r1, true);
        return;
    }

    private final void H() {
        ((InvitePresenter) c().getPresenter(InvitePresenter.class)).Wf(new com.yy.hiyo.channel.component.invite.channel.d(c().getChannel()));
        com.yy.hiyo.channel.cbase.channelhiido.a.a.Y4("1", "2");
    }

    private final m1 I(SeatItem r4) {
        m1 r0 = new m1();
        r0.b = r4.uid;
        r0.a = r4.index;
        r0.c = r4.status();
        r0.d = r4.ts;
        return r0;
    }

    private final void J() {
        YYConstraintLayout r0 = this.s;
        if (r0 == null) goto L6;
        r0.setOnClickListener(new i(this));
        return;
    }

    private static final void K(ChannelGroupVoiceSeatViewWrapper r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.c().getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L6;
        ((BasicBottomPresenter) r2.c().getPresenter(BasicBottomPresenter.class)).Zg();
        return;
    }

    private final void M() {
        if (D().a().getMIsPanelRealSpread() == true) goto L5;
        return;
    L5:
        if ((!D().e9().isEmpty()) == true) goto L7;
        return;
    L7:
        if (c().getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L9;
        return;
    L9:
        if ((!e().isEmpty()) == true) goto L11;
        return;
    L11:
        if ((!this.u.isEmpty()) == false) goto L28;
        com.yy.hiyo.highlight.a r0 = this.t;
        if (r0 == null) goto L29;
        com.yy.hiyo.highlight.a r1 = r0.e(this.u);
        if (r1 == null) goto L30;
        com.yy.hiyo.highlight.a r2 = r1.c(Color.parseColor("#80000000"));
        if (r2 == null) goto L31;
        com.yy.hiyo.highlight.a r3 = r2.b(true);
        if (r3 == null) goto L32;
        com.yy.hiyo.highlight.a r4 = r3.g(ChannelGroupVoiceSeatViewWrapper$showGuide$1.INSTANCE);
        if (r4 == null) goto L33;
        r4.h();
        return;
    L33:
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L29:
        return;
    }

    private final void N() {
        if (D().a().getMIsPanelRealSpread() == true) goto L5;
    L13:
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatViewWrapper", "spread:" + D().a().getMIsPanelRealSpread(), new Object[0]);
        return;
    L5:
        if ((!D().e9().isEmpty()) == false) goto L13;
        if (c().getChannel().t3().O(com.yy.appbase.account.b.n()) == false) goto L13;
        if ((!e().isEmpty()) == false) goto L13;
        if (d1.g("key_team_up_channel_wait_mic_guide", false) == true) goto L13;
        u.X(new e(this), 800);
        goto L13
    }

    private static final void O(ChannelGroupVoiceSeatViewWrapper r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (d1.g("key_team_up_channel_wait_mic_guide", false) == true) goto L9;
        com.yy.hiyo.highlight.parameter.b r0 = r2.x();
        if (r0 == null) goto L7;
        r2.u.add(r0);
    L7:
        r2.M();
        return;
    }

    private static final void Q(ChannelGroupVoiceSeatViewWrapper r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        me.drakeet.multitype.f r0 = r1.h;
        if (r0 == null) goto L5;
        r0.notifyItemChanged(r2);
    L5:
        CustomRecyclerView r3 = r1.g;
        if (r3 == null) goto L9;
        r3.requestLayout();
        return;
    }

    private static final void R(final ChannelGroupVoiceSeatViewWrapper r7, List r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$seatItems");
        if (r7.c().getChannel().s3().c4() == false) goto L5;
        List<SeatItem> r9 = r7.i(r8);
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L8:
        if (r10.hasNext() == false) goto L12;
        SeatItem r1 = (SeatItem) r10.next();
        if (r1.uid <= 0) goto L8;
        r0.add(r1);
        goto L8
    L12:
        ArrayList r11 = new ArrayList();
        Iterator r2 = r0.iterator();
    L14:
        if (r2.hasNext() == false) goto L18;
        SeatItem r3 = (SeatItem) r2.next();
        if (r3 == null) goto L14;
        r11.add(r7.I(r3));
        goto L14
    L18:
        r7.c().getChannel().T2().U1(r11);
        com.yy.hiyo.channel.base.service.m1 r12 = (com.yy.hiyo.channel.base.service.m1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.m1.class);
        String r4 = r7.c().getChannel().e();
        Intrinsics.checkNotNullExpressionValue(r4, "pageContext.channel.channelId");
        r12.cb(r4);
        me.drakeet.multitype.f r13 = r7.h;
        if (r13 == null) goto L22;
        r13.y(r0);
    L22:
        me.drakeet.multitype.f r14 = r7.h;
        if (r14 == null) goto L25;
        r14.notifyDataSetChanged();
    L25:
        CustomRecyclerView r15 = r7.g;
        if (r15 == null) goto L28;
        r15.requestLayout();
    L28:
        CustomRecyclerView r16 = r7.g;
        if (r16 == null) goto L42;
        r16.post(new k(r7));
        return;
    L42:
        return;
    L5:
        r9 = r7.g(r8);
        goto L6
    }

    private static final void S(ChannelGroupVoiceSeatViewWrapper r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N();
    }

    private static final void U(final ChannelGroupVoiceSeatViewWrapper r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullParameter(r6, "$list");
        YYView r0 = r5.m;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYView r1 = r5.n;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        YYTextView r2 = r5.o;
        if (r2 == null) goto L15;
        r2.setVisibility(0);
    L15:
        if (r6.isEmpty() == false) goto L20;
        YYTextView r3 = r5.o;
        if (r3 == null) goto L25;
        String r4 = x0.l(R.string.tip_wait_seat_num, new Object[]{0});
    L24:
        r3.setText(r4);
    L25:
        r5.r.clear();
        r5.r.addAll(r6);
        me.drakeet.multitype.f r7 = r5.q;
        if (r7 == null) goto L28;
        r7.notifyDataSetChanged();
    L28:
        YYRecyclerView r8 = r5.p;
        if (r8 == null) goto L31;
        r8.requestLayout();
    L31:
        YYRecyclerView r9 = r5.p;
        if (r9 == null) goto L35;
        r9.post(new h(r5));
        return;
    L35:
        return;
    L20:
        r3 = r5.o;
        if (r3 == null) goto L25;
        r4 = x0.l(R.string.tip_wait_seat_num, new Object[]{Integer.valueOf(r6.size())});
        goto L24
    }

    private static final void V(ChannelGroupVoiceSeatViewWrapper r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N();
    }

    public static /* synthetic */ void k(ChannelGroupVoiceSeatViewWrapper r0, List r1) {
        U(r0, r1);
    }

    public static /* synthetic */ void l(ChannelGroupVoiceSeatViewWrapper r0, int r1) {
        Q(r0, r1);
    }

    public static /* synthetic */ void m(ChannelGroupVoiceSeatViewWrapper r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void n(ChannelGroupVoiceSeatViewWrapper r0) {
        V(r0);
    }

    public static /* synthetic */ void o(ChannelGroupVoiceSeatViewWrapper r0) {
        O(r0);
    }

    public static /* synthetic */ void p(ChannelGroupVoiceSeatViewWrapper r0) {
        S(r0);
    }

    public static /* synthetic */ void q(ChannelGroupVoiceSeatViewWrapper r0, List r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void r(ChannelGroupVoiceSeatViewWrapper r0, View r1) {
        w(r0, r1);
    }

    public static final /* synthetic */ int s() {
        return y;
    }

    public static final /* synthetic */ CustomRecyclerView u(ChannelGroupVoiceSeatViewWrapper r0) {
        return r0.g;
    }

    public static final /* synthetic */ YYRecyclerView v(ChannelGroupVoiceSeatViewWrapper r0) {
        return r0.p;
    }

    private static final void w(ChannelGroupVoiceSeatViewWrapper r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H();
    }

    private final com.yy.hiyo.highlight.parameter.b x() {
        final View r0 = C();
        if (r0 != null) goto L5;
        return null;
    L5:
        return new com.yy.hiyo.highlight.parameter.b.a().e(r0).i(R.layout.wait_mic_channel_guide_show_layout).c(new com.yy.hiyo.highlight.shape.b(0.0f, 1, null)).b(com.yy.hiyo.highlight.parameter.a.g.a.a(com.yy.hiyo.highlight.parameter.a.f.a)).g(new ChannelGroupVoiceSeatViewWrapper$createWaitMicParam$1(r0)).a();
    }

    private final void z(Context r4, ViewGroup r5) {
        e0 r0 = c().getChannel();
        if (r0 == null) goto L9;
        p1 r1 = r0.s3();
        if (r1 == null) goto L9;
        if (r1.c4() == true) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L12;
        return;
    L12:
        this.m = (YYView) r5.findViewById(R.id.divider1);
        this.n = (YYView) r5.findViewById(R.id.divider2);
        this.o = (YYTextView) r5.findViewById(R.id.tvWaitSeatTip);
        this.p = (YYRecyclerView) r5.findViewById(R.id.waitSeatRl);
        GridLayoutManager r6 = new GridLayoutManager(r4, 4);
        r6.setOrientation(1);
        YYRecyclerView r3 = this.p;
        if (r3 == null) goto L16;
        r3.setLayoutManager(r6);
    L16:
        YYRecyclerView r7 = this.p;
        if (r7 == null) goto L19;
        RecyclerView.m r8 = r7.getLayoutManager();
    L20:
        Intrinsics.e(r8);
        r8.setItemPrefetchEnabled(false);
        YYRecyclerView r9 = this.p;
        if (r9 == null) goto L23;
        r9.setHasFixedSize(true);
    L23:
        YYRecyclerView r10 = this.p;
        if (r10 == null) goto L27;
        r10.setItemAnimator(null);
    L27:
        YYRecyclerView r11 = this.p;
        if (r11 == null) goto L31;
        r11.setNestedScrollingEnabled(false);
    L31:
        YYRecyclerView r12 = this.p;
        if (r12 == null) goto L34;
        r12.addItemDecoration(new c(r4, this));
    L34:
        YYRecyclerView r13 = this.p;
        if (r13 == null) goto L38;
        r13.setAdapter(this.q);
    L38:
        me.drakeet.multitype.f r14 = this.q;
        if (r14 == null) goto L42;
        r14.y(this.r);
    L42:
        T(r.X0(c().getChannel().v3().e9()));
        return;
    L19:
        r8 = null;
    L9:
        r2 = false;
        goto L10
    }

    @Nullable
    public final me.drakeet.multitype.f B() {
        return this.h;
    }

    @Nullable
    public final me.drakeet.multitype.f F() {
        return this.q;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r1) {
        return new LinkedHashMap();
    }

    public void L(@NotNull com.yy.hiyo.channel.component.seat.i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        f(r2);
    }

    public final void P(boolean r8, int r9) {
        CustomRecyclerView r0 = this.g;
        Object r1 = null;
        if (r0 == null) goto L5;
        RecyclerView.m r2 = r0.getLayoutManager();
    L7:
        if ((r2 instanceof GridLayoutManager) == false) goto L82;
        int r3 = 0;
        if (r8 == false) goto L30;
        CustomRecyclerView r10 = this.g;
        if (r10 == null) goto L13;
        RecyclerView.m r11 = r10.getLayoutManager();
    L14:
        Intrinsics.f(r11, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r11).s(1);
        SmartRefreshLayout r12 = this.l;
        if (r12 == null) goto L17;
        r1 = r12.getLayoutParams();
    L17:
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r1;
        r4.topMargin = w0.d(132.0f);
        r4.width = w0.d(92.0f) + (((w0.j(c().getContext()) - (y * 4)) / 10) * 4);
        SmartRefreshLayout r13 = this.l;
        if (r13 == null) goto L21;
        r13.setLayoutParams(r4);
    L21:
        YYTextView r14 = this.i;
        if (r14 == null) goto L25;
        r14.setVisibility(0);
    L25:
        RecycleImageView r15 = this.j;
        if (r15 == null) goto L85;
        r15.setVisibility(0);
        return;
    L85:
        return;
    L13:
        r11 = null;
        goto L14
    L30:
        if (c().getChannel().s3().c4() == false) goto L62;
        YYTextView r16 = this.i;
        if (r16 == null) goto L35;
        r16.setVisibility(8);
    L35:
        RecycleImageView r17 = this.j;
        if (r17 == null) goto L39;
        r17.setVisibility(8);
    L39:
        YYConstraintLayout r18 = this.s;
        if (r18 == null) goto L46;
        if (r9 == 0) goto L45;
        r3 = 8;
    L45:
        r18.setVisibility(r3);
    L46:
        CustomRecyclerView r19 = this.g;
        if (r19 == null) goto L49;
        RecyclerView.m r20 = r19.getLayoutManager();
    L50:
        Intrinsics.f(r20, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r20).s(6);
        SmartRefreshLayout r21 = this.l;
        if (r21 == null) goto L53;
        ViewGroup.LayoutParams r22 = r21.getLayoutParams();
    L54:
        Intrinsics.f(r22, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r23 = (ViewGroup.MarginLayoutParams) r22;
        r23.topMargin = w0.d(0.0f);
        r23.width = -1;
        SmartRefreshLayout r5 = this.l;
        if (r5 == null) goto L58;
        r5.setLayoutParams(r23);
    L58:
        CustomRecyclerView r24 = this.g;
        if (r24 == null) goto L61;
        r1 = r24.getLayoutManager();
    L61:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r1).t(new d(r9));
        return;
    L53:
        r22 = null;
        goto L54
    L49:
        r20 = null;
        goto L50
    L62:
        CustomRecyclerView r25 = this.g;
        if (r25 == null) goto L65;
        RecyclerView.m r26 = r25.getLayoutManager();
    L66:
        Intrinsics.f(r26, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r26).s(3);
        SmartRefreshLayout r27 = this.l;
        if (r27 == null) goto L69;
        r1 = r27.getLayoutParams();
    L69:
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r1;
        r6.topMargin = w0.d(0.0f);
        r6.width = -1;
        SmartRefreshLayout r28 = this.l;
        if (r28 == null) goto L73;
        r28.setLayoutParams(r6);
    L73:
        YYTextView r29 = this.i;
        if (r29 == null) goto L77;
        r29.setVisibility(8);
    L77:
        RecycleImageView r30 = this.j;
        if (r30 == null) goto L86;
        r30.setVisibility(8);
        return;
    L86:
        return;
    L65:
        r26 = null;
        goto L66
    L82:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        int r3 = d(r2);
        if (r3 < 0) goto L17;
        me.drakeet.multitype.f r0 = this.h;
        if (r0 == null) goto L9;
        List<?> r1 = r0.s();
        if (r1 == null) goto L9;
        int r4 = r1.size();
    L10:
        if (r4 <= r3) goto L18;
        CustomRecyclerView r5 = this.g;
        if (r5 == null) goto L19;
        Intrinsics.e(r5);
        RecyclerView.a0 r6 = r5.findViewHolderForAdapterPosition(r3);
        if ((r6 instanceof m) == false) goto L20;
        ((m) r6).C();
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L9:
        r4 = 0;
        goto L10
    }

    public final void T(@NotNull final List<g2> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        Runnable r0 = new f(this, r2);
        YYRecyclerView r3 = this.p;
        Intrinsics.e(r3);
        if (r3.isComputingLayout() == false) goto L5;
        YYRecyclerView r4 = this.p;
        Intrinsics.e(r4);
        r4.post(r0);
        return;
    L5:
        r0.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, @Nullable SeatItem r2) {
        final int r3 = d(r1);
        if (r3 < 0) goto L16;
        me.drakeet.multitype.f r4 = this.h;
        if (r4 == null) goto L9;
        List<?> r5 = r4.s();
        if (r5 == null) goto L9;
        int r6 = r5.size();
    L10:
        if (r6 <= r3) goto L17;
        e().get(r3);
        Runnable r7 = new j(this, r3);
        CustomRecyclerView r8 = this.g;
        Intrinsics.e(r8);
        if (r8.isComputingLayout() == false) goto L14;
        CustomRecyclerView r9 = this.g;
        Intrinsics.e(r9);
        r9.post(r7);
        return;
    L14:
        r7.run();
        return;
    L17:
        return;
    L9:
        r6 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        int r3 = d(r2);
        if (r3 < 0) goto L17;
        me.drakeet.multitype.f r0 = this.h;
        if (r0 == null) goto L9;
        List<?> r1 = r0.s();
        if (r1 == null) goto L9;
        int r4 = r1.size();
    L10:
        if (r4 <= r3) goto L18;
        CustomRecyclerView r5 = this.g;
        if (r5 == null) goto L19;
        Intrinsics.e(r5);
        RecyclerView.a0 r6 = r5.findViewHolderForAdapterPosition(r3);
        if ((r6 instanceof m) == false) goto L20;
        ((m) r6).D();
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L9:
        r4 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r7, @Nullable ViewGroup r8) {
        if (this.g == null) goto L5;
        return;
    L5:
        this.f = View.inflate(r7, R.layout.layout_channel_group_room_seat_list, r8);
        Intrinsics.e(r8);
        this.j = (RecycleImageView) r8.findViewById(R.id.iv_invite);
        this.i = (YYTextView) r8.findViewById(R.id.tv_invite);
        this.s = (YYConstraintLayout) r8.findViewById(R.id.emptySeatView);
        J();
        YYTextView r0 = this.i;
        if (r0 == null) goto L9;
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.general.seat.voiceseat.d(this));
    L9:
        if (com.yy.base.utils.e0.i() == false) goto L21;
        YYTextView r1 = this.i;
        if (r1 == null) goto L32;
        int r2 = w0.d(10.0f);
        YYTextView r4 = this.i;
        if (r4 == null) goto L15;
        int r5 = r4.getPaddingTop();
    L16:
        int r3 = w0.d(35.0f);
        YYTextView r6 = this.i;
        if (r6 == null) goto L19;
        int r9 = r6.getPaddingBottom();
    L20:
        r1.setPadding(r2, r5, r3, r9);
        goto L32
    L19:
        r9 = 0;
        goto L20
    L15:
        r5 = 0;
    L32:
        this.k = (CommonStatusLayout) r8.findViewById(R.id.csl_status);
        this.l = (SmartRefreshLayout) r8.findViewById(R.id.smartLy);
        this.g = new CustomRecyclerView(r7, "channel_group_voice_seat");
        GridLayoutManager r10 = new GridLayoutManager(r7, 3);
        r10.setOrientation(1);
        CustomRecyclerView r11 = this.g;
        if (r11 == null) goto L36;
        r11.setLayoutManager(r10);
    L36:
        CustomRecyclerView r12 = this.g;
        if (r12 == null) goto L39;
        RecyclerView.m r13 = r12.getLayoutManager();
    L40:
        Intrinsics.e(r13);
        r13.setItemPrefetchEnabled(false);
        CustomRecyclerView r14 = this.g;
        if (r14 == null) goto L43;
        r14.setHasFixedSize(true);
    L43:
        CustomRecyclerView r15 = this.g;
        if (r15 == null) goto L47;
        r15.setItemAnimator(null);
    L47:
        CustomRecyclerView r16 = this.g;
        if (r16 == null) goto L51;
        r16.setNestedScrollingEnabled(false);
    L51:
        CustomRecyclerView r17 = this.g;
        if (r17 == null) goto L54;
        r17.addItemDecoration(new b(r7, this));
    L54:
        CustomRecyclerView r18 = this.g;
        if (r18 == null) goto L58;
        r18.setAdapter(this.h);
    L58:
        CommonStatusLayout r19 = this.k;
        if (r19 == null) goto L61;
        r19.addView(this.g);
    L61:
        z(r7, r8);
        return;
    L39:
        r13 = null;
        goto L40
    L21:
        YYTextView r20 = this.i;
        if (r20 == null) goto L32;
        int r21 = w0.d(35.0f);
        YYTextView r22 = this.i;
        if (r22 == null) goto L26;
        int r23 = r22.getPaddingTop();
    L27:
        int r24 = w0.d(10.0f);
        YYTextView r25 = this.i;
        if (r25 == null) goto L30;
        int r26 = r25.getPaddingBottom();
    L31:
        r20.setPadding(r21, r23, r24, r26);
        goto L32
    L30:
        r26 = 0;
        goto L31
    L26:
        r23 = 0;
        goto L27
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        A(this.g);
        E().a();
        com.yy.hiyo.highlight.a r0 = this.t;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.base.service.j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        return 0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull final List<SeatItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatItems");
        Runnable r0 = new g(this, r2);
        CustomRecyclerView r3 = this.g;
        Intrinsics.e(r3);
        if (r3.isComputingLayout() == false) goto L5;
        CustomRecyclerView r4 = this.g;
        Intrinsics.e(r4);
        r4.post(r0);
        return;
    L5:
        r0.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        L((com.yy.hiyo.channel.component.seat.i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_real_status", sourceClass = GroupPlayData.class)
    public final void updatePlayPanel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L8;
        com.yy.base.logger.m.l("ChannelGroupVoiceSeatViewWrapper", "panel_spread:" + r4.booleanValue(), new Object[0]);
    L8:
        N();
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
