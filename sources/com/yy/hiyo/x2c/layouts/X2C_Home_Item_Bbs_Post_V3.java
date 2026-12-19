package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Item_Bbs_Post_V3 implements IViewGenerator {
    public X2C_Home_Item_Bbs_Post_V3() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r8, ViewGroup r9) {
        Resources r10 = r8.getResources();
        YYRelativeLayout r0 = new YYRelativeLayout(r8);
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) TypedValue.applyDimension(1, 130.0f, r10.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 162.0f, r10.getDisplayMetrics())));
        RoundImageView r1 = new RoundImageView(r8);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 130.0f, r10.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 162.0f, r10.getDisplayMetrics()));
        r1.setId(R.id.cover_iv);
        r1.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r1.setBorderRadius((int) r10.getDimension(R.dimen.dist_8dp));
        r1.setLayoutParams(r2);
        r0.addView(r1);
        RecycleImageView r3 = new RecycleImageView(r8);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams((int) r10.getDimension(R.dimen.dist_30dp), (int) r10.getDimension(R.dimen.dist_30dp));
        r3.setId(R.id.video_play_iv);
        r4.addRule(13, -1);
        r3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r3.setImageResource(R.drawable.video_pause);
        r3.setVisibility(8);
        r3.setLayoutParams(r4);
        r0.addView(r3);
        YYLinearLayout r5 = new YYLinearLayout(r8);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, (int) r10.getDimension(R.dimen.dist_48dp));
        r5.setId(R.id.bottom_shadow_view);
        r6.addRule(12, -1);
        r5.setGravity(17);
        r5.setLayoutParams(r6);
        r0.addView(r5);
        YYTextView r7 = new YYTextView(r8);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-1, -2);
        r7.setId(R.id.content_tv);
        r11.setMargins((int) r10.getDimension(R.dimen.dist_8dp), (int) r10.getDimension(R.dimen.dist_8dp), (int) r10.getDimension(R.dimen.dist_8dp), (int) r10.getDimension(R.dimen.dist_8dp));
        r7.setEllipsize(TextUtils.TruncateAt.END);
        r7.setIncludeFontPadding(false);
        r7.setMaxLines(2);
        r7.setTextAlignment(5);
        r7.setTextColor(r10.getColor(R.color.white));
        r7.setTextSize(0, (int) r10.getDimension(R.dimen.size_12sp));
        r7.setLayoutParams(r11);
        r5.addView(r7);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
