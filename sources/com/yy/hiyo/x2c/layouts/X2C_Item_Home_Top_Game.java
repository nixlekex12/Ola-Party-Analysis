package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Item_Home_Top_Game implements IViewGenerator {
    public X2C_Item_Home_Top_Game() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYConstraintLayout r2 = new YYConstraintLayout(r17);
        ViewGroup.MarginLayoutParams r3 = new ViewGroup.MarginLayoutParams(-1, -2);
        r3.bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics());
        r2.setLayoutParams(r3);
        View r4 = new Space(r17);
        ConstraintLayout.LayoutParams r5 = new ConstraintLayout.LayoutParams(-2, -2);
        r4.setId(R.id.top_line);
        ((ViewGroup.MarginLayoutParams) r5).topMargin = (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics());
        r5.q = 0;
        r5.h = 0;
        r5.c();
        r4.setLayoutParams(r5);
        r2.addView(r4);
        RoundImageView r6 = new RoundImageView(r17);
        ConstraintLayout.LayoutParams r7 = new ConstraintLayout.LayoutParams(0, 0);
        r6.setId(R.id.icon_card_bg);
        r6.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r6.setBorderRadius((int) r1.getDimension(R.dimen.home_game_card_radius));
        r7.B = "1:1";
        r7.q = 0;
        r7.k = 0;
        r7.h = R.id.top_line;
        r6.r(true, false, true, false);
        r7.c();
        r6.setLayoutParams(r7);
        r2.addView(r6);
        View r8 = new YYPlaceHolderView(r17);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams(0, 0);
        r8.setId(R.id.svga_bg);
        r9.k = R.id.icon_card_bg;
        r9.s = R.id.icon_card_bg;
        r9.q = R.id.icon_card_bg;
        r9.h = R.id.icon_card_bg;
        r9.c();
        r8.setLayoutParams(r9);
        r2.addView(r8);
        RoundImageView r10 = new RoundImageView(r17);
        ConstraintLayout.LayoutParams r11 = new ConstraintLayout.LayoutParams(0, 0);
        r10.setId(R.id.bottom_card_bg);
        r10.setBorderRadius((int) r1.getDimension(R.dimen.dp_10));
        r11.p = R.id.icon_card_bg;
        r11.h = R.id.icon_card_bg;
        r11.k = 0;
        r11.s = 0;
        r10.r(false, true, false, true);
        r11.c();
        r10.setLayoutParams(r11);
        r2.addView(r10);
        YYSvgaImageView r12 = new YYSvgaImageView(r17);
        ConstraintLayout.LayoutParams r13 = new ConstraintLayout.LayoutParams(0, 0);
        r12.setId(R.id.svga);
        r12.setAutoPlay(true);
        r12.setFillModeValue(1);
        r12.setLoops(1);
        r13.q = R.id.icon_card_bg;
        r13.s = R.id.icon_card_bg;
        r13.h = R.id.icon_card_bg;
        r13.k = R.id.icon_card_bg;
        r13.c();
        r12.setLayoutParams(r13);
        r2.addView(r12);
        YYTextView r14 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r15 = new ConstraintLayout.LayoutParams(0, -2);
        r14.setId(R.id.tv_name);
        r14.setEllipsize(TextUtils.TruncateAt.END);
        r14.setMaxLines(1);
        r14.setTextColor(r1.getColor(R.color.white));
        r14.setTextSize(2, 16.0f);
        r14.setTypeface(Typeface.DEFAULT_BOLD);
        ((ViewGroup.MarginLayoutParams) r15).topMargin = (int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics());
        r14.setTextAlignment(5);
        r15.h = R.id.icon_card_bg;
        r15.H = 2;
        r15.p = R.id.icon_card_bg;
        r15.s = 0;
        r15.setMarginStart((int) TypedValue.applyDimension(1, 16.0f, r1.getDisplayMetrics()));
        r15.setMarginEnd((int) TypedValue.applyDimension(1, 16.0f, r1.getDisplayMetrics()));
        r15.c();
        r14.setLayoutParams(r15);
        r2.addView(r14);
        YYTextView r16 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r19 = new ConstraintLayout.LayoutParams(0, -2);
        r16.setId(R.id.tv_desc);
        r16.setBackgroundResource(R.drawable.top_game_desc_bg);
        r16.setMaxLines(2);
        r16.setLines(2);
        r16.setTextAlignment(5);
        r16.setGravity(8388611);
        r16.setTextColor(r1.getColor(R.color.white));
        r16.setTextSize(2, 12.0f);
        r19.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r19.k = 0;
        r19.s = 0;
        r19.q = R.id.tv_name;
        r19.i = R.id.tv_name;
        r19.H = 2;
        r19.c();
        r16.setLayoutParams(r19);
        r2.addView(r16);
        r16.setPaddingRelative((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        View r20 = new YYPlaceHolderView(r17);
        ConstraintLayout.LayoutParams r21 = new ConstraintLayout.LayoutParams(0, 0);
        r20.setId(R.id.game_download_view_holder);
        r21.h = R.id.icon_card_bg;
        r21.d = R.id.icon_card_bg;
        r21.g = R.id.icon_card_bg;
        r21.k = R.id.icon_card_bg;
        r21.c();
        r20.setLayoutParams(r21);
        r2.addView(r20);
        RecycleImageView r22 = new RecycleImageView(r17);
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 28.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 28.0f, r1.getDisplayMetrics()));
        r22.setId(R.id.top_game_icon);
        r22.setImageResource(R.drawable.icon_top_game);
        r22.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r0.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r0.s = 0;
        r0.h = 0;
        r0.c();
        r22.setLayoutParams(r0);
        r2.addView(r22);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
