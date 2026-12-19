package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Common_Footer implements IViewGenerator {
    public X2C_Layout_Common_Footer() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r9, ViewGroup r10) {
        Resources r11 = r9.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r9);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 40.0f, r11.getDisplayMetrics()));
        r0.setBackgroundColor(r11.getColor(R.color.transparent));
        r0.setLayoutParams(r1);
        YYProgressBar r2 = new YYProgressBar(r9);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, r11.getDisplayMetrics()));
        r2.setId(R.id.pb_loading);
        r3.addRule(13, -1);
        r2.setIndeterminateDrawable(r11.getDrawable(R.drawable.common_loading_more_anim));
        r2.setLayoutParams(r3);
        r0.addView(r2);
        YYTextView r4 = new YYTextView(r9);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r4.setId(R.id.tv_no_more_data);
        r4.setTextColor(r11.getColor(R.color.common_window_grey_bg));
        r4.setTextSize(2, 13.0f);
        r12.addRule(13, -1);
        r4.setVisibility(8);
        r4.setText(R.string.no_more);
        r4.setLayoutParams(r12);
        r0.addView(r4);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
