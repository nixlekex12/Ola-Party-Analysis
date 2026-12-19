package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class TTInteractionStyle003002HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle003002HLayout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle003002HLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle003002HLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r12) {
        int r0 = Pj.icD(r12, 10.0f);
        PAGLinearLayout r1 = new PAGLinearLayout(r12);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        r1.setLayoutParams(r2);
        r2.gravity = 17;
        r1.setOrientation(1);
        r1.setPadding(r0, r0, r0, r0);
        addView(r1);
        PAGFrameLayout r5 = new PAGFrameLayout(r12);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(-1, 0);
        r6.weight = 3.0f;
        r5.setLayoutParams(r6);
        r1.addView(r5);
        PAGFrameLayout r7 = NB(r12);
        this.pvs = r7;
        r7.setId(kj.Tdd);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r8);
        r5.addView(this.pvs);
        PAGImageView r9 = sUS(r12);
        this.icD = r9;
        r9.setId(kj.Mnp);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-1, -1);
        this.icD.setLayoutParams(r10);
        r5.addView(this.icD);
        PAGLogoView r11 = so(r12);
        FrameLayout.LayoutParams r13 = new FrameLayout.LayoutParams(-2, -2);
        r13.gravity = 80;
        r13.leftMargin = r0;
        r13.topMargin = r0;
        r13.bottomMargin = r0;
        r11.setLayoutParams(r13);
        r5.addView(r11);
        PAGRelativeLayout r14 = new PAGRelativeLayout(r12);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-1, 0);
        r15.weight = 1.0f;
        r14.setLayoutParams(r15);
        r1.addView(r14);
        TTRoundRectImageView r3 = yiw(r12);
        this.vG = r3;
        int r4 = kj.EFw;
        r3.setId(r4);
        int r16 = Pj.icD(r12, 40.0f);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(r16, r16);
        r17.addRule(15);
        this.vG.setLayoutParams(r17);
        r14.addView(this.vG);
        PAGTextView r18 = icD(r12);
        this.Jd = r18;
        r18.setId(kj.SJ);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-2, -2);
        r19.addRule(15);
        r19.leftMargin = r0;
        r19.setMarginStart(r0);
        r19.addRule(1, r4);
        r19.addRule(17, r4);
        this.Jd.setLayoutParams(r19);
        r14.addView(this.Jd);
        PAGTextView r20 = Jd(r12);
        this.sUS = r20;
        r20.setId(kj.sR);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(Pj.icD(r12, 100.0f), Pj.icD(r12, 32.0f));
        r21.addRule(11);
        r21.addRule(21);
        r21.addRule(15);
        this.sUS.setLayoutParams(r21);
        r14.addView(this.sUS);
    }
}
