package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.NiceImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Home_Coin_Header_Activities implements IViewGenerator {
    public X2C_Item_Home_Coin_Header_Activities() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r9, ViewGroup r10) {
        Resources r11 = r9.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r9);
        ViewGroup.MarginLayoutParams r1 = new ViewGroup.MarginLayoutParams(-1, (int) TypedValue.applyDimension(1, 130.0f, r11.getDisplayMetrics()));
        r0.setBackgroundResource(R.drawable.bg_white30_corner_5);
        r1.setMargins((int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()));
        r0.setLayoutParams(r1);
        r0.setPaddingRelative((int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()), 0);
        NiceImageView r2 = new NiceImageView(r9);
        ConstraintLayout.LayoutParams r3 = new ConstraintLayout.LayoutParams(0, (int) TypedValue.applyDimension(1, 85.0f, r11.getDisplayMetrics()));
        r2.setId(R.id.iv_cover);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r2.setCornerTopLeftRadius((int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()));
        r2.setCornerTopRightRadius((int) TypedValue.applyDimension(1, 5.0f, r11.getDisplayMetrics()));
        r3.s = 0;
        r3.q = 0;
        r3.h = 0;
        r3.c();
        r2.setLayoutParams(r3);
        r0.addView(r2);
        YYTextView r12 = new YYTextView(r9);
        ConstraintLayout.LayoutParams r13 = new ConstraintLayout.LayoutParams(-2, -2);
        r12.setId(R.id.tv_title);
        r12.setTypeface(Typeface.create("sans-serif-medium", 0));
        r12.setGravity(17);
        r12.setTextColor(Color.parseColor("#c05800"));
        r12.setTextSize(2, 10.0f);
        r13.k = 0;
        r13.s = 0;
        r13.q = 0;
        r13.i = R.id.iv_cover;
        r13.c();
        r12.setLayoutParams(r13);
        r0.addView(r12);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
