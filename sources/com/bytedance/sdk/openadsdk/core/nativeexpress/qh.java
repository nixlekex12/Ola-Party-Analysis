package com.bytedance.sdk.openadsdk.core.nativeexpress;

import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class qh implements com.bytedance.adsdk.ugeno.core.mnm, com.bytedance.sdk.component.adexpress.icD.Mxy {
    private final String Jd;
    private long NB;
    private final String icD;
    private final com.bytedance.sdk.openadsdk.icD.vG.NB pvs;
    private final cR vG;

    public qh(com.bytedance.sdk.openadsdk.icD.vG.NB r1, String r2, cR r3, String r4) {
        this.pvs = r1;
        this.icD = r2;
        this.Jd = r4;
        this.vG = r3;
    }

    static /* synthetic */ String icD(qh r0) {
        return r0.icD;
    }

    static /* synthetic */ cR pvs(qh r0) {
        return r0.vG;
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void Jd() {
        this.pvs.pvs();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void Jd(int r2) {
        if (r2 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r3 = this.pvs;
        String r0 = "dynamic_sub_render2_start";
    L5:
        r3.Jd(r0);
        return;
    L7:
        r3 = this.pvs;
        r0 = "dynamic_sub_render_start";
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void Mxy() {
        this.pvs.bNS();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void NB() {
        this.pvs.icD();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void NB(int r2) {
        if (r2 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r3 = this.pvs;
        String r0 = "dynamic_sub_render2_end";
    L5:
        r3.Jd(r0);
        return;
    L7:
        r3 = this.pvs;
        r0 = "dynamic_sub_render_end";
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void Wyp() {
        this.pvs.icD();
    }

    @Override // com.bytedance.adsdk.ugeno.core.mnm
    public void icD() {
        this.pvs.NB("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void icD(int r2) {
        if (r2 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r3 = this.pvs;
        String r0 = "dynamic_sub_analysis2_start";
    L5:
        r3.Jd(r0);
        return;
    L7:
        r3 = this.pvs;
        r0 = "dynamic_sub_analysis_start";
        goto L5
    }

    @Override // com.bytedance.adsdk.ugeno.core.mnm
    public void pvs() {
        this.pvs.NB("ugen_render_start");
        this.pvs.NB("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void pvs(int r3) {
        this.NB = System.currentTimeMillis();
        if (r3 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r4 = this.pvs;
        String r0 = "dynamic_render2_start";
    L5:
        r4.vG(r0);
        return;
    L7:
        r4 = this.pvs;
        r0 = "dynamic_render_start";
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void pvs(int r7, int r8, String r9, boolean r10) {
        if (r10 == true) goto L5;
        this.pvs.pvs(true);
    L5:
        if (r7 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r11 = this.pvs;
        String r12 = "dynamic_render2_error";
    L8:
        r11.icD(r8, r12);
        Mxy.pvs("NDR", r8, r9, this.icD, this.Jd, this.vG);
        return;
    L7:
        r11 = this.pvs;
        r12 = "dynamic_render_error";
        goto L8
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void pvs(int r9, String r10) {
        this.pvs.pvs(r9, null);
        Mxy.pvs("Web", r9, r10, this.icD, this.Jd, this.vG);
    }

    @Override // com.bytedance.adsdk.ugeno.core.mnm
    public void pvs(com.bytedance.adsdk.ugeno.core.bNS r10) {
        if (r10.pvs() != 0) goto L5;
        this.pvs.NB("ugen_sub_render_end");
        this.pvs.sUS("ugen_render_success");
    L6:
        this.pvs.pvs(true);
        return;
    L5:
        this.pvs.vG(r10.pvs(), "ugen_render_error");
        Mxy.pvs("UGen", r10.pvs(), r10.icD(), this.icD, this.Jd, this.vG);
        goto L6
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void pvs(boolean r2) {
        this.pvs.pvs(r2 ? 1 : 0);
    }

    public void qh() {
        this.pvs.qh();
        this.pvs.kj();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void sUS() {
        this.pvs.vG();
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void sUS(int r3) {
        System.currentTimeMillis();
        if (r3 != 3) goto L5;
        this.pvs.yiw("dynamic_render2_success");
        final String r4 = "dynamic2_render";
    L6:
        this.pvs.pvs(true);
        final String r1 = "dynamic_success";
        ae.icD(new AnonymousClass1(this, r1, r4), 10);
        return;
    L5:
        this.pvs.yiw("dynamic_render_success");
        r4 = "dynamic_backup_native_render";
        goto L6
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void so() {
        this.pvs.IP();
    }

    @Override // com.bytedance.adsdk.ugeno.core.mnm
    public void vG() {
        this.pvs.NB("ugen_sub_render_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void vG(int r2) {
        if (r2 != 3) goto L7;
        com.bytedance.sdk.openadsdk.icD.vG.NB r3 = this.pvs;
        String r0 = "dynamic_sub_analysis2_end";
    L5:
        r3.Jd(r0);
        return;
    L7:
        r3 = this.pvs;
        r0 = "dynamic_sub_analysis_end";
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.icD.Mxy
    public void yiw() {
        this.pvs.pvs(true);
        this.pvs.Ju();
        final String r1 = "native_success";
        ae.icD(new AnonymousClass2(this, r1), 10);
    }
}
