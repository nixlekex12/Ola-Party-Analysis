package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.BannerViewPager;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Banner_Channel implements IViewGenerator {
    public X2C_Layout_Banner_Channel() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams(-2, -2);
        r2.setId(R.id.card_banner);
        r2.setClipChildren(false);
        r2.setLayoutParams(r3);
        BannerViewPager r4 = new BannerViewPager(r17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, -1);
        r4.setId(R.id.bannerViewPager);
        r4.setClipChildren(false);
        r4.setLayoutParams(r6);
        r2.addView(r4);
        YYRelativeLayout r5 = new YYRelativeLayout(r17);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -2);
        r7.addRule(12, -1);
        r5.setLayoutParams(r7);
        r2.addView(r5);
        YYLinearLayout r8 = new YYLinearLayout(r17);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r8.setId(R.id.circleIndicator);
        r8.setGravity(17);
        r8.setOrientation(0);
        r8.setVisibility(0);
        r8.setLayoutParams(r9);
        r5.addView(r8);
        r8.setPaddingRelative((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()));
        YYTextView r10 = new YYTextView(r17);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 40.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 40.0f, r1.getDisplayMetrics()));
        r10.setId(R.id.numIndicator);
        r11.addRule(21, -1);
        r11.setMargins((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r10.setBackgroundResource(R.drawable.black_background);
        r10.setGravity(17);
        r10.setText("1/1");
        r10.setTextColor(Color.parseColor("#ffffff"));
        r10.setVisibility(8);
        r10.setLayoutParams(r11);
        r5.addView(r10);
        YYLinearLayout r12 = new YYLinearLayout(r17);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 40.0f, r1.getDisplayMetrics()));
        r12.setId(R.id.bannerTitleLl);
        r13.addRule(3, R.id.circleIndicator);
        r12.setBackgroundColor(Color.parseColor("#44000000"));
        r12.setOrientation(0);
        r12.setVisibility(8);
        r12.setLayoutParams(r13);
        r5.addView(r12);
        YYTextView r14 = new YYTextView(r17);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-1, -1);
        r14.setId(R.id.bannerTitleTv);
        r15.weight = 1000.0f;
        r14.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r14.setFocusable(true);
        r14.setFocusableInTouchMode(true);
        r14.setGravity(16);
        r14.setSingleLine(true);
        r14.setTextColor(Color.parseColor("#ffffff"));
        r14.setVisibility(8);
        r14.setLayoutParams(r15);
        r12.addView(r14);
        r14.setPaddingRelative((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), 0, 0, 0);
        YYFrameLayout r16 = new YYFrameLayout(r17);
        r16.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        r12.addView(r16);
        r16.setPaddingRelative((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), 0);
        YYTextView r19 = new YYTextView(r17);
        FrameLayout.LayoutParams r20 = new FrameLayout.LayoutParams(-2, -1);
        r19.setId(R.id.numIndicatorInside);
        r19.setGravity(16);
        r19.setText("1/1");
        r19.setTextColor(Color.parseColor("#ffffff"));
        r19.setVisibility(8);
        r19.setLayoutParams(r20);
        r16.addView(r19);
        YYLinearLayout r21 = new YYLinearLayout(r17);
        FrameLayout.LayoutParams r22 = new FrameLayout.LayoutParams(-2, -1);
        r21.setId(R.id.indicatorInside);
        r21.setGravity(16);
        r21.setOrientation(0);
        r21.setVisibility(8);
        r21.setLayoutParams(r22);
        r16.addView(r21);
        RoundImageView r23 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        r23.setId(R.id.bannerDefaultImage);
        r23.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r23.setVisibility(8);
        r23.setLayoutParams(r0);
        r2.addView(r23);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
