package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Ju extends Jd {
    public Ju(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        View r0 = this.vG;
        if ((r0 instanceof ImageView) == true) goto L5;
    L7:
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.vG, "stretchValue", new float[]{0.0f, 1.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r2 = new ArrayList();
        r2.add(pvs(r1));
        return r2;
    L5:
        if ((r0.getParent() instanceof DynamicImageView) == false) goto L7;
        View r3 = (View) this.vG.getParent();
        this.vG = r3;
        ((ViewGroup) r3).setClipChildren(true);
        ((ViewGroup) this.vG.getParent()).setClipChildren(true);
        goto L7
    }
}
