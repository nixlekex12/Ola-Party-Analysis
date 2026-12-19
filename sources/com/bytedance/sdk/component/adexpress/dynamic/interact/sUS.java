package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView2;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends cR<ClickSlideUpView> {
    public sUS(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        super(r1, r2, r3);
        pvs(r3);
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r2) {
        this.pvs = new ClickSlideUpView2(this.icD);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r3.gravity = 81;
        this.pvs.setLayoutParams(r3);
        SlideUpView r4 = this.pvs;
        if ((r4 instanceof ClickSlideUpView2) == false) goto L6;
        ((ClickSlideUpView2) r4).setButtonText(this.Jd.cnN());
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.cR
    protected void Jd() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.cR, com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.cR, com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.pvs();
    }
}
