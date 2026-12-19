package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Top_Entry implements IViewGenerator {
    public X2C_Home_Item_Top_Entry() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r11, ViewGroup r12) {
        Resources r13 = r11.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r11);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 61.0f, r13.getDisplayMetrics())));
        View r1 = new RecycleImageView(r11);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 46.0f, r13.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 42.0f, r13.getDisplayMetrics()));
        r1.setId(R.id.icon);
        r2.addRule(14, -1);
        r2.topMargin = (int) TypedValue.applyDimension(1, 1.0f, r13.getDisplayMetrics());
        r1.setLayoutParams(r2);
        r0.addView(r1);
        YYTextView r3 = new YYTextView(r11);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r3.setId(R.id.title);
        r4.addRule(3, R.id.icon);
        r4.addRule(14, -1);
        r4.topMargin = (int) TypedValue.applyDimension(1, 4.0f, r13.getDisplayMetrics());
        r3.setGravity(17);
        r3.setTextColor(Color.parseColor("#FF999999"));
        r3.setTextSize(2, 9.0f);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYImageView r5 = new YYImageView(r11);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r5.setId(R.id.ivRedPoint);
        r14.addRule(6, R.id.icon);
        r14.addRule(19, R.id.icon);
        r14.setMarginEnd((int) TypedValue.applyDimension(1, 1.0f, r13.getDisplayMetrics()));
        r5.setImageResource(R.drawable.bg_home_top_entry_red_point_layer_list);
        r5.setVisibility(8);
        r5.setLayoutParams(r14);
        r0.addView(r5);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
