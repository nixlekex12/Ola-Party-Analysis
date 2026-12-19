package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends Jd {
    public pvs(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        float r0 = this.icD.cR() / 100.0f;
        float r2 = this.icD.zM() / 100.0f;
        if ("reverse".equals(this.icD.mnm()) == true) goto L5;
    L7:
        this.vG.setAlpha(r0);
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{r0, r2}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r3 = new ArrayList();
        r3.add(pvs(r1));
        return r3;
    L5:
        if (this.icD.IP() > 0.0d) goto L7;
        r2 = r0;
        r0 = r2;
        goto L7
    }
}
