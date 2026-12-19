package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Full_Line_Item implements IViewGenerator {
    public X2C_Layout_Full_Line_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYConstraintLayout r2 = new YYConstraintLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 70.0f, r1.getDisplayMetrics())));
        RoundImageView r3 = new RoundImageView(r17);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 52.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 52.0f, r1.getDisplayMetrics()));
        r3.setId(R.id.icon_card_bg);
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.setBorderRadius((int) r1.getDimension(R.dimen.home_game_card_radius));
        r4.k = 0;
        r4.q = 0;
        r4.h = 0;
        r4.c();
        r3.setLayoutParams(r4);
        r2.addView(r3);
        YYTextView r5 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, -2);
        r5.setId(R.id.tv_name);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()));
        r6.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, r1.getDisplayMetrics()));
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setMaxLines(1);
        r5.setTextAlignment(5);
        r5.setTextColor(r1.getColor(R.color.black));
        r5.setTextSize(2, 12.0f);
        r5.setTypeface(Typeface.DEFAULT_BOLD);
        r6.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r6.j = R.id.tv_desc;
        r6.r = R.id.playBtn;
        r6.G = 2;
        r6.p = R.id.icon_card_bg;
        r6.h = 0;
        r6.H = 2;
        r6.c();
        r5.setLayoutParams(r6);
        r2.addView(r5);
        YYTextView r7 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams(0, -2);
        r7.setId(R.id.tv_desc);
        ((ViewGroup.MarginLayoutParams) r8).topMargin = (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics());
        r7.setEllipsize(TextUtils.TruncateAt.END);
        r7.setMaxLines(1);
        r7.setTextColor(r1.getColor(R.color.color_999999));
        r7.setGravity(8388611);
        r7.setTextAlignment(5);
        r8.setMarginEnd((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r7.setTextSize(0, (int) r1.getDimension(R.dimen.new_home_desc));
        r8.k = 0;
        r8.r = R.id.playBtn;
        r8.q = R.id.tv_name;
        r8.i = R.id.tv_name;
        r8.H = 2;
        r8.c();
        r7.setLayoutParams(r8);
        r2.addView(r7);
        YYTextView r9 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r10 = new ConstraintLayout.LayoutParams(-2, -2);
        r9.setId(R.id.playBtn);
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r9.setBackgroundColor(Color.parseColor("#FFF9E5"));
        r9.setText(R.string.play);
        r9.setAllCaps(true);
        r9.setTextColor(Color.parseColor("#FFFFB002"));
        r9.setTextSize(2, 12.0f);
        r9.setTypeface(Typeface.DEFAULT_BOLD);
        r10.k = 0;
        r10.s = 0;
        r10.h = 0;
        r9.setRadius((int) TypedValue.applyDimension(1, 24.0f, r1.getDisplayMetrics()));
        r10.c();
        r9.setLayoutParams(r10);
        r2.addView(r9);
        r9.setPaddingRelative((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()));
        YYImageView r11 = new YYImageView(r17);
        ConstraintLayout.LayoutParams r12 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 38.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 28.0f, r1.getDisplayMetrics()));
        r11.setId(R.id.btn_player);
        r11.setImageResource(R.drawable.icon_play);
        r11.setVisibility(8);
        r11.setLayoutParams(r12);
        r2.addView(r11);
        NewGameDownloadingLayout r13 = new NewGameDownloadingLayout(r17);
        ConstraintLayout.LayoutParams r14 = new ConstraintLayout.LayoutParams(-2, -2);
        r13.setId(R.id.layoutGameDownloading);
        r14.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r13.setVisibility(8);
        r13.setProgressbarWidth(Integer.valueOf((int) TypedValue.applyDimension(1, 47.0f, r1.getDisplayMetrics())));
        r13.setLoadingTextSize(Integer.valueOf((int) TypedValue.applyDimension(2, 10.0f, r1.getDisplayMetrics())));
        r14.k = 0;
        r14.s = 0;
        r14.h = 0;
        r14.c();
        r13.setLayoutParams(r14);
        r2.addView(r13);
        View r15 = new YYView(r17);
        ConstraintLayout.LayoutParams r0 = new ConstraintLayout.LayoutParams(0, (int) TypedValue.applyDimension(0, 1.0f, r1.getDisplayMetrics()));
        r15.setId(R.id.divider);
        r15.setBackgroundColor(r1.getColor(R.color.divider_grey));
        r15.setVisibility(8);
        r0.s = 0;
        r0.k = 0;
        r0.O = 0.75f;
        r0.c();
        r15.setLayoutParams(r0);
        r2.addView(r15);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
