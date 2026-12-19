package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_My_Game implements IViewGenerator {
    public X2C_Item_My_Game() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r11, ViewGroup r12) {
        Resources r13 = r11.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r11);
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()), -2));
        RoundImageView r1 = new RoundImageView(r11);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()));
        r1.setId(R.id.icon_card_bg);
        r1.setBorderRadius((int) TypedValue.applyDimension(1, 6.0f, r13.getDisplayMetrics()));
        r1.setLayoutParams(r2);
        r0.addView(r1);
        YYImageView r3 = new YYImageView(r11);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 22.0f, r13.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, r13.getDisplayMetrics()));
        r3.setId(R.id.iv_coin);
        r4.addRule(19, R.id.icon_card_bg);
        r4.addRule(8, R.id.icon_card_bg);
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.setImageResource(R.drawable.icon_gold_coin_bottom_right);
        r3.setVisibility(8);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYImageView r5 = new YYImageView(r11);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, r13.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, r13.getDisplayMetrics()));
        r5.setId(R.id.iv_favourite);
        r6.addRule(18, R.id.icon_card_bg);
        r6.addRule(6, R.id.icon_card_bg);
        r5.setImageResource(R.drawable.icon_my_game_favourite);
        r5.setLayoutParams(r6);
        r0.addView(r5);
        View r7 = new YYPlaceHolderView(r11);
        ViewGroup.LayoutParams r8 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()));
        r7.setId(R.id.game_download_view_holder);
        r7.setLayoutParams(r8);
        r0.addView(r7);
        YYTextView r9 = new YYTextView(r11);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-1, -2);
        r9.setId(R.id.tv_name);
        r14.addRule(3, R.id.icon_card_bg);
        r14.topMargin = (int) TypedValue.applyDimension(1, 5.0f, r13.getDisplayMetrics());
        r9.setEllipsize(TextUtils.TruncateAt.END);
        r9.setGravity(17);
        r9.setIncludeFontPadding(false);
        r9.setMaxWidth((int) TypedValue.applyDimension(1, 73.0f, r13.getDisplayMetrics()));
        r9.setMaxLines(1);
        r9.setTextColor(r13.getColor(R.color.color_999999));
        r9.setTextSize(2, 10.0f);
        r9.setLayoutParams(r14);
        r0.addView(r9);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
