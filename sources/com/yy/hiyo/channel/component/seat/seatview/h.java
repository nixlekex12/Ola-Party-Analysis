package com.yy.hiyo.channel.component.seat.seatview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class h implements com.yy.hiyo.channel.component.seat.b {
    private static final int f = 0;
    private CustomRecyclerView a;
    private me.drakeet.multitype.f b;
    private int c;
    private t d;

    class a implements t {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.t
        public void notify(y r4) {
            h.d(this.a, (w0.j(com.yy.base.g.b) - (h.e() * 4)) / 10);
            if (h.f(this.a) == null) goto L6;
            h.f(this.a).setPadding(h.c(this.a), 0, h.c(this.a), 0);
            z.i().t(com.yy.framework.core.e.d, h.g(this.a));
            return;
        }
    }

    class b extends RecyclerView.l {
        int a;
        final /* synthetic */ h b;

        b(h r4) {
            this.b = r4;
            this.a = w0.d(4.0f);
            h.f(r4).setPadding(h.c(r4), 0, h.c(r4), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
            super.getItemOffsets(r1, r2, r3, r4);
            r1.top = this.a;
            r1.left = h.c(this.b);
            r1.right = h.c(this.b);
            r1.bottom = 0;
        }
    }

    static {
        f = x0.d(R.dimen.seat_item_size);
    }

    public h() {
        this.c = (w0.j(com.yy.base.g.b) - (f * 4)) / 10;
        this.d = new a(this);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.b = r0;
        r0.setHasStableIds(true);
        z.i().p(com.yy.framework.core.e.d, this.d);
    }

    public static /* synthetic */ void a(h r0, int r1) {
        r0.j(r1);
    }

    public static /* synthetic */ void b(h r0, List r1) {
        r0.k(r1);
    }

    static /* synthetic */ int c(h r0) {
        return r0.c;
    }

    static /* synthetic */ int d(h r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ int e() {
        return f;
    }

    static /* synthetic */ CustomRecyclerView f(h r0) {
        return r0.a;
    }

    static /* synthetic */ t g(h r0) {
        return r0.d;
    }

    private void h(int[] r6, RecyclerView.a0 r7, View r8) {
        float r9 = ((com.yy.hiyo.channel.component.seat.holder.h) r7).F();
        if (r9 <= 0.0f) goto L11;
        float r10 = r8.getWidth() * 0.5f;
        if (r10 <= 0.0f) goto L12;
        double r0 = Math.toRadians(r9);
        double r11 = r10;
        int r2 = (int) (Math.sin(r0) * r11);
        int r12 = (int) (r11 * (1.0d - Math.cos(r0)));
        if (Math.abs(r6[0]) <= r2) goto L9;
        r6[0] = r6[0] - r2;
    L9:
        r6[1] = r6[1] + r12;
        return;
    L12:
        return;
    }

    private /* synthetic */ void j(int r2) {
        me.drakeet.multitype.f r0 = this.b;
        if (r0 == null) goto L6;
        r0.notifyItemChanged(r2);
        return;
    }

    private /* synthetic */ void k(List r2) {
        me.drakeet.multitype.f r0 = this.b;
        if (r0 == null) goto L5;
        r0.y(r2);
        this.b.notifyDataSetChanged();
    L5:
        CustomRecyclerView r3 = this.a;
        if (r3 == null) goto L9;
        r3.requestLayout();
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public Map<Long, Point> F2(boolean r13) {
        HashMap r0 = new HashMap();
        HashMap r1 = new HashMap();
        List<?> r2 = this.b.s();
        CustomRecyclerView r3 = this.a;
        if (r3 == null) goto L18;
        int[] r4 = new int[2];
        RecyclerView.m r5 = r3.getLayoutManager();
        int r6 = r5.getChildCount();
        int r7 = 0;
        int r8 = 0;
    L5:
        if (r8 >= r6) goto L13;
        View r9 = r5.getChildAt(r8);
        RecyclerView.a0 r10 = this.a.getChildViewHolder(r9);
        if ((r10 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L11;
        com.yy.hiyo.channel.component.seat.holder.h r11 = (com.yy.hiyo.channel.component.seat.holder.h) r10;
        if (r11.getData() == 0) goto L11;
        CircleImageView r12 = r11.E();
        com.yy.weight.f.a.a(r12, r13, r4);
        h(r4, r10, r12);
        r0.put(Integer.valueOf(r8), new Point(r4[0], r4[1]));
    L11:
        r8 = r8 + 1;
    L13:
        if (r7 >= r2.size()) goto L18;
        SeatItem r14 = (SeatItem) r2.get(r7);
        if (r14 == null) goto L17;
        r1.put(Long.valueOf(r14.uid), (Point) r0.get(Integer.valueOf(r7)));
    L17:
        r7 = r7 + 1;
    L18:
        return r1;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void P5(int r2, int r3, String r4) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r5 = r0.findViewHolderForAdapterPosition(r2);
        if ((r5 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L9;
        ((com.yy.hiyo.channel.component.seat.holder.h) r5).U(r3, r4);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L9;
        ((com.yy.hiyo.channel.component.seat.holder.h) r3).j0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(final int r1, SeatItem r2) {
        Runnable r3 = new f(this, r1);
        if (this.a.isComputingLayout() == false) goto L5;
        this.a.post(r3);
        return;
    L5:
        r3.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L9;
        ((com.yy.hiyo.channel.component.seat.holder.h) r3).l0();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(Context r2, ViewGroup r3) {
        if (this.a == null) goto L5;
        return;
    L5:
        View.inflate(r2, R.layout.voice_room_stage_channel, r3);
        CustomRecyclerView r4 = (CustomRecyclerView) r3.findViewById(R.id.seat_list);
        this.a = r4;
        r4.getLayoutManager().setItemPrefetchEnabled(false);
        this.a.setHasFixedSize(true);
        this.a.setItemAnimator(null);
        this.a.setNestedScrollingEnabled(false);
        this.a.addItemDecoration(new b(this));
        this.a.setAdapter(this.b);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        CustomRecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getChildCount() <= 0) goto L16;
        int r1 = 0;
        int r2 = this.a.getChildCount();
    L7:
        if (r1 >= r2) goto L17;
        View r3 = this.a.getChildAt(r1);
        RecyclerView.a0 r4 = this.a.getChildViewHolder(r3);
        if ((r4 instanceof com.yy.hiyo.channel.component.seat.holder.h) == false) goto L11;
        ((com.yy.hiyo.channel.component.seat.holder.h) r4).destroy();
    L11:
        r1 = r1 + 1;
        goto L7
    L17:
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
        CustomRecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return 8;
    L5:
        return r0.getVisibility();
    }

    public me.drakeet.multitype.f i() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.a;
    }

    public void l(i r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(final List<SeatItem> r2) {
        Runnable r0 = new g(this, r2);
        if (this.a.isComputingLayout() == false) goto L5;
        this.a.post(r0);
        return;
    L5:
        r0.run();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public YYPlaceHolderView n2(int r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof com.yy.hiyo.channel.component.seat.holder.h) == true) goto L7;
        return null;
    L7:
        return ((com.yy.hiyo.channel.component.seat.holder.h) r3).I();
    L8:
        return null;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void setOnLayoutChangeListener(View.OnLayoutChangeListener r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L6;
        r0.addOnLayoutChangeListener(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        l((i) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* synthetic */ void setViewModel(com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    @Nullable
    public View y(int r2) {
        return this.a.getChildAt(r2);
    }
}
