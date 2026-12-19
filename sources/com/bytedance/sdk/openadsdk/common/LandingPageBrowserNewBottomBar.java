package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class LandingPageBrowserNewBottomBar extends LinearLayout {
    public LandingPageBrowserNewBottomBar(Context r1) {
        super(r1);
        pvs();
    }

    private static ImageView pvs(Context r3, float r4, float r5, float r6, float r7) {
        PAGImageView r0 = new PAGImageView(r3);
        r0.setClickable(true);
        r0.setFocusable(true);
        r0.setPadding(Pj.icD(r3, r6), Pj.icD(r3, r7), Pj.icD(r3, r6), Pj.icD(r3, r7));
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(Pj.icD(r3, 40.0f), Pj.icD(r3, 44.0f));
        if (r4 <= 0.0f) goto L6;
        r8.leftMargin = Pj.icD(r3, r4);
    L6:
        if (r5 <= 0.0f) goto L8;
        r8.rightMargin = Pj.icD(r3, r5);
    L8:
        r0.setLayoutParams(r8);
        return r0;
    }

    private void pvs() {
        Context r0 = getContext();
        setId(kj.tQ);
        setLayoutParams(new ViewGroup.LayoutParams(-1, Pj.icD(r0, 44.5f)));
        setBackgroundColor(-1);
        setClickable(true);
        setFocusable(true);
        setOrientation(1);
        View r1 = new View(r0);
        r1.setBackgroundColor(Color.parseColor("#1F161823"));
        addView(r1, new LinearLayout.LayoutParams(-1, Pj.icD(r0, 0.5f)));
        PAGLinearLayout r2 = new PAGLinearLayout(r0);
        r2.setOrientation(0);
        addView(r2, new LinearLayout.LayoutParams(-1, Pj.icD(r0, 44.0f)));
        ImageView r7 = pvs(r0, 16.0f, 0.0f, 14.75f, 12.5f);
        r7.setId(kj.elv);
        r7.setImageResource(uc.Jd(r0, "tt_ad_arrow_backward_wrapper"));
        r2.addView(r7);
        View r8 = new View(r0);
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(0, 0);
        r9.weight = 1.0f;
        r2.addView(r8, r9);
        ImageView r5 = pvs(r0, 8.0f, 0.0f, 14.75f, 12.5f);
        r5.setId(kj.tCd);
        r5.setImageResource(uc.Jd(r0, "tt_ad_arrow_forward_wrapper"));
        r2.addView(r5);
        View r6 = new View(r0);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(0, 0);
        r10.weight = 1.0f;
        r2.addView(r6, r10);
        ImageView r11 = pvs(r0, 8.0f, 0.0f, 10.0f, 12.0f);
        r11.setId(kj.Wby);
        r11.setImageResource(uc.Jd(r0, "tt_ad_refresh"));
        r2.addView(r11);
        View r12 = new View(r0);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(0, 0);
        r13.weight = 1.0f;
        r2.addView(r12, r13);
        ImageView r3 = pvs(r0, 0.0f, 16.0f, 9.0f, 11.0f);
        r3.setId(kj.MY);
        r3.setImageResource(uc.Jd(r0, "tt_ad_link"));
        r2.addView(r3);
    }
}
