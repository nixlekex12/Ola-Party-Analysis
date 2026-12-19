package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class TTInteractionStyle002003Layout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003Layout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle002003Layout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle002003Layout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView icD(Context r2) {
        PAGTextView r3 = super.icD(r2);
        r3.setTextColor(-1);
        return r3;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r10) {
        PAGLinearLayout r0 = new PAGLinearLayout(r10);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r0.setOrientation(1);
        addView(r0);
        PAGFrameLayout r3 = new PAGFrameLayout(r10);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, 0);
        r4.weight = 337.0f;
        r3.setLayoutParams(r4);
        r0.addView(r3);
        PAGFrameLayout r5 = NB(r10);
        this.pvs = r5;
        r5.setId(kj.Tdd);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r6);
        r3.addView(this.pvs);
        PAGImageView r7 = sUS(r10);
        this.icD = r7;
        r7.setId(kj.Mnp);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -1);
        this.icD.setLayoutParams(r8);
        r3.addView(this.icD);
        PAGLogoView r9 = so(r10);
        FrameLayout.LayoutParams r11 = new FrameLayout.LayoutParams(-2, -2);
        r11.gravity = 80;
        int r12 = Pj.icD(r10, 10.0f);
        r11.leftMargin = r12;
        r11.topMargin = r12;
        r11.bottomMargin = r12;
        r9.setLayoutParams(r11);
        r3.addView(r9);
        PAGLinearLayout r13 = new PAGLinearLayout(r10);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-1, 0);
        r14.weight = 263.0f;
        r13.setLayoutParams(r14);
        r13.setOrientation(1);
        r13.setGravity(81);
        int r1 = Pj.icD(r10, 16.0f);
        r13.setPadding(r1, r1, r1, r1);
        r0.addView(r13);
        TTRoundRectImageView r2 = yiw(r10);
        this.vG = r2;
        r2.setId(kj.EFw);
        int r15 = Pj.icD(r10, 45.0f);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(r15, r15);
        this.vG.setLayoutParams(r16);
        r13.addView(this.vG);
        PAGTextView r17 = icD(r10);
        this.Jd = r17;
        r17.setId(kj.SJ);
        LinearLayout.LayoutParams r18 = new LinearLayout.LayoutParams(-2, -2);
        r18.topMargin = Pj.icD(r10, 4.0f);
        this.Jd.setLayoutParams(r18);
        r13.addView(this.Jd);
        PAGTextView r19 = vG(r10);
        this.NB = r19;
        r19.setId(kj.ig);
        LinearLayout.LayoutParams r20 = new LinearLayout.LayoutParams(-2, -2);
        r20.topMargin = r12;
        r20.bottomMargin = Pj.icD(r10, 25.0f);
        this.NB.setLayoutParams(r20);
        r13.addView(this.NB);
        PAGTextView r21 = Jd(r10);
        this.sUS = r21;
        r21.setId(kj.sR);
        LinearLayout.LayoutParams r22 = new LinearLayout.LayoutParams(-1, Pj.icD(r10, 32.0f));
        r22.topMargin = r1;
        this.sUS.setLayoutParams(r22);
        r13.addView(this.sUS);
    }
}
