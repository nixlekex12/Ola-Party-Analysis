package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class LandingPageBrowserNewTitleBar extends RelativeLayout {
    public LandingPageBrowserNewTitleBar(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        setId(kj.Ca);
        setBackgroundColor(-1);
        Context r1 = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, Pj.icD(r1, 44.0f)));
        PAGImageView r2 = new PAGImageView(r1);
        int r4 = kj.Zm;
        r2.setId(r4);
        r2.setClickable(true);
        r2.setFocusable(true);
        r2.setPadding(Pj.icD(r1, 12.0f), Pj.icD(r1, 14.0f), Pj.icD(r1, 12.0f), Pj.icD(r1, 14.0f));
        r2.setImageResource(uc.Jd(r1, "tt_ad_xmark"));
        addView(r2, new RelativeLayout.LayoutParams(Pj.icD(r1, 40.0f), Pj.icD(r1, 44.0f)));
        PAGImageView r3 = new PAGImageView(r1);
        int r6 = kj.Ye;
        r3.setId(r6);
        r3.setPadding(Pj.icD(r1, 8.0f), Pj.icD(r1, 10.0f), Pj.icD(r1, 8.0f), Pj.icD(r1, 10.0f));
        r3.setImageResource(uc.Jd(r1, "tt_ad_feedback"));
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(Pj.icD(r1, 40.0f), Pj.icD(r1, 44.0f));
        r8.addRule(11);
        addView(r3, r8);
        PAGTextView r5 = new PAGTextView(r1);
        r5.setId(kj.HWd);
        r5.setSingleLine(true);
        r5.setEllipsize(TextUtils.TruncateAt.END);
        r5.setGravity(17);
        r5.setTextColor(Color.parseColor("#222222"));
        r5.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(Pj.icD(r1, 191.0f), Pj.icD(r1, 24.0f));
        r7.addRule(15);
        r7.addRule(0, r6);
        r7.addRule(1, r4);
        int r9 = Pj.icD(r1, 10.0f);
        r7.leftMargin = r9;
        r7.rightMargin = r9;
        addView(r5, r7);
        PAGProgressBar r10 = new PAGProgressBar(r1, null, R.style.Widget.ProgressBar.Horizontal);
        r10.setId(kj.Ayu);
        r10.setProgress(1);
        r10.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(r1, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, Pj.icD(r1, 2.0f));
        r11.addRule(12);
        addView(r10, r11);
        View r12 = new View(r1);
        r12.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, Pj.icD(r1, 0.5f));
        r13.addRule(12);
        addView(r12, r13);
    }
}
