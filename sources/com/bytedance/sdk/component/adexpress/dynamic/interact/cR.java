package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

/* JADX INFO: loaded from: classes.dex */
public class cR<E extends SlideUpView> implements so<E> {
    protected com.bytedance.sdk.component.adexpress.dynamic.vG.yiw Jd;
    protected int NB;
    protected Context icD;
    protected SlideUpView pvs;
    protected DynamicBaseWidget vG;

    public cR(Context r2, DynamicBaseWidget r3, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r4) {
        this(r2, r3, r4, 0);
    }

    public cR(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3, int r4) {
        this.NB = r4;
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
        Jd();
    }

    protected void Jd() {
        this.pvs = new SlideUpView(this.icD, this.Jd.jhZ());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 200.0f));
        r0.gravity = 81;
        r0.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 100 - this.NB);
        this.pvs.setLayoutParams(r0);
        this.pvs.setGuideText(this.Jd.cnN());     // Catch: Throwable -> L5
        return;
    }

    public E NB() {
        return (E) this.pvs;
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
        return NB();
    }
}
