package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.gamelist.home.adapter.item.room.w;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_Room_Item_Party_New implements IViewGenerator {
    public X2C_Layout_Home_Room_Item_Party_New() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r6, ViewGroup r7) {
        Resources r0 = r6.getResources();
        w r8 = (w) r7;
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -2);
        r8.setId(R.id.container);
        r8.setRadius((int) TypedValue.applyDimension(1, 10.0f, r0.getDisplayMetrics()));
        r8.setLayoutParams(r1);
        RoundImageView r2 = new RoundImageView(r6);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r2.setId(R.id.ivBg);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r2.setLayoutParams(r3);
        r8.addView(r2);
        YYSvgaImageView r4 = new YYSvgaImageView(r6);
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-1, -1);
        r4.setId(R.id.svgaBg);
        r4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r4.setVisibility(8);
        r4.setFillModeValue(1);
        r4.setLayoutParams(r9);
        r8.addView(r4);
        return r8;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
