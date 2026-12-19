package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCLinearLayout;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Top_Video_Item_Layout implements IViewGenerator {
    public X2C_Home_Top_Video_Item_Layout() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYConstraintLayout r2 = new YYConstraintLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RoundImageView r3 = new RoundImageView(r17);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams(-1, -1);
        r3.setId(R.id.ivCover);
        r3.setBorderRadius((int) r1.getDimension(R.dimen.dist_8dp));
        r3.setScaleType(ImageView.ScaleType.FIT_XY);
        r3.setLayoutParams(r5);
        r2.addView(r3);
        RCLinearLayout r4 = new RCLinearLayout(r17);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(-1, -1);
        r4.setId(R.id.roomContainer);
        r4.setRadius((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r4.setLayoutParams(r6);
        r2.addView(r4);
        YYRecyclerView r7 = new YYRecyclerView(r17);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 100.0f, r1.getDisplayMetrics()));
        r7.setFromSource("layout_home_top_video_item");
        r7.setBackgroundResource(R.drawable.top_video_mask_gradient);
        r8.k = 0;
        r8.c();
        r7.setLayoutParams(r8);
        r2.addView(r7);
        RoundImageView r9 = new RoundImageView(r17);
        ConstraintLayout.LayoutParams r10 = new ConstraintLayout.LayoutParams((int) r1.getDimension(R.dimen.dp_40), (int) r1.getDimension(R.dimen.dp_40));
        r9.setId(R.id.ivGameIcon);
        r10.setMarginStart((int) r1.getDimension(R.dimen.dist_15dp));
        ((ViewGroup.MarginLayoutParams) r10).bottomMargin = (int) r1.getDimension(R.dimen.dist_15dp);
        r10.k = R.id.roomContainer;
        r10.q = R.id.roomContainer;
        r9.setBorderRadius((int) r1.getDimension(R.dimen.dist_2dp));
        r9.setVisibility(8);
        r10.c();
        r9.setLayoutParams(r10);
        r2.addView(r9);
        YYTextView r11 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r12 = new ConstraintLayout.LayoutParams(-2, -2);
        r11.setId(R.id.tvPlayCount);
        ((ViewGroup.MarginLayoutParams) r12).topMargin = (int) r1.getDimension(R.dimen.dist_3dp);
        r12.i = R.id.tvGameName;
        r12.q = R.id.tvGameName;
        r11.setTextColor(r1.getColor(R.color.white));
        r11.setTextSize(0, (int) r1.getDimension(R.dimen.size_12sp));
        r11.setVisibility(8);
        r12.c();
        r11.setLayoutParams(r12);
        r2.addView(r11);
        YYTextView r13 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r14 = new ConstraintLayout.LayoutParams(-2, (int) r1.getDimension(R.dimen.dist_30dp));
        r13.setId(R.id.btnPlay);
        r14.setMarginEnd((int) r1.getDimension(R.dimen.dist_15dp));
        ((ViewGroup.MarginLayoutParams) r14).bottomMargin = (int) r1.getDimension(R.dimen.dist_15dp);
        r13.setBackgroundResource(R.drawable.bg_color_ffc102_radius_15);
        r14.k = R.id.roomContainer;
        r14.s = 0;
        r13.setTextColor(r1.getColor(R.color.white));
        r13.setGravity(16);
        r13.setTextSize(2, 15.0f);
        r13.setTypeface(Typeface.DEFAULT_BOLD);
        r14.c();
        r13.setLayoutParams(r14);
        r2.addView(r13);
        r13.setPaddingRelative((int) r1.getDimension(R.dimen.size_16sp), 0, (int) r1.getDimension(R.dimen.dist_16dp), 0);
        YYTextView r15 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r16 = new ConstraintLayout.LayoutParams(0, -2);
        r15.setId(R.id.tvGameName);
        r15.setTextColor(r1.getColor(R.color.white));
        r15.setTextSize(0, (int) r1.getDimension(R.dimen.size_18sp));
        r15.setEllipsize(TextUtils.TruncateAt.END);
        r15.setMaxLines(1);
        r15.setTypeface(Typeface.DEFAULT_BOLD);
        r16.p = R.id.ivGameIcon;
        r16.h = R.id.ivGameIcon;
        r16.r = R.id.btnPlay;
        r16.setMarginEnd((int) r1.getDimension(R.dimen.dist_15dp));
        r15.setGravity(16);
        r16.setMarginStart((int) r1.getDimension(R.dimen.dist_9dp));
        r15.setIncludeFontPadding(false);
        r15.setVisibility(8);
        r16.c();
        r15.setLayoutParams(r16);
        r2.addView(r15);
        YYProgressBar r19 = new YYProgressBar(r17, null, android.R.attr.progressBarStyleHorizontal);
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()));
        r19.setId(R.id.pbProgress);
        r19.setMax(100);
        r19.setProgressDrawable(r1.getDrawable(R.drawable.top_video_player_progress_bar));
        r0.k = R.id.roomContainer;
        r0.q = 0;
        r0.s = 0;
        ((ViewGroup.MarginLayoutParams) r0).bottomMargin = (int) r1.getDimension(R.dimen.dist_6dp);
        r0.setMarginStart((int) r1.getDimension(R.dimen.dist_15dp));
        r0.setMarginEnd((int) r1.getDimension(R.dimen.dist_15dp));
        r0.c();
        r19.setLayoutParams(r0);
        r2.addView(r19);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
