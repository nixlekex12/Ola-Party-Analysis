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
import com.yy.hiyo.gamelist.home.ui.widget.NewGameDownloadingLayout;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Big_Card implements IViewGenerator {
    public X2C_Home_Item_Big_Card() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r17, ViewGroup r18) {
        Resources r1 = r17.getResources();
        YYRelativeLayout r2 = new YYRelativeLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        RoundImageView r3 = new RoundImageView(r17);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, 0);
        r3.setId(R.id.icon_card_bg);
        r6.setMarginStart((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r6.topMargin = (int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics());
        r6.setMarginEnd((int) TypedValue.applyDimension(1, 5.0f, r1.getDisplayMetrics()));
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.setBorderRadius((int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics()));
        r3.setLayoutParams(r6);
        r2.addView(r3);
        YYTextView r4 = new YYTextView(r17);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-2, -2);
        r4.setId(R.id.tv_name);
        r7.addRule(3, R.id.icon_card_bg);
        r7.setMarginStart((int) TypedValue.applyDimension(1, 9.0f, r1.getDisplayMetrics()));
        r7.topMargin = (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics());
        r4.setEllipsize(TextUtils.TruncateAt.END);
        r4.setMaxLines(1);
        r4.setTextAlignment(5);
        r4.setTextColor(r1.getColor(R.color.color_333333));
        r4.setTextSize(2, 20.0f);
        r4.setTypeface(Typeface.DEFAULT_BOLD);
        r4.setLayoutParams(r7);
        r2.addView(r4);
        YYTextView r5 = new YYTextView(r17);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r5.setId(R.id.tv_desc);
        r8.addRule(3, R.id.tv_name);
        r8.setMarginStart((int) TypedValue.applyDimension(1, 9.0f, r1.getDisplayMetrics()));
        r8.topMargin = (int) TypedValue.applyDimension(1, 2.0f, r1.getDisplayMetrics());
        r8.bottomMargin = (int) TypedValue.applyDimension(1, 10.0f, r1.getDisplayMetrics());
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setMaxLines(1);
        r5.setTextColor(r1.getColor(R.color.color_999999));
        r5.setTextSize(0, (int) r1.getDimension(R.dimen.new_home_desc));
        r5.setLayoutParams(r8);
        r2.addView(r5);
        YYTextView r9 = new YYTextView(r17);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-2, -2);
        r9.setId(R.id.playBtn);
        r10.addRule(3, R.id.icon_card_bg);
        r10.addRule(21, -1);
        r10.topMargin = (int) TypedValue.applyDimension(1, 17.0f, r1.getDisplayMetrics());
        r10.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r9.setBackgroundColor(Color.parseColor("#FFC102"));
        r9.setText(R.string.play);
        r9.setAllCaps(true);
        r9.setTextColor(r1.getColor(R.color.white));
        r9.setTextSize(2, 12.0f);
        r9.setTypeface(Typeface.DEFAULT_BOLD);
        r9.setRadius((int) TypedValue.applyDimension(1, 24.0f, r1.getDisplayMetrics()));
        r9.setLayoutParams(r10);
        r2.addView(r9);
        r9.setPaddingRelative((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 4.0f, r1.getDisplayMetrics()));
        NewGameDownloadingLayout r11 = new NewGameDownloadingLayout(r17);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r11.setId(R.id.layoutGameDownloading);
        r12.addRule(3, R.id.icon_card_bg);
        r12.addRule(21, -1);
        r12.topMargin = (int) TypedValue.applyDimension(1, 17.0f, r1.getDisplayMetrics());
        r12.setMarginEnd((int) TypedValue.applyDimension(1, 15.0f, r1.getDisplayMetrics()));
        r11.setVisibility(8);
        r11.setProgressbarWidth(Integer.valueOf((int) TypedValue.applyDimension(1, 47.0f, r1.getDisplayMetrics())));
        r11.setLoadingTextSize(Integer.valueOf((int) TypedValue.applyDimension(2, 10.0f, r1.getDisplayMetrics())));
        r11.setLayoutParams(r12);
        r2.addView(r11);
        View r13 = new YYPlaceHolderView(r17);
        ViewGroup.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r13.setId(R.id.flagIconHolder);
        r13.setLayoutParams(r0);
        r2.addView(r13);
        return r2;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
