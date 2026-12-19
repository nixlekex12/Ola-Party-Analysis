package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;

/* JADX INFO: loaded from: classes.dex */
public class icD implements so<DynamicBrushMaskView> {
    private DynamicBrushMaskView pvs;

    public icD(Context r3, DynamicBaseWidget r4, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r5) {
        this.pvs = new DynamicBrushMaskView(r3);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-2, -2);
        r6.gravity = 81;
        if (r5.ea() <= 0) goto L6;
        int r0 = r5.ea();
    L9:
        r6.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, r0);
        this.pvs.setLayoutParams(r6);
        this.pvs.setClipChildren(false);
        this.pvs.setBrushText(r5.cnN());
        return;
    L6:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L8;
        r0 = 0;
        goto L9
    L8:
        r0 = 120;
        goto L9
    }

    public DynamicBrushMaskView Jd() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        DynamicBrushMaskView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public /* synthetic */ ViewGroup vG() {
        return Jd();
    }
}
