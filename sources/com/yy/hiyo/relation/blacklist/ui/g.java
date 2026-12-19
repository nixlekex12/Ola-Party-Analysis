package com.yy.hiyo.relation.blacklist.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g extends YYFrameLayout {
    private Context a;
    private e b;
    private PullToRefreshListView c;
    private c d;
    private SimpleTitleBar f;
    private CommonStatusLayout g;

    public g(Context r1, e r2) {
        super(r1);
        this.a = r1;
        this.b = r2;
        hc();
    }

    public static /* synthetic */ void gc(g r0, View r1) {
        r0.mc(r1);
    }

    private void hc() {
        LayoutInflater.from(this.a).inflate(R.layout.layout_blacklist_pager, this);
        lc();
        jc();
    }

    private void jc() {
        this.c = (PullToRefreshListView) findViewById(R.id.black_list);
        this.g = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.c.setMode(PullToRefreshBase.Mode.DISABLED);
        c r0 = new c(getContext());
        this.d = r0;
        this.c.setAdapter(r0);
    }

    private void lc() {
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.title_bar);
        this.f = r0;
        r0.setLeftTitle(x0.k(R.string.black_list));
        this.f.C3(R.drawable.icon_nav_back, new f(this));
    }

    private /* synthetic */ void mc(View r1) {
        this.b.t();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void pc(List<com.yy.hiyo.relation.base.blacklist.data.a> r2) {
        if (r2.isEmpty() == false) goto L5;
        this.g.showNoData();
        return;
    L5:
        this.d.h(r2);
    }
}
