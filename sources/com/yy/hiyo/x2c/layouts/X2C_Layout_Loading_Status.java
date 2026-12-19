package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Loading_Status implements IViewGenerator {
    public X2C_Layout_Loading_Status() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-1, -1);
        r2.setId(R.id.loadingFragment);
        r2.setGravity(17);
        r2.setLayoutParams(r3);
        YYRelativeLayout r4 = new YYRelativeLayout(r17);
        ViewGroup.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -2);
        r4.setId(R.id.loading_container);
        r4.setLayoutParams(r6);
        r2.addView(r4);
        View r7 = new YYProgressBar(r17, null, 0, R.style.progress_style);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -2);
        r7.setId(R.id.loading_progress);
        r9.addRule(13, -1);
        r7.setVisibility(8);
        r7.setLayoutParams(r9);
        r4.addView(r7);
        YYSvgaImageView r8 = new YYSvgaImageView(r17);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, r1.getDisplayMetrics()));
        r8.setId(R.id.svga_loading);
        r10.addRule(13, -1);
        r8.setAutoPlay(true);
        r8.setLoops(0);
        r8.setLayoutParams(r10);
        r4.addView(r8);
        YYImageView r5 = new YYImageView(r17);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -2);
        r5.setId(R.id.loading_icon);
        r11.addRule(13, -1);
        r5.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        r5.setVisibility(8);
        r5.setLayoutParams(r11);
        r4.addView(r5);
        YYTextView r12 = new YYTextView(r17);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r12.setId(R.id.loading_text);
        r0.addRule(3, R.id.loading_container);
        r0.addRule(13, -1);
        r0.topMargin = (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics());
        r12.setGravity(17);
        r12.setTextColor(r1.getColor(android.R.color.darker_gray));
        r12.setTextSize(2, 17.0f);
        r12.setVisibility(8);
        r12.setLayoutParams(r0);
        r2.addView(r12);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return true;
    }
}
