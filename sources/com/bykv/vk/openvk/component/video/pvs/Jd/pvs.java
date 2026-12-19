package com.bykv.vk.openvk.component.video.pvs.Jd;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs implements vG {
    private vG.pvs Jd;
    private vG.sUS NB;
    private vG.NB icD;
    protected boolean pvs;
    private vG.yiw sUS;
    private vG.Jd so;
    private vG.icD vG;
    private vG.InterfaceC0183vG yiw;

    public pvs() {
    }

    protected final void Jd() {
        vG.sUS r0 = this.NB;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.vG(this);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    protected final void icD() {
        vG.NB r0 = this.icD;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.icD(this);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    protected final boolean icD(int r3, int r4) {
        vG.Jd r1 = this.so;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        if (r1.icD(this, r3, r4) == false) goto L9;
        return true;
    L9:
        return false;
    }

    public void pvs() {
        this.icD = null;
        this.Jd = null;
        this.vG = null;
        this.NB = null;
        this.sUS = null;
        this.yiw = null;
        this.so = null;
    }

    protected final void pvs(int r2) {
        vG.pvs r0 = this.Jd;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.pvs(this, r2);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    protected final void pvs(int r7, int r8, int r9, int r10) {
        vG.yiw r0 = this.sUS;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.pvs(this, r7, r8, r9, r10);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.Jd r1) {
        this.so = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.NB r1) {
        this.icD = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.icD r1) {
        this.vG = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.pvs r1) {
        this.Jd = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.sUS r1) {
        this.NB = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.InterfaceC0183vG r1) {
        this.yiw = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public final void pvs(vG.yiw r1) {
        this.sUS = r1;
    }

    @Override // com.bykv.vk.openvk.component.video.pvs.Jd.vG
    public void pvs(boolean r1) {
        this.pvs = r1;
    }

    protected final boolean pvs(int r3, int r4) {
        vG.InterfaceC0183vG r1 = this.yiw;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        if (r1.pvs(this, r3, r4) == false) goto L9;
        return true;
    L9:
        return false;
    }

    protected final void vG() {
        vG.icD r0 = this.vG;     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        r0.pvs(this);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }
}
