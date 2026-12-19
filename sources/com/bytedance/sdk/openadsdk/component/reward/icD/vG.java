package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.mnm;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.qh;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends icD {
    public vG(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
    }

    private static ImageView Jd(Context r4) {
        PAGImageView r0 = new PAGImageView(r4);
        r0.setScaleType(ImageView.ScaleType.FIT_XY);
        r0.setImageResource(uc.Jd(r4, "tt_up_slide"));
        r0.setId(kj.ny);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(Pj.icD(r4, 18.0f), Pj.icD(r4, 16.0f));
        r1.gravity = 17;
        r1.topMargin = Pj.icD(r4, 45.0f);
        r0.setLayoutParams(r1);
        return r0;
    }

    private static SSWebView icD(Context r2) {
        SSWebView r0 = new SSWebView(r2);
        r0.setId(kj.rCZ);
        r0.setLayerType(2, null);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return r0;
    }

    static void icD(FrameLayout r8) {
        Context r0 = r8.getContext();
        PAGLinearLayout r1 = new PAGLinearLayout(r0);
        r1.setOrientation(1);
        r8.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout r9 = new PAGFrameLayout(r0);
        r9.setId(kj.Pj);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, 0);
        r2.weight = 1.0f;
        r1.addView(r9, r2);
        PAGFrameLayout r3 = new PAGFrameLayout(r0);
        r3.setId(kj.Wyp);
        r9.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        r3.addView(icD.pvs(r0));
        PAGFrameLayout r5 = new PAGFrameLayout(r0);
        r5.setId(kj.cR);
        r5.setVisibility(8);
        r5.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        r6.gravity = 17;
        r3.addView(r5, r6);
        PAGImageView r4 = new PAGImageView(r0);
        r4.setId(kj.zM);
        r4.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r5.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.pvs.icD(r9);
        PAGFrameLayout r10 = new PAGFrameLayout(r0);
        r10.setId(kj.uc);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, 0);
        r7.weight = 0.0f;
        r1.addView(r10, r7);
        r10.addView(icD(r0));
        LinearLayout r11 = vG(r0);
        r11.setBackgroundColor(Color.parseColor("#70161823"));
        r10.addView(r11);
        r11.addView(Jd(r0));
        com.bytedance.sdk.openadsdk.component.reward.view.pvs.pvs(r10);
    }

    public static void pvs(cR r1, FrameLayout r2, com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3) {
        if (mnm.icD(r1) == false) goto L7;
        icD(r2);
        return;
    L7:
        if (mnm.vG(r1) == false) goto L9;
    L13:
        vG(r2);
        return;
    L9:
        if (mnm.Jd(r1) == true) goto L13;
        icD.pvs(r2, r3);
    }

    public static boolean pvs(cR r1) {
        if (mnm.icD(r1) == false) goto L5;
        return true;
    L5:
        if (mnm.vG(r1) == false) goto L7;
        return true;
    L7:
        if (mnm.Jd(r1) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private static LinearLayout vG(Context r2) {
        PAGLinearLayout r0 = new PAGLinearLayout(r2);
        r0.setId(kj.OT);
        r0.setOrientation(1);
        r0.setVisibility(8);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return r0;
    }

    static void vG(FrameLayout r7) {
        Context r0 = r7.getContext();
        PAGFrameLayout r1 = new PAGFrameLayout(r0);
        r1.setId(kj.uc);
        r7.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        r1.addView(icD(r0));
        LinearLayout r2 = vG(r0);
        r2.setBackgroundColor(Color.parseColor("#99161823"));
        r1.addView(r2);
        r2.addView(Jd(r0));
        com.bytedance.sdk.openadsdk.component.reward.view.pvs.pvs(r1);
        PAGFrameLayout r3 = new PAGFrameLayout(r0);
        r3.setId(kj.Pj);
        r7.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        PAGFrameLayout r4 = new PAGFrameLayout(r0);
        r4.setId(kj.Wyp);
        r3.addView(r4, new FrameLayout.LayoutParams(-1, -1));
        r4.addView(icD.pvs(r0));
        PAGFrameLayout r5 = new PAGFrameLayout(r0);
        r5.setId(kj.cR);
        r5.setVisibility(8);
        r5.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        r6.gravity = 17;
        r4.addView(r5, r6);
        PAGImageView r8 = new PAGImageView(r0);
        r8.setId(kj.zM);
        r8.setScaleType(ImageView.ScaleType.FIT_CENTER);
        r5.addView(r8, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.pvs.icD(r3);
        View r9 = new PlayableLoadingView(r0);
        r9.setId(kj.cRf);
        r9.setClickable(true);
        r9.setFocusable(true);
        r7.addView(r9, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void IP() {
        if (mnm.icD(this.pvs.icD) == false) goto L13;
        com.bytedance.sdk.openadsdk.component.reward.view.NB r0 = this.pvs.gSd;
        if (r0 == null) goto L13;
        mnm r1 = r0.bNS;
        if (r1 == null) goto L13;
        if (r1.vG() == false) goto L11;
        this.pvs.gSd.vG(0);
        this.pvs.mnm.set(true);
        goto L13
    L11:
        this.pvs.vA.set(true);
        pvs(true, false, true, 80);
    L13:
        if (mnm.vG(this.pvs.icD) == false) goto L15;
    L16:
        pvs(true, false, true, 70);
        return;
    L15:
        if (mnm.Jd(this.pvs.icD) == true) goto L16;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean NB() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(FrameLayout r6) {
        if (mnm.vG(this.pvs.icD) == false) goto L8;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.pvs;
        qh r0 = r7.Ye;
        if (r0 == null) goto L9;
        r0.pvs(r7.icD.Mxy().icD() * 1000);
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(RewardFullBaseLayout r3) {
        pvs(this.icD, r3, this.pvs);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public int qh() {
        return 16;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean sUS() {
        if (mnm.icD(this.pvs.icD) == false) goto L6;
        return true;
    L6:
        if (mnm.vG(this.pvs.icD) == false) goto L8;
        return false;
    L8:
        if (mnm.Jd(this.pvs.icD) == true) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public RFEndCardBackUpLayout so() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void yiw() {
    }
}
