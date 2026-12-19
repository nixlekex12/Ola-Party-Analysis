package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.FixedViewFlipper;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Channel_Bbs_Entry implements IViewGenerator {
    public X2C_Home_Item_Channel_Bbs_Entry() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r10, ViewGroup r11) {
        Resources r12 = r10.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r10);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RoundImageView r1 = new RoundImageView(r10);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        r1.setId(R.id.cover);
        r1.setRotationY(r12.getInteger(R.integer.locale_rotate_icon));
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setBorderRadius((int) TypedValue.applyDimension(1, 10.0f, r12.getDisplayMetrics()));
        r1.setLayoutParams(r3);
        r0.addView(r1);
        YYTextView r2 = new YYTextView(r10);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r2.setId(R.id.title);
        r4.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r12.getDisplayMetrics()));
        r4.topMargin = (int) TypedValue.applyDimension(1, 10.0f, r12.getDisplayMetrics());
        r2.setAllCaps(true);
        r2.setTextColor(Color.parseColor("#FFFFFFFF"));
        r2.setTextSize(2, 15.0f);
        r2.setLayoutParams(r4);
        r0.addView(r2);
        View r5 = new FixedViewFlipper(r10);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 16.0f, r12.getDisplayMetrics()));
        r5.setId(R.id.flipper);
        r13.addRule(3, R.id.title);
        r13.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r12.getDisplayMetrics()));
        r13.topMargin = (int) TypedValue.applyDimension(1, 2.0f, r12.getDisplayMetrics());
        r5.setLayoutParams(r13);
        r0.addView(r5);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
