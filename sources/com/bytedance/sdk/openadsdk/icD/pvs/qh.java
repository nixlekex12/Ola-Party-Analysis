package com.bytedance.sdk.openadsdk.icD.pvs;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.settings.mnm;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qh implements com.bytedance.sdk.component.sUS.pvs.NB {
    private final String pvs;

    public qh() {
        this.pvs = "[6109]";
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean IP() {
        return BinderPoolService.pvs;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public Executor Jd() {
        return ae.vG();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public void Ju() {
        pvs.pvs(pvs.sUS);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public String Mxy() {
        return jlb.vG();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public Executor NB() {
        return ae.yiw();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public com.bytedance.sdk.component.sUS.pvs.NB.vG Wyp() {
        return new yiw();
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public String icD(String r2) {
        return com.bytedance.sdk.component.Jd.pvs.pvs(r2, com.bytedance.sdk.openadsdk.core.pvs.pvs());
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean icD() {
        return false;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public com.bytedance.sdk.component.sUS.pvs.yiw kj() {
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public com.bytedance.sdk.component.sUS.pvs.Jd.pvs pvs(JSONObject r1) {
        return null;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public String pvs(String r2) {
        return com.bytedance.sdk.component.Jd.pvs.icD(r2, com.bytedance.sdk.openadsdk.core.pvs.pvs());
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public void pvs(boolean r2) {
        pvs.pvs(pvs.sUS, r2);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public void pvs(boolean r2, int r3, long r4, com.bytedance.sdk.component.sUS.pvs.sUS.Jd r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        pvs.pvs(pvs.vG, r2, r3, r4);
        if (r2 == false) goto L8;
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("track_link_result", false, new Ju(true, r6));
        return;
    L8:
        IP r5 = mnm.Lxj().sR();
        if (r5 != null) goto L11;
    L18:
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("track_link_result", false, new Ju(false, r6));
        return;
    L11:
        if (r6.Jd() >= r5.pvs(r6.sUS())) goto L18;
        if (r5.pvs() == false) goto L21;
        Runnable r7 = r6.pvs(com.bytedance.sdk.openadsdk.core.qh.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()), null);
        if (r7 == null) goto L20;
        ae.pvs().schedule(r7, r5.icD(r6.sUS()), TimeUnit.SECONDS);
        return;
    L20:
        return;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean pvs() {
        return false;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean pvs(Context r1) {
        return com.bytedance.sdk.component.utils.mnm.pvs(r1);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public com.bytedance.sdk.component.sUS.pvs.sUS qh() {
        monitor-enter(this);
        com.bytedance.sdk.component.sUS.pvs.sUS r0 = com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public int sUS() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean so() {
        return true;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public int vG(String r2) {
        return mnm.Lxj().sR().pvs(r2);
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean vG() {
        return true;
    }

    @Override // com.bytedance.sdk.component.sUS.pvs.NB
    public boolean yiw() {
        return false;
    }
}
