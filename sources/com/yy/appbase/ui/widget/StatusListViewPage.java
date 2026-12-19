package com.yy.appbase.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class StatusListViewPage extends YYFrameLayout {
    private CommonStatusLayout a;
    private PullToRefreshListView b;

    public StatusListViewPage(Context r1, AttributeSet r2) {
        super(r1, r2);
        gc();
    }

    public StatusListViewPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        gc();
    }

    private void gc() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_status_listview_pager, this, true);
        this.a = (CommonStatusLayout) findViewById(R.id.pager_status_layout);
        this.b = (PullToRefreshListView) findViewById(R.id.pager_list_view);
    }

    public PullToRefreshListView getListView() {
        return this.b;
    }

    public CommonStatusLayout getStatusLayout() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
