package com.bytedance.sdk.component.adexpress.dynamic.animation.pvs;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Wyp extends Jd {
    private pvs Jd;
    private float NB;
    private float sUS;

    private class pvs {
        private View icD;
        final /* synthetic */ Wyp pvs;

        public pvs(Wyp r1, View r2) {
            this.pvs = r1;
            this.icD = r2;
        }

        public void pvs(int r5) {
            if ("top".equals(this.pvs.icD.pvs()) == true) goto L5;
            ViewGroup.LayoutParams r0 = this.icD.getLayoutParams();
            r0.height = r5;
            this.icD.setLayoutParams(r0);
            this.icD.requestLayout();
            return;
        L5:
            if ((this.pvs.vG instanceof ViewGroup) == false) goto L10;
            int r1 = 0;
        L8:
            if (r1 >= ((ViewGroup) this.pvs.vG).getChildCount()) goto L10;
            ((ViewGroup) this.pvs.vG).getChildAt(r1).setTranslationY(r5 - Wyp.icD(this.pvs));
            r1 = r1 + 1;
        L10:
            Wyp r2 = this.pvs;
            r2.vG.setTranslationY(Wyp.icD(r2) - r5);
        }
    }

    public Wyp(View r1, com.bytedance.sdk.component.adexpress.dynamic.vG.pvs r2) {
        super(r1, r2);
    }

    static /* synthetic */ float icD(Wyp r0) {
        return r0.NB;
    }

    static /* synthetic */ pvs pvs(Wyp r0) {
        return r0.Jd;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.pvs.Jd
    List<ObjectAnimator> pvs() {
        View r0 = this.vG;
        if ((r0 instanceof ImageView) == true) goto L5;
    L7:
        this.vG.setAlpha(0.0f);
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this.vG, "alpha", new float[]{0.0f, 1.0f}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        this.Jd = new pvs(this, this.vG);
        final int r2 = this.vG.getLayoutParams().height;
        this.NB = r2;
        this.sUS = this.vG.getLayoutParams().width;
        if ("left".equals(this.icD.pvs()) == false) goto L10;
    L13:
        int r6 = (int) this.sUS;
        String r3 = "width";
    L14:
        ObjectAnimator r4 = ObjectAnimator.ofInt(this.Jd, r3, new int[]{0, r6}).setDuration((int) (this.icD.Wyp() * 1000.0d));
        ArrayList r5 = new ArrayList();
        r5.add(pvs(r1));
        r5.add(pvs(r4));
        ((ObjectAnimator) r5.get(0)).addListener(new AnonymousClass1(this, r2));
        return r5;
    L10:
        if ("right".equals(this.icD.pvs()) == true) goto L13;
        r3 = "height";
        r6 = r2;
        goto L14
    L5:
        if ((r0.getParent() instanceof DynamicBaseWidget) == false) goto L7;
        this.vG = (View) this.vG.getParent();
        goto L7
    }
}
