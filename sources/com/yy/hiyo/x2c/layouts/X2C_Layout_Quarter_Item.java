package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Quarter_Item implements IViewGenerator {
    public X2C_Layout_Quarter_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r11, ViewGroup r12) {
        Resources r13 = r11.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r11);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        RoundImageView r1 = new RoundImageView(r11);
        ConstraintLayout.LayoutParams r2 = new ConstraintLayout.LayoutParams(0, 0);
        r1.setId(R.id.icon_card_bg);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setImageDrawable(new ColorDrawable(Color.parseColor("#f3f3f3")));
        r1.setBorderRadius((int) r13.getDimension(R.dimen.home_game_card_radius));
        r2.B = "1:1";
        r2.q = 0;
        r2.s = 0;
        r2.h = 0;
        r1.r(true, true, false, false);
        r2.c();
        r1.setLayoutParams(r2);
        r0.addView(r1);
        RoundImageView r3 = new RoundImageView(r11);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams(0, 0);
        r3.setId(R.id.bottom_card_bg);
        r3.setImageDrawable(new ColorDrawable(Color.parseColor("#f3f3f3")));
        r3.setBorderRadius((int) r13.getDimension(R.dimen.dp_10));
        r4.B = "77:30";
        r4.d = 0;
        r4.g = 0;
        r4.i = R.id.icon_card_bg;
        r4.O = 1.0f;
        r3.r(false, false, true, true);
        r4.c();
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYSvgaImageView r5 = new YYSvgaImageView(r11);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, 0);
        r5.setId(R.id.svga);
        r5.setAutoPlay(true);
        r5.setFillModeValue(1);
        r5.setLoops(1);
        r6.B = "1:1";
        r6.d = 0;
        r6.g = 0;
        r6.h = 0;
        r6.O = 1.0f;
        r6.c();
        r5.setLayoutParams(r6);
        r0.addView(r5);
        YYTextView r7 = new YYTextView(r11);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams(0, 0);
        r7.setId(R.id.tv_card);
        r7.setEllipsize(TextUtils.TruncateAt.END);
        r7.setGravity(17);
        r7.setMaxLines(1);
        r7.setTextColor(r13.getColor(R.color.white));
        r7.setTextSize(2, 10.0f);
        r7.setTypeface(Typeface.DEFAULT_BOLD);
        r7.setTextAlignment(5);
        r8.d = 0;
        r8.g = 0;
        r8.i = R.id.icon_card_bg;
        r8.k = 0;
        r8.setMarginStart((int) TypedValue.applyDimension(1, 7.0f, r13.getDisplayMetrics()));
        r8.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, r13.getDisplayMetrics()));
        r8.c();
        r7.setLayoutParams(r8);
        r0.addView(r7);
        View r14 = new YYPlaceHolderView(r11);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams(-2, -2);
        r14.setId(R.id.flagIconHolder);
        r9.h = R.id.icon_card_bg;
        r9.q = R.id.icon_card_bg;
        r9.c();
        r14.setLayoutParams(r9);
        r0.addView(r14);
        View r15 = new YYPlaceHolderView(r11);
        ConstraintLayout.LayoutParams r16 = new ConstraintLayout.LayoutParams(0, 0);
        r15.setId(R.id.game_download_view_holder);
        r16.h = 0;
        r16.d = 0;
        r16.g = 0;
        r16.k = 0;
        r16.c();
        r15.setLayoutParams(r16);
        r0.addView(r15);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
