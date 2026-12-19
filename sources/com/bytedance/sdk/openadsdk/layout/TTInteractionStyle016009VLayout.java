package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class TTInteractionStyle016009VLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle016009VLayout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle016009VLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle016009VLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView Jd(Context r3) {
        PAGTextView r0 = super.Jd(r3);
        r0.setBackground(so.pvs(r3, "tt_download_corner_bg"));
        r0.setTextSize(2, 14.0f);
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView icD(Context r3) {
        PAGTextView r0 = new PAGTextView(r3);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setGravity(16);
        r0.setMaxWidth(Pj.icD(r3, 153.0f));
        r0.setSingleLine();
        r0.setText("Pangle");
        r0.setTextColor(-1);
        r0.setTextSize(2, 14.0f);
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r15) {
        int r0 = Pj.icD(r15, 10.0f);
        int r1 = Pj.icD(r15, 6.0f);
        int r2 = Pj.icD(r15, 16.0f);
        int r3 = Pj.icD(r15, 15.0f);
        PAGRelativeLayout r4 = new PAGRelativeLayout(r15);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1);
        r5.gravity = 17;
        r4.setLayoutParams(r5);
        addView(r4);
        PAGFrameLayout r6 = NB(r15);
        this.pvs = r6;
        r6.setId(kj.Tdd);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r7);
        r4.addView(this.pvs);
        PAGImageView r8 = sUS(r15);
        this.icD = r8;
        r8.setId(kj.Mnp);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -1);
        this.icD.setLayoutParams(r9);
        r4.addView(this.icD);
        PAGRelativeLayout r10 = new PAGRelativeLayout(r15);
        int r11 = kj.pR;
        r10.setId(r11);
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-1, Pj.icD(r15, 48.0f));
        r12.addRule(12);
        r10.setLayoutParams(r12);
        r10.setBackgroundColor(Color.parseColor("#26000000"));
        r10.setGravity(16);
        r10.setPadding(r3, 0, 0, 0);
        r4.addView(r10);
        TTRoundRectImageView r13 = yiw(r15);
        this.vG = r13;
        int r14 = kj.EFw;
        r13.setId(r14);
        int r16 = Pj.icD(r15, 40.0f);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(r16, r16);
        r17.addRule(20);
        r17.addRule(9);
        r17.addRule(15);
        r17.leftMargin = r0;
        r17.setMarginStart(r0);
        this.vG.setLayoutParams(r17);
        r10.addView(this.vG);
        PAGLinearLayout r18 = new PAGLinearLayout(r15);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-2, -1);
        r19.addRule(17, r14);
        r19.addRule(1, r14);
        r18.setLayoutParams(r19);
        r18.setGravity(16);
        r18.setOrientation(1);
        r10.addView(r18);
        PAGTextView r20 = icD(r15);
        this.Jd = r20;
        r20.setId(kj.SJ);
        LinearLayout.LayoutParams r21 = new LinearLayout.LayoutParams(Pj.icD(r15, 130.0f), Pj.icD(r15, 20.0f));
        r21.leftMargin = r1;
        r21.setMarginStart(r1);
        this.Jd.setLayoutParams(r21);
        r18.addView(this.Jd);
        PAGTextView r22 = vG(r15);
        this.NB = r22;
        r22.setId(kj.ig);
        LinearLayout.LayoutParams r23 = new LinearLayout.LayoutParams(-2, -2);
        r23.leftMargin = r1;
        r23.setMarginStart(r1);
        this.NB.setLayoutParams(r23);
        r18.addView(this.NB);
        PAGTextView r24 = Jd(r15);
        this.sUS = r24;
        r24.setId(kj.sR);
        RelativeLayout.LayoutParams r25 = new RelativeLayout.LayoutParams(Pj.icD(r15, 80.0f), Pj.icD(r15, 30.0f));
        r25.addRule(21);
        r25.addRule(11);
        r25.addRule(15);
        r25.rightMargin = r0;
        r25.setMarginEnd(r0);
        this.sUS.setLayoutParams(r25);
        r10.addView(this.sUS);
        View r110 = so(r15);
        RelativeLayout.LayoutParams r26 = new RelativeLayout.LayoutParams(-2, -2);
        r26.addRule(2, r11);
        r26.leftMargin = r2;
        r26.bottomMargin = r0;
        r110.setLayoutParams(r26);
        r4.addView(r110);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView vG(Context r3) {
        PAGTextView r0 = super.vG(r3);
        r0.setGravity(16);
        r0.setMaxWidth(Pj.icD(r3, 153.0f));
        r0.setTextColor(-1);
        r0.setTextSize(2, 13.0f);
        return r0;
    }
}
