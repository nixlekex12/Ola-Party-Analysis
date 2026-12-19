package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;

/* JADX INFO: loaded from: classes.dex */
public class DynamicBaseScrollWidgetImp extends DynamicBaseWidgetImp {
    ObjectAnimator icD;
    ObjectAnimator pvs;
    private Runnable rCZ;
    private int uc;

    public DynamicBaseScrollWidgetImp(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        this.rCZ = new AnonymousClass1(this);
    }

    private void pvs() {
        final View r0 = getChildAt(this.uc);
        final View r1 = getChildAt((this.uc + 1) % getChildCount());
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r0, "translationY", new float[]{0.0f, (-(this.so + getChildAt(this.uc).getHeight())) / 2});
        this.pvs = r4;
        r4.setInterpolator(new LinearInterpolator());
        this.pvs.addListener(new AnonymousClass2(this, r0));
        ObjectAnimator r2 = ObjectAnimator.ofFloat(r1, "translationY", new float[]{(this.so + r1.getHeight()) / 2, 0.0f});
        this.icD = r2;
        r2.setInterpolator(new LinearInterpolator());
        this.icD.addListener(new AnonymousClass3(this, r1));
        this.pvs.setDuration(500);
        this.icD.setDuration(500);
        this.pvs.start();
        this.icD.start();
        int r3 = this.uc + 1;
        this.uc = r3;
        this.uc = r3 % getChildCount();
        postDelayed(this.rCZ, 2000);
    }

    static /* synthetic */ void pvs(DynamicBaseScrollWidgetImp r0) {
        r0.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB
    public void icD() {
        removeCallbacks(this.rCZ);
        ObjectAnimator r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.removeAllUpdateListeners();
        this.pvs.cancel();
    L5:
        ObjectAnimator r1 = this.icD;
        if (r1 == null) goto L8;
        r1.removeAllUpdateListeners();
        this.icD.cancel();
    L8:
        super.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int r0 = 0;
    L4:
        if (r0 >= getChildCount()) goto L9;
        View r1 = getChildAt(r0);
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1.getLayoutParams();
        r2.topMargin = (this.so - r2.height) / 2;
        r1.setLayoutParams(r2);
        if (r0 == 0) goto L8;
        r1.setVisibility(8);
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        postDelayed(this.rCZ, 2500);
    }
}
