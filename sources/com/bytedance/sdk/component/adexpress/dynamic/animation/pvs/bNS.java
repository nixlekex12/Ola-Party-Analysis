package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bNS extends Jd {
    public bNS(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        float r0 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.sUS());
        float r1 = com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.icD.yiw());
        float r3 = 0.0f;
        if ("reverse".equals(this.icD.mnm()) == false) goto L5;
        r3 = r0;
        float r2 = r1;
        r0 = 0.0f;
        r1 = 0.0f;
    L7:
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(this.vG.getContext()) == false) goto L9;
        r0 = -r0;
        r3 = -r3;
    L9:
        this.vG.setTranslationX(r0);
        this.vG.setTranslationY(r1);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this.vG, "translationX", new float[]{r0, r3}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.vG, "translationY", new float[]{r1, r2}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r6 = new ArrayList();
        r6.add(pvs(r4));
        r6.add(pvs(r5));
        return r6;
    L5:
        r2 = 0.0f;
        goto L7
    }
}
