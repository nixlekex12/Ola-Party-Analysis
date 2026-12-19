package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class RewardFullBaseLayout extends PAGFrameLayout {
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs;

    public RewardFullBaseLayout(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        super(r2.jhZ);
        this.pvs = r2;
    }

    private void pvs(View r3, ViewGroup r4) {
        if (r3 == null) goto L5;
        r4.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.icD.icD r4) {
        r4.pvs(this);
        if (this.pvs.pvs == 1) goto L7;
        RFEndCardBackUpLayout r0 = r4.so();
        if (r0 == null) goto L7;
        addView(r0, new FrameLayout.LayoutParams(-1, -1));
    L7:
        pvs(r4.Mxy(), this);
        pvs(r4.Wyp(), this);
    }
}
