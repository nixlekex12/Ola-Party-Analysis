package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class qh extends Jd {
    public qh(View r2, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r3) {
        super(r2, r3);
        ViewGroup r4 = (ViewGroup) r2.getParent();
        if (r4 == null) goto L14;
        r4.setClipChildren(false);
        r4.setClipToPadding(false);
        ViewGroup r5 = (ViewGroup) r4.getParent();
        if (r5 != null) goto L7;
        return;
    L7:
        if ((r5 instanceof DynamicBaseWidget) == false) goto L16;
        r5.setClipChildren(false);
        r5.setClipToPadding(false);
        ViewGroup r6 = (ViewGroup) r5.getParent();
        if (r6 != null) goto L11;
        return;
    L11:
        if ((r6 instanceof DynamicBaseWidget) == false) goto L18;
        r6.setClipChildren(false);
        r6.setClipToPadding(false);
        return;
    L18:
        return;
    L16:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        float r0 = (float) this.icD.qh();
        float r1 = (float) this.icD.kj();
        String r2 = this.icD.mnm();
        float r4 = 1.0f;
        if ("reverse".equals(r2) == false) goto L5;
    L8:
        float r3 = 1.0f;
    L9:
        this.vG.setTag(2097610710, this.icD.icD());
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.vG, "scaleX", new float[]{r0, r4}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ObjectAnimator r6 = ObjectAnimator.ofFloat(this.vG, "scaleY", new float[]{r1, r3}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r7 = new ArrayList();
        r7.add(pvs(r5));
        r7.add(pvs(r6));
        return r7;
    L5:
        if ("alternate-reverse".equals(r2) == true) goto L8;
        r4 = r0;
        r3 = r1;
        r0 = 1.0f;
        r1 = 1.0f;
        goto L9
    }
}
