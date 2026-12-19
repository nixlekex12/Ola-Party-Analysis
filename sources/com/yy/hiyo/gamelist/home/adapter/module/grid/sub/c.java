package com.yy.hiyo.gamelist.home.adapter.module.grid.sub;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.HomeMainControllerNew;
import com.yy.hiyo.gamelist.home.adapter.g;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.SubModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.d;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.weight.recyclerview.FocusTouchRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public class c extends com.yy.hiyo.gamelist.home.adapter.item.b<GridModuleItemData> implements e {
    private SubModuleContainer f;
    private RecyclerView g;
    private com.yy.hiyo.gamelist.home.adapter.b h;
    private GridLayoutManager i;
    private com.yy.hiyo.gamelist.home.adapter.module.grid.a j;

    class a extends GridLayoutManager.b {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r1) {
            return 1;
        }
    }

    public c(SubModuleContainer r4) {
        super(r4);
        this.f = r4;
        r4.setMoreClickListener(new b(this));
        FocusTouchRecyclerView r0 = new FocusTouchRecyclerView(r4.getContext(), "SubGridViewHolder");
        this.g = r0;
        r4.setModuleContentView(r0);
        this.g.setNestedScrollingEnabled(false);
        com.yy.hiyo.gamelist.home.adapter.b r1 = new com.yy.hiyo.gamelist.home.adapter.b(this.g);
        this.h = r1;
        this.g.setAdapter(r1);
        GridLayoutManager r2 = new GridLayoutManager(r4.getContext(), 3);
        this.i = r2;
        r2.t(new a(this));
        this.i.setInitialPrefetchItemCount(6);
        com.yy.hiyo.gamelist.home.adapter.module.grid.a r5 = new com.yy.hiyo.gamelist.home.adapter.module.grid.a();
        this.j = r5;
        this.g.addItemDecoration(r5);
        this.g.setLayoutManager(this.i);
        this.g.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
    }

    public static /* synthetic */ Void I(c r0, View r1, Boolean r2) {
        return r0.J(r1, r2);
    }

    private /* synthetic */ Void J(View r2, Boolean r3) {
        if (w() == null) goto L5;
        HomeMainControllerNew.a.c(w());
        return null;
    L5:
        m.d("AModuleViewHolder", "mItemData is null", new Object[0]);
        return null;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void A(AItemData r1) {
        K((GridModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        L((GridModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.h.e(this.g);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.h.l(this.g, r3);
    }

    protected void K(GridModuleItemData r6) {
        super.A(r6);
        RecyclerView r0 = this.g;
        AModuleData.a r1 = r6.contentMargin;
        ModuleContainer.z0(r0, r1.a, r1.c, r6.moduleMarginTop, r6.moduleMarginBottom);
        this.g.requestLayout();
        this.i.s(r6.column);
        this.j.d(r6.column);
        this.h.setData(r6.itemList);
        this.f.s3(r6);
    }

    protected void L(GridModuleItemData r2) {
        super.D(r2);
        this.h.setData(r2.itemList);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
        g.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public RecyclerView getRecyclerView() {
        return this.g;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.e();
        g.b(this);
    }
}
