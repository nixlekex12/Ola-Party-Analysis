package com.bytedance.sdk.openadsdk.common;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.vA;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends yiw {
    private LinearLayout Mxy;
    ObjectAnimator pvs;
    private AnimatorSet so;

    public NB(Context r1, String r2, String[] r3, bNS r4, vA r5) {
        super(r1, r2, r3, r4, r5);
    }

    private View sUS() {
        PAGLinearLayout r0 = new PAGLinearLayout(this.sUS);
        r0.setGravity(17);
        r0.setOrientation(1);
        LinearLayout r2 = new LinearLayout(this.sUS);
        this.Mxy = r2;
        r2.setLayoutDirection(0);
        ViewGroup.LayoutParams r3 = new LinearLayout.LayoutParams(-1, Pj.icD(this.sUS, 60.0f));
        this.Mxy.setGravity(17);
        this.Mxy.setOrientation(0);
        r0.addView(this.Mxy, r3);
        int r4 = Pj.icD(this.sUS, 17.0f);
        int r5 = Pj.icD(this.sUS, 35.0f);
        int r6 = Pj.icD(this.sUS, 1.5f);
        View r7 = new View(this.sUS);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(r4, r5);
        int r9 = -r6;
        r8.rightMargin = r9;
        r7.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_ad_landing_loading_three_left"));
        this.Mxy.addView(r7, r8);
        View r10 = new View(this.sUS);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(r4, r5);
        r11.rightMargin = r9;
        r10.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_ad_landing_loading_three_mid"));
        this.Mxy.addView(r10, r11);
        View r12 = new View(this.sUS);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(r4, r5);
        r12.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_ad_landing_loading_three_mid"));
        this.Mxy.addView(r12, r13);
        View r14 = new View(this.sUS);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(r4, r5);
        r15.leftMargin = r9;
        r14.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_ad_landing_loading_three_mid"));
        this.Mxy.addView(r14, r15);
        View r16 = new View(this.sUS);
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams(r4, r5);
        r17.leftMargin = r9;
        r16.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_ad_landing_loading_three_right"));
        this.Mxy.addView(r16, r17);
        PAGLinearLayout r18 = new PAGLinearLayout(this.sUS);
        LinearLayout.LayoutParams r19 = new LinearLayout.LayoutParams(-1, -2);
        r19.topMargin = Pj.icD(this.sUS, 10.0f);
        r18.setGravity(17);
        r18.setOrientation(0);
        r0.addView(r18, r19);
        PAGTextView r20 = new PAGTextView(this.sUS);
        r20.setId(kj.wS);
        LinearLayout.LayoutParams r21 = new LinearLayout.LayoutParams(-2, -2);
        r21.gravity = 17;
        r20.setGravity(17);
        r20.setPadding(Pj.icD(this.sUS, 10.0f), 0, 0, 0);
        r20.setText(uc.pvs(this.sUS, "tt_loading_language"));
        r20.setTextColor(Color.parseColor("#80161823"));
        r20.setTextSize(14.0f);
        r18.addView(r20, r21);
        vA r1 = this.yiw;
        if (r1 == null) goto L5;
        r20.setText(r1.NB());
    L5:
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void Jd() {
        super.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void icD() {
        this.so = new AnimatorSet();
        LinearLayout r0 = this.Mxy;
        if (r0 == null) goto L16;
        ObjectAnimator r1 = ObjectAnimator.ofFloat(r0.getChildAt(0), "translationY", new float[]{-9.0f, 9.0f}).setDuration(300);
        this.pvs = r1;
        r1.setRepeatMode(2);
        this.pvs.setRepeatCount(-1);
        AnimatorSet.Builder r2 = this.so.play(this.pvs);
        int r8 = 1;
    L6:
        if (r8 >= this.Mxy.getChildCount()) goto L11;
        float r9 = -9.0f;
        if ((r8 % 2) != 0) goto L10;
        r9 = 9.0f;
    L10:
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.Mxy.getChildAt(r8), "translationY", new float[]{-r9, r9}).setDuration(300);
        r10.setRepeatMode(2);
        r10.setRepeatCount(-1);
        r2 = r2.with(r10);
        r8 = r8 + 1;
        goto L6
    L11:
        this.so.start();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    protected void pvs() {
        this.NB = sUS();
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void pvs(int r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void vG() {
        ObjectAnimator r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        AnimatorSet r1 = this.so;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }
}
