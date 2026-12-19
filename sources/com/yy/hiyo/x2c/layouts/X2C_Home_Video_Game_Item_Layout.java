package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.LoadingView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCRelativeLayout;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Video_Game_Item_Layout implements IViewGenerator {
    public X2C_Home_Video_Game_Item_Layout() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        FrameLayout r2 = new FrameLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 150.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 225.0f, r1.getDisplayMetrics())));
        RCRelativeLayout r3 = new RCRelativeLayout(r17);
        ViewGroup.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        r3.setId(R.id.normalLayout);
        r3.setRadius((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r3.setLayoutParams(r4);
        r2.addView(r3);
        RoundImageView r5 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -1);
        r5.setId(R.id.mIvVideoCover);
        r5.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r5.setImageResource(R.drawable.home_list_video_game_video_default_cover);
        r5.setType(1);
        r5.setBorderRadius((int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        r5.setLayoutParams(r7);
        r3.addView(r5);
        YYImageView r6 = new YYImageView(r17);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 80.0f, r1.getDisplayMetrics()));
        r6.setId(R.id.mIvVideoShadow);
        r8.addRule(12, -1);
        r6.setScaleType(ImageView.ScaleType.FIT_XY);
        r6.setImageResource(R.drawable.home_list_video_game_item_shadow_shape);
        r6.setVisibility(0);
        r6.setLayoutParams(r8);
        r3.addView(r6);
        RoundConerImageView r9 = new RoundConerImageView(r17);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, r1.getDisplayMetrics()));
        r9.setId(R.id.mIvGameCover);
        r10.addRule(12, -1);
        r10.setMargins((int) TypedValue.applyDimension(1, 7.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 7.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 7.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 7.0f, r1.getDisplayMetrics()));
        r9.setBorderWidth((int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics()));
        r9.setBorderColor(Color.parseColor("#FFFFFFFF"));
        r9.setRoundConerRadius((int) TypedValue.applyDimension(1, 6.0f, r1.getDisplayMetrics()));
        r9.setLayoutParams(r10);
        r3.addView(r9);
        YYTextView r11 = new YYTextView(r17);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r11.setId(R.id.mTvGameName);
        r12.addRule(6, R.id.mIvGameCover);
        r12.topMargin = (int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics());
        r12.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r12.addRule(17, R.id.mIvGameCover);
        r11.setEllipsize(TextUtils.TruncateAt.END);
        r11.setIncludeFontPadding(false);
        r11.setSingleLine(true);
        r11.setTextColor(Color.parseColor("#FFFFFFFF"));
        r11.setTextSize(2, 12.0f);
        r11.setTypeface(Typeface.DEFAULT_BOLD);
        r11.setLayoutParams(r12);
        r3.addView(r11);
        YYTextView r13 = new YYTextView(r17);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r13.setId(R.id.mTvPlayerNum);
        r14.addRule(8, R.id.mIvGameCover);
        r14.bottomMargin = (int) TypedValue.applyDimension(1, 1.0f, r1.getDisplayMetrics());
        r14.addRule(17, R.id.mIvGameCover);
        r13.setIncludeFontPadding(false);
        r13.setTextColor(Color.parseColor("#FFFFFFFF"));
        r13.setTextSize(2, 9.0f);
        r13.setLayoutParams(r14);
        r3.addView(r13);
        View r15 = new YYFrameLayout(r17);
        ViewGroup.LayoutParams r16 = new RelativeLayout.LayoutParams(-1, -1);
        r15.setId(R.id.mVideoContainer);
        r15.setLayoutParams(r16);
        r3.addView(r15);
        LoadingView r19 = new LoadingView(r17);
        RelativeLayout.LayoutParams r20 = new RelativeLayout.LayoutParams(-2, -2);
        r19.setId(R.id.mLoadingView);
        r20.addRule(13, -1);
        r19.setBackgroundResource(R.drawable.home_video_game_download_loading_bg_shape);
        r19.setVisibility(8);
        r19.setColor(Color.parseColor("#FFFFFFFF"));
        r19.setFlashTime(250);
        r19.setRadius((int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics()));
        r19.setSpace((int) TypedValue.applyDimension(1, 3.0f, r1.getDisplayMetrics()));
        r19.setLayoutParams(r20);
        r3.addView(r19);
        r19.setPaddingRelative((int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 8.0f, r1.getDisplayMetrics()));
        View r21 = new YYPlaceHolderView(r17);
        ViewGroup.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r21.setId(R.id.adHolder);
        r21.setLayoutParams(r0);
        r2.addView(r21);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
