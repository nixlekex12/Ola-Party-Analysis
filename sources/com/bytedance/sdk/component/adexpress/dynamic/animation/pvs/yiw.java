package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends Jd {
    public yiw(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> pvs() {
        this.vG.setTag(2097610709, Integer.valueOf(this.icD.vG()));
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "marqueeValue", new float[]{0.0f, 1.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r1 = new ArrayList();
        r1.add(pvs(r0));
        return r1;
    }
}
