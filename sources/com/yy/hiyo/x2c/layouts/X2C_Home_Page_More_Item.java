package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Page_More_Item implements IViewGenerator {
    public X2C_Home_Page_More_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r9, ViewGroup r10) {
        Resources r11 = r9.getResources();
        YYLinearLayout r0 = new YYLinearLayout(r9);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-2, (int) TypedValue.applyDimension(1, 150.0f, r11.getDisplayMetrics()));
        r0.setGravity(16);
        r0.setOrientation(0);
        r0.setLayoutParams(r1);
        RecycleImageView r2 = new RecycleImageView(r9);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        r5.gravity = 16;
        r2.setRotationY(r11.getInteger(R.integer.locale_rotate_icon));
        r2.setImageResource(R.drawable.rec_channel_more_arrow);
        r2.setLayoutParams(r5);
        r0.addView(r2);
        YYRelativeLayout r3 = new YYRelativeLayout(r9);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 90.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 130.0f, r11.getDisplayMetrics()));
        r4.setMarginStart((int) TypedValue.applyDimension(1, 9.0f, r11.getDisplayMetrics()));
        r3.setGravity(17);
        r3.setBackgroundResource(R.drawable.search_rec_channel_more_bg);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYLinearLayout r6 = new YYLinearLayout(r9);
        ViewGroup.LayoutParams r7 = new RelativeLayout.LayoutParams(-2, -2);
        r6.setGravity(17);
        r6.setOrientation(1);
        r6.setLayoutParams(r7);
        r3.addView(r6);
        RecycleImageView r8 = new RecycleImageView(r9);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, -2);
        r8.setImageResource(R.drawable.rec_channel_more_icon);
        r8.setLayoutParams(r12);
        r6.addView(r8);
        RecycleImageView r13 = new RecycleImageView(r9);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r14.topMargin = (int) TypedValue.applyDimension(1, 9.0f, r11.getDisplayMetrics());
        r13.setImageResource(R.drawable.icon_home_more_more);
        r13.setLayoutParams(r14);
        r6.addView(r13);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
