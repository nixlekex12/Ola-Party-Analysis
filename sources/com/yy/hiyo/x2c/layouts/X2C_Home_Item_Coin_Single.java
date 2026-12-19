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
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Coin_Single implements IViewGenerator {
    public X2C_Home_Item_Coin_Single() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r14, ViewGroup r15) {
        Resources r16 = r14.getResources();
        YYConstraintLayout r0 = new YYConstraintLayout(r14);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 70.0f, r16.getDisplayMetrics()));
        r0.setClipChildren(false);
        r0.setClipToPadding(false);
        r0.setLayoutParams(r1);
        YYConstraintLayout r2 = new YYConstraintLayout(r14);
        ConstraintLayout.LayoutParams r4 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 52.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 52.0f, r16.getDisplayMetrics()));
        r2.setId(R.id.icon_card_fl);
        r4.k = 0;
        r4.q = 0;
        r4.h = 0;
        r4.c();
        r2.setLayoutParams(r4);
        r0.addView(r2);
        RoundImageView r5 = new RoundImageView(r14);
        ConstraintLayout.LayoutParams r6 = new ConstraintLayout.LayoutParams(0, 0);
        r5.setId(R.id.icon_card_bg);
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r5.setBorderRadius((int) r16.getDimension(R.dimen.home_game_card_radius));
        r6.k = 0;
        r6.q = 0;
        r6.h = 0;
        r6.s = 0;
        r6.c();
        r5.setLayoutParams(r6);
        r2.addView(r5);
        RecycleImageView r7 = new RecycleImageView(r14);
        ConstraintLayout.LayoutParams r8 = new ConstraintLayout.LayoutParams((int) TypedValue.applyDimension(1, 22.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 22.0f, r16.getDisplayMetrics()));
        r7.setId(R.id.iv_coin_logo);
        r7.setRotationY(r16.getInteger(R.integer.locale_rotate_icon));
        r7.setImageResource(R.drawable.icon_coin_badger);
        r8.q = R.id.icon_card_bg;
        r8.h = R.id.icon_card_bg;
        r8.c();
        r7.setLayoutParams(r8);
        r2.addView(r7);
        YYTextView r3 = new YYTextView(r14);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams(0, -2);
        r3.setId(R.id.tv_name);
        r9.setMarginStart((int) TypedValue.applyDimension(1, 8.0f, r16.getDisplayMetrics()));
        r9.setMarginStart((int) TypedValue.applyDimension(1, 7.0f, r16.getDisplayMetrics()));
        r9.setMarginEnd((int) TypedValue.applyDimension(1, 7.0f, r16.getDisplayMetrics()));
        r3.setEllipsize(TextUtils.TruncateAt.END);
        r3.setMaxLines(1);
        r3.setTextAlignment(5);
        r3.setTextColor(r16.getColor(R.color.black));
        r3.setTextSize(2, 12.0f);
        r3.setTypeface(Typeface.DEFAULT_BOLD);
        r9.j = R.id.tv_desc;
        r9.r = R.id.playBtn;
        r9.G = 2;
        r9.p = R.id.icon_card_fl;
        r9.h = 0;
        r9.H = 2;
        r9.c();
        r3.setLayoutParams(r9);
        r0.addView(r3);
        YYTextView r10 = new YYTextView(r14);
        ConstraintLayout.LayoutParams r11 = new ConstraintLayout.LayoutParams(-2, -2);
        r10.setId(R.id.tv_desc);
        ((ViewGroup.MarginLayoutParams) r11).topMargin = (int) TypedValue.applyDimension(1, 5.0f, r16.getDisplayMetrics());
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setMaxLines(1);
        r10.setTextColor(r16.getColor(R.color.color_999999));
        r10.setTextSize(0, (int) r16.getDimension(R.dimen.new_home_desc));
        r11.k = 0;
        r11.q = R.id.tv_name;
        r11.i = R.id.tv_name;
        r11.c();
        r10.setLayoutParams(r11);
        r0.addView(r10);
        YYTextView r12 = new YYTextView(r14);
        ConstraintLayout.LayoutParams r13 = new ConstraintLayout.LayoutParams(-2, -2);
        r12.setId(R.id.playBtn);
        r13.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r16.getDisplayMetrics()));
        r12.setBackgroundColor(Color.parseColor("#FFF9E5"));
        r12.setAllCaps(true);
        r12.setTextColor(Color.parseColor("#FFFFB002"));
        r12.setTextSize(2, 12.0f);
        r12.setTypeface(Typeface.DEFAULT_BOLD);
        r13.k = 0;
        r13.s = 0;
        r13.h = 0;
        r12.setRadius((int) TypedValue.applyDimension(1, 24.0f, r16.getDisplayMetrics()));
        r12.setText(R.string.play);
        r13.c();
        r12.setLayoutParams(r13);
        r0.addView(r12);
        r12.setPaddingRelative((int) TypedValue.applyDimension(1, 8.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r16.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r16.getDisplayMetrics()));
        NewGameDownloadingLayout r17 = new NewGameDownloadingLayout(r14);
        ConstraintLayout.LayoutParams r18 = new ConstraintLayout.LayoutParams(-2, -2);
        r17.setId(R.id.layoutGameDownloading);
        r18.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r16.getDisplayMetrics()));
        r17.setVisibility(8);
        r17.setProgressbarWidth(Integer.valueOf((int) TypedValue.applyDimension(1, 47.0f, r16.getDisplayMetrics())));
        r17.setLoadingTextSize(Integer.valueOf((int) TypedValue.applyDimension(2, 10.0f, r16.getDisplayMetrics())));
        r18.k = 0;
        r18.s = 0;
        r18.h = 0;
        r18.c();
        r17.setLayoutParams(r18);
        r0.addView(r17);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
