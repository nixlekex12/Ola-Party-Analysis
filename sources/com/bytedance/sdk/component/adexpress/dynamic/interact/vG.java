package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;

/* JADX INFO: loaded from: classes.dex */
public class vG implements so {
    private CircleLongPressView pvs;

    public vG(Context r3, DynamicBaseWidget r4, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r5) {
        this.pvs = new CircleLongPressView(r3);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, 180.0f), (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(r3, 180.0f));
        r6.gravity = 17;
        this.pvs.setLayoutParams(r6);
        this.pvs.setGuideText(r5.cnN());
    }

    public CircleLongPressView Jd() {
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
