package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CoinBottomView;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_New_Coin_Bottom implements IViewGenerator {
    public X2C_Layout_Home_New_Coin_Bottom() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        CoinBottomView r2 = (CoinBottomView) r18;
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        YYFrameLayout r3 = new YYFrameLayout(r17);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, (int) TypedValue.applyDimension(1, 40.0f, r1.getDisplayMetrics()));
        r3.setClipChildren(true);
        r3.setClipToPadding(true);
        r6.h = 0;
        r6.k = 0;
        r6.q = 0;
        r6.r = R.id.ll_icon_mall;
        r6.c();
        r3.setLayoutParams(r6);
        r2.addView(r3);
        View r7 = new CustomViewFlipper(r17);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-1, -1);
        r7.setId(R.id.flipper);
        r10.setMarginStart((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()));
        r7.setLayoutParams(r10);
        r3.addView(r7);
        YYLinearLayout r4 = new YYLinearLayout(r17);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams(-2, -2);
        r4.setId(R.id.ll_icon_mall);
        r4.setOrientation(0);
        r8.h = 0;
        r8.k = 0;
        r8.s = 0;
        r8.c();
        r4.setLayoutParams(r8);
        r2.addView(r4);
        r4.setPaddingRelative(0, (int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics()));
        YYTextView r9 = new YYTextView(r17);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r9.setId(R.id.tv_coin_mall);
        r11.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r9.setTypeface(Typeface.create("sans-serif-medium", 0));
        r9.setText(R.string.title_coin_mall);
        r9.setTextColor(r1.getColor(R.color.color_333333));
        r9.setTextSize(2, 12.0f);
        r11.gravity = 16;
        r9.setLayoutParams(r11);
        r4.addView(r9);
        RecycleImageView r12 = new RecycleImageView(r17);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-2, -2);
        r12.setId(R.id.iv_right_arrow);
        r13.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r12.setImageResource(R.drawable.home_module_more_icon);
        r12.setScaleType(ImageView.ScaleType.CENTER);
        r13.gravity = 16;
        r12.setRotationY(r1.getInteger(R.integer.locale_rotate_icon));
        r12.setLayoutParams(r13);
        r4.addView(r12);
        YYFrameLayout r5 = new YYFrameLayout(r17);
        ConstraintLayout.LayoutParams r14 = new ConstraintLayout.LayoutParams(0, 0);
        r14.h = R.id.ll_icon_mall;
        r14.k = R.id.ll_icon_mall;
        r14.q = R.id.ll_icon_mall;
        r14.s = R.id.ll_icon_mall;
        r14.c();
        r5.setLayoutParams(r14);
        r2.addView(r5);
        YYImageView r15 = new YYImageView(r17);
        FrameLayout.LayoutParams r16 = new FrameLayout.LayoutParams(-1, -1);
        r15.setId(R.id.iv_coin_mall_flash);
        r15.setScaleType(ImageView.ScaleType.FIT_XY);
        r15.setImageResource(R.drawable.download_finish_light);
        r15.setVisibility(4);
        r15.setLayoutParams(r16);
        r5.addView(r15);
        View r19 = new YYView(r17);
        ConstraintLayout.LayoutParams r20 = new ConstraintLayout.LayoutParams(0, (int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics()));
        r19.setBackgroundColor(r1.getColor(R.color.color_f5f5f5));
        r20.h = 0;
        r20.q = 0;
        r20.s = 0;
        r20.c();
        r19.setLayoutParams(r20);
        r2.addView(r19);
        YYTextView r21 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(-2, -2);
        r21.setId(R.id.tv_coin_pop);
        r21.setTextColor(r1.getColor(R.color.white));
        r21.setText(R.string.coin_balance_low_mall_guide_popup);
        r21.setTextSize(2, 12.0f);
        r21.setTypeface(Typeface.DEFAULT_BOLD);
        r21.setBackgroundResource(R.drawable.bg_coin_mall_guide_right);
        r21.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) r0).topMargin = (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics());
        r0.s = R.id.ll_icon_mall;
        r0.i = R.id.ll_icon_mall;
        r0.c();
        r21.setLayoutParams(r0);
        r2.addView(r21);
        r21.setPaddingRelative((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
