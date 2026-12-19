package com.yy.hiyo.channel.plugins.chat.seat;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends com.yy.hiyo.channel.component.seat.seatview.h {

    @NotNull
    public static final a o = null;

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> g;

    @NotNull
    private final k.a h;
    private int i;

    @Nullable
    private View j;

    @Nullable
    private CustomRecyclerView k;

    @Nullable
    private me.drakeet.multitype.f l;

    @NotNull
    private List<SeatItem> m;
    private int n;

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
        private int c;
        final /* synthetic */ g d;

        b(g r3) {
            this.d = r3;
            this.a = w0.d(4.0f);
            this.b = w0.d(2.0f);
            this.c = w0.d(7.5f);
            CustomRecyclerView r4 = g.o(r3);
            if (r4 == null) goto L6;
            int r0 = this.c;
            r4.setPadding(r0, 0, r0, 0);
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r8, @NotNull View r9, @NotNull RecyclerView r10, @NotNull RecyclerView.x r11) {
            Intrinsics.checkNotNullParameter(r8, "outRect");
            Intrinsics.checkNotNullParameter(r9, "view");
            Intrinsics.checkNotNullParameter(r10, "parent");
            Intrinsics.checkNotNullParameter(r11, "state");
            int r12 = this.d.p().getChannel().T2().qf();
            int r13 = r10.getChildAdapterPosition(r9);
            if (r12 == 4) goto L6;
            if (r12 == 5) goto L6;
        L9:
            r8.top = this.a;
            int r14 = this.b;
            r8.left = r14;
            r8.right = r14;
            r8.bottom = 0;
            return;
        L6:
            if (r13 != 0) goto L8;
        L11:
            if (r12 != 4) goto L13;
            int r3 = 2;
        L14:
            RecyclerView.m r4 = r10.getLayoutManager();
            if ((r4 instanceof GridLayoutManager) == false) goto L17;
            GridLayoutManager r5 = (GridLayoutManager) r4;
        L18:
            if (r5 != null) goto L20;
            return;
        L20:
            int r6 = r5.k();
            int r7 = (r10.getMeasuredWidth() - r10.getPaddingStart()) - r10.getPaddingEnd();
            if (r12 != 4) goto L23;
            float r15 = 56.0f;
        L24:
            int r16 = w0.d(r15);
            int r17 = r7 / r6;
            int r1 = r17 - r16;
            if (r12 != 5) goto L27;
            r1 = w0.d(35.0f);
        L27:
            int r18 = ((r17 * r3) - r16) - this.b;
            if (r1 <= 0) goto L30;
            r18 = r18 - r1;
        L30:
            if (r13 != 0) goto L35;
            if (e0.f() == true) goto L37;
        L36:
            r8.set(0, 0, r18, 0);
            return;
        L37:
            r8.set(r18, 0, 0, 0);
            return;
        L35:
            if (e0.f() == false) goto L37;
        L23:
            r15 = 50.0f;
            goto L24
        L17:
            r5 = null;
            goto L18
        L13:
            r3 = 5;
            goto L14
        L8:
            if (r13 == 1) goto L11;
            goto L9
        }
    }

    public static final class c extends GridLayoutManager.b {
        private final int a;

        c(g r1) {
            this.a = r1.p().getChannel().T2().qf();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r5) {
            int r0 = this.a;
            if (r0 != 4) goto L9;
            if (r5 == 0) goto L7;
            if (r5 != 1) goto L9;
        L7:
            return 2;
        L9:
            if (r0 != 5) goto L14;
            if (r5 == 0) goto L13;
            if (r5 == 1) goto L13;
            return 2;
        L13:
            return 5;
        L14:
            return 1;
        }
    }

    static {
        o = new a(null);
    }

    public g(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull k.a r3) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.g = r2;
        this.h = r3;
        this.i = 4;
        this.m = new ArrayList();
        this.n = -1;
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f();
        this.l = r4;
        r4.setHasStableIds(true);
    }

    public static /* synthetic */ void m(boolean r0, g r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void n(int r0, g r1) {
        s(r0, r1);
    }

    public static final /* synthetic */ CustomRecyclerView o(g r0) {
        return r0.k;
    }

    private final void q() {
        int r0 = this.g.getChannel().T2().qf();
        m.l("ChatSeatViewWrapper", "innerUpdateSeatPattern seatPattern " + r0, new Object[0]);
        CustomRecyclerView r1 = this.k;
        RecyclerView.m r2 = null;
        if (r1 == null) goto L5;
        RecyclerView.m r3 = r1.getLayoutManager();
    L7:
        if ((r3 instanceof GridLayoutManager) == false) goto L30;
        int r4 = 5;
        if (r0 != 1) goto L11;
    L18:
        r4 = 4;
    L19:
        this.i = r4;
        CustomRecyclerView r5 = this.k;
        if (r5 == null) goto L22;
        RecyclerView.m r6 = r5.getLayoutManager();
    L23:
        Intrinsics.f(r6, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r6).s(this.i);
        CustomRecyclerView r7 = this.k;
        if (r7 == null) goto L26;
        r2 = r7.getLayoutManager();
    L26:
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r2).t(new c(this));
        me.drakeet.multitype.f r8 = this.l;
        if (r8 == null) goto L31;
        r8.notifyDataSetChanged();
        return;
    L31:
        return;
    L22:
        r6 = null;
        goto L23
    L11:
        if (r0 == 2) goto L19;
        if (r0 == 3) goto L18;
        if (r0 == 4) goto L18;
        if (r0 != 5) goto L18;
        r4 = 10;
        goto L19
    L30:
        return;
    L5:
        r3 = null;
        goto L7
    }

    private static final void s(int r1, g r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        me.drakeet.multitype.f r0 = r2.l;
        if (r0 == null) goto L5;
        int r3 = r0.getItemCount();
    L6:
        if (r1 < r3) goto L8;
        return;
    L8:
        me.drakeet.multitype.f r4 = r2.l;
        if (r4 == null) goto L11;
        Intrinsics.e(r4);
        r4.notifyItemChanged(r1);
    L11:
        CustomRecyclerView r5 = r2.k;
        if (r5 == null) goto L15;
        Intrinsics.e(r5);
        r5.requestLayout();
        return;
    L15:
        return;
    L5:
        r3 = 8;
        goto L6
    }

    private static final void v(boolean r3, g r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        m.l("ChatSeatViewWrapper", "real updateSeats", new Object[0]);
        if (r3 == false) goto L5;
        r4.q();
    L5:
        me.drakeet.multitype.f r5 = r4.l;
        if (r5 == null) goto L8;
        Intrinsics.e(r5);
        r5.y(r4.m);
        me.drakeet.multitype.f r6 = r4.l;
        Intrinsics.e(r6);
        r6.notifyDataSetChanged();
    L8:
        CustomRecyclerView r7 = r4.k;
        if (r7 == null) goto L12;
        Intrinsics.e(r7);
        r7.requestLayout();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r13) {
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        me.drakeet.multitype.f r2 = this.l;
        Intrinsics.e(r2);
        List<?> r3 = r2.s();
        Intrinsics.checkNotNullExpressionValue(r3, "mAdapter!!.items");
        CustomRecyclerView r4 = this.k;
        if (r4 == null) goto L22;
        int[] r5 = new int[2];
        Intrinsics.e(r4);
        RecyclerView.m r6 = r4.getLayoutManager();
        Intrinsics.e(r6);
        int r7 = r6.getChildCount();
        int r8 = 0;
    L6:
        if (r8 >= r7) goto L13;
        View r9 = r6.getChildAt(r8);
        CustomRecyclerView r10 = this.k;
        Intrinsics.e(r10);
        Intrinsics.e(r9);
        RecyclerView.a0 r11 = r10.getChildViewHolder(r9);
        if ((r11 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L12;
        com.yy.hiyo.channel.component.seat.holder.h r12 = (com.yy.hiyo.channel.component.seat.holder.h) r11;
        if (r12.getData() == 0) goto L12;
        CircleImageView r14 = r12.E();
        Intrinsics.checkNotNullExpressionValue(r14, "holder.avatar");
        com.yy.weight.f.a.a(r14, r13, r5);
        r0.put(Integer.valueOf(r8), new Point(r5[0], r5[1]));
    L12:
        r8 = r8 + 1;
        goto L6
    L13:
        int r15 = r3.size();
        int r16 = 0;
    L14:
        if (r16 >= r15) goto L22;
        Object r17 = r3.get(r16);
        if ((r17 instanceof SeatItem) == false) goto L21;
        Long r18 = Long.valueOf(((SeatItem) r17).uid);
        Point r19 = (Point) r0.get(Integer.valueOf(r16));
        if (r19 != null) goto L20;
        r19 = new Point(r5[0], r5[1]);
    L20:
        r1.put(r18, r19);
    L21:
        r16 = r16 + 1;
    L22:
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, @Nullable String r4) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r5 = r0.findViewHolderForAdapterPosition(r2);
        if ((r5 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L9;
        ((com.yy.hiyo.channel.component.seat.holder.h) r5).U(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof d) == false) goto L9;
        ((d) r3).j0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    public void W7(final int r1, @Nullable SeatItem r2) {
        Runnable r3 = new e(r1, this);
        CustomRecyclerView r4 = this.k;
        Intrinsics.e(r4);
        if (r4.isComputingLayout() == false) goto L5;
        CustomRecyclerView r5 = this.k;
        Intrinsics.e(r5);
        r5.post(r3);
        return;
    L5:
        r3.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof d) == false) goto L9;
        ((d) r3).l0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r3, @Nullable ViewGroup r4) {
        if (this.k == null) goto L5;
        return;
    L5:
        this.j = View.inflate(r3, R.layout.chat_room_stage_channel, r4);
        Intrinsics.e(r4);
        CustomRecyclerView r5 = (CustomRecyclerView) r4.findViewById(R.id.seat_list);
        this.k = r5;
        if (r5 == null) goto L9;
        r5.setAdapter(this.l);
    L9:
        GridLayoutManager r6 = new GridLayoutManager(r3, this.i);
        r6.setOrientation(1);
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L13;
        r0.setLayoutManager(r6);
    L13:
        q();
        CustomRecyclerView r7 = this.k;
        if (r7 == null) goto L16;
        RecyclerView.m r8 = r7.getLayoutManager();
    L17:
        Intrinsics.e(r8);
        r8.setItemPrefetchEnabled(false);
        CustomRecyclerView r9 = this.k;
        if (r9 == null) goto L20;
        r9.setHasFixedSize(true);
    L20:
        CustomRecyclerView r10 = this.k;
        if (r10 == null) goto L24;
        r10.setItemAnimator(null);
    L24:
        CustomRecyclerView r11 = this.k;
        if (r11 == null) goto L28;
        r11.setNestedScrollingEnabled(false);
    L28:
        CustomRecyclerView r12 = this.k;
        if (r12 == null) goto L32;
        r12.addItemDecoration(new b(this));
        return;
    L32:
        return;
    L16:
        r8 = null;
        goto L17
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.getChildCount() <= 0) goto L16;
        int r1 = 0;
        CustomRecyclerView r2 = this.k;
        Intrinsics.e(r2);
        int r3 = r2.getChildCount();
    L7:
        if (r1 >= r3) goto L17;
        CustomRecyclerView r4 = this.k;
        Intrinsics.e(r4);
        View r5 = r4.getChildAt(r1);
        CustomRecyclerView r6 = this.k;
        Intrinsics.e(r6);
        RecyclerView.a0 r7 = r6.getChildViewHolder(r5);
        if ((r7 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L11;
        ((com.yy.hiyo.channel.component.seat.holder.h) r7).destroy();
    L11:
        r1 = r1 + 1;
        goto L7
    L17:
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return w0.d(50.0f);
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        CustomRecyclerView r0 = this.k;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h
    @Nullable
    public me.drakeet.multitype.f i() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull List<SeatItem> r5) {
        Intrinsics.checkNotNullParameter(r5, "seatItems");
        final boolean r0 = false;
        m.l("ChatSeatViewWrapper", "start updateSeats", new Object[0]);
        this.m.clear();
        this.m.addAll(r5);
        int r6 = this.g.getChannel().T2().qf();
        if (r6 == this.n) goto L5;
        r0 = true;
    L5:
        this.n = r6;
        Runnable r7 = new f(r0, this);
        CustomRecyclerView r1 = this.k;
        Intrinsics.e(r1);
        if (r1.isComputingLayout() == false) goto L8;
        CustomRecyclerView r2 = this.k;
        Intrinsics.e(r2);
        r2.post(r7);
        return;
    L8:
        r7.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    @Nullable
    public YYPlaceHolderView n2(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.component.seat.holder.h) == true) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.channel.component.seat.holder.h) r3).I();
    L8:
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> p() {
        return this.g;
    }

    public final boolean r() {
        int r0 = this.g.getChannel().T2().qf();
        int r1 = this.n;
        if (r1 != 4) goto L6;
        if (r0 != 2) goto L6;
        return false;
    L6:
        if (r1 != 2) goto L10;
        if (r0 != 4) goto L10;
        return false;
    L10:
        if (r1 != 5) goto L13;
        if (r0 != 3) goto L13;
        return false;
    L13:
        if (r1 != 3) goto L16;
        if (r0 != 5) goto L18;
        return false;
    L18:
        return true;
    L16:
        return true;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1) {
    }

    public final void u() {
        m.l("ChatSeatViewWrapper", "updateSeatPattern", new Object[0]);
        int r1 = this.g.getChannel().T2().qf();
        if (r1 != this.n) goto L6;
        m.l("ChatSeatViewWrapper", "same with mCurPattern and return", new Object[0]);
        return;
    L6:
        this.n = r1;
        q();
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getChildAt(r2);
    }
}
