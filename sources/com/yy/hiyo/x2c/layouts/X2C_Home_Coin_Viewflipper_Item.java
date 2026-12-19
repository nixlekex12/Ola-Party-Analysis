package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Coin_Viewflipper_Item implements IViewGenerator {
    public X2C_Home_Coin_Viewflipper_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r8, ViewGroup r9) {
        Resources r10 = r8.getResources();
        YYLinearLayout r0 = new YYLinearLayout(r8);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        r0.setGravity(16);
        r0.setLayoutParams(r1);
        View r2 = new CircleImageView(r8);
        ViewGroup.LayoutParams r3 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, r10.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, r10.getDisplayMetrics()));
        r2.setId(R.id.header_image);
        r2.setLayoutParams(r3);
        r0.addView(r2);
        YYTextView r4 = new YYTextView(r8);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r4.setId(R.id.content_tv);
        r11.setMarginStart((int) r10.getDimension(R.dimen.dist_10dp));
        r4.setGravity(17);
        r4.setMaxLines(1);
        r4.setEllipsize(TextUtils.TruncateAt.END);
        r4.setTextColor(r10.getColor(R.color.txt_color_three));
        r4.setTextSize(2, 10.0f);
        r4.setLayoutParams(r11);
        r0.addView(r4);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
