package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickInteractView;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements so {
    ClickInteractView pvs;

    public Jd(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        this.pvs = new ClickInteractView(r1);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(r2.getDynamicHeight(), r2.getDynamicHeight());
        r4.gravity = 17;
        this.pvs.setLayoutParams(r4);
    }

    public ClickInteractView Jd() {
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
