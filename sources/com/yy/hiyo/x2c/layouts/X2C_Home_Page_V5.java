package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.newhome.v5.HomePageV5;
import com.yy.hiyo.newhome.v5.NaviBarV5;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.viewpager.NoScrollerViewPager;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Page_V5 implements IViewGenerator {
    public X2C_Home_Page_V5() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r8, ViewGroup r9) {
        Resources r0 = r8.getResources();
        HomePageV5 r10 = (HomePageV5) r9;
        r10.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View r1 = new NoScrollerViewPager(r8);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r1.setId(R.id.viewPager);
        r3.bottomMargin = (int) TypedValue.applyDimension(1, 50.0f, r0.getDisplayMetrics());
        r1.setLayoutParams(r3);
        r10.addView(r1);
        View r2 = new YYView(r8);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 64.0f, r0.getDisplayMetrics()));
        r4.gravity = 80;
        r2.setBackgroundResource(R.drawable.main_nav_background);
        r2.setLayoutParams(r4);
        r10.addView(r2);
        View r5 = new NaviBarV5(r8);
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-1, (int) r0.getDimension(R.dimen.main_nav_bar_height));
        r5.setId(R.id.navBar);
        r11.gravity = 80;
        r5.setLayoutParams(r11);
        r10.addView(r5);
        return r10;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
