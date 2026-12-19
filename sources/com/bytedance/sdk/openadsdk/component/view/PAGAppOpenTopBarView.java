package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenTopBarView extends PAGRelativeLayout {
    private final PAGTextView icD;
    private final PAGTextView pvs;

    public PAGAppOpenTopBarView(@NonNull Context r15) {
        super(r15);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int r0 = Pj.icD(r15, 12.0f);
        int r1 = Pj.icD(r15, 16.0f);
        int r3 = Pj.icD(r15, 20.0f);
        int r4 = Pj.icD(r15, 24.0f);
        PAGTextView r5 = new PAGTextView(r15);
        this.pvs = r5;
        r5.setId(520093713);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, r4);
        r6.topMargin = r3;
        r6.leftMargin = r1;
        r6.setMarginStart(r1);
        r5.setLayoutParams(r6);
        r5.setBackground(uc.vG(r15, "tt_app_open_top_bg"));
        r5.setGravity(17);
        r5.setPadding(r0, 0, r0, 0);
        r5.setText(uc.pvs(r15, "tt_reward_feedback"));
        r5.setTextColor(Color.parseColor("#ffffff"));
        r5.setTextSize(1, 14.0f);
        PAGTextView r12 = new PAGTextView(r15);
        this.icD = r12;
        r12.setId(520093714);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-2, r4);
        r13.topMargin = r3;
        r13.rightMargin = r1;
        r13.setMarginEnd(r1);
        r13.addRule(11);
        r13.addRule(21);
        r12.setLayoutParams(r13);
        r12.setBackground(uc.vG(r15, "tt_app_open_top_bg"));
        r12.setGravity(17);
        r12.setPadding(r0, 0, r0, 0);
        r12.setText(uc.icD(r15, "tt_txt_skip"));
        r12.setTextColor(Color.parseColor("#ffffff"));
        r12.setTextSize(1, 14.0f);
        addView(r5);
        addView(r12);
    }

    public PAGTextView getTopDislike() {
        return this.pvs;
    }

    public PAGTextView getTopSkip() {
        return this.icD;
    }
}
