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
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Bbs_Post_V1 implements IViewGenerator {
    public X2C_Home_Item_Bbs_Post_V1() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r12, ViewGroup r13) {
        Resources r14 = r12.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r12);
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 120.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 160.0f, r14.getDisplayMetrics())));
        RoundImageView r1 = new RoundImageView(r12);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 120.0f, r14.getDisplayMetrics()), -1);
        r1.setId(R.id.cover);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setImageResource(R.drawable.yylite_launcher);
        r1.setBorderRadius((int) r14.getDimension(R.dimen.dist_5dp));
        r1.setLayoutParams(r2);
        r0.addView(r1);
        YYTextView r3 = new YYTextView(r12);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, (int) r14.getDimension(R.dimen.dist_24dp));
        r3.setId(R.id.tvName);
        r4.setMarginStart((int) r14.getDimension(R.dimen.dp_10));
        r4.topMargin = (int) r14.getDimension(R.dimen.dp_10);
        r4.setMarginEnd((int) r14.getDimension(R.dimen.dp_10));
        r3.setBackgroundResource(R.drawable.bg_000000_corner_12);
        r3.setCompoundDrawablesRelativeWithIntrinsicBounds(R.drawable.bg_44d7b6_circle_6, 0, 0, 0);
        r3.setCompoundDrawablePadding((int) r14.getDimension(R.dimen.dist_4dp));
        r3.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r3.setFocusable(true);
        r3.setFocusableInTouchMode(true);
        r3.setGravity(16);
        r3.setMarqueeRepeatLimit(-1);
        r3.setMaxWidth((int) TypedValue.applyDimension(1, 100.0f, r14.getDisplayMetrics()));
        r3.setHorizontallyScrolling(true);
        r3.setSingleLine(true);
        r3.setTextColor(r14.getColor(R.color.white));
        r3.setTextSize(0, (int) r14.getDimension(R.dimen.size_12sp));
        r3.setLayoutParams(r4);
        r0.addView(r3);
        r3.setPaddingRelative((int) r14.getDimension(R.dimen.dist_8dp), 0, (int) r14.getDimension(R.dimen.dist_8dp), 0);
        CircleImageView r5 = new CircleImageView(r12);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 35.0f, r14.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 35.0f, r14.getDisplayMetrics()));
        r5.setId(R.id.avatar);
        r6.addRule(2, R.id.name);
        r6.addRule(14, -1);
        r5.setBorderColor(r14.getColor(R.color.white));
        r5.setBorderWidth((int) TypedValue.applyDimension(1, 1.0f, r14.getDisplayMetrics()));
        r5.setLayoutParams(r6);
        r0.addView(r5);
        YYTextView r7 = new YYTextView(r12);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(-1, -2);
        r7.setId(R.id.name);
        r15.addRule(12, -1);
        r15.topMargin = (int) TypedValue.applyDimension(1, 4.0f, r14.getDisplayMetrics());
        r7.setEllipsize(TextUtils.TruncateAt.END);
        r7.setGravity(17);
        r7.setMaxLines(1);
        r7.setTextColor(r14.getColor(R.color.white));
        r7.setTextSize(0, (int) r14.getDimension(R.dimen.size_11sp));
        r7.setLayoutParams(r15);
        r0.addView(r7);
        r7.setPaddingRelative((int) TypedValue.applyDimension(1, 8.0f, r14.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 8.0f, r14.getDisplayMetrics()), (int) r14.getDimension(R.dimen.dist_7dp));
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
