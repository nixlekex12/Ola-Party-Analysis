package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class DSPAdChoice extends PAGImageView {
    public DSPAdChoice(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        setVisibility(8);
        setId(kj.Yjw);
    }

    public void pvs(int r4, cR r5) {
        if (r5.SJ() == false) goto L5;
    L8:
        Pj.pvs(this, 0);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs((int) Pj.pvs(getContext(), r4, true), this, r5);
        return;
    L5:
        if (r5.Mnp() == true) goto L7;
        return;
    L7:
        if (r5.so() == true) goto L8;
    }
}
