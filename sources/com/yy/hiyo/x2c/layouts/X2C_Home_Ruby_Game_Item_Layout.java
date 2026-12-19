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
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Ruby_Game_Item_Layout implements IViewGenerator {
    public X2C_Home_Ruby_Game_Item_Layout() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        ViewGroup.LayoutParams r3 = new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 90.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 120.0f, r1.getDisplayMetrics()));
        r2.setBackgroundResource(R.drawable.home_list_ruby_game_item_bg);
        r2.setLayoutParams(r3);
        r2.setPaddingRelative((int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics()));
        RoundImageView r4 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 82.0f, r1.getDisplayMetrics()));
        r4.setId(R.id.mIvCover);
        r6.addRule(14, -1);
        r4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r4.setBorderRadius((int) TypedValue.applyDimension(1, 6.0f, r1.getDisplayMetrics()));
        r4.r(true, true, false, false);
        r4.setLayoutParams(r6);
        r2.addView(r4);
        View r5 = new YYPlaceHolderView(r17);
        ViewGroup.LayoutParams r7 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 82.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 82.0f, r1.getDisplayMetrics()));
        r5.setId(R.id.mDownloadHolderView);
        r5.setLayoutParams(r7);
        r2.addView(r5);
        YYTextView r8 = new YYTextView(r17);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 13.0f, r1.getDisplayMetrics()));
        r8.setId(R.id.mTvName);
        r9.addRule(3, R.id.mIvCover);
        r9.addRule(14, -1);
        r9.topMargin = (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics());
        r8.setEllipsize(TextUtils.TruncateAt.END);
        r8.setGravity(16);
        r8.setIncludeFontPadding(false);
        r8.setSingleLine(true);
        r8.setTextColor(Color.parseColor("#FFD00643"));
        r8.setTextSize(2, 10.0f);
        r8.setTypeface(Typeface.DEFAULT_BOLD);
        r8.setLayoutParams(r9);
        r2.addView(r8);
        YYTextView r10 = new YYTextView(r17);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, (int) TypedValue.applyDimension(1, 13.0f, r1.getDisplayMetrics()));
        r10.setId(R.id.mTvPlayerNum);
        r0.addRule(3, R.id.mTvName);
        r0.addRule(14, -1);
        r0.topMargin = (int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics());
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setGravity(16);
        r10.setIncludeFontPadding(false);
        r10.setSingleLine(true);
        r10.setTextColor(Color.parseColor("#FFD00643"));
        r10.setTextSize(2, 8.0f);
        r10.setLayoutParams(r0);
        r2.addView(r10);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
