package com.yy.hiyo.gamelist.home.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.statistics.ForYouModuleDataStatistic;
import com.yy.hiyo.gamelist.home.statistics.h;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes8.dex */
public class b extends RecyclerView.Adapter<com.yy.hiyo.gamelist.home.adapter.item.b> implements IHomeListAdapter {
    private static RecyclerView.r k;
    private final List<com.yy.hiyo.gamelist.base.bean.d> i;
    private e<c> j;

    class a extends RecyclerView.q {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(RecyclerView r3, int r4) {
            super.onScrollStateChanged(r3, r4);
            b r0 = this.a;
            if (r4 == 0) goto L5;
            boolean r5 = true;
        L6:
            b.r(r0, r3, r5, 0);
            return;
        L5:
            r5 = false;
            goto L6
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(RecyclerView r2, int r3, int r4) {
            super.onScrolled(r2, r3, r4);
            b.s(this.a, r2, r3, r4);
        }
    }

    public b(RecyclerView r2) {
        this(r2, true);
    }

    public b(RecyclerView r3, boolean r4) {
        this.i = new ArrayList(0);
        if (r4 == true) goto L5;
    L8:
        r3.setHasFixedSize(true);
        r3.setDrawingCacheEnabled(true);
        r3.setDrawingCacheQuality(1048576);
        r3.addOnScrollListener(new a(this));
        return;
    L5:
        if (k != null) goto L7;
        RecyclerView.r r5 = r3.getRecycledViewPool();
        k = r5;
        r5.k(20005, 20);
        k.k(10008, 10);
    L7:
        r3.setRecycledViewPool(k);
        goto L8
    }

    public static void A() {
        RecyclerView.r r0 = k;
        if (r0 == null) goto L6;
        r0.b();
        k = null;
        return;
    }

    static /* synthetic */ void r(b r0, RecyclerView r1, boolean r2, int r3) {
        r0.u(r1, r2, r3);
    }

    static /* synthetic */ void s(b r0, RecyclerView r1, int r2, int r3) {
        r0.t(r1, r2, r3);
    }

