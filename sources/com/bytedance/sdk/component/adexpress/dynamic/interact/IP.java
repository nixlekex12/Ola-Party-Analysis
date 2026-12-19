package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.PressInteractView;

/* JADX INFO: loaded from: classes.dex */
public class IP implements so<PressInteractView> {
    private PressInteractView pvs;

    public IP(Context r3, DynamicBaseWidget r4, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r5) {
        this.pvs = new PressInteractView(r3);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, 180.0f), (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, 180.0f));
        r6.gravity = 17;
        r6.leftMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, 20.0f);
        this.pvs.setLayoutParams(r6);
        this.pvs.setGuideText(r5.cnN());
    }

    public PressInteractView Jd() {
        return this.pvs;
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
    public /* synthetic */ ViewGroup vG() {
        return Jd();
    }
}
