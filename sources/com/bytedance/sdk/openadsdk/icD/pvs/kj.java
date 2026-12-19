package com.bytedance.sdk.openadsdk.icD.pvs;

import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
class kj implements com.bytedance.sdk.openadsdk.Wyp.vG.icD {
    public static final kj pvs = null;

    static {
        pvs = new kj();
    }

    private kj() {
    }

    private void pvs(com.bytedance.sdk.component.so.so r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (ae.sUS() == true) goto L8;
        ae.icD(r2, 5);
        return;
    L8:
        r2.run();
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.vG.icD
    public void pvs(com.bytedance.sdk.openadsdk.Wyp.icD r2) {
        pvs(r2, false);
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.vG.icD
    public void pvs(final com.bytedance.sdk.openadsdk.Wyp.icD r3, final boolean r4) {
        final String r1 = "uploadLogEvent";
        pvs(new AnonymousClass1(this, r1, r3, r4));
    }
}
