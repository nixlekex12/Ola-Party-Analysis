package com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.channel.component.seat.k;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends com.yy.hiyo.channel.plugins.general.seat.c implements com.yy.hiyo.channel.component.seat.b {

    @NotNull
    public static final a i = null;
    private static final int j = 0;

    @NotNull
    private final k.a d;

    @Nullable
    private View f;

    @Nullable
    private CustomRecyclerView g;

    @Nullable
    private me.drakeet.multitype.f h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends RecyclerView.l {
        private int a;

        b(d r3) {
            this.a = w0.d(4.0f);
            CustomRecyclerView r4 = d.m(r3);
            if (r4 == null) goto L6;
            int r0 = this.a;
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
            int r6 = this.a;
            r2.top = r6;
            r2.left = r6;
            r2.right = r6;
            r2.bottom = 0;
        }
    }

    static {
        i = new a(null);
        j = x0.d(R.dimen.seat_item_size);
    }

    public d(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2, @NotNull k.a r3) {
        Intrinsics.checkNotNullParameter(r2, "pageContext");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2);
        this.d = r3;
        me.drakeet.multitype.f r4 = new me.drakeet.multitype.f();
        this.h = r4;
        r4.setHasStableIds(true);
    }

    public static /* synthetic */ void k(d r0, int r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void l(d r0, List r1) {
        q(r0, r1);
    }

    public static final /* synthetic */ CustomRecyclerView m(d r0) {
        return r0.g;
    }

    private static final void p(d r1, int r2) {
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

    private static final void q(d r7, List r8) {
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
        me.drakeet.multitype.f r11 = r7.h;
        if (r11 == null) goto L16;
        r11.y(r0);
    L16:
        me.drakeet.multitype.f r12 = r7.h;
        if (r12 == null) goto L19;
        r12.notifyDataSetChanged();
    L19:
        CustomRecyclerView r13 = r7.g;
        if (r13 == null) goto L28;
        r13.requestLayout();
        return;
    L28:
        return;
    L5:
        r9 = r7.g(r8);
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @NotNull
    public Map<Long, Point> F2(boolean r1) {
        return new LinkedHashMap();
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
        if ((r6 instanceof f) == false) goto L20;
        ((f) r6).y();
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
        Runnable r7 = new c(this, r3);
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
        if ((r6 instanceof f) == false) goto L20;
        ((f) r6).z();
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
    public void createView(@Nullable Context r3, @Nullable ViewGroup r4) {
        if (this.g == null) goto L5;
        return;
    L5:
        this.f = View.inflate(r3, R.layout.layout_channel_game_room_seat_list, r4);
        Intrinsics.e(r4);
        CustomRecyclerView r5 = (CustomRecyclerView) r4.findViewById(R.id.seat_list);
        this.g = r5;
        if (r5 == null) goto L8;
        RecyclerView.m r6 = r5.getLayoutManager();
    L9:
        Intrinsics.e(r6);
        r6.setItemPrefetchEnabled(false);
        CustomRecyclerView r7 = this.g;
        if (r7 == null) goto L12;
        r7.setHasFixedSize(true);
    L12:
        CustomRecyclerView r8 = this.g;
        if (r8 == null) goto L16;
        r8.setItemAnimator(null);
    L16:
        CustomRecyclerView r9 = this.g;
        if (r9 == null) goto L20;
        r9.setNestedScrollingEnabled(false);
    L20:
        CustomRecyclerView r10 = this.g;
        if (r10 == null) goto L23;
        r10.addItemDecoration(new b(this));
    L23:
        CustomRecyclerView r11 = this.g;
        if (r11 == null) goto L28;
        r11.setAdapter(this.h);
        return;
    L28:
        return;
    L8:
        r6 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CustomRecyclerView r0 = this.g;
        if (r0 == null) goto L12;
        Intrinsics.e(r0);
        if (r0.getChildCount() <= 0) goto L16;
        int r1 = 0;
        CustomRecyclerView r2 = this.g;
        Intrinsics.e(r2);
        int r3 = r2.getChildCount();
    L7:
        if (r1 >= r3) goto L17;
        CustomRecyclerView r4 = this.g;
        Intrinsics.e(r4);
        View r5 = r4.getChildAt(r1);
        CustomRecyclerView r6 = this.g;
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
        return this.g;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull final List<SeatItem> r2) {
        Intrinsics.checkNotNullParameter(r2, "seatItems");
        Runnable r0 = new com.yy.hiyo.channel.plugins.general.seat.gamevoiceseat.b(this, r2);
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

    @Nullable
    public final me.drakeet.multitype.f n() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
    }

    public void o(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        f(r2);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1) {
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        o((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r1) {
        return null;
    }
}
