package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class so extends Jd {
    public so(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    @SuppressLint({"ObjectAnimatorBinding"})
    List<ObjectAnimator> pvs() {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.vG, "rippleValue", new float[]{0.0f, 1.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ((ViewGroup) this.vG.getParent()).setClipChildren(false);
        ((ViewGroup) this.vG.getParent().getParent()).setClipChildren(false);
        ((ViewGroup) this.vG.getParent().getParent().getParent()).setClipChildren(false);
        this.vG.setTag(2097610712, this.icD.so());
        ArrayList r1 = new ArrayList();
        r1.add(pvs(r0));
        return r1;
    }
}
