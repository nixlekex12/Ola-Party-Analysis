package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* JADX INFO: loaded from: classes.dex */
public class NB extends cR<ClickSlideUpView> {
    public NB(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        super(r1, r2, r3);
        pvs(r3);
    }

    private void pvs(com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r4) {
        this.pvs = new ClickSlideUpView(this.icD);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -2);
        r0.gravity = 81;
        r0.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, r4.ea());
        this.pvs.setLayoutParams(r0);
        this.pvs.setSlideText(this.Jd.cnN());
        SlideUpView r5 = this.pvs;
        if ((r5 instanceof ClickSlideUpView) == false) goto L6;
        ((ClickSlideUpView) r5).setButtonText(this.Jd.Wyp());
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
