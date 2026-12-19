package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.cR;

/* JADX INFO: loaded from: classes2.dex */
public class ArbitrageLoadingLayout extends LandingPageLoadingLayout {
    public ArbitrageLoadingLayout(@NonNull Context r1) {
        super(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout
    public void pvs() {
        post(new AnonymousClass1(this));
    }

    public void pvs(cR r13, String r14, int r15, String r16, long r17, boolean r19, int r20, long r21) {
        if (getVisibility() == 8) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r13, r14, r15, r16, SystemClock.elapsedRealtime() - r17, r19, r20, r21);
        super.icD();
        return;
    }
}
