package com.bytedance.sdk.openadsdk.core.pvs;

import com.bytedance.sdk.openadsdk.core.model.icD;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class pvs implements vA.pvs {
    private final vA.pvs pvs;

    public pvs(vA.pvs r1) {
        this.pvs = r1;
    }

    static /* synthetic */ vA.pvs pvs(pvs r0) {
        return r0.pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA.pvs
    public void pvs(final int r2, final String r3) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (ae.NB() == false) goto L8;
        this.pvs.pvs(r2, r3);
        return;
    L8:
        ae.pvs(new AnonymousClass1(this, r2, r3));
    }

    @Override // com.bytedance.sdk.openadsdk.core.vA.pvs
    public void pvs(final com.bytedance.sdk.openadsdk.core.model.pvs r2, final icD r3) {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (ae.NB() == false) goto L8;
        this.pvs.pvs(r2, r3);
        return;
    L8:
        ae.pvs(new AnonymousClass2(this, r2, r3));
    }
}
