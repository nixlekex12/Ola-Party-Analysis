package com.bytedance.sdk.openadsdk.Wyp.vG;

/* JADX INFO: loaded from: classes2.dex */
class Jd implements icD {
    private static volatile Jd pvs;

    private Jd() {
    }

    public static Jd pvs() {
        if (pvs != null) goto L15;
        monitor-enter(Jd.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new Jd();     // Catch: Throwable -> L11
    L9:
        monitor-exit(Jd.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.vG.icD
    public void pvs(com.bytedance.sdk.openadsdk.Wyp.icD r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.Wyp.vG.icD
    public void pvs(com.bytedance.sdk.openadsdk.Wyp.icD r1, boolean r2) {
    }
}
