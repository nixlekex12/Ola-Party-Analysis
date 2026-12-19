package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class TTVideoAdCoverLayout extends PAGRelativeLayout {
    public TTVideoAdCoverLayout(Context r2) {
        this(r2, null);
    }

    public TTVideoAdCoverLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTVideoAdCoverLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1);
    }

    private void pvs(Context r14) {
        setId(kj.Oa);
        setVisibility(8);
        setBackgroundColor(Color.parseColor("#7f000000"));
        PAGImageView r2 = new PAGImageView(getContext());
        r2.setId(kj.GcG);
        r2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r2.setImageTintMode(PorterDuff.Mode.SRC_OVER);
        r2.setImageTintList(ColorStateList.valueOf(Color.parseColor("#7f000000")));
        r2.setBackgroundColor(Color.parseColor("#7f000000"));
        r2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(r2);
        PAGRelativeLayout r1 = new PAGRelativeLayout(r14);
        r1.setId(kj.RGX);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(13);
        r1.setLayoutParams(r3);
        addView(r1);
        int r4 = Pj.icD(r14, 44.0f);
        CornerIV r5 = new CornerIV(r14);
        int r6 = kj.OhP;
        r5.setId(r6);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r4, r4);
        r7.addRule(14);
        r5.setLayoutParams(r7);
        r5.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        r1.addView(r5);
        PAGTextView r8 = new PAGTextView(r14);
        r8.setId(kj.jhZ);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(r4, r4);
        r9.addRule(8, r6);
        r9.addRule(19, r6);
        r9.addRule(5, r6);
        r9.addRule(7, r6);
        r9.addRule(18, r6);
        r9.addRule(6, r6);
        r9.addRule(14);
        r8.setLayoutParams(r9);
        r8.setBackground(so.pvs(r14, "tt_circle_solid_mian"));
        r8.setGravity(17);
        r8.setTextColor(-1);
        r8.setTextSize(2, 19.0f);
        r8.setTypeface(Typeface.defaultFromStyle(1));
        r8.setVisibility(8);
        r1.addView(r8);
        PAGTextView r10 = new PAGTextView(r14);
        int r11 = kj.SE;
        r10.setId(r11);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r12.addRule(3, r6);
        r12.addRule(14);
        r12.topMargin = Pj.icD(r14, 6.0f);
        r10.setLayoutParams(r12);
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setMaxLines(1);
        r10.setTextColor(-1);
        r10.setTextSize(2, 12.0f);
        r1.addView(r10);
        PAGTextView r13 = new PAGTextView(r14);
        r13.setId(kj.yWX);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(Pj.icD(r14, 100.0f), Pj.icD(r14, 28.0f));
        r15.addRule(14);
        r15.addRule(3, r11);
        r15.topMargin = Pj.icD(r14, 20.0f);
        r13.setLayoutParams(r15);
        r13.setMinWidth(Pj.icD(r14, 72.0f));
        r13.setMaxLines(1);
        r13.setEllipsize(TextUtils.TruncateAt.END);
        r13.setTextColor(-1);
        r13.setTextSize(2, 14.0f);
        r13.setBackground(so.pvs(r14, "tt_ad_cover_btn_begin_bg"));
        r13.setGravity(17);
        int r16 = Pj.icD(r14, 10.0f);
        int r17 = Pj.icD(r14, 2.0f);
        r13.setPadding(r16, r17, r16, r17);
        r13.setVisibility(8);
        r1.addView(r13);
    }
}
