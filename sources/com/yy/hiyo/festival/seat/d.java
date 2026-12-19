package com.yy.hiyo.festival.seat;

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
import com.yy.hiyo.channel.component.seat.seatview.h;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends h {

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
    private f l;

    @NotNull
    private List<SeatItem> m;

    @NotNull
    private List<SeatItem> n;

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
        final /* synthetic */ d c;

        b(d r1) {
            this.c = r1;
            this.a = w0.d(4.0f);
            this.b = w0.d(2.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r17, @NotNull View r18, @NotNull RecyclerView r19, @NotNull RecyclerView.x r20) {
            Intrinsics.checkNotNullParameter(r17, "outRect");
            Intrinsics.checkNotNullParameter(r18, "view");
            Intrinsics.checkNotNullParameter(r19, "parent");
            Intrinsics.checkNotNullParameter(r20, "state");
            int r4 = this.c.p().getChannel().T2().qf();
            int r2 = r19.getChildAdapterPosition(r18);
            if (r4 != 7) goto L24;
            if (r2 == 0) goto L7;
            if (r2 != 1) goto L24;
        L7:
            RecyclerView.m r5 = r19.getLayoutManager();
            if ((r5 instanceof GridLayoutManager) == false) goto L10;
            GridLayoutManager r6 = (GridLayoutManager) r5;
        L11:
            if (r6 != null) goto L13;
            return;
        L13:
            int r7 = r6.k();
            int r8 = (r19.getMeasuredWidth() - r19.getPaddingStart()) - r19.getPaddingEnd();
            int r3 = w0.d(50.0f);
            int r9 = r8 / r7;
            int r10 = w0.d(35.0f);
            int r11 = (((r9 * 2) - r3) - this.b) - r10;
            if (r2 != 0) goto L19;
            if (e0.f() == true) goto L21;
        L20:
            r17.set(0, this.a, r11, 0);
            return;
        L21:
            r17.set(r11, this.a, 0, 0);
            return;
        L19:
            if (e0.f() == false) goto L21;
        L10:
            r6 = null;
        L24:
            if (r4 != 7) goto L26;
            if (r2 <= 1) goto L26;
        L28:
            boolean r12 = true;
        L31:
            if (r4 != 7) goto L34;
            if (r2 == 2) goto L37;
            if (r2 != 6) goto L34;
        L37:
            boolean r14 = true;
        L40:
            if (r4 != 7) goto L43;
            if (r2 == 3) goto L46;
            if (r2 != 7) goto L43;
        L46:
            boolean r13 = true;
        L49:
            if (r4 != 7) goto L53;
            if (r2 != 5) goto L52;
        L56:
            boolean r15 = true;
        L58:
            if (r4 != 7) goto L61;
            if (r2 == 4) goto L64;
            if (r2 != 8) goto L61;
        L64:
            boolean r16 = true;
        L66:
            if (r12 == false) goto L92;
            RecyclerView.m r21 = r19.getLayoutManager();
            if ((r21 instanceof GridLayoutManager) == false) goto L70;
            GridLayoutManager r22 = (GridLayoutManager) r21;
        L71:
            if (r22 != null) goto L73;
            return;
        L73:
            int r23 = r22.k();
            int r24 = (((r19.getMeasuredWidth() - r19.getPaddingStart()) - r19.getPaddingEnd()) - (w0.d(50.0f) * r23)) / r23;
            int r25 = r24 * 4;
            int r26 = r24 - ((r25 * 12) / 82);
            int r27 = ((r25 * 45) / 82) - r24;
            if (e0.f() == false) goto L83;
            if (r14 == false) goto L77;
        L76:
            r17.set(0, this.a, r26, 0);
            return;
        L77:
            if (r15 == true) goto L84;
            if (r13 == false) goto L81;
        L80:
            r17.set(0, this.a, r27, 0);
            return;
        L81:
            if (r16 == false) goto L96;
        L88:
            r17.set(r27, this.a, 0, 0);
            return;
        L96:
            return;
        L84:
            r17.set(r26, this.a, 0, 0);
            return;
        L83:
            if (r14 == true) goto L84;
            if (r15 == true) goto L76;
            if (r13 == true) goto L88;
            if (r16 == true) goto L80;
            return;
        L70:
            r22 = null;
            goto L71
        L92:
            r17.top = this.a;
            return;
        L61:
            if (r4 != 6) goto L65;
            if (r2 == 3) goto L64;
            if (r2 == 7) goto L64;
        L65:
            r16 = false;
            goto L66
        L52:
            if (r2 == 9) goto L56;
        L53:
            if (r4 != 6) goto L57;
            if (r2 == 4) goto L56;
            if (r2 == 8) goto L56;
        L57:
            r15 = false;
        L43:
            if (r4 != 6) goto L47;
            if (r2 == 2) goto L46;
            if (r2 == 6) goto L46;
        L47:
            r13 = false;
        L34:
            if (r4 != 6) goto L38;
            if (r2 == 1) goto L37;
            if (r2 == 5) goto L37;
        L38:
            r14 = false;
        L26:
            if (r4 != 6) goto L29;
            if (r2 > 0) goto L28;
        L29:
            r12 = false;
            goto L31
        }
    }

    public static final class c extends GridLayoutManager.b {
        private final int a;

        c(d r1) {
            this.a = r1.p().getChannel().T2().qf();
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r4) {
            int r0 = this.a;
            if (r0 == 6) goto L5;
            if (r0 == 0) goto L5;
        L9:
            if (r0 != 7) goto L15;
            if (r4 == 0) goto L13;
            if (r4 != 1) goto L15;
            return 2;
        L13:
            return 2;
        L15:
            return 1;
        L5:
            if (r4 != 0) goto L9;
            return 4;
        }
    }

    static {
        o = new a(null);
    }

    public d(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull k.a r3) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.g = r2;
        this.h = r3;
        this.i = 4;
        this.m = new ArrayList();
        this.n = new ArrayList();
        f r4 = new f();
        this.l = r4;
        r4.setHasStableIds(true);
    }

    public static /* synthetic */ void m(d r0) {
        u(r0);
    }

    public static /* synthetic */ void n(int r0, d r1) {
        q(r0, r1);
    }

    private final int o(int r6) {
        Iterator<T> r0 = this.n.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L12;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L9;
        r.v();
    L9:
        if ((r6 + 1) == ((SeatItem) r2).index) goto L10;
        r1 = r3;
        goto L4
    L10:
        return r1;
    L12:
        return r6;
    }

    private static final void q(int r1, d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f r0 = r2.l;
        if (r0 == null) goto L5;
        int r3 = r0.getItemCount();
    L6:
        if (r1 < r3) goto L8;
        return;
    L8:
        f r4 = r2.l;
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

    private final void r() {
        m.l("FestivalSeatViewWrapper", "updateSeatItems sourceItems.size:" + this.m.size(), new Object[0]);
        if ((!this.m.isEmpty()) == false) goto L16;
        this.n.clear();
        int r0 = this.g.getChannel().T2().qf();
        m.l("FestivalSeatViewWrapper", "updateSeatItems mSeatPattern:" + r0, new Object[0]);
        if (r0 != 0) goto L7;
    L12:
        SeatItem r1 = (SeatItem) r.t0(this.m);
        List<SeatItem> r2 = this.m;
        List<SeatItem> r3 = r2.subList(0, r2.size() - 1);
        this.n.add(r1);
    L13:
        List<SeatItem> r4 = this.n;
    L14:
        r4.addAll(r3);
        return;
    L7:
        if (r0 == 6) goto L12;
        if (r0 == 7) goto L11;
        r4 = this.n;
        r3 = this.m;
        goto L14
    L11:
        List<SeatItem> r5 = this.m;
        List<SeatItem> r6 = r5.subList(r5.size() - 2, this.m.size());
        List<SeatItem> r7 = this.m;
        r3 = r7.subList(0, r7.size() - 2);
        this.n.addAll(r6);
        goto L13
    }

    private static final void u(d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f r0 = r2.l;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.y(r2.n);
        f r1 = r2.l;
        Intrinsics.e(r1);
        r1.notifyDataSetChanged();
    L5:
        CustomRecyclerView r3 = r2.k;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        r3.requestLayout();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r13) {
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        f r2 = this.l;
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
        if ((r11 instanceof com.yy.hiyo.festival.seat.a) == false) goto L12;
        com.yy.hiyo.festival.seat.a r12 = (com.yy.hiyo.festival.seat.a) r11;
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
        RecyclerView.a0 r5 = r0.findViewHolderForAdapterPosition(o(r2));
        if ((r5 instanceof com.yy.hiyo.festival.seat.a) == false) goto L9;
        ((com.yy.hiyo.festival.seat.a) r5).U(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(o(r2));
        if ((r3 instanceof com.yy.hiyo.festival.seat.a) == false) goto L9;
        ((com.yy.hiyo.festival.seat.a) r3).j0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    public void W7(final int r1, @Nullable SeatItem r2) {
        Runnable r3 = new com.yy.hiyo.festival.seat.c(r1, this);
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
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(o(r2));
        if ((r3 instanceof com.yy.hiyo.festival.seat.a) == false) goto L9;
        ((com.yy.hiyo.festival.seat.a) r3).l0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r4, @Nullable ViewGroup r5) {
        if (this.k == null) goto L5;
        return;
    L5:
        this.j = View.inflate(r4, R.layout.festival_room_stage_channel, r5);
        Intrinsics.e(r5);
        this.k = (CustomRecyclerView) r5.findViewById(R.id.seat_list);
        GridLayoutManager r6 = new GridLayoutManager(r4, this.i);
        r6.setOrientation(1);
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L9;
        r0.setLayoutManager(r6);
    L9:
        m.l("FestivalSeatViewWrapper", "createView and updateSeatPattern", new Object[0]);
        s();
        CustomRecyclerView r1 = this.k;
        if (r1 == null) goto L12;
        RecyclerView.m r2 = r1.getLayoutManager();
    L13:
        Intrinsics.e(r2);
        r2.setItemPrefetchEnabled(false);
        CustomRecyclerView r3 = this.k;
        if (r3 == null) goto L16;
        r3.setHasFixedSize(true);
    L16:
        CustomRecyclerView r7 = this.k;
        if (r7 == null) goto L20;
        r7.setItemAnimator(null);
    L20:
        CustomRecyclerView r8 = this.k;
        if (r8 == null) goto L24;
        r8.setNestedScrollingEnabled(false);
    L24:
        CustomRecyclerView r9 = this.k;
        if (r9 == null) goto L27;
        r9.addItemDecoration(new b(this));
    L27:
        CustomRecyclerView r10 = this.k;
        if (r10 == null) goto L32;
        r10.setAdapter(this.l);
        return;
    L32:
        return;
    L12:
        r2 = null;
        goto L13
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
        if ((r7 instanceof com.yy.hiyo.festival.seat.a) == false) goto L11;
        ((com.yy.hiyo.festival.seat.a) r7).destroy();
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
    public f i() {
        return this.l;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull List<SeatItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "seatItems");
        this.m.clear();
        this.m.addAll(r3);
        m.l("FestivalSeatViewWrapper", "updateSeats and updateSeatPattern", new Object[0]);
        s();
        Runnable r4 = new com.yy.hiyo.festival.seat.b(this);
        CustomRecyclerView r0 = this.k;
        Intrinsics.e(r0);
        if (r0.isComputingLayout() == false) goto L5;
        CustomRecyclerView r1 = this.k;
        Intrinsics.e(r1);
        r1.post(r4);
        return;
    L5:
        r4.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    @Nullable
    public YYPlaceHolderView n2(int r2) {
        CustomRecyclerView r0 = this.k;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(o(r2));
        if ((r3 instanceof com.yy.hiyo.festival.seat.a) == true) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.festival.seat.a) r3).I();
    L8:
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> p() {
        return this.g;
    }

    public final void s() {
        r();
        CustomRecyclerView r0 = this.k;
        RecyclerView.m r1 = null;
        if (r0 == null) goto L5;
        RecyclerView.m r2 = r0.getLayoutManager();
    L7:
        if ((r2 instanceof GridLayoutManager) == false) goto L19;
        this.i = 4;
        CustomRecyclerView r3 = this.k;
        if (r3 == null) goto L11;
        RecyclerView.m r4 = r3.getLayoutManager();
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r4).s(this.i);
        CustomRecyclerView r5 = this.k;
        if (r5 == null) goto L15;
        r1 = r5.getLayoutManager();
    L15:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r1).t(new c(this));
        f r6 = this.l;
        if (r6 == null) goto L20;
        r6.notifyDataSetChanged();
        return;
    L20:
        return;
    L11:
        r4 = null;
        goto L12
    L19:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.seat.seatview.h, com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1) {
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
