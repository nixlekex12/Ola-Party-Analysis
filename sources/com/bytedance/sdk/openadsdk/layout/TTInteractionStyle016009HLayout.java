package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class TTInteractionStyle016009HLayout extends TTInteractionStyleBaseFrameLayout {
    public TTInteractionStyle016009HLayout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle016009HLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle016009HLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView Jd(Context r3) {
        PAGTextView r0 = super.Jd(r3);
        r0.setBackground(so.pvs(r3, "tt_download_corner_bg"));
        r0.setTextSize(2, 15.0f);
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected PAGTextView icD(Context r3) {
        PAGTextView r0 = super.icD(r3);
        r0.setGravity(16);
        r0.setMaxWidth(Pj.icD(r3, 250.0f));
        r0.setTextColor(-1);
        r0.setTextSize(2, 17.0f);
        r0.setText("APP NAME");
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r12) {
        int r0 = Pj.icD(r12, 10.0f);
        int r1 = Pj.icD(r12, 16.0f);
        int r2 = Pj.icD(r12, 15.0f);
        int r3 = Pj.icD(r12, 20.0f);
        PAGRelativeLayout r4 = new PAGRelativeLayout(r12);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1);
        r5.gravity = 17;
        r4.setLayoutParams(r5);
        addView(r4);
        PAGFrameLayout r6 = NB(r12);
        this.pvs = r6;
        r6.setId(kj.Tdd);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, -1);
        this.pvs.setLayoutParams(r7);
        r4.addView(this.pvs);
        PAGImageView r8 = sUS(r12);
        this.icD = r8;
        r8.setId(kj.Mnp);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -1);
        this.icD.setLayoutParams(r9);
        r4.addView(this.icD);
        PAGRelativeLayout r10 = new PAGRelativeLayout(r12);
        int r11 = kj.pR;
        r10.setId(r11);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, Pj.icD(r12, 60.0f));
        r13.addRule(12);
        r13.rightMargin = r2;
        r13.leftMargin = r2;
        r13.bottomMargin = r2;
        r13.setMarginEnd(r2);
        r13.setMarginStart(r2);
        r10.setBackgroundColor(Color.parseColor("#26000000"));
        r10.setLayoutParams(r13);
        r4.addView(r10);
        TTRoundRectImageView r14 = yiw(r12);
        this.vG = r14;
        int r15 = kj.EFw;
        r14.setId(r15);
        int r16 = Pj.icD(r12, 50.0f);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(r16, r16);
        r17.addRule(20);
        r17.addRule(9);
        r17.addRule(15);
        this.vG.setLayoutParams(r17);
        r10.addView(this.vG);
        PAGTextView r18 = icD(r12);
        this.Jd = r18;
        r18.setId(kj.SJ);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-2, -2);
        r19.addRule(15);
        r19.leftMargin = r3;
        r19.setMarginStart(r3);
        r19.addRule(1, r15);
        r19.addRule(17, r15);
        this.Jd.setLayoutParams(r19);
        r10.addView(this.Jd);
        PAGTextView r20 = Jd(r12);
        this.sUS = r20;
        r20.setId(kj.sR);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(Pj.icD(r12, 100.0f), Pj.icD(r12, 30.0f));
        r21.addRule(21);
        r21.addRule(11);
        r21.addRule(15);
        r21.rightMargin = r0;
        r21.setMarginEnd(r0);
        this.sUS.setLayoutParams(r21);
        r10.addView(this.sUS);
        View r110 = so(r12);
        RelativeLayout.LayoutParams r22 = new RelativeLayout.LayoutParams(-2, -2);
        r22.addRule(2, r11);
        r22.leftMargin = r1;
        r22.bottomMargin = r0;
        r110.setLayoutParams(r22);
        r4.addView(r110);
    }
}
