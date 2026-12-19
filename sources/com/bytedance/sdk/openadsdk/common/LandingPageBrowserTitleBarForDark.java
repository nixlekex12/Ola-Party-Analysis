package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class LandingPageBrowserTitleBarForDark extends RelativeLayout {
    public LandingPageBrowserTitleBarForDark(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        Context r0 = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, Pj.icD(r0, 44.0f)));
        setBackgroundColor(Color.parseColor("#46000000"));
        PAGImageView r1 = new PAGImageView(r0);
        r1.setId(520093720);
        r1.setClickable(true);
        r1.setFocusable(true);
        r1.setImageDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(r0, "tt_leftbackicon_selector_for_dark"));
        r1.setPadding(Pj.icD(r0, 12.0f), Pj.icD(r0, 5.0f), Pj.icD(r0, 10.0f), Pj.icD(r0, 5.0f));
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -2);
        r5.addRule(15);
        addView(r1, r5);
        PAGImageView r2 = new PAGImageView(r0);
        r2.setId(520093716);
        r2.setClickable(true);
        r2.setFocusable(true);
        r2.setPadding(Pj.icD(r0, 12.0f), Pj.icD(r0, 5.0f), Pj.icD(r0, 10.0f), Pj.icD(r0, 5.0f));
        r2.setImageDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(r0, "tt_titlebar_close_seletor_for_dark"));
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-2, -2);
        r10.addRule(15);
        r10.addRule(1, 520093720);
        addView(r2, r10);
        PAGTextView r3 = new PAGTextView(r0);
        int r4 = kj.UYh;
        r3.setId(r4);
        r3.setPadding(Pj.icD(r0, 12.0f), Pj.icD(r0, 5.0f), Pj.icD(r0, 10.0f), Pj.icD(r0, 5.0f));
        r3.setText(uc.icD(r0, "tt_reward_feedback"));
        r3.setTextColor(Color.parseColor("#222222"));
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(11);
        r6.addRule(15);
        addView(r3, r6);
        PAGTextView r7 = new PAGTextView(r0);
        r7.setId(kj.FFl);
        r7.setSingleLine(true);
        r7.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        r7.setGravity(17);
        r7.setTextColor(Color.parseColor("#222222"));
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(Pj.icD(r0, 240.0f), -2);
        r8.addRule(15);
        r8.addRule(1, 520093716);
        r8.addRule(0, r4);
        int r9 = Pj.icD(r0, 25.0f);
        r8.rightMargin = r9;
        r8.leftMargin = r9;
        addView(r7, r8);
    }
}
