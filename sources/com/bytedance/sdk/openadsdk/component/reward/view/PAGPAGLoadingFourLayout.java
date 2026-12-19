package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGPAGLoadingFourLayout extends PAGLoadingBaseLayout {
    public PAGPAGLoadingFourLayout(Context r12) {
        super(r12);
        LinearLayout r0 = new LinearLayout(r12);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(13);
        r0.setLayoutParams(r1);
        r0.setGravity(17);
        r0.setOrientation(1);
        LinearLayout r5 = new LinearLayout(r12);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r5.setGravity(17);
        r5.setOrientation(0);
        PAGTextView r2 = new PAGTextView(r12);
        this.Jd = r2;
        r2.setId(520093749);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, -2);
        r3.topMargin = Pj.icD(r12, 15.0f);
        this.Jd.setLayoutParams(r3);
        this.Jd.setTextColor(Color.parseColor("#FFFFFF"));
        this.Jd.setTextSize(1, 30.0f);
        PAGTextView r4 = new PAGTextView(r12);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -2);
        r9.topMargin = Pj.icD(r12, 15.0f);
        r4.setLayoutParams(r9);
        r4.setTextColor(Color.parseColor("#FFFFFF"));
        r4.setTextSize(1, 30.0f);
        r4.setText("%");
        r5.addView(this.Jd);
        r5.addView(r4);
        PAGTextView r6 = new PAGTextView(r12);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.bottomMargin = Pj.icD(r12, 15.0f);
        r6.setLayoutParams(r8);
        r6.setAlpha(0.34f);
        r6.setText("loading");
        r6.setTextColor(Color.parseColor("#FFFFFF"));
        r6.setTextSize(1, 19.0f);
        r0.addView(r5);
        r0.addView(r6);
        PAGFrameLayout r7 = new PAGFrameLayout(r12);
        r7.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        TwoSemicirclesView r10 = new TwoSemicirclesView(r12, null);
        this.yiw = r10;
        r10.setId(520093751);
        this.yiw.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        TwoSemicirclesView r11 = new TwoSemicirclesView(r12, null);
        this.so = r11;
        r11.setId(520093752);
        this.so.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r7.addView(this.yiw);
        r7.addView(this.so);
        pvs(r12);
        addView(r0);
        addView(r7);
        addView(this.NB);
    }
}
