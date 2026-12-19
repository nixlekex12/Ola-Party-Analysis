package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.DynamicLottieView;

/* JADX INFO: loaded from: classes.dex */
public class qh implements so<ViewGroup> {
    private final FrameLayout icD;
    private final DynamicLottieView pvs;

    public qh(Context r9, DynamicBaseWidget r10, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r11, String r12) {
        DynamicLottieView r0 = new DynamicLottieView(r9);
        this.pvs = r0;
        r0.setImageLottieTosPath(r12);
        FrameLayout r13 = new FrameLayout(r9);
        this.icD = r13;
        r13.addView(r0, new FrameLayout.LayoutParams(-2, -2));
        double r1 = r11.cGU();
        double r2 = 1.0d;
        if (r1 != 0.0d) goto L5;
        r1 = 1.0d;
    L5:
        double r6 = r11.Ca();
        if (r6 == 0.0d) goto L9;
        r2 = r6;
    L9:
        FrameLayout.LayoutParams r14 = new FrameLayout.LayoutParams((int) ((((double) r10.getDynamicWidth()) * 0.32d) * r1), (int) ((((double) r10.getDynamicWidth()) * 0.32d) * r2));
        r14.gravity = 17;
        r13.setLayoutParams(r14);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.Jd();
        ViewParent r0 = this.icD.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L6;
        ((ViewGroup) r0).removeView(this.icD);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.sUS();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public ViewGroup vG() {
        return this.icD;
    }
}
