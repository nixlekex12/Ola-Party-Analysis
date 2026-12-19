package com.yy.hiyo.mixmodule.discover.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yy.base.utils.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class d extends RecyclerView.Adapter<com.yy.hiyo.mixmodule.discover.ui.viewholder.b> {
    private final List<com.yy.hiyo.mixmodule.discover.bean.a> i;
    private com.yy.hiyo.mixmodule.discover.f j;

    static {
    }

    public d() {
        this.i = new ArrayList();
    }

    private void r(List<com.yy.hiyo.mixmodule.discover.bean.a> r3) {
        if (r.f(r3) == false) goto L5;
        return;
    L5:
        int r0 = this.i.size();
        this.i.addAll(r3);
        notifyItemRangeInserted(r0, r3.size());
    }

    private com.yy.hiyo.mixmodule.discover.bean.a s(int r2) {
        return this.i.get(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (r.f(this.i) == false) goto L7;
        return 0;
    L7:
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int r2) {
        return this.i.get(r2).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
        t((com.yy.hiyo.mixmodule.discover.ui.viewholder.b) r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(@NonNull ViewGroup r1, int r2) {
        return u(r1, r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onViewAttachedToWindow(@NonNull RecyclerView.a0 r1) {
        v((com.yy.hiyo.mixmodule.discover.ui.viewholder.b) r1);
    }

    public void t(@NonNull com.yy.hiyo.mixmodule.discover.ui.viewholder.b r1, int r2) {
        r1.s(s(r2));
    }

    @NonNull
    public com.yy.hiyo.mixmodule.discover.ui.viewholder.b u(@NonNull ViewGroup r4, int r5) {
        com.yy.hiyo.mixmodule.discover.bean.c r6 = com.yy.hiyo.mixmodule.discover.ui.viewholder.f.a().b(r5);
        int r0 = r6.b();
        com.yy.hiyo.mixmodule.discover.ui.viewholder.b r7 = r6.a(LayoutInflater.from(r4.getContext()).inflate(r0, r4, false));
        r7.v(this.j);
        return r7;
    }

    public void v(@NonNull com.yy.hiyo.mixmodule.discover.ui.viewholder.b r3) {
        super.onViewAttachedToWindow(r3);
        ViewGroup.LayoutParams r0 = r3.itemView.getLayoutParams();
        int r4 = r3.getLayoutPosition();
        if (r0 != null) goto L5;
    L9:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023805").p("function_id", "recommend_people_show"));
        return;
    L5:
        if ((r0 instanceof StaggeredGridLayoutManager.LayoutParams) == false) goto L9;
        if (r4 >= this.i.size()) goto L9;
        ((StaggeredGridLayoutManager.LayoutParams) r0).e(this.i.get(r4).b());
        goto L9
    }

    public void w(List<com.yy.hiyo.mixmodule.discover.bean.a> r1, boolean r2) {
        if (r2 == false) goto L7;
        this.i.clear();
        if (r.f(r1) == true) goto L6;
        this.i.addAll(r1);
    L6:
        notifyDataSetChanged();
        return;
    L7:
        r(r1);
    }

    public void x(com.yy.hiyo.mixmodule.discover.f r1) {
        this.j = r1;
    }
}
