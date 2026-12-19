package com.yy.hiyo.channel.plugins.pickme.seat.wrapper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.weight.YYPlaceHolderView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class g implements com.yy.hiyo.channel.component.seat.b {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.ui.callback.d b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a c;
    private final int d;

    @Nullable
    private View f;

    @Nullable
    private CustomRecyclerView g;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b h;
    private boolean i;

    @Nullable
    private com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e j;
    private boolean k;

    @NotNull
    private final me.drakeet.multitype.f l;
    private int m;

    @NotNull
    private final t n;

    public static final class a extends BaseItemBinder<PickMeSeatItem, d> {
        final /* synthetic */ g b;

        a(g r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((d) r1, (PickMeSeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, PickMeSeatItem r2) {
            q((d) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull d r6, @NotNull PickMeSeatItem r7) {
            Intrinsics.checkNotNullParameter(r6, "holder");
            Intrinsics.checkNotNullParameter(r7, "item");
            if (g.g(this.b).i9() > 0) goto L5;
        L7:
            boolean r0 = false;
        L8:
            r6.S0(r0);
            r6.Q0(g.f(this.b));
            r6.P0(r7);
            r6.d0(g.g(this.b).e());
            r6.c0(g.g(this.b));
            return;
        L5:
            if (r7.uid != g.g(this.b).i9()) goto L7;
            r0 = true;
            goto L8
        }

        @NotNull
        protected d r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            return new d(k(r3, r4, R.layout.voice_room_stage_pickme_item_channel), g.e(this.b));
        }
    }

    public static final class b extends RecyclerView.l {
        private int a;
        final /* synthetic */ g b;

        b(CustomRecyclerView r3, g r4) {
            this.b = r4;
            this.a = w0.d(4.0f);
            r3.setPadding(g.h(r4), 0, g.h(r4), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            r2.top = this.a;
            r2.left = g.h(this.b);
            r2.right = g.h(this.b);
            r2.bottom = 0;
        }
    }

    public static final class c implements t {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(@NotNull y r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
            g.i(this.a, (w0.j(com.yy.base.g.b) - (g.c(this.a) * 4)) / 10);
            CustomRecyclerView r5 = g.d(this.a);
            if (r5 == null) goto L6;
            g r0 = this.a;
            r5.setPadding(g.h(r0), 0, g.h(r0), 0);
            z.i().t(com.yy.framework.core.e.d, this);
            return;
        }
    }

    public g(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull com.yy.hiyo.channel.plugins.pickme.ui.callback.d r3, @NotNull com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "onPickMeHolderCallback");
        Intrinsics.checkNotNullParameter(r4, "seatItemListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        int r5 = x0.d(R.dimen.seat_item_size);
        this.d = r5;
        me.drakeet.multitype.f r6 = new me.drakeet.multitype.f();
        this.l = r6;
        this.m = (w0.j(com.yy.base.g.b) - (r5 * 4)) / 10;
        c r7 = new c(this);
        this.n = r7;
        r6.setHasStableIds(true);
        r6.w(PickMeSeatItem.class, new a(this));
        z.i().p(com.yy.framework.core.e.d, r7);
    }

    public static /* synthetic */ void a(g r0, int r1, SeatItem r2) {
        q(r0, r1, r2);
    }

    public static /* synthetic */ void b(g r0, List r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ int c(g r0) {
        return r0.d;
    }

    public static final /* synthetic */ CustomRecyclerView d(g r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.context.c e(g r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.ui.callback.d f(g r0) {
        return r0.b;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.pickme.seat.wrapper.a g(g r0) {
        return r0.c;
    }

    public static final /* synthetic */ int h(g r0) {
        return r0.m;
    }

    public static final /* synthetic */ void i(g r0, int r1) {
        r0.m = r1;
    }

    private final void j() {
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r0 = this.h;
        ViewGroup r1 = null;
        Boolean r2 = null;
        if (r0 == null) goto L12;
        if (r0 == null) goto L7;
        r2 = Boolean.valueOf(r0.b());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L28;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r3 = this.h;
        if (r3 == null) goto L29;
        r3.f();
        return;
    L29:
        return;
    L28:
        return;
    L12:
        View r4 = this.f;
        if (r4 == null) goto L15;
        ViewParent r5 = r4.getParent();
    L17:
        if ((r5 instanceof ViewGroup) == false) goto L19;
        r1 = (ViewGroup) r5;
    L19:
        if (r1 == null) goto L30;
        View r6 = r1.findViewById(R.id.seatMangerHolder);
        if (r6 != null) goto L23;
        return;
    L23:
        if ((r6 instanceof YYPlaceHolderView) == false) goto L32;
        YYPlaceHolderView r7 = (YYPlaceHolderView) r6;
        if (r7.f() == true) goto L33;
        this.h = new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b(r7, this.a, this.b, this.c);
        return;
    L33:
        return;
    L32:
        return;
    L30:
        return;
    L15:
        r5 = null;
        goto L17
    }

    private final void k() {
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r0 = this.j;
        ViewGroup r1 = null;
        Boolean r2 = null;
        if (r0 == null) goto L12;
        if (r0 == null) goto L7;
        r2 = Boolean.valueOf(r0.b());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L28;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r3 = this.j;
        if (r3 == null) goto L29;
        r3.e();
        return;
    L29:
        return;
    L28:
        return;
    L12:
        View r4 = this.f;
        if (r4 == null) goto L15;
        ViewParent r5 = r4.getParent();
    L17:
        if ((r5 instanceof ViewGroup) == false) goto L19;
        r1 = (ViewGroup) r5;
    L19:
        if (r1 == null) goto L30;
        View r6 = r1.findViewById(R.id.seatVipHolder);
        if (r6 != null) goto L23;
        return;
    L23:
        if ((r6 instanceof YYPlaceHolderView) == false) goto L32;
        YYPlaceHolderView r7 = (YYPlaceHolderView) r6;
        if (r7.f() == true) goto L33;
        this.j = new com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e(r7, this.a, this.b, this.c);
        return;
    L33:
        return;
    L32:
        return;
    L30:
        return;
    L15:
        r5 = null;
        goto L17
    }

    private final void l(int[] r7, RecyclerView.a0 r8, View r9) {
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.channel.component.seat.holder.SeatItemHolder<*>");
        float r10 = ((h) r8).F();
        if (r10 <= 0.0f) goto L11;
        float r11 = r9.getWidth() * 0.5f;
        if (r11 <= 0.0f) goto L12;
        double r0 = Math.toRadians(r10);
        double r12 = r11;
        int r2 = (int) (Math.sin(r0) * r12);
        int r13 = (int) (r12 * (((double) 1) - Math.cos(r0)));
        if (Math.abs(r7[0]) <= r2) goto L9;
        r7[0] = r7[0] - r2;
    L9:
        r7[1] = r7[1] + r13;
        return;
    L12:
        return;
    }

    private final RecyclerView.a0 m(int r3) {
        if (this.i == false) goto L5;
    L11:
        if (r3 != 0) goto L13;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r4 = this.h;
        if (r4 != null) goto L23;
        return null;
    L23:
        return r4.a();
    L13:
        if (r3 == 9) goto L17;
        int r5 = Math.max(r3 - 1, 0);
        CustomRecyclerView r0 = this.g;
        if (r0 != null) goto L26;
        return null;
    L26:
        return r0.findViewHolderForAdapterPosition(r5);
    L17:
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r6 = this.j;
        if (r6 != null) goto L28;
        return null;
    L28:
        return r6.a();
    L5:
        if (this.k == true) goto L11;
        CustomRecyclerView r1 = this.g;
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.findViewHolderForAdapterPosition(r3);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void p(List<SeatItem> r4) {
        Iterator<T> r0 = r4.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        SeatItem r1 = (SeatItem) r0.next();
        if ((r1 instanceof PickMeSeatItem) == false) goto L4;
        PickMeSeatItem r2 = (PickMeSeatItem) r1;
        r2.setVipSeat(false);
        r2.setManagerSeat(false);
        goto L4
    L8:
        this.l.y(r4);
        this.l.notifyDataSetChanged();
        CustomRecyclerView r5 = this.g;
        if (r5 == null) goto L17;
        r5.requestLayout();
        return;
    }

    private static final void q(g r1, int r2, SeatItem r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.r(r2, r3);
    }

    private final void r(int r6, SeatItem r7) {
        boolean r0 = r7 instanceof PickMeSeatItem;
        PickMeSeatItem r1 = null;
        if (r0 == false) goto L5;
        PickMeSeatItem r2 = (PickMeSeatItem) r7;
    L7:
        if (r2 == null) goto L10;
        r2.setVipSeat(false);
        r2.setManagerSeat(false);
    L10:
        if (this.i == true) goto L18;
        if (this.k == true) goto L18;
        if (r6 >= this.l.getItemCount()) goto L42;
    L16:
        this.l.notifyItemChanged(r6);
        return;
    L42:
        return;
    L18:
        if (r6 != 0) goto L28;
        if (r0 == false) goto L21;
        r1 = (PickMeSeatItem) r7;
    L21:
        if (r1 == null) goto L24;
        r1.setManagerSeat(true);
    L24:
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r8 = this.h;
        if (r8 == null) goto L44;
        r8.c();
        return;
    L44:
        return;
    L28:
        if (this.k == true) goto L30;
    L39:
        r6 = Math.max(r6 - 1, 0);
        if (r6 < this.l.getItemCount()) goto L16;
        return;
    L30:
        if (r6 != 9) goto L39;
        if (r0 == false) goto L33;
        r1 = (PickMeSeatItem) r7;
    L33:
        if (r1 == null) goto L36;
        r1.setVipSeat(true);
    L36:
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r9 = this.j;
        if (r9 == null) goto L46;
        r9.c();
        return;
    L46:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private static final void s(g r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$seatItems");
        r1.u(r2);
    }

    private final void u(List<SeatItem> r6) {
        if (r6.isEmpty() == false) goto L6;
        return;
    L6:
        if (r6.size() < 9) goto L8;
        boolean r0 = true;
    L9:
        this.i = r0;
        if (r6.size() < 10) goto L12;
        boolean r1 = true;
    L13:
        this.k = r1;
        m.l(com.yy.appbase.extensions.b.a(this), "updateSeatsUi: " + this.i + ", " + this.k, new Object[0]);
        if (this.i == false) goto L16;
    L21:
        j();
        SeatItem r2 = r6.get(0);
        if ((r2 instanceof PickMeSeatItem) == false) goto L27;
        PickMeSeatItem r3 = (PickMeSeatItem) r2;
        r3.setVipSeat(false);
        r3.setManagerSeat(true);
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r4 = this.h;
        if (r4 == null) goto L27;
        r4.d(r3);
    L27:
        if (this.k == false) goto L34;
        k();
        SeatItem r5 = r6.get(r6.size() - 1);
        if ((r5 instanceof PickMeSeatItem) == false) goto L33;
        PickMeSeatItem r7 = (PickMeSeatItem) r5;
        r7.setVipSeat(true);
        r7.setManagerSeat(false);
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r8 = this.j;
        if (r8 == null) goto L33;
        r8.d(r7);
    L33:
        int r9 = r6.size() - 1;
    L35:
        r6 = r6.subList(1, r9);
    L36:
        p(r6);
        return;
    L34:
        r9 = r6.size();
        goto L35
    L16:
        if (this.k == true) goto L21;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r10 = this.h;
        if (r10 == null) goto L36;
        r10.e();
        goto L36
    L12:
        r1 = false;
        goto L13
    L8:
        r0 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r17) {
        HashMap r2 = new HashMap();
        HashMap r3 = new HashMap();
        int r9 = 0;
        if (this.i == false) goto L18;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r4 = this.h;
        if (r4 == null) goto L7;
        Boolean r5 = Boolean.valueOf(r4.b());
    L9:
        if (com.yy.appbase.extension.a.a(r5) == false) goto L18;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r6 = this.h;
        if (r6 == null) goto L18;
        d r7 = r6.a();
        if (r7 == null) goto L18;
        PickMeSeatItem r11 = (PickMeSeatItem) r7.getData();
        if (r11 == null) goto L17;
        int[] r12 = new int[2];
        View r13 = r7.E();
        Intrinsics.checkNotNullExpressionValue(r13, "it.avatar");
        com.yy.weight.f.a.a(r13, r17, r12);
        l(r12, r7, r13);
        Point r8 = new Point(r12[0], r12[1]);
        r2.put(0, r8);
        r3.put(Long.valueOf(r11.uid), r8);
    L17:
        int r10 = 1;
    L20:
        if (this.k == false) goto L34;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r14 = this.j;
        if (r14 == null) goto L24;
        Boolean r15 = Boolean.valueOf(r14.b());
    L26:
        if (com.yy.appbase.extension.a.a(r15) == false) goto L34;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r16 = this.j;
        if (r16 == null) goto L34;
        d r18 = r16.a();
        if (r18 == null) goto L34;
        PickMeSeatItem r19 = (PickMeSeatItem) r18.getData();
        if (r19 == null) goto L34;
        int[] r110 = new int[2];
        View r111 = r18.E();
        Intrinsics.checkNotNullExpressionValue(r111, "it.avatar");
        com.yy.weight.f.a.a(r111, r17, r110);
        l(r110, r18, r111);
        Point r20 = new Point(r110[0], r110[1]);
        r2.put(0, r20);
        r3.put(Long.valueOf(r19.uid), r20);
        goto L34
    L24:
        r15 = null;
    L34:
        List<?> r21 = this.l.s();
        Intrinsics.checkNotNullExpressionValue(r21, "mAdapter.items");
        CustomRecyclerView r112 = this.g;
        if (r112 == null) goto L58;
        int[] r22 = new int[2];
        Intrinsics.e(r112);
        RecyclerView.m r113 = r112.getLayoutManager();
        if (r113 != null) goto L39;
        return r3;
    L39:
        int r114 = r113.getChildCount();
        int r115 = 0;
    L40:
        if (r115 >= r114) goto L47;
        View r116 = r113.getChildAt(r115);
        CustomRecyclerView r117 = this.g;
        Intrinsics.e(r117);
        Intrinsics.e(r116);
        RecyclerView.a0 r118 = r117.getChildViewHolder(r116);
        if ((r118 instanceof h) == false) goto L46;
        h r119 = (h) r118;
        if (r119.getData() == 0) goto L46;
        View r120 = r119.E();
        Intrinsics.checkNotNullExpressionValue(r120, "holder.avatar");
        com.yy.weight.f.a.a(r120, r17, r22);
        l(r22, r118, r120);
        r2.put(Integer.valueOf(r115 + r10), new Point(r22[0], r22[1]));
    L46:
        r115 = r115 + 1;
        goto L40
    L47:
        int r1 = r21.size();
    L48:
        if (r9 >= r1) goto L58;
        Object r23 = r21.get(r9);
        if ((r23 instanceof SeatItem) == false) goto L52;
        SeatItem r24 = (SeatItem) r23;
    L53:
        Point r25 = (Point) r2.get(Integer.valueOf(r9 + r10));
        if (r24 == null) goto L57;
        if (r25 == null) goto L57;
        r3.put(Long.valueOf(r24.uid), r25);
    L57:
        r9 = r9 + 1;
        goto L48
    L52:
        r24 = null;
    L58:
        return r3;
    L7:
        r5 = null;
    L18:
        r10 = 0;
        goto L20
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, @Nullable String r4) {
        if (this.g == null) goto L8;
        RecyclerView.a0 r5 = m(r2);
        if ((r5 instanceof h) == false) goto L9;
        ((h) r5).U(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        if (this.g == null) goto L8;
        RecyclerView.a0 r3 = m(r2);
        if ((r3 instanceof h) == false) goto L9;
        ((h) r3).j0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(final int r2, @Nullable final SeatItem r3) {
        if (this.g != null) goto L6;
        m.l(com.yy.appbase.extensions.b.a(this), "updateSeats view null!", new Object[0]);
        return;
    L6:
        Runnable r0 = new f(this, r2, r3);
        CustomRecyclerView r4 = this.g;
        Intrinsics.e(r4);
        if (r4.isComputingLayout() == false) goto L9;
        CustomRecyclerView r5 = this.g;
        Intrinsics.e(r5);
        r5.post(r0);
        return;
    L9:
        r0.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        if (this.g == null) goto L8;
        RecyclerView.a0 r3 = m(r2);
        if ((r3 instanceof h) == false) goto L9;
        ((h) r3).l0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r2, @Nullable ViewGroup r3) {
        if (this.g == null) goto L5;
        return;
    L5:
        this.f = r3;
        View.inflate(r2, R.layout.voice_room_stage_channel, r3);
        if (r3 == null) goto L16;
        CustomRecyclerView r4 = (CustomRecyclerView) r3.findViewById(R.id.seat_list);
        if (r4 == null) goto L17;
        this.g = r4;
        RecyclerView.m r5 = r4.getLayoutManager();
        if (r5 == null) goto L14;
        r5.setItemPrefetchEnabled(false);
    L14:
        r4.setHasFixedSize(true);
        r4.setItemAnimator(null);
        r4.setNestedScrollingEnabled(false);
        r4.addItemDecoration(new b(r4, this));
        r4.setAdapter(this.l);
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CustomRecyclerView r0 = this.g;
        if (r0 != null) goto L5;
    L12:
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r1 = this.h;
        if (r1 == null) goto L17;
        d r2 = r1.a();
        if (r2 == null) goto L17;
        r2.destroy();
    L17:
        this.h = null;
        this.f = null;
        this.i = false;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r3 = this.j;
        if (r3 == null) goto L22;
        d r4 = r3.a();
        if (r4 == null) goto L22;
        r4.destroy();
    L22:
        this.j = null;
        this.k = false;
        return;
    L5:
        if (r0.getChildCount() <= 0) goto L12;
        CustomRecyclerView r5 = this.g;
        Intrinsics.e(r5);
        int r6 = r5.getChildCount();
        int r7 = 0;
    L7:
        if (r7 >= r6) goto L12;
        CustomRecyclerView r8 = this.g;
        Intrinsics.e(r8);
        View r9 = r8.getChildAt(r7);
        CustomRecyclerView r10 = this.g;
        Intrinsics.e(r10);
        RecyclerView.a0 r11 = r10.getChildViewHolder(r9);
        if ((r11 instanceof d) == false) goto L11;
        ((d) r11).destroy();
    L11:
        r7 = r7 + 1;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        CustomRecyclerView r0 = this.g;
        if (r0 != null) goto L7;
        return 8;
    L7:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull final List<SeatItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "seatItems");
        if (this.g != null) goto L6;
        m.l(com.yy.appbase.extensions.b.a(this), "updateSeats view null!", new Object[0]);
        return;
    L6:
        Runnable r0 = new e(this, r3);
        CustomRecyclerView r4 = this.g;
        Intrinsics.e(r4);
        if (r4.isComputingLayout() == false) goto L9;
        CustomRecyclerView r5 = this.g;
        Intrinsics.e(r5);
        r5.post(r0);
        return;
    L9:
        r0.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Nullable
    public final com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b n() {
        if (this.i == true) goto L5;
        return null;
    L5:
        return this.h;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void o() {
        if (this.i == false) goto L8;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r0 = this.h;
        if (r0 == null) goto L8;
        r0.c();
    L8:
        if (this.k == false) goto L12;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r1 = this.j;
        if (r1 == null) goto L12;
        r1.c();
    L12:
        this.l.notifyDataSetChanged();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r2) {
        if (r2 == null) goto L7;
        CustomRecyclerView r0 = this.g;
        if (r0 == null) goto L8;
        r0.addOnLayoutChangeListener(r2);
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.a(this, r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r3) {
        if (this.i == false) goto L5;
    L11:
        if (r3 != 0) goto L18;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.b r4 = this.h;
        if (r4 == null) goto L31;
        d r5 = r4.a();
        if (r5 != null) goto L33;
        return null;
    L33:
        return r5.itemView;
    L31:
        return null;
    L18:
        if (this.k == true) goto L20;
    L26:
        int r6 = Math.max(r3 - 1, 0);
        CustomRecyclerView r0 = this.g;
        if (r0 != null) goto L29;
        return null;
    L29:
        return r0.getChildAt(r6);
    L20:
        if (r3 != 9) goto L26;
        com.yy.hiyo.channel.plugins.pickme.seat.wrapper.ext.e r7 = this.j;
        if (r7 == null) goto L34;
        r5 = r7.a();
        if (r5 != null) goto L33;
        return null;
    L34:
        return null;
    L5:
        if (this.k == true) goto L11;
        CustomRecyclerView r1 = this.g;
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.getChildAt(r3);
    }
}
