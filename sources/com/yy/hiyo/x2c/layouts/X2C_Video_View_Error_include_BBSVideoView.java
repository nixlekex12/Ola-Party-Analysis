package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Video_View_Error_include_BBSVideoView implements IViewGenerator {
    public X2C_Video_View_Error_include_BBSVideoView() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r8, ViewGroup r9) {
        Resources r10 = r8.getResources();
        YYLinearLayout r0 = new YYLinearLayout(r8);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        r0.setGravity(17);
        r0.setOrientation(1);
        r0.setLayoutParams(r1);
        YYImageView r2 = new YYImageView(r8);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r2.setImageResource(R.drawable.video_error);
        r2.setLayoutParams(r3);
        r0.addView(r2);
        YYTextView r4 = new YYTextView(r8);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        r5.topMargin = (int) r10.getDimension(R.dimen.splash_logo_bottom_margin);
        r4.setText("Failed to load.");
        r4.setTextColor(r10.getColor(R.color.white));
        r4.setTextSize(0, (int) r10.getDimension(R.dimen.global_toast_text_size));
        r4.setLayoutParams(r5);
        r0.addView(r4);
        YYTextView r6 = new YYTextView(r8);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams((int) r10.getDimension(R.dimen.album_item_height), (int) r10.getDimension(R.dimen.global_bottom_toast_left_margin));
        r6.setId(R.id.tvReload);
        r11.topMargin = (int) r10.getDimension(R.dimen.toast_styles2_padding_size);
        r6.setBackgroundResource(R.drawable.reload_bg);
        r6.setGravity(17);
        r6.setText("Reload");
        r6.setTextColor(r10.getColor(R.color.color_FF0B0505));
        r6.setTextSize(0, (int) r10.getDimension(R.dimen.global_toast_text_size));
        r6.setLayoutParams(r11);
        r0.addView(r6);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
