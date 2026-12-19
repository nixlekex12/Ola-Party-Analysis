package com.yy.hiyo.channel.plugins.teamup.seat;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.hiyo.mvp.base.e;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements com.yy.hiyo.channel.component.seat.b {

    @NotNull
    public static final a j = null;
    private static final int k = 0;

    @NotNull
    private final k.a a;
    private int b;
    private int c;

    @Nullable
    private View d;

    @Nullable
    private CustomRecyclerView f;

    @Nullable
    private f g;

    @Nullable
    private i h;

    @NotNull
    private List<SeatItem> i;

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

        b(d r3) {
            this.a = w0.d(4.0f);
            this.b = w0.d(2.0f);
            this.c = w0.d(7.5f);
            CustomRecyclerView r4 = d.c(r3);
            if (r4 == null) goto L6;
            int r0 = this.c;
            r4.setPadding(r0, 0, r0, 0);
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

    static {
        j = new a(null);
        k = x0.d(R.dimen.seat_item_size);
    }

    public d(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull k.a r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r3;
        this.b = r4;
        this.c = 4;
        this.i = new ArrayList();
        f r5 = new f();
        this.g = r5;
        r5.setHasStableIds(true);
    }

    public static /* synthetic */ void a(d r0) {
        h(r0);
    }

    public static /* synthetic */ void b(int r0, d r1) {
        g(r0, r1);
    }

    public static final /* synthetic */ CustomRecyclerView c(d r0) {
        return r0.f;
    }

    private static final void g(int r1, d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f r0 = r2.g;
        if (r0 == null) goto L5;
        int r3 = r0.getItemCount();
    L6:
        if (r1 < r3) goto L8;
        return;
    L8:
        f r4 = r2.g;
        if (r4 == null) goto L11;
        Intrinsics.e(r4);
        r4.notifyItemChanged(r1);
    L11:
        CustomRecyclerView r5 = r2.f;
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

    private static final void h(d r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        f r0 = r2.g;
        if (r0 == null) goto L5;
        Intrinsics.e(r0);
        r0.y(r2.i);
        f r1 = r2.g;
        Intrinsics.e(r1);
        r1.notifyDataSetChanged();
    L5:
        CustomRecyclerView r3 = r2.f;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        r3.requestLayout();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r13) {
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        f r2 = this.g;
        Intrinsics.e(r2);
        List<?> r3 = r2.s();
        Intrinsics.checkNotNullExpressionValue(r3, "mAdapter!!.items");
        CustomRecyclerView r4 = this.f;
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
        CustomRecyclerView r10 = this.f;
        Intrinsics.e(r10);
        Intrinsics.e(r9);
        RecyclerView.a0 r11 = r10.getChildViewHolder(r9);
        if ((r11 instanceof h) == false) goto L12;
        h r12 = (h) r11;
        if (r12.getData() == 0) goto L12;
        CircleImageView r14 = r12.E();
        Intrinsics.checkNotNullExpressionValue(r14, "holder as SeatItemHolder<*>).avatar");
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

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, @Nullable String r4) {
        CustomRecyclerView r0 = this.f;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r5 = r0.findViewHolderForAdapterPosition(r2);
        if ((r5 instanceof h) == false) goto L9;
        ((h) r5).U(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        CustomRecyclerView r0 = this.f;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.plugins.teamup.seat.a) == false) goto L9;
        ((com.yy.hiyo.channel.plugins.teamup.seat.a) r3).j0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(final int r1, @Nullable SeatItem r2) {
        Runnable r3 = new c(r1, this);
        CustomRecyclerView r4 = this.f;
        Intrinsics.e(r4);
        if (r4.isComputingLayout() == false) goto L5;
        CustomRecyclerView r5 = this.f;
        Intrinsics.e(r5);
        r5.post(r3);
        return;
    L5:
        r3.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        CustomRecyclerView r0 = this.f;
        if (r0 == null) goto L8;
        Intrinsics.e(r0);
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.plugins.teamup.seat.a) == false) goto L9;
        ((com.yy.hiyo.channel.plugins.teamup.seat.a) r3).l0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(@Nullable Context r3, @Nullable ViewGroup r4) {
        if (this.f == null) goto L5;
        return;
    L5:
        this.d = View.inflate(r3, R.layout.layout_channel_team_up_seat_list, r4);
        Intrinsics.e(r4);
        this.f = (CustomRecyclerView) r4.findViewById(R.id.seat_list);
        int r0 = 5;
        if (this.b == 5) goto L9;
        r0 = 4;
    L9:
        this.c = r0;
        GridLayoutManager r5 = new GridLayoutManager(r3, r0);
        r5.setOrientation(1);
        CustomRecyclerView r1 = this.f;
        if (r1 == null) goto L13;
        r1.setLayoutManager(r5);
    L13:
        CustomRecyclerView r6 = this.f;
        if (r6 == null) goto L16;
        RecyclerView.m r7 = r6.getLayoutManager();
    L17:
        Intrinsics.e(r7);
        r7.setItemPrefetchEnabled(false);
        CustomRecyclerView r8 = this.f;
        if (r8 == null) goto L20;
        r8.setHasFixedSize(true);
    L20:
        CustomRecyclerView r9 = this.f;
        if (r9 == null) goto L24;
        r9.setItemAnimator(null);
    L24:
        CustomRecyclerView r10 = this.f;
        if (r10 == null) goto L28;
        r10.setNestedScrollingEnabled(false);
    L28:
        CustomRecyclerView r11 = this.f;
        if (r11 == null) goto L31;
        r11.addItemDecoration(new b(this));
    L31:
        CustomRecyclerView r12 = this.f;
        if (r12 == null) goto L36;
        r12.setAdapter(this.g);
        return;
    L36:
        return;
    L16:
        r7 = null;
        goto L17
    }

    @Nullable
    public final f d() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CustomRecyclerView r0 = this.f;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.getChildCount() <= 0) goto L16;
        int r1 = 0;
        CustomRecyclerView r2 = this.f;
        Intrinsics.e(r2);
        int r3 = r2.getChildCount();
    L7:
        if (r1 >= r3) goto L17;
        CustomRecyclerView r4 = this.f;
        Intrinsics.e(r4);
        View r5 = r4.getChildAt(r1);
        CustomRecyclerView r6 = this.f;
        Intrinsics.e(r6);
        RecyclerView.a0 r7 = r6.getChildViewHolder(r5);
        if ((r7 instanceof h) == false) goto L11;
        ((h) r7).destroy();
    L11:
        r1 = r1 + 1;
        goto L7
    L17:
        return;
    L16:
        return;
    }

    public void e(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.h = r2;
    }

    public final void f(int r5) {
        m.l("TeamUpSeatViewWrapper", "updateItemCount count:" + r5, new Object[0]);
        this.b = r5;
        if (this.i.size() <= r5) goto L5;
        this.i = this.i.subList(0, r5);
    L5:
        CustomRecyclerView r0 = this.f;
        RecyclerView.m r1 = null;
        if (r0 == null) goto L8;
        RecyclerView.m r2 = r0.getLayoutManager();
    L10:
        if ((r2 instanceof GridLayoutManager) == false) goto L19;
        int r3 = 5;
        if (r5 == 5) goto L15;
        r3 = 4;
    L15:
        this.c = r3;
        CustomRecyclerView r6 = this.f;
        if (r6 == null) goto L18;
        r1 = r6.getLayoutManager();
    L18:
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) r1).s(this.c);
    L19:
        f r7 = this.g;
        if (r7 == null) goto L23;
        r7.notifyDataSetChanged();
        return;
    L23:
        return;
    L8:
        r2 = null;
        goto L10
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
        return 0;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    @Nullable
    public View k6() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull List<SeatItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatItems");
        this.i.clear();
        this.i.addAll(r2);
        f(this.b);
        Runnable r3 = new com.yy.hiyo.channel.plugins.teamup.seat.b(this);
        CustomRecyclerView r0 = this.f;
        Intrinsics.e(r0);
        if (r0.isComputingLayout() == false) goto L5;
        CustomRecyclerView r1 = this.f;
        Intrinsics.e(r1);
        r1.post(r3);
        return;
    L5:
        r3.run();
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
    public /* bridge */ /* synthetic */ void setPresenter(e r1) {
        e((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
