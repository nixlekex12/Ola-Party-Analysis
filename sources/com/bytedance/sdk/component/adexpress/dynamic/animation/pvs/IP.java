package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IP extends Jd {
    public IP(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "rotation", new float[]{0.0f, this.icD.NB(), 0.0f, this.icD.NB(), 0.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r1 = new ArrayList();
        r1.add(pvs(r0));
        return r1;
    }
}
