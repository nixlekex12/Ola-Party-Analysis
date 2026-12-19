package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.DynamicUnlockView;

/* JADX INFO: loaded from: classes.dex */
public class zM implements so<DynamicUnlockView> {
    private final DynamicUnlockView pvs;

    public zM(Context r4, DynamicBaseWidget r5, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r6) {
        DynamicUnlockView r7 = new DynamicUnlockView(r4);
        this.pvs = r7;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r0.gravity = 81;
        if (r6.ea() <= 0) goto L6;
        int r1 = r6.ea();
    L9:
        r0.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r4, r1);
        r7.setLayoutParams(r0);
        r7.setClipChildren(false);
        r7.setText(r6.cnN());
        return;
    L6:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L8;
        r1 = 0;
        goto L9
    L8:
        r1 = 120;
        goto L9
    }

    public DynamicUnlockView Jd() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        DynamicUnlockView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        DynamicUnlockView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public /* synthetic */ ViewGroup vG() {
        return Jd();
    }
}
