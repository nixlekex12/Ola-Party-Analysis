package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.BluePressInteractView;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements so {
    private BluePressInteractView pvs;

    public pvs(Context r10, DynamicBaseWidget r11, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r12) {
        double r0 = r12.cGU();
        double r2 = 1.0d;
        if (r0 != 0.0d) goto L5;
        r0 = 1.0d;
    L5:
        double r6 = r12.Ca();
        if (r6 == 0.0d) goto L9;
        r2 = r6;
    L9:
        int r1 = (int) ((((double) r11.getDynamicWidth()) * 0.32d) * r0);
        int r13 = (int) ((((double) r11.getDynamicWidth()) * 0.32d) * r2);
        this.pvs = new BluePressInteractView(r10, r1, r13);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(r1, r13);
        r3.gravity = 17;
        r3.topMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r10, r12.Cwg() - 7);
        r3.leftMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r10, r12.neB() - 3);
        this.pvs.setLayoutParams(r3);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public ViewGroup vG() {
        return this.pvs;
    }
}
