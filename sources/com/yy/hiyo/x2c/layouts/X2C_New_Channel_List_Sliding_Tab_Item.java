package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.newchannellist.v5.itemtab.b;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_New_Channel_List_Sliding_Tab_Item implements IViewGenerator {
    public X2C_New_Channel_List_Sliding_Tab_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r8, ViewGroup r9) {
        Resources r0 = r8.getResources();
        b r10 = (b) r9;
        r10.setLayoutParams(new ViewGroup.LayoutParams(-2, (int) r0.getDimension(R.dimen.dist_28dp)));
        YYTextView r1 = new YYTextView(r8);
        ConstraintLayout.LayoutParams r2 = new ConstraintLayout.LayoutParams(-2, -2);
        r1.setId(R.id.tvTitle);
        r2.h = 0;
        r2.k = 0;
        r2.q = 0;
        r1.setTextColor(Color.parseColor("#050505"));
        r1.setTextSize(0, (int) r0.getDimension(R.dimen.size_14sp));
        r2.c();
        r1.setLayoutParams(r2);
        r10.addView(r1);
        YYImageView r3 = new YYImageView(r8);
        ConstraintLayout.LayoutParams r11 = new ConstraintLayout.LayoutParams((int) r0.getDimension(R.dimen.dist_10dp), -2);
        r3.setId(R.id.imgArrow);
        r3.setImageResource(R.drawable.icon_channel_list_up_arrow);
        r3.setRotation(180.0f);
        r3.setVisibility(8);
        r11.setMarginStart((int) r0.getDimension(R.dimen.dist_2dp));
        r11.s = 0;
        r11.h = 0;
        r11.k = 0;
        r11.p = R.id.tvTitle;
        r11.c();
        r3.setLayoutParams(r11);
        r10.addView(r3);
        return r10;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
