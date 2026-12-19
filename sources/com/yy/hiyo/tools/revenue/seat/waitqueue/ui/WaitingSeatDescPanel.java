package com.yy.hiyo.tools.revenue.seat.waitqueue.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.tools.revenue.databinding.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WaitingSeatDescPanel extends YYConstraintLayout {

    @NotNull
    public static final b m = null;

    @NotNull
    private final Context d;

    @Nullable
    private final AbsChannelWindow f;

    @NotNull
    private final com.yy.hiyo.tools.revenue.seat.waitqueue.b g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final x i;

    @NotNull
    private final kotlin.j j;

    @Nullable
    private androidx.recyclerview.widget.l k;
    private long l;

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ WaitingSeatDescPanel a;

        a(WaitingSeatDescPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            WaitingSeatDescPanel.z3(this.a).n.r();
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            WaitingSeatDescPanel.z3(this.a).n.r();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c extends androidx.recyclerview.widget.l.e {
        final /* synthetic */ WaitingSeatDescPanel a;

        c(WaitingSeatDescPanel r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean canDropOver(@NotNull RecyclerView r4, @NotNull RecyclerView.a0 r5, @NotNull RecyclerView.a0 r6) {
            Intrinsics.checkNotNullParameter(r4, "recyclerView");
            Intrinsics.checkNotNullParameter(r5, "current");
            Intrinsics.checkNotNullParameter(r6, "target");
            int r0 = r5.getAdapterPosition();
            int r1 = r6.getAdapterPosition();
            if (r0 != (WaitingSeatDescPanel.w3(this.a).s().size() - 1)) goto L5;
        L8:
            return false;
        L5:
            if (r1 == (WaitingSeatDescPanel.w3(this.a).s().size() - 1)) goto L8;
            return super.canDropOver(r4, r5, r6);
        }

        @Override // androidx.recyclerview.widget.l.e
        public void clearView(@NotNull RecyclerView r14, @NotNull RecyclerView.a0 r15) {
            Intrinsics.checkNotNullParameter(r14, "recyclerView");
            Intrinsics.checkNotNullParameter(r15, "viewHolder");
            super.clearView(r14, r15);
            com.yy.base.logger.m.l("PickMeSeatWaitingPanel", "clearView " + r15.getAdapterPosition(), new Object[0]);
            int r16 = r15.getAdapterPosition();
            Long r1 = null;
            long r2 = 0;
            if (r16 >= 0) goto L5;
        L15:
            long r7 = 0;
        L16:
            int r4 = r16 - 1;
            if (r4 >= 0) goto L19;
        L28:
            WaitingSeatDescPanel.B3(this.a).h5(r7, r2, r16);
            if ((r15 instanceof n) == false) goto L31;
            ((n) r15).C(false);
        L31:
            WaitingSeatDescPanel.z3(this.a).n.K(true);
            return;
        L19:
            if (r16 >= WaitingSeatDescPanel.w3(this.a).s().size()) goto L28;
            com.yy.hiyo.channel.cbase.model.bean.c r5 = (com.yy.hiyo.channel.cbase.model.bean.c) WaitingSeatDescPanel.w3(this.a).s().get(r4);
            if (r5 == null) goto L25;
            UserInfo r6 = r5.b();
            if (r6 == null) goto L25;
            r1 = r6.uid;
        L25:
            if (r1 == null) goto L28;
            r2 = r1.longValue();
            goto L28
        L5:
            if (r16 >= WaitingSeatDescPanel.w3(this.a).s().size()) goto L15;
            com.yy.hiyo.channel.cbase.model.bean.c r8 = (com.yy.hiyo.channel.cbase.model.bean.c) WaitingSeatDescPanel.w3(this.a).s().get(r16);
            if (r8 == null) goto L11;
            UserInfo r9 = r8.b();
            if (r9 == null) goto L11;
            Long r10 = r9.uid;
        L12:
            if (r10 == null) goto L15;
            r7 = r10.longValue();
        L11:
            r10 = null;
            goto L12
        }

        @Override // androidx.recyclerview.widget.l.e
        public int getMovementFlags(@NotNull RecyclerView r2, @NotNull RecyclerView.a0 r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            Intrinsics.checkNotNullParameter(r3, "viewHolder");
            return androidx.recyclerview.widget.l.e.makeMovementFlags(3, 0);
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean isLongPressDragEnabled() {
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public boolean onMove(@NotNull RecyclerView r5, @NotNull RecyclerView.a0 r6, @NotNull RecyclerView.a0 r7) {
            Intrinsics.checkNotNullParameter(r5, "recyclerView");
            Intrinsics.checkNotNullParameter(r6, "viewHolder");
            Intrinsics.checkNotNullParameter(r7, "target");
            int r8 = r6.getAdapterPosition();
            int r9 = r7.getAdapterPosition();
            List<?> r10 = WaitingSeatDescPanel.w3(this.a).s();
            Intrinsics.checkNotNullExpressionValue(r10, "mAdapter.items");
            if (r10.size() > 2) goto L5;
        L8:
            if (r8 >= r9) goto L12;
            int r0 = r8;
        L10:
            if (r0 >= r9) goto L18;
            int r2 = r0 + 1;
            Collections.swap(r10, r0, r2);
            r0 = r2;
        L18:
            WaitingSeatDescPanel.w3(this.a).notifyItemMoved(r8, r9);
            return true;
        L12:
            int r1 = r9 + 1;
            if (r1 > r8) goto L18;
            int r3 = r8;
        L15:
            Collections.swap(r10, r3, r3 - 1);
            if (r3 == r1) goto L18;
            r3 = r3 - 1;
            goto L15
        L5:
            if (r9 != (r10.size() - 1)) goto L8;
            return false;
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSelectedChanged(@Nullable RecyclerView.a0 r3, int r4) {
            if (r4 != 0) goto L4;
        L6:
            super.onSelectedChanged(r3, r4);
            StringBuilder r0 = new StringBuilder();
            r0.append("onSelectedChanged actionState ");
            r0.append(r4);
            r0.append("  pos ");
            if (r3 == null) goto L9;
            Integer r5 = Integer.valueOf(r3.getAdapterPosition());
        L10:
            r0.append(r5);
            com.yy.base.logger.m.l("PickMeSeatWaitingPanel", r0.toString(), new Object[0]);
            return;
        L9:
            r5 = null;
            goto L10
        L4:
            if ((r3 instanceof n) == false) goto L6;
            ((n) r3).C(true);
            goto L6
        }

        @Override // androidx.recyclerview.widget.l.e
        public void onSwiped(@NotNull RecyclerView.a0 r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "viewHolder");
        }
    }

    static {
        m = new b(null);
    }

    public WaitingSeatDescPanel(@NotNull Context r13, @Nullable AbsChannelWindow r14, @NotNull com.yy.hiyo.tools.revenue.seat.waitqueue.b r15) {
        Intrinsics.checkNotNullParameter(r13, "mContext");
        Intrinsics.checkNotNullParameter(r15, "presenter");
        super(r13);
        this.d = r13;
        this.f = r14;
        this.g = r15;
        this.h = kotlin.k.b(new WaitingSeatDescPanel$mPanel$2(this));
        Context r16 = getContext();
        Intrinsics.checkNotNullExpressionValue(r16, "context");
        LayoutInflater r17 = LayoutInflater.from(r16);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");     // Catch: Exception -> L5
        x r18 = x.b(r17, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r18, "bindingInflate(this, Lay…euePanelBinding::inflate)");
        this.i = r18;
        this.j = kotlin.k.b(WaitingSeatDescPanel$mAdapter$2.INSTANCE);
        getMAdapter().w(com.yy.hiyo.channel.cbase.model.bean.c.class, n.d.a(this.g));
        getMAdapter().w(com.yy.hiyo.tools.revenue.seat.waitqueue.data.a.class, com.yy.hiyo.tools.revenue.seat.waitqueue.ui.a.d.a(this.g));
        r18.getRoot().setBackgroundResource(R.drawable.bg_white_top_round_10);
        r18.k.setAdapter(getMAdapter());
        r18.k.setLayoutManager(new LinearLayoutManager(this.d));
        r18.n.K(true);
        r18.n.R(new com.yy.hiyo.tools.revenue.seat.waitqueue.ui.c(this));
        r18.b.setOnClickListener(new d(this));
        com.yy.weight.extensions.k.k(r18.j, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(r18.g, 0, new AnonymousClass4(this), 1, null);
        com.yy.weight.extensions.k.k(r18.c, 0, new AnonymousClass5(this), 1, null);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, w0.d(510.0f));
        r19.addRule(12);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        getMPanel().setContent(this, r19);
        getMPanel().setListener(this.g);
        K3();
        if (this.g.t1() == false) goto L13;
        YYTextView r110 = r18.m;
        Intrinsics.checkNotNullExpressionValue(r110, "mViewBinding.queueTipsTv");
        com.yy.weight.extensions.k.Y(r110);
        YYTextView r111 = r18.c;
        Intrinsics.checkNotNullExpressionValue(r111, "mViewBinding.joinQueueManagerAutoBtn");
        com.yy.weight.extensions.k.Y(r111);
        N3(this.g.A4());
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r16, e);
        LayoutInflater r112 = LayoutInflater.from(r16);
        Intrinsics.checkNotNullExpressionValue(r112, "from(context)");
        r18 = x.b(r112, this);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.seat.waitqueue.b B3(WaitingSeatDescPanel r0) {
        return r0.g;
    }

    public static final /* synthetic */ void C3(WaitingSeatDescPanel r0, boolean r1) {
        r0.N3(r1);
    }

    private final void D3() {
        com.yy.hiyo.channel.cbase.e r0 = com.yy.hiyo.channel.cbase.e.b;
        if (r0.getBoolean("key_pick_me_show_send_gift_rule", false) == false) goto L5;
        return;
    L5:
        r0.putBoolean("key_pick_me_show_send_gift_rule", true);
        u.V(1000, new e(this));
    }

    private static final void H3(WaitingSeatDescPanel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.D();
    }

    private final void K3() {
        androidx.recyclerview.widget.l r0 = new androidx.recyclerview.widget.l(new c(this));
        this.k = r0;
        r0.d(this.i.k);
    }

    private final void N3(boolean r2) {
        if (r2 == false) goto L4;
        this.i.m.setText(x0.k(R.string.pickme_limit_auto_sit_down_open_tips));
        this.i.c.setText(x0.k(R.string.pickme_limit_auto_sit_down_open));
        YYTextView r3 = this.i.c;
        int r0 = R.drawable.bg_ffef16_corner_5;
    L5:
        r3.setBackgroundResource(r0);
        return;
    L4:
        this.i.m.setText(x0.k(R.string.pickme_limit_auto_sit_down_close_tips));
        this.i.c.setText(x0.k(R.string.pickme_limit_auto_sit_down_close));
        r3 = this.i.c;
        r0 = R.drawable.bg_e2e5be_stroke_corner_5;
        goto L5
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.j.getValue();
    }

    private final com.yy.framework.core.ui.l getMPanel() {
        return (com.yy.framework.core.ui.l) this.h.getValue();
    }

    public static /* synthetic */ void r3(WaitingSeatDescPanel r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(WaitingSeatDescPanel r0) {
        H3(r0);
    }

    public static /* synthetic */ void t3(WaitingSeatDescPanel r0, com.scwang.smartrefresh.layout.api.i r1) {
        u3(r0, r1);
    }

    private static final void u3(WaitingSeatDescPanel r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.g.p1(new a(r1));
    }

    private static final void v3(WaitingSeatDescPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g.I9();
    }

    public static final /* synthetic */ me.drakeet.multitype.f w3(WaitingSeatDescPanel r0) {
        return r0.getMAdapter();
    }

    public static final /* synthetic */ Context y3(WaitingSeatDescPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ x z3(WaitingSeatDescPanel r0) {
        return r0.i;
    }

    public final void J3() {
        AbsChannelWindow r0 = this.f;
        if (r0 == null) goto L8;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L9;
        r1.jc(getMPanel(), true);
        return;
    L9:
        return;
    }

    public final void L3(@NotNull RecyclerView.a0 r3) {
        Intrinsics.checkNotNullParameter(r3, "vh");
        this.i.n.K(false);
        androidx.recyclerview.widget.l r0 = this.k;
        if (r0 == null) goto L6;
        r0.y(r3);
        return;
    }

    public final void M3() {
        AbsChannelWindow r0 = this.f;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.xc(getMPanel(), true);
    L7:
        D3();
        if (this.g.t1() == false) goto L10;
        YYTextView r2 = this.i.m;
        Intrinsics.checkNotNullExpressionValue(r2, "mViewBinding.queueTipsTv");
        com.yy.weight.extensions.k.Y(r2);
        YYTextView r3 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r3, "mViewBinding.joinQueueManagerAutoBtn");
        com.yy.weight.extensions.k.Y(r3);
        N3(this.g.A4());
        return;
    L10:
        YYTextView r4 = this.i.m;
        Intrinsics.checkNotNullExpressionValue(r4, "mViewBinding.queueTipsTv");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.i.c;
        Intrinsics.checkNotNullExpressionValue(r5, "mViewBinding.joinQueueManagerAutoBtn");
        com.yy.weight.extensions.k.E(r5);
    }

    public final void O3(boolean r2) {
        if (r2 == false) goto L4;
        this.i.b.setText(x0.k(R.string.short_tips_unjoin_queue));
        this.i.b.setBackgroundResource(R.drawable.bg_e2e5be_stroke_corner_5);
        return;
    L4:
        this.i.b.setBackgroundResource(R.drawable.bg_ffef16_corner_5);
        this.i.b.setText(x0.k(R.string.short_tips_join_queue));
    }

    public final void P3(int r2) {
        this.i.h.setVisibility(r2);
    }

    public final void Q3(int r4) {
        this.i.l.setText(x0.l(R.string.short_tips_waiting_list, new Object[]{Integer.valueOf(r4)}));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setData(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.event.kvo.list.a r4 = (com.yy.base.event.kvo.list.a) r3.o();
        if (r4 == null) goto L9;
        ArrayList r0 = new ArrayList();
        r0.addAll(r4);
        r0.add(new com.yy.hiyo.tools.revenue.seat.waitqueue.data.a());
        getMAdapter().y(r0);
        getMAdapter().notifyDataSetChanged();
        if (r4.size() != 0) goto L7;
        this.i.i.showNoData(R.string.short_tips_empty_queue);
        return;
    L7:
        this.i.i.hideNoData();
        return;
    }

    public final void setManagerUser(long r4) {
        this.l = r4;
        if (r4 <= 0) goto L5;
        com.yy.appbase.user.c.a.a(r4, new AnonymousClass1(this));
        return;
    L5:
        com.yy.base.imageloader.g.P(this.i.d, R.drawable.icon_avatar_male);
    }

    public final void setNoMoreData(boolean r2) {
        this.i.n.Q(r2);
    }
}
