package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_New_Home_Ad_Card implements IViewGenerator {
    public X2C_Layout_New_Home_Ad_Card() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r5, ViewGroup r6) {
        Resources r7 = r5.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r5);
        ViewGroup.MarginLayoutParams r8 = new ViewGroup.MarginLayoutParams(-1, -2);
        r0.setId(R.id.home_ad_container);
        r8.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r7.getDisplayMetrics()));
        r8.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r7.getDisplayMetrics()));
        r8.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r7.getDisplayMetrics()));
        r8.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r7.getDisplayMetrics()));
        r0.setBackgroundResource(R.drawable.shape_home_ad_bg);
        r0.setGravity(17);
        r0.setLayoutParams(r8);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
