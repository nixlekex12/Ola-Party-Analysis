package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.HomeMainPagerContainer;
import com.yy.hiyo.gamelist.home.guide.HomeGuideViewContainer;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Main_Page_Container_New implements IViewGenerator {
    public X2C_Home_Main_Page_Container_New() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r5, ViewGroup r6) {
        r5.getResources();
        HomeMainPagerContainer r7 = (HomeMainPagerContainer) r6;
        r7.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        YYPlaceHolderView r0 = new YYPlaceHolderView(r5);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        r0.setId(R.id.main_list_holder);
        r0.setBackgroundDrawable(null);
        r0.setLayoutParams(r2);
        r7.addView(r0);
        HomeGuideViewContainer r1 = new HomeGuideViewContainer(r5);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -1);
        r1.setId(R.id.top_guide_view);
        r1.setLayoutParams(r8);
        r7.addView(r1);
        return r7;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
