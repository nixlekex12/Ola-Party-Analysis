package com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.i;
import com.yy.hiyo.channel.component.seat.seatview.CustomRecyclerView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class f implements com.yy.hiyo.channel.component.seat.b {
    private CustomRecyclerView a;
    private me.drakeet.multitype.f b;
    protected List<SeatItem> c;

    class a extends RecyclerView.l {
        int a;
        final /* synthetic */ f b;

        a(f r1) {
            this.b = r1;
            this.a = e.b() / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect r1, View r2, RecyclerView r3, RecyclerView.x r4) {
            super.getItemOffsets(r1, r2, r3, r4);
            int r5 = this.a;
            r1.left = r5;
            r1.right = r5;
        }
    }

    public f() {
        this.c = new ArrayList();
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.b = r0;
        r0.setHasStableIds(true);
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
        if ((r10 instanceof d) == false) goto L11;
        d r11 = (d) r10;
        if (r11.getData() == null) goto L11;
        CircleImageView r12 = r11.w();
        com.yy.weight.f.a.a(r12, r13, r4);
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
    public /* synthetic */ void P5(int r1, int r2, String r3) {
        com.yy.hiyo.channel.component.seat.a.c(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void Q4(int r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof d) == false) goto L9;
        ((d) r3).E();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void W7(int r1, SeatItem r2) {
        me.drakeet.multitype.f r3 = this.b;
        if (r3 == null) goto L5;
        r3.notifyItemChanged(r1);
    L5:
        CustomRecyclerView r4 = this.a;
        if (r4 == null) goto L9;
        r4.requestLayout();
        return;
    }

    public me.drakeet.multitype.f a() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void a1(int r2) {
        CustomRecyclerView r0 = this.a;
        if (r0 == null) goto L8;
        RecyclerView.a0 r3 = r0.findViewHolderForAdapterPosition(r2);
        if ((r3 instanceof d) == false) goto L9;
        ((d) r3).F();
        return;
    L9:
        return;
    }

    public void b(i r1) {
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void createView(Context r2, ViewGroup r3) {
        if (this.a == null) goto L5;
        return;
    L5:
        View.inflate(r2, R.layout.assistgame_seat_sytle1_wrapper, r3);
        CustomRecyclerView r4 = (CustomRecyclerView) r3.findViewById(R.id.seat_list);
        this.a = r4;
        r4.getLayoutManager().setItemPrefetchEnabled(false);
        this.a.setHasFixedSize(true);
        this.a.setItemAnimator(null);
        this.a.setNestedScrollingEnabled(false);
        this.a.addItemDecoration(new a(this));
        this.a.setAdapter(this.b);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public void destroy() {
        int r0 = 0;
        m.l("AssistSeatViewWrapper", "destroy", new Object[0]);
        CustomRecyclerView r1 = this.a;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.getChildCount() <= 0) goto L20;
        int r2 = this.a.getChildCount();
    L7:
        if (r0 >= r2) goto L12;
        View r3 = this.a.getChildAt(r0);
        RecyclerView.a0 r4 = this.a.getChildViewHolder(r3);
        if ((r4 instanceof d) == false) goto L11;
        ((d) r4).destroy();
    L11:
        r0 = r0 + 1;
        goto L7
    L12:
        ViewParent r5 = this.a.getParent();
        if ((r5 instanceof ViewGroup) == false) goto L21;
        ((ViewGroup) r5).removeView(this.a);
        return;
    L21:
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ j getChannel() {
        return com.yy.hiyo.channel.component.seat.a.a(this);
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public int getSeatFaceSize() {
        return e.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public int getVisibility() {
        CustomRecyclerView r0 = this.a;
        if (r0 != null) goto L5;
        return 8;
    L5:
        return r0.getVisibility();
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public View k6() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.component.seat.k
    public void la(List<SeatItem> r2) {
        this.c = r2;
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

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ com.yy.hiyo.channel.cbase.tools.c m3(YYPlaceHolderView r1) {
        return com.yy.hiyo.channel.component.seat.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.seat.b
    public /* synthetic */ YYPlaceHolderView n2(int r1) {
        return com.yy.hiyo.channel.component.seat.a.b(this, r1);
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
        b((i) r1);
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
