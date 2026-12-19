package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.hiyo.HGRecyclerView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_New_Channel_List_Tab_Event implements IViewGenerator {
    public X2C_New_Channel_List_Tab_Event() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r6, ViewGroup r7) {
        Resources r8 = r6.getResources();
        CommonStatusLayout r0 = new CommonStatusLayout(r6);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        r0.setId(R.id.statusLayout);
        r0.setLayoutParams(r1);
        SmartRefreshLayout r2 = new SmartRefreshLayout(r6);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r2.setId(R.id.refreshLayout);
        r2.M(16.0f);
        r2.O(1.2f);
        r2.P(0.5f);
        r2.setLayoutParams(r3);
        r0.addView(r2);
        HGRecyclerView r4 = new HGRecyclerView(r6);
        SmartRefreshLayout.LayoutParams r9 = new SmartRefreshLayout.LayoutParams(-1, -1);
        r4.setId(R.id.recyclerView);
        r4.setFromSource("new_channel_list_tab");
        r4.setLayoutParams(r9);
        r2.addView(r4);
        r4.setPaddingRelative((int) r8.getDimension(R.dimen.dist_7dp), 0, (int) r8.getDimension(R.dimen.dist_7dp), 0);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
