package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Module_Coin implements IViewGenerator {
    public X2C_Home_Module_Coin() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r7, ViewGroup r8) {
        r7.getResources();
        YYLinearLayout r9 = new YYLinearLayout(r7);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -1);
        r9.setOrientation(1);
        r9.setClipChildren(false);
        r9.setClipToPadding(false);
        r9.setLayoutParams(r0);
        YYRecyclerView r1 = new YYRecyclerView(r7);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-1, -2);
        r1.setId(R.id.recyclerView);
        r1.setFromSource("home_module_coin");
        r1.setClipChildren(false);
        r1.setClipToPadding(false);
        r1.setLayoutParams(r3);
        r9.addView(r1);
        YYPlaceHolderView r2 = new YYPlaceHolderView(r7);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-1, -2);
        r2.setId(R.id.footerHolder);
        r2.setLayoutParams(r10);
        r9.addView(r2);
        return r9;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
