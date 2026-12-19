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
public class TTInteractionStyle002003HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle002003HLayout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle002003HLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle002003HLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView icD(Context r3) {
        PAGTextView r4 = super.icD(r3);
        r4.setTextColor(-1);
        r4.setTextSize(2, 13.0f);
        r4.setText("Pangle");
        return r4;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r11) {
        PAGLinearLayout r0 = new PAGLinearLayout(r11);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r0.setOrientation(1);
        addView(r0);
        PAGFrameLayout r3 = new PAGFrameLayout(r11);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-1, 0);
        r4.weight = 2.0f;
        r3.setLayoutParams(r4);
        r0.addView(r3);
        PAGFrameLayout r5 = NB(r11);
        this.pvs = r5;
        r5.setId(kj.Tdd);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r6);
        r3.addView(this.pvs);
        PAGImageView r7 = sUS(r11);
        this.icD = r7;
        r7.setId(kj.Mnp);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -1);
        this.icD.setLayoutParams(r8);
        r3.addView(this.icD);
        PAGLogoView r9 = so(r11);
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(-2, -2);
        r10.gravity = 80;
        int r12 = Pj.icD(r11, 10.0f);
        r10.leftMargin = r12;
        r10.topMargin = r12;
        r10.bottomMargin = r12;
        r9.setLayoutParams(r10);
        r3.addView(r9);
        PAGLinearLayout r13 = new PAGLinearLayout(r11);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-1, 0);
        r14.weight = 1.0f;
        r13.setLayoutParams(r14);
        r13.setOrientation(1);
        r13.setGravity(81);
        int r15 = Pj.icD(r11, 16.0f);
        r13.setPadding(r15, r15, r15, r15);
        r0.addView(r13);
        PAGRelativeLayout r1 = new PAGRelativeLayout(r11);
        r1.setId(kj.FN);
        r1.setLayoutParams(new LinearLayout.LayoutParams(-2, Pj.icD(r11, 40.0f)));
        r1.setGravity(17);
        r13.addView(r1);
        TTRoundRectImageView r16 = yiw(r11);
        this.vG = r16;
        r16.setId(kj.EFw);
        int r17 = Pj.icD(r11, 35.0f);
        RelativeLayout.LayoutParams r18 = new RelativeLayout.LayoutParams(r17, r17);
        r18.addRule(20);
        r18.addRule(9);
        r18.addRule(15);
        this.vG.setLayoutParams(r18);
        r1.addView(this.vG);
        PAGTextView r19 = icD(r11);
        this.Jd = r19;
        r19.setId(kj.SJ);
        RelativeLayout.LayoutParams r20 = new RelativeLayout.LayoutParams(-2, r12 * 2);
        int r21 = Pj.icD(r11, 6.0f);
        r20.leftMargin = r21;
        r20.setMarginStart(r21);
        r20.addRule(1, this.vG.getId());
        r20.addRule(17, this.vG.getId());
        this.Jd.setLayoutParams(r20);
        r1.addView(this.Jd);
        PAGTextView r22 = vG(r11);
        this.NB = r22;
        r22.setId(kj.ig);
        RelativeLayout.LayoutParams r23 = new RelativeLayout.LayoutParams(-2, Pj.icD(r11, 20.0f));
        r23.addRule(3, this.Jd.getId());
        r23.addRule(8, this.vG.getId());
        r23.addRule(17, this.vG.getId());
        r23.addRule(1, this.vG.getId());
        r23.leftMargin = r21;
        r23.setMarginStart(r21);
        this.NB.setLayoutParams(r23);
        r1.addView(this.NB);
        PAGTextView r2 = Jd(r11);
        this.sUS = r2;
        r2.setId(kj.sR);
        LinearLayout.LayoutParams r24 = new LinearLayout.LayoutParams(-1, Pj.icD(r11, 22.0f));
        r24.topMargin = r15;
        this.sUS.setLayoutParams(r24);
        r13.addView(this.sUS);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView vG(Context r2) {
        PAGTextView r3 = super.vG(r2);
        r3.setTextColor(-1);
        return r3;
    }
}
