package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends NB {
    public Jd(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.NB
    public void pvs(int r2, int r3) {
        super.pvs(r2, r3);
        if (cR.NB(this.Jd) == true) goto L5;
        return;
    L5:
        if (this.Jd.Gp() == 3) goto L7;
        return;
    L7:
        if (this.Jd.ae() != 0) goto L17;
        FrameLayout r4 = (FrameLayout) this.vG.qD.findViewById(kj.Wyp);     // Catch: Throwable -> L12
        r4.setBackgroundColor(Color.parseColor("#000000"));     // Catch: Throwable -> L12
        if (this.Jd.rcB() != 1) goto L18;
        int r5 = Pj.icD(mnm.pvs(), 90.0f);     // Catch: Throwable -> L12
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r4.getLayoutParams();     // Catch: Throwable -> L12
        r0.bottomMargin = r5;     // Catch: Throwable -> L12
        r4.setLayoutParams(r0);     // Catch: Throwable -> L12
        return;
    L18:
        return;
    L19:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.view.NB
    protected boolean pvs() {
        return false;
    }
}
