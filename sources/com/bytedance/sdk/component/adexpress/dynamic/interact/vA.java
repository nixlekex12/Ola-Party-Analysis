package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideUp3DView;

/* JADX INFO: loaded from: classes.dex */
public class vA implements so<SlideUp3DView> {
    private com.bytedance.sdk.component.adexpress.dynamic.vG.yiw Jd;
    private Context icD;
    private SlideUp3DView pvs;
    private DynamicBaseWidget vG;

    public vA(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
        Jd();
    }

    protected void Jd() {
        this.pvs = new SlideUp3DView(this.icD);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 250.0f));
        r0.gravity = 81;
        r0.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 120.0f);
        this.pvs.setLayoutParams(r0);
        this.pvs.setGuideText(this.Jd.cnN());
    }

    public SlideUp3DView NB() {
        return this.pvs;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        this.pvs.vG();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        this.pvs.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public /* synthetic */ ViewGroup vG() {
        return NB();
    }
}
