package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Game_Downloading implements IViewGenerator {
    public X2C_Layout_Game_Downloading() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        GameDownloadingView r2 = (GameDownloadingView) r18;
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RoundImageView r3 = new RoundImageView(r17);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1);
        r3.setId(R.id.download_mark);
        r3.setImageDrawable(new ColorDrawable(Color.parseColor("#48000000")));
        r3.setVisibility(8);
        r3.setBorderRadius((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r3.setLayoutParams(r5);
        r2.addView(r3);
        YYRelativeLayout r4 = new YYRelativeLayout(r17);
        ViewGroup.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        r4.setId(R.id.download_animation);
        r4.setVisibility(8);
        r4.setLayoutParams(r6);
        r2.addView(r4);
        YYLinearLayout r7 = new YYLinearLayout(r17);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r7.setId(R.id.progress_container);
        r8.addRule(13, -1);
        r7.setGravity(17);
        r7.setOrientation(1);
        r7.setLayoutParams(r8);
        r4.addView(r7);
        YYProgressBar r9 = new YYProgressBar(r17, null, android.R.attr.progressBarStyleHorizontal);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 160.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 6.0f, r1.getDisplayMetrics()));
        r9.setId(R.id.download_progress_bar);
        r9.setMax(100);
        r9.setProgress(5);
        r9.setProgressDrawable(r1.getDrawable(R.drawable.download_progress_bar));
        r9.setLayoutParams(r13);
        r7.addView(r9);
        YYLinearLayout r10 = new YYLinearLayout(r17);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r10.setId(R.id.progress_text_container);
        r14.topMargin = (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics());
        r10.setGravity(17);
        r10.setOrientation(1);
        r10.setLayoutParams(r14);
        r7.addView(r10);
        YYTextView r11 = new YYTextView(r17);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        r11.setId(R.id.progress_text);
        r11.setGravity(17);
        r11.setText(R.string.downloading_progress);
        r11.setTextColor(r1.getColor(R.color.color_white));
        r11.setTextSize(2, 12.0f);
        r11.setLayoutParams(r15);
        r10.addView(r11);
        YYTextView r12 = new YYTextView(r17);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, -2);
        r12.setId(R.id.progress_size_text);
        r12.setText(R.string.downloading_progress);
        r12.setTextColor(r1.getColor(R.color.color_white));
        r12.setTextSize(2, 12.0f);
        r12.setLayoutParams(r16);
        r10.addView(r12);
        YYLinearLayout r19 = new YYLinearLayout(r17);
        RelativeLayout.LayoutParams r20 = new RelativeLayout.LayoutParams(-2, -2);
        r19.setId(R.id.pause_container);
        r20.addRule(13, -1);
        r19.setGravity(17);
        r19.setOrientation(1);
        r19.setVisibility(8);
        r19.setLayoutParams(r20);
        r4.addView(r19);
        View r21 = new YYImageView(r17);
        ViewGroup.LayoutParams r22 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, r1.getDisplayMetrics()));
        r21.setId(R.id.pause_icon);
        r21.setBackgroundResource(R.drawable.ico_pause);
        r21.setLayoutParams(r22);
        r19.addView(r21);
        YYTextView r23 = new YYTextView(r17);
        LinearLayout.LayoutParams r24 = new LinearLayout.LayoutParams(-2, -2);
        r23.setId(R.id.pause_text);
        r24.topMargin = (int) TypedValue.applyDimension(1, 6.0f, r1.getDisplayMetrics());
        r23.setText(R.string.short_summary_pause);
        r23.setTextColor(r1.getColor(R.color.color_white));
        r23.setTextSize(2, 15.0f);
        r23.setLayoutParams(r24);
        r19.addView(r23);
        View r25 = new YYSvgaImageView(r17);
        RelativeLayout.LayoutParams r26 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 45.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 45.0f, r1.getDisplayMetrics()));
        r25.setId(R.id.progress_bubble);
        r26.addRule(2, R.id.progress_container);
        r26.addRule(18, R.id.progress_container);
        r26.setMarginStart((int) TypedValue.applyDimension(1, -22.0f, r1.getDisplayMetrics()));
        r26.bottomMargin = (int) TypedValue.applyDimension(1, -6.0f, r1.getDisplayMetrics());
        r25.setLayoutParams(r26);
        r4.addView(r25);
        YYImageView r27 = new YYImageView(r17);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -1);
        r27.setId(R.id.download_finish_light);
        r0.setMarginStart((int) TypedValue.applyDimension(1, -195.0f, r1.getDisplayMetrics()));
        r0.setMarginStart((int) TypedValue.applyDimension(1, -195.0f, r1.getDisplayMetrics()));
        r27.setScaleType(ImageView.ScaleType.FIT_XY);
        r27.setImageResource(R.drawable.download_finish_light);
        r27.setVisibility(8);
        r27.setLayoutParams(r0);
        r2.addView(r27);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
