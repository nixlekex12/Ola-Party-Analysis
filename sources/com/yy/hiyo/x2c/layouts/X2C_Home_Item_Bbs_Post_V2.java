package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Bbs_Post_V2 implements IViewGenerator {
    public X2C_Home_Item_Bbs_Post_V2() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r9, ViewGroup r10) {
        Resources r11 = r9.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r9);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 140.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 160.0f, r11.getDisplayMetrics()));
        r0.setBackgroundResource(R.drawable.home_item_round_5dp);
        r0.setLayoutParams(r1);
        RoundImageView r2 = new RoundImageView(r9);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 140.0f, r11.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 110.0f, r11.getDisplayMetrics()));
        r2.setId(R.id.coverV2);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r2.setImageResource(R.drawable.yylite_launcher);
        r2.setBorderRadius((int) r11.getDimension(R.dimen.dist_5dp));
        r2.r(true, true, false, false);
        r2.setLayoutParams(r3);
        r0.addView(r2);
        CircleImageView r4 = new CircleImageView(r9);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams((int) r11.getDimension(R.dimen.dist_30dp), (int) r11.getDimension(R.dimen.dist_30dp));
        r4.setId(R.id.avatarV2);
        r5.setMarginStart((int) r11.getDimension(R.dimen.dist_8dp));
        r5.topMargin = (int) TypedValue.applyDimension(1, 95.0f, r11.getDisplayMetrics());
        r4.setImageResource(R.drawable.icon_avatar_default_male);
        r4.setBorderColor(r11.getColor(R.color.white));
        r4.setBorderWidth((int) TypedValue.applyDimension(1, 1.0f, r11.getDisplayMetrics()));
        r4.setLayoutParams(r5);
        r0.addView(r4);
        YYTextView r6 = new YYTextView(r9);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-1, -2);
        r6.setId(R.id.nameV2);
        r12.addRule(3, R.id.avatarV2);
        r12.setMarginStart((int) r11.getDimension(R.dimen.dist_11dp));
        r12.topMargin = (int) r11.getDimension(R.dimen.dist_2dp);
        r12.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r11.getDisplayMetrics()));
        r6.setEllipsize(TextUtils.TruncateAt.END);
        r6.setMaxLines(2);
        r6.setTextColor(Color.parseColor("#FF333333"));
        r6.setTextSize(0, (int) r11.getDimension(R.dimen.size_11sp));
        r6.setLayoutParams(r12);
        r0.addView(r6);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