    private void t(RecyclerView r6, int r7, int r8) {
        LinearLayoutManager r0 = (LinearLayoutManager) r6.getLayoutManager();
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getChildCount();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L11;
        Object r3 = r6.getChildViewHolder(r0.getChildAt(r2));
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.module.c) == false) goto L10;
        ((com.yy.hiyo.gamelist.home.adapter.module.c) r3).l(r6, r7, r8);
    L10:
        r2 = r2 + 1;
        goto L6
    }

    private void u(RecyclerView r6, boolean r7, int r8) {
        LinearLayoutManager r0 = (LinearLayoutManager) r6.getLayoutManager();
        if (r0 == null) goto L41;
        int r1 = 0;
        if (r7 == false) goto L15;
        int r2 = r0.getChildCount();
    L7:
        if (r1 >= r2) goto L42;
        RecyclerView.a0 r3 = r6.getChildViewHolder(r0.getChildAt(r1));
        if ((r3 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L14;
        com.yy.hiyo.gamelist.home.adapter.item.b r4 = (com.yy.hiyo.gamelist.home.adapter.item.b) r3;
        if (r7 == false) goto L13;
        r4.G(r8);
        goto L14
    L13:
        r4.F();
    L14:
        r1 = r1 + 1;
        goto L7
    L42:
        return;
    L15:
        int r5 = r0.findFirstCompletelyVisibleItemPosition();
        int r9 = r0.findLastCompletelyVisibleItemPosition();
        if (r5 == (-1)) goto L30;
        if (r9 == (-1)) goto L30;
    L19:
        if (r5 > r9) goto L43;
        View r10 = r0.getChildAt(r5);
        if (r10 == null) goto L29;
        RecyclerView.a0 r11 = r6.getChildViewHolder(r10);
        if ((r11 instanceof com.yy.hiyo.gamelist.home.adapter.item.b) == false) goto L29;
        com.yy.hiyo.gamelist.home.adapter.item.b r12 = (com.yy.hiyo.gamelist.home.adapter.item.b) r11;
        if (r7 == false) goto L28;
        r12.G(r8);
        goto L29
    L28:
        r12.F();
    L29:
        r5 = r5 + 1;
        goto L19
    L43:
        return;
    L30:
        m.d("HomeListAdapter", "startAnimation: from or to is -1, , from " + r5 + ", to " + r9, new Object[0]);
        return;
    }

    private int v(List<? extends com.yy.hiyo.gamelist.base.bean.d> r4, List<? extends com.yy.hiyo.gamelist.base.bean.d> r5) {
        ListIterator<? extends com.yy.hiyo.gamelist.base.bean.d> r6 = r5.listIterator();
        ListIterator<? extends com.yy.hiyo.gamelist.base.bean.d> r7 = r4.listIterator();
        int r0 = 0;
    L4:
        if (r6.hasNext() == false) goto L15;
        if (r7.hasNext() == false) goto L15;
        com.yy.hiyo.gamelist.base.bean.d r1 = r6.next();
        com.yy.hiyo.gamelist.base.bean.d r2 = r7.next();
        if (r1 != null) goto L12;
        if (r2 != null) goto L15;
    L14:
        r0 = r0 + 1;
        goto L4
    L12:
        if (r1.equals(r2) == true) goto L14;
    L15:
        return r0;
    }

    public void B(List<? extends com.yy.hiyo.gamelist.base.bean.d> r2) {
        this.i.clear();
        if (r.f(r2) == true) goto L5;
        this.i.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    public void C(List<? extends com.yy.hiyo.gamelist.base.bean.d> r2) {
        this.i.clear();
        this.i.addAll(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public void d(e<c> r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public void e(RecyclerView r3) {
        u(r3, false, 3);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public RecyclerView.Adapter<? extends c> g() {
        return this;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public List<? super com.yy.hiyo.gamelist.base.bean.d> getData() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int r3) {
        return r3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        if (r2 >= 0) goto L4;
        return 30000;
    L4:
        if (r2 < this.i.size()) goto L6;
        return 30000;
    L6:
        if (this.i.get(r2) != null) goto L9;
        return 30000;
    L9:
        return ((AItemData) this.i.get(r2)).viewType();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public void l(RecyclerView r2, int r3) {
        u(r2, true, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        w((com.yy.hiyo.gamelist.home.adapter.item.b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return x(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        y((com.yy.hiyo.gamelist.home.adapter.item.b) r1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewDetachedFromWindow(@NonNull RecyclerView.a0 r1) {
        z((com.yy.hiyo.gamelist.home.adapter.item.b) r1);
    }

    public void remove(int r4) {
        if (r4 < 0) goto L13;
        if (r4 >= this.i.size()) goto L13;
        this.i.remove(r4);     // Catch: Exception -> L7
        notifyItemRemoved(r4);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.e("HomeListAdapter", e);
        if (com.yy.base.utils.g.e() == false) goto L20;
        throw e;
    L20:
        return;
    L13:
        if (com.yy.base.utils.g.e() == true) goto L16;
        return;
    L16:
        throw new IndexOutOfBoundsException("list size " + this.i.size() + ", remove position " + r4);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter
    public void setData(List<? extends com.yy.hiyo.gamelist.base.bean.d> r5) {
        if (r.f(r5) == false) goto L8;
        if (r.f(this.i) == false) goto L8;
        return;
    L8:
        if (r.f(r5) == true) goto L10;
    L13:
        int r0 = this.i.size();
        int r1 = r5.size();
        int r2 = v(this.i, r5);
        this.i.clear();
        this.i.addAll(r5);
        if (r2 != 0) goto L16;
        notifyDataSetChanged();
        return;
    L16:
        if (r2 != r0) goto L19;
        if (r2 != r1) goto L19;
        return;
    L19:
        if (r2 >= r0) goto L23;
        if (r2 >= r1) goto L23;
        int r3 = r1 - r2;
    L22:
        notifyItemRangeChanged(r2, r3);
        return;
    L23:
        if (r2 >= r0) goto L25;
        notifyItemMoved(r2, r0);
        notifyItemRangeChanged(r2, (r0 - r2) + 1);
        return;
    L25:
        if (r2 >= r1) goto L30;
        r3 = r1 - r2;
        notifyItemRangeInserted(r2, r3);
        goto L22
    L30:
        return;
    L10:
        if (r.f(this.i) == true) goto L13;
        this.i.clear();
        notifyDataSetChanged();
    }

    public void w(@NonNull com.yy.hiyo.gamelist.home.adapter.item.b r3, int r4) {
        com.yy.hiyo.gamelist.base.bean.d r0 = this.i.get(r4);
        if ((r0 instanceof AItemData) == false) goto L5;
        AItemData r1 = (AItemData) r0;
        r3.u(r1);
        r1.setItemView(r3.itemView);
    L5:
        e<c> r2 = this.j;
        if (r2 == null) goto L9;
        r2.a(r3, r4);
        return;
    }

    @NonNull
    public com.yy.hiyo.gamelist.home.adapter.item.b x(@NonNull ViewGroup r2, int r3) {
        com.yy.hiyo.gamelist.home.adapter.item.b r4 = com.yy.hiyo.gamelist.home.adapter.a.a(r3).g(r2, r3);
        e<c> r5 = this.j;
        if (r5 == null) goto L5;
        r5.b(r4);
    L5:
        return r4;
    }

    public void y(@NonNull com.yy.hiyo.gamelist.home.adapter.item.b r2) {
        super.onViewAttachedToWindow(r2);
        r2.onViewAttach();
        ForYouModuleDataStatistic.a.k(r2.w());
    }

    public void z(@NonNull com.yy.hiyo.gamelist.home.adapter.item.b r2) {
        super.onViewDetachedFromWindow(r2);
        r2.onViewDetach();
        if (r2.y() == false) goto L6;
        h.f.u(r2.w());
        return;
    }
}
