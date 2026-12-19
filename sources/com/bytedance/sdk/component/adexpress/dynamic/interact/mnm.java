package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.widget.SlideRightView;

/* JADX INFO: loaded from: classes.dex */
public class mnm implements so {
    private com.bytedance.sdk.component.adexpress.dynamic.vG.yiw Jd;
    private Context icD;
    private SlideRightView pvs;
    private DynamicBaseWidget vG;

    public mnm(Context r1, DynamicBaseWidget r2, com.bytedance.sdk.component.adexpress.dynamic.vG.yiw r3) {
        this.icD = r1;
        this.vG = r2;
        this.Jd = r3;
        Jd();
    }

    private void Jd() {
        this.pvs = new SlideRightView(this.icD);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.Jd.yiw.pvs(this.icD, 120.0f));
        r0.gravity = 17;
        this.pvs.setLayoutParams(r0);
        this.pvs.setClipChildren(false);
        this.pvs.setGuideText(this.Jd.cnN());
        DynamicBaseWidget r1 = this.vG;
        if (r1 == null) goto L6;
        this.pvs.setOnClickListener((View.OnClickListener) r1.getDynamicClickListener());
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void icD() {
        SlideRightView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public void pvs() {
        SlideRightView r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.so
    public ViewGroup vG() {
        return this.pvs;
    }
}
