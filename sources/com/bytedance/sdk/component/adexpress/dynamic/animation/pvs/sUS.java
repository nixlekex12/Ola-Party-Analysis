package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends Jd {
    public sUS(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        float r0 = this.vG.getLayoutParams().width;
        this.vG.setTranslationX(r0);
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.vG, "translationX", new float[]{r0, 0.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{0.0f, 1.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r3 = new ArrayList();
        r3.add(pvs(r1));
        r3.add(pvs(r2));
        return r3;
    }
}
