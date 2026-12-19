package com.yy.hiyo.gamelist.home.adapter.item.more;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameModuleData;

/* JADX INFO: loaded from: classes8.dex */
public class b extends YYConstraintLayout {
    private Context d;
    private SimpleTitleBar f;
    private g g;
    private CommonStatusLayout h;
    private RecyclerView i;
    private com.yy.hiyo.gamelist.home.adapter.b j;
    private com.yy.hiyo.gamelist.home.adapter.module.grid.a k;
    private SmartRefreshLayout l;
    private Runnable m;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            b.r3(this.a).f();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.more.b$b, reason: collision with other inner class name */
    class RunnableC1894b implements Runnable {
        final /* synthetic */ b a;

        RunnableC1894b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.gamelist.statistics.d.a.a(b.s3(this.a));
        }
    }

    class c implements Runnable {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.t3(this.a) == null) goto L6;
            b.t3(this.a).showError();
            return;
        }
    }

    public b(Context r2, g r3) {
        super(r2);
        this.m = new c(this);
        this.g = r3;
        this.d = r2;
        u3();
    }

    static /* synthetic */ g r3(b r0) {
        return r0.g;
    }

    static /* synthetic */ RecyclerView s3(b r0) {
        return r0.i;
    }

    static /* synthetic */ CommonStatusLayout t3(b r0) {
        return r0.h;
    }

    private void u3() {
        View.inflate(this.d, R.layout.home_more_page, this);
        this.l = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.i = (RecyclerView) findViewById(R.id.recyclerView);
        this.f = (SimpleTitleBar) findViewById(R.id.home_entrance_title_bar);
        this.h = (CommonStatusLayout) findViewById(R.id.csl_status);
        this.f.setLeftTitle(x0.k(R.string.short_tips_more_fun));
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        this.h.showNetworkError();
    L6:
        this.f.C3(R.drawable.icon_nav_back, new a(this));
        com.yy.hiyo.gamelist.home.adapter.b r0 = new com.yy.hiyo.gamelist.home.adapter.b(this.i);
        this.j = r0;
        this.i.setAdapter(r0);
        com.yy.hiyo.gamelist.home.adapter.module.grid.a r1 = new com.yy.hiyo.gamelist.home.adapter.module.grid.a();
        this.k = r1;
        r1.d(3);
        this.k.b(AModuleData.DP_10 * 2);
        this.i.addItemDecoration(this.k);
        return;
    L5:
        showLoading();
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public <T extends AModuleData> void setData(T r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        u.Z(this.m);
        if ((r6 instanceof LinearModuleItemData) == false) goto L7;
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        this.i.setLayoutManager(r0);
        this.i.removeItemDecoration(this.k);
    L8:
        RecyclerView r1 = this.i;
        AModuleData.a r2 = r6.contentMargin;
        ModuleContainer.z0(r1, r2.a, r2.c, r6.moduleMarginTop, r6.moduleMarginBottom);
        this.j.setData(r6.itemList);
        if (r6.itemList.isEmpty() == true) goto L11;
        this.h.hideAllStatus();
        this.f.setLeftTitle(r6.title);
    L13:
        if ((r6 instanceof RecommendGameModuleData) == false) goto L15;
        HomeMorePage_RecommendGameKt.g(this, (RecommendGameModuleData) r6, this.l, this.i);
    L16:
        u.X(new RunnableC1894b(this), 1000);
        return;
    L15:
        this.l.L(false);
        this.l.K(false);
        goto L16
    L11:
        this.h.showNoData();
        goto L13
    L7:
        GridLayoutManager r3 = new GridLayoutManager(getContext(), 3);
        this.i.setLayoutManager(r3);
        goto L8
    }

    public void showLoading() {
        CommonStatusLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.showLoading();
        u.Z(this.m);
        u.X(this.m, 10000);
        return;
    }
}
