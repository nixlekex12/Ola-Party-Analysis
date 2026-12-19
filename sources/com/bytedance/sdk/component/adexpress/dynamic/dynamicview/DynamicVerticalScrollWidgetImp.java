package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;

/* JADX INFO: loaded from: classes.dex */
public class DynamicVerticalScrollWidgetImp extends DynamicBaseWidgetImp {
    private Runnable OT;
    ObjectAnimator icD;
    ObjectAnimator pvs;
    private boolean rCZ;
    private int uc;

    public DynamicVerticalScrollWidgetImp(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        this.OT = new AnonymousClass1(this);
    }

    private void pvs() {
        final View r0 = getChildAt(this.uc);
        int r1 = this.uc;
        if (r1 != 0) goto L6;
        this.rCZ = false;
    L6:
        if ((r1 + 1) < getChildCount()) goto L8;
    L11:
        boolean r2 = true;
    L13:
        if (this.Ju.Wyp().NB().pvs() == true) goto L16;
        if (r2 == false) goto L16;
        this.rCZ = true;
        final View r3 = getChildAt(this.uc - 1);
        this.pvs = ObjectAnimator.ofFloat(r0, "translationY", new float[]{0.0f, (this.so + getChildAt(this.uc).getHeight()) / 2});
    L24:
        this.pvs.setInterpolator(new LinearInterpolator());
        this.pvs.addListener(new AnonymousClass2(this, r0));
        if (this.rCZ == false) goto L27;
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r3, "translationY", new float[]{(-(this.so + r3.getHeight())) / 2, 0.0f});
    L28:
        this.icD = r4;
        this.icD.setInterpolator(new LinearInterpolator());
        this.icD.addListener(new AnonymousClass3(this, r3));
        this.pvs.setDuration(500);
        this.icD.setDuration(500);
        this.pvs.start();
        this.icD.start();
        if (this.rCZ == false) goto L31;
        int r5 = this.uc - 1;
    L32:
        this.uc = r5;
        postDelayed(this.OT, 3000);
        return;
    L31:
        int r6 = this.uc + 1;
        this.uc = r6;
        r5 = r6 % getChildCount();
        goto L32
    L27:
        r4 = ObjectAnimator.ofFloat(r3, "translationY", new float[]{(this.so + r3.getHeight()) / 2, 0.0f});
    L16:
        int r7 = this.uc;
        if (r2 == false) goto L19;
        int r8 = r7 + 2;
    L20:
        View r9 = getChildAt(r8 % getChildCount());
        this.pvs = ObjectAnimator.ofFloat(r0, "translationY", new float[]{0.0f, (-(this.so + getChildAt(this.uc).getHeight())) / 2});
        if (r2 == false) goto L23;
        this.uc++;
    L23:
        r3 = r9;
        goto L24
    L19:
        r8 = r7 + 1;
        goto L20
    L8:
        if (((ViewGroup) getChildAt(this.uc + 1)).getChildCount() <= 0) goto L11;
        r2 = false;
        goto L13
    }

    static /* synthetic */ void pvs(DynamicVerticalScrollWidgetImp r0) {
        r0.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.NB
    public void icD() {
        removeCallbacks(this.OT);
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
        postDelayed(this.OT, 2500);
    }
}
