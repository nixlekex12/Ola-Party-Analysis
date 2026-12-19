package com.yy.hiyo.gamelist.home.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter;

/* JADX INFO: loaded from: classes8.dex */
public class HomeMainPageNew extends AbsHomeMainPage {

    class a extends RecyclerView.i {
        final /* synthetic */ RecyclerView b;
        final /* synthetic */ HomeMainPageNew c;

        a(HomeMainPageNew r1, RecyclerView r2) {
            this.c = r1;
            this.b = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            com.yy.hiyo.gamelist.statistics.d.a.b(this.b, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int r2, int r3) {
            com.yy.hiyo.gamelist.statistics.d.a.b(this.b, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeInserted(int r2, int r3) {
            com.yy.hiyo.gamelist.statistics.d.a.b(this.b, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeMoved(int r1, int r2, int r3) {
            com.yy.hiyo.gamelist.statistics.d.a.b(this.b, false);
        }
    }

    public HomeMainPageNew(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public HomeMainPageNew(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public HomeMainPageNew(Context r1, com.yy.hiyo.gamelist.home.listener.c r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.gamelist.home.ui.AbsHomeMainPage
    protected void S3(Context r3) {
        super.S3(r3);
        RecyclerView r4 = getRecyclerView();
        r4.addOnScrollListener(new com.yy.hiyo.gamelist.statistics.a(false));
        r4.getAdapter().registerAdapterDataObserver(new a(this, r4));
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public IHomeListAdapter d2() {
        getRecyclerView().addItemDecoration(new com.yy.hiyo.gamelist.home.adapter.decoration.a(getContext()));
        return new com.yy.hiyo.gamelist.home.adapter.b(getRecyclerView());
    }

    @Override // com.yy.hiyo.gamelist.home.ui.AbsHomeMainPage, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.logger.m.l("FTHomePage.List HomeMainPageNew", "onDetachedFromWindow", new Object[0]);
    }
}
