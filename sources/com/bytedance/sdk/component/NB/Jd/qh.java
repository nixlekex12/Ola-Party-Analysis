package com.bytedance.sdk.component.NB.Jd;

/* JADX INFO: loaded from: classes.dex */
public class qh extends pvs {
    public qh() {
    }

    private void pvs(int r2, String r3, Throwable r4, com.bytedance.sdk.component.NB.vG.vG r5) {
        r5.pvs(new so(r2, r3, r4));
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public String pvs() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.NB.Jd.Mxy
    public void pvs(final com.bytedance.sdk.component.NB.vG.vG r10) {
        final com.bytedance.sdk.component.NB.vG.sUS r3 = r10.zM();
        com.bytedance.sdk.component.NB.Jd r0 = r3.Jd();
        r10.pvs(false);
        com.bytedance.sdk.component.NB.sUS r1 = r0.pvs(new com.bytedance.sdk.component.NB.icD.vG(r10.pvs(), r10.Ju(), r10.IP(), r10.OT()));     // Catch: Throwable -> L15
        int r2 = r1.icD();     // Catch: Throwable -> L15
        r10.pvs(r1.pvs());     // Catch: Throwable -> L15
        if (r1.icD() != 200) goto L10;
        final byte[] r6 = (byte[]) r1.vG();     // Catch: Throwable -> L15
        r10.pvs(new icD(r6, r1));     // Catch: Throwable -> L15
        final String r5 = r10.Wyp();     // Catch: Throwable -> L15
        final com.bytedance.sdk.component.NB.icD r4 = r10.uc();     // Catch: Throwable -> L15
        if (r4.vG() == false) goto L8;
        r3.icD(r10.uc()).pvs(r5, r6);     // Catch: Throwable -> L15
    L8:
        r3.sUS().submit(new AnonymousClass1(this, r4, r3, r10, r5, r6));     // Catch: Throwable -> L15
        return;
    L10:
        r3.so();     // Catch: Throwable -> L15
        String.valueOf(r1);     // Catch: Throwable -> L15
        Throwable r7 = null;
        Object r8 = r1.vG();     // Catch: Throwable -> L15
        if ((r8 instanceof Throwable) == false) goto L13;
        r7 = (Throwable) r8;     // Catch: Throwable -> L15
    L13:
        pvs(r2, r1.Jd(), r7, r10);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        pvs(1004, "net request failed!", th, r10);
    }
}
