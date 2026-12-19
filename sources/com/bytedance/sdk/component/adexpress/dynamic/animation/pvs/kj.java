package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class kj extends Jd {
    public kj(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> pvs() {
        this.vG.setTag(2097610711, Integer.valueOf(this.icD.Jd()));
        View r0 = this.vG;
        if (r0 != null) goto L5;
    L7:
        int r1 = 0;
        int r3 = 1;
    L8:
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.vG, "shineValue", new float[]{r1, r3}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r4 = new ArrayList();
        r4.add(pvs(r2));
        return r4;
    L5:
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(r0.getContext()) == false) goto L7;
        r1 = 1;
        r3 = 0;
        goto L8
    }
}
