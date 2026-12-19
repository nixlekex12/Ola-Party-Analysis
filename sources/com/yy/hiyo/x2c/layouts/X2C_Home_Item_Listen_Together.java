package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Listen_Together implements IViewGenerator {
    public X2C_Home_Item_Listen_Together() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYLinearLayout r2 = new YYLinearLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        YYConstraintLayout r3 = new YYConstraintLayout(r17);
        ViewGroup.LayoutParams r5 = new LinearLayout.LayoutParams((int) TypedValue.applyDimension(1, 120.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 114.0f, r1.getDisplayMetrics()));
        r3.setId(R.id.bg_channel);
        r3.setLayoutParams(r5);
        r2.addView(r3);
        RoundConerImageView r6 = new RoundConerImageView(r17);
        ConstraintLayout.LayoutParams r7 = new ConstraintLayout.LayoutParams(-1, -1);
        r6.setId(R.id.iv_cover);
        r6.setRoundConerRadius((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r6.setLayoutParams(r7);
        r3.addView(r6);
        YYImageView r8 = new YYImageView(r17);
        ConstraintLayout.LayoutParams r9 = new ConstraintLayout.LayoutParams((int) r1.getDimension(R.dimen.dist_24dp), (int) r1.getDimension(R.dimen.dist_24dp));
        r8.setId(R.id.icon_station);
        r9.setMarginStart((int) r1.getDimension(R.dimen.dist_5dp));
        ((ViewGroup.MarginLayoutParams) r9).topMargin = (int) r1.getDimension(R.dimen.dist_5dp);
        r8.setImageResource(R.drawable.icon_radio_station_alpha);
        r9.q = 0;
        r9.h = 0;
        r9.c();
        r8.setLayoutParams(r9);
        r3.addView(r8);
        YYTextView r10 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r11 = new ConstraintLayout.LayoutParams(-2, -2);
        r10.setId(R.id.tv_song_name);
        r11.setMarginStart((int) r1.getDimension(R.dimen.dist_9dp));
        ((ViewGroup.MarginLayoutParams) r11).topMargin = (int) TypedValue.applyDimension(1, 2.5f, r1.getDisplayMetrics());
        r10.setMaxWidth((int) TypedValue.applyDimension(1, 100.0f, r1.getDisplayMetrics()));
        r10.setTextColor(r1.getColor(R.color.white));
        r10.setMaxLines(2);
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setTextSize(0, (int) r1.getDimension(R.dimen.sp_14));
        r11.q = 0;
        r11.i = R.id.icon_station;
        r11.c();
        r10.setLayoutParams(r11);
        r3.addView(r10);
        YYTextView r12 = new YYTextView(r17);
        ConstraintLayout.LayoutParams r13 = new ConstraintLayout.LayoutParams(-2, -2);
        r12.setId(R.id.tv_listen_count);
        r13.setMarginStart((int) r1.getDimension(R.dimen.dist_9dp));
        ((ViewGroup.MarginLayoutParams) r13).topMargin = (int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics());
        r12.setMaxWidth((int) TypedValue.applyDimension(1, 100.0f, r1.getDisplayMetrics()));
        r12.setTextColor(r1.getColor(R.color.color_ccffffff));
        r12.setTextSize(2, 10.0f);
        r13.q = 0;
        r13.i = R.id.tv_song_name;
        r13.c();
        r12.setLayoutParams(r13);
        r3.addView(r12);
        YYImageView r4 = new YYImageView(r17);
        ConstraintLayout.LayoutParams r14 = new ConstraintLayout.LayoutParams((int) r1.getDimension(R.dimen.dist_24dp), (int) r1.getDimension(R.dimen.dist_18dp));
        r14.setMarginEnd((int) r1.getDimension(R.dimen.dist_10dp));
        ((ViewGroup.MarginLayoutParams) r14).bottomMargin = (int) r1.getDimension(R.dimen.dist_10dp);
        r4.setImageResource(R.drawable.bg_party_play_icon);
        r14.k = 0;
        r14.s = 0;
        r14.c();
        r4.setLayoutParams(r14);
        r3.addView(r4);
        View r15 = new YYImageView(r17);
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams((int) r1.getDimension(R.dimen.dist_20dp), (int) TypedValue.applyDimension(1, 100.0f, r1.getDisplayMetrics()));
        r0.gravity = 16;
        r15.setBackgroundResource(R.drawable.bg_cd);
        r15.setLayoutParams(r0);
        r2.addView(r15);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
