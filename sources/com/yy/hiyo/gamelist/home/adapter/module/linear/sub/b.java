package com.yy.hiyo.gamelist.home.adapter.module.linear.sub;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.e;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.d;
import com.yy.hiyo.gamelist.statistics.g;

/* JADX INFO: loaded from: classes8.dex */
public class b extends com.yy.hiyo.gamelist.home.adapter.item.b<LinearModuleItemData> implements e {
    private RecyclerView f;
    private com.yy.hiyo.gamelist.home.adapter.b g;
    private LinearLayoutManager h;
    private d i;

    public b(RecyclerView r6) {
        super(r6);
        this.f = r6;
        ViewGroup.MarginLayoutParams r0 = new ViewGroup.MarginLayoutParams(-1, -2);
        this.f.setLayoutParams(r0);
        com.yy.hiyo.gamelist.home.adapter.b r1 = new com.yy.hiyo.gamelist.home.adapter.b(this.f);
        this.g = r1;
        this.f.setAdapter(r1);
        if (w() != null) goto L5;
        int r2 = 0;
    L6:
        RecyclerView r3 = this.f;
        if (r2 != 0) goto L9;
        boolean r4 = true;
    L10:
        r3.setNestedScrollingEnabled(r4);
        LinearLayoutManager r5 = new LinearLayoutManager(r6.getContext(), r2, false);
        this.h = r5;
        r5.setRecycleChildrenOnDetach(true);
        this.f.setLayoutManager(this.h);
        d r7 = new d();
        this.i = r7;
        this.f.addItemDecoration(r7);
        this.f.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(true));
        RecyclerView r8 = this.f;
        r8.addOnScrollListener(new g(r8));
        return;
    L9:
        r4 = false;
        goto L10
    L5:
        r2 = w().orientation;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        J((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void F() {
        super.F();
        this.g.e(this.f);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public void G(int r3) {
        super.G(r3);
        this.g.l(this.f, r3);
    }

    public void I(LinearModuleItemData r6) {
        super.A(r6);
        RecyclerView r0 = this.f;
        AModuleData.a r1 = r6.contentMargin;
        ModuleContainer.z0(r0, r1.a, r1.c, r6.moduleMarginTop, r6.moduleMarginBottom);
        this.f.requestLayout();
        this.h.setInitialPrefetchItemCount(r6.prefetchItemCount);
        this.h.setOrientation(r6.orientation);
        RecyclerView r2 = this.f;
        if (r6.orientation != 0) goto L5;
        boolean r3 = true;
    L6:
        r2.setNestedScrollingEnabled(r3);
        this.i.d(r6.marginRight);
        this.g.setData(r6.itemList);
        return;
    L5:
        r3 = false;
        goto L6
    }

    protected void J(LinearModuleItemData r2) {
        super.D(r2);
        this.g.setData(r2.itemList);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public /* synthetic */ boolean b1(int r1) {
        return com.yy.hiyo.gamelist.home.adapter.module.d.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.e
    public RecyclerView getRecyclerView() {
        return this.f;
    }
}
