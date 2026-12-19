package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class qh {
    private final pvs Jd;
    private boolean NB;
    com.bytedance.sdk.component.adexpress.dynamic.Jd icD;
    TopProxyLayout pvs;
    private boolean sUS;
    private final Activity vG;

    public qh(pvs r2) {
        this.vG = r2.od;
        this.Jd = r2;
    }

    public void Jd() {
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    public void Jd(boolean r2) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setShowSkip(r2);
        return;
    }

    public void NB() {
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    public void NB(boolean r2) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setSkipEnable(r2);
        return;
    }

    public void icD() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.Jd();
        return;
    }

    public void icD(int r6) {
        TopProxyLayout r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getITopLayout() == null) goto L21;
        if (r6 == 0) goto L27;
        View r1 = this.pvs.getITopLayout().findViewById(520093713);
        if (r1 != null) goto L11;
        return;
    L11:
        if ((r1.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == true) goto L13;
        return;
    L13:
        if (r1.getWidth() > 0) goto L15;
        return;
    L15:
        if (r1.getVisibility() != 0) goto L25;
        int[] r2 = new int[2];
        r1.getLocationOnScreen(r2);
        int r7 = r6 - (r2[0] + r1.getWidth());
        if (r7 >= Pj.icD(this.vG, 16.0f)) goto L26;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r1.getLayoutParams();
        r3.rightMargin = ((ViewGroup.MarginLayoutParams) r1.getLayoutParams()).rightMargin + (Pj.icD(this.vG, 16.0f) - r7);
        r1.requestLayout();
        return;
    L26:
        return;
    L25:
        return;
    L27:
        return;
    }

    public void icD(boolean r2) {
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.setSoundMute(r2);
    L5:
        com.bytedance.sdk.component.adexpress.dynamic.Jd r1 = this.icD;
        if (r1 == null) goto L9;
        r1.setSoundMute(r2);
        return;
    }

    public void pvs() {
        if (this.NB == false) goto L5;
        return;
    L5:
        this.NB = true;
        pvs r1 = this.Jd;
        TopProxyLayout r2 = r1.tQ;
        if (r2 == null) goto L8;
        this.pvs = r2;
        this.sUS = true;
    L9:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L17;
        r0.pvs(this.Jd.icD);
        if (this.Jd.icD.SJ() == false) goto L15;
        pvs(false);
        return;
    L15:
        pvs(this.Jd.icD.yhq());
        return;
    L17:
        return;
    L8:
        this.pvs = (TopProxyLayout) r1.qD.findViewById(com.bytedance.sdk.openadsdk.utils.kj.xyK);
        goto L9
    }

    public void pvs(int r4) {
        TopProxyLayout r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((r0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.pvs.getLayoutParams();
        r1.topMargin = r4 - Pj.icD(this.vG, 20.0f);
        return;
    }

    public void pvs(com.bytedance.sdk.component.adexpress.dynamic.Jd r1) {
        this.icD = r1;
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.top.icD r2) {
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setListener(r2);
        return;
    }

    public void pvs(CharSequence r2) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setSkipText(r2);
        return;
    }

    public void pvs(String r2, CharSequence r3) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.pvs(String.valueOf(r2), r3);
        return;
    }

    public void pvs(boolean r2) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setShowDislike(r2);
        return;
    }

    public void sUS() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.vG();
        return;
    }

    public void vG() {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.NB();
        return;
    }

    public void vG(boolean r2) {
        if (this.sUS == false) goto L5;
        return;
    L5:
        TopProxyLayout r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setShowSound(r2);
        return;
    }
}
