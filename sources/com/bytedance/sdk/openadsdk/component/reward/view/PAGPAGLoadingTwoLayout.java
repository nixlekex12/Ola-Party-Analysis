package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGPAGLoadingTwoLayout extends PAGLoadingBaseLayout {
    public PAGPAGLoadingTwoLayout(Context r10) {
        super(r10);
        LinearLayout r0 = new LinearLayout(r10);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(13);
        r0.setLayoutParams(r1);
        r0.setGravity(17);
        r0.setOrientation(1);
        int r5 = Pj.icD(r10, 80.0f);
        TTRoundRectImageView r6 = new TTRoundRectImageView(r10);
        this.pvs = r6;
        r6.setId(520093745);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r5, r5);
        r7.topMargin = Pj.icD(r10, 15.0f);
        r7.bottomMargin = Pj.icD(r10, 40.0f);
        this.pvs.setLayoutParams(r7);
        LinearLayout r8 = new LinearLayout(r10);
        r8.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r8.setGravity(17);
        r8.setOrientation(0);
        PAGTextView r2 = new PAGTextView(r10);
        r2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        r2.setTextColor(Color.parseColor("#FFFFFF"));
        r2.setTextSize(1, 30.0f);
        r2.setText("Loading ");
        PAGTextView r9 = new PAGTextView(r10);
        this.Jd = r9;
        r9.setId(520093749);
        this.Jd.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.Jd.setTextColor(Color.parseColor("#FFFFFF"));
        this.Jd.setTextSize(1, 30.0f);
        PAGTextView r11 = new PAGTextView(r10);
        r11.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        r11.setTextColor(Color.parseColor("#FFFFFF"));
        r11.setTextSize(1, 30.0f);
        r11.setText("%");
        r8.addView(r2);
        r8.addView(this.Jd);
        r8.addView(r11);
        r0.addView(this.pvs);
        r0.addView(r8);
        pvs(r10);
        addView(this.NB);
        addView(r0);
    }
}
