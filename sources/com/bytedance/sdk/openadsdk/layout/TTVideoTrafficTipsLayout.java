package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class TTVideoTrafficTipsLayout extends PAGRelativeLayout {
    public TTVideoTrafficTipsLayout(Context r2) {
        this(r2, null);
    }

    public TTVideoTrafficTipsLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTVideoTrafficTipsLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1);
    }

    private void pvs(Context r6) {
        setId(kj.FJ);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        PAGTextView r0 = new PAGTextView(r6);
        int r1 = kj.RgU;
        r0.setId(r1);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-2, -2);
        r2.addRule(14);
        r0.setLayoutParams(r2);
        r0.setIncludeFontPadding(false);
        r0.setText(uc.icD(r6, "tt_video_without_wifi_tips"));
        r0.setTextColor(Color.parseColor("#cacaca"));
        r0.setTextSize(2, 14.0f);
        addView(r0);
        PAGRelativeLayout r3 = new PAGRelativeLayout(r6);
        r3.setId(kj.VXe);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-2, -2);
        r4.addRule(3, r1);
        r4.addRule(13);
        r3.setLayoutParams(r4);
        addView(r3);
        PAGImageView r5 = new PAGImageView(r6);
        r5.setId(kj.lHK);
        int r7 = Pj.icD(r6, 44.0f);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(r7, r7);
        r8.addRule(15);
        r5.setLayoutParams(r8);
        r5.setImageDrawable(uc.vG(r6, "tt_new_play_video"));
        r5.setScaleType(ImageView.ScaleType.FIT_XY);
        r3.addView(r5);
    }
}
