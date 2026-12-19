package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NB extends Jd {
    public NB(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    private void Jd(List<ObjectAnimator> r6) {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.uc())}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        r0.setInterpolator(new BounceInterpolator());
        r6.add(pvs(r0));
    }

    private void icD(List<ObjectAnimator> r6) {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.uc())}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        r0.setInterpolator(new BounceInterpolator());
        r0.addListener(new AnonymousClass1(this));
        r6.add(pvs(r0));
    }

    private void pvs(List<ObjectAnimator> r8) {
        float r0 = -com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.uc());
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.vG, "translationY", new float[]{0.0f, r0}).setDuration(((int) (this.icD.Wyp() * 1000.0d)) / 2);
        r1.setInterpolator(new LinearInterpolator());
        r1.setRepeatMode(2);
        com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2 = this.icD;
        r2.sUS(r2.bNS() * 2);
        r8.add(pvs(r1));
    }

    private void vG(List<ObjectAnimator> r6) {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "translationY", new float[]{0.0f, -com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.uc())}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        r0.setInterpolator(new BounceInterpolator());
        r0.addListener(new AnonymousClass2(this));
        r6.add(pvs(r0));
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        ArrayList r0 = new ArrayList();
        String r1 = this.icD.rCZ();
        switch(r1.hashCode()) {
            case 3029889: goto L15;
            case 3387192: goto L12;
            case 483313230: goto L9;
            case 1356771568: goto L6;
            default: goto L17;
        };
    L17:
        byte r2 = -1;
    L18:
        if (r2 == 0) goto L24;
        if (r2 == 1) goto L23;
        if (r2 == 2) goto L22;
        vG(r0);
    L25:
        return r0;
    L22:
        icD(r0);
        goto L25
    L23:
        Jd(r0);
        goto L25
    L24:
        pvs(r0);
        goto L25
    L6:
        if (r1.equals("backwards") == false) goto L17;
        r2 = 2;
        goto L18
    L9:
        if (r1.equals("forwards") == false) goto L17;
        r2 = 1;
        goto L18
    L12:
        if (r1.equals("none") == false) goto L17;
        r2 = 3;
        goto L18
    L15:
        if (r1.equals("both") == false) goto L17;
        r2 = 0;
        goto L18
    }
}
