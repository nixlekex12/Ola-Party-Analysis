package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_More_Left implements IViewGenerator {
    public X2C_Home_Item_More_Left() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r5, ViewGroup r6) {
        Resources r7 = r5.getResources();
        YYFrameLayout r0 = new YYFrameLayout(r5);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        RecycleImageView r1 = new RecycleImageView(r5);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-2, (int) r7.getDimension(R.dimen.home_bbs_more_height));
        r8.gravity = 16;
        r1.setRotationY(r7.getInteger(R.integer.locale_rotate_icon));
        r1.setImageResource(R.drawable.rec_channel_more_arrow);
        r1.setLayoutParams(r8);
        r0.addView(r1);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
