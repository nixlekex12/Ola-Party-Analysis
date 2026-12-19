package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Space;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.FlowLayout;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Home_Beta_Game implements IViewGenerator {
    public X2C_Item_Home_Beta_Game() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-1, -2);
        r3.bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics());
        r2.setLayoutParams(r3);
        View r4 = new Space(r17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r4.setId(R.id.top_line);
        r6.topMargin = (int) TypedValue.applyDimension(1, 25.0f, r1.getDisplayMetrics());
        r4.setLayoutParams(r6);
        r2.addView(r4);
        RoundImageView r5 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, 0);
        r5.setId(R.id.bottom_card_bg);
        r7.topMargin = (int) TypedValue.applyDimension(1, 25.0f, r1.getDisplayMetrics());
        r5.setBorderRadius((int) r1.getDimension(R.dimen.dp_10));
        r5.setLayoutParams(r7);
        r2.addView(r5);
        YYFrameLayout r8 = new YYFrameLayout(r17);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -2);
        r8.setId(R.id.icon_layout);
        r9.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r8.setLayoutParams(r9);
        r2.addView(r8);
        RoundImageView r10 = new RoundImageView(r17);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-1, -1);
        r10.setId(R.id.icon_card_bg);
        r10.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r10.setBorderRadius((int) r1.getDimension(R.dimen.home_game_card_radius));
        r10.setLayoutParams(r12);
        r8.addView(r10);
        YYPlaceHolderView r11 = new YYPlaceHolderView(r17);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-1, -1);
        r11.setId(R.id.svga_bg);
        r11.setLayoutParams(r13);
        r8.addView(r11);
        YYSvgaImageView r14 = new YYSvgaImageView(r17);
        FrameLayout.LayoutParams r15 = new FrameLayout.LayoutParams(-1, -1);
        r14.setId(R.id.svga);
        r14.setAutoPlay(true);
        r14.setFillModeValue(1);
        r14.setLoops(1);
        r14.setLayoutParams(r15);
        r8.addView(r14);
        YYPlaceHolderView r16 = new YYPlaceHolderView(r17);
        FrameLayout.LayoutParams r19 = new FrameLayout.LayoutParams(-1, -1);
        r16.setId(R.id.game_download_view_holder);
        r16.setLayoutParams(r19);
        r8.addView(r16);
        YYTextView r20 = new YYTextView(r17);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(-2, -2);
        r20.setId(R.id.tv_name);
        r21.addRule(6, R.id.bottom_card_bg);
        r21.setMarginStart((int) TypedValue.applyDimension(1, 16.0f, r1.getDisplayMetrics()));
        r21.topMargin = (int) TypedValue.applyDimension(1, 14.0f, r1.getDisplayMetrics());
        r21.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, r1.getDisplayMetrics()));
        r21.addRule(17, R.id.icon_layout);
        r20.setEllipsize(TextUtils.TruncateAt.END);
        r20.setMaxLines(1);
        r20.setTextAlignment(5);
        r20.setAllCaps(true);
        r20.setTextColor(r1.getColor(R.color.white));
        r20.setTextSize(2, 16.0f);
        r20.setTypeface(Typeface.DEFAULT_BOLD);
        r20.setLayoutParams(r21);
        r2.addView(r20);
        View r22 = new FlowLayout(r17);
        RelativeLayout.LayoutParams r23 = new RelativeLayout.LayoutParams(-2, -2);
        r22.setId(R.id.flowLayout);
        r23.addRule(3, R.id.tv_name);
        r23.addRule(18, R.id.tv_name);
        r23.topMargin = (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics());
        r22.setLayoutParams(r23);
        r2.addView(r22);
        RecycleImageView r24 = new RecycleImageView(r17);
        RelativeLayout.LayoutParams r25 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 24.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 18.0f, r1.getDisplayMetrics()));
        r24.setId(R.id.icon_arrow);
        r25.addRule(6, R.id.bottom_card_bg);
        r25.addRule(19, R.id.bottom_card_bg);
        r25.addRule(8, R.id.bottom_card_bg);
        r25.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, r1.getDisplayMetrics()));
        r24.setRotationY(r1.getInteger(R.integer.locale_rotate_icon));
        r24.setImageResource(R.drawable.arrow_icon_enter);
        r24.setLayoutParams(r25);
        r2.addView(r24);
        RoundImageView r26 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 28.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 28.0f, r1.getDisplayMetrics()));
        r26.setId(R.id.betaIcon);
        r0.addRule(19, R.id.bottom_card_bg);
        r0.addRule(8, R.id.bottom_card_bg);
        r26.setBorderRadius((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()));
        r26.r(false, false, false, true);
        r26.setLayoutParams(r0);
        r2.addView(r26);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
