package com.bytedance.adsdk.ugeno.core.pvs;

import com.bytedance.adsdk.ugeno.core.Ju;
import com.bytedance.adsdk.ugeno.core.qh;
import com.bytedance.sdk.component.uchain.action.EventChainAction;
import com.bytedance.sdk.component.uchain.listener.ICustomRouter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements Ju {
    private JSONObject Jd;
    private volatile C0199pvs NB;
    private String icD;
    private Ju pvs;
    private boolean sUS;
    private boolean vG;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.core.pvs.pvs$pvs, reason: collision with other inner class name */
    class C0199pvs implements ICustomRouter {
        private Ju.icD Jd;
        final /* synthetic */ pvs icD;
        Ju.pvs pvs;
        private qh vG;

        C0199pvs(pvs r1) {
            this.icD = r1;
        }

        public void pvs(Ju.icD r1) {
            this.Jd = r1;
        }

        public void pvs(Ju.pvs r1) {
            this.pvs = r1;
        }

        public void pvs(qh r1) {
            this.vG = r1;
        }
    }

    public pvs(Ju r2) {
        this.vG = true;
        this.pvs = r2;
    }

    private C0199pvs icD() {
        if (this.NB == null) goto L7;
        return this.NB;
    L7:
        monitor-enter(C0199pvs.class);
    L17:
        th = move-exception;
        throw th;
    L9:
        if (this.NB == null) goto L13;
        C0199pvs r1 = this.NB;     // Catch: Throwable -> L17
        monitor-exit(C0199pvs.class);     // Catch: Throwable -> L17
        return r1;
    L13:
        this.NB = new C0199pvs(this);     // Catch: Throwable -> L17
        monitor-exit(C0199pvs.class);     // Catch: Throwable -> L17
        return this.NB;
    }

    private void icD(qh r2, Ju.icD r3, Ju.pvs r4) {
        Ju r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r2, r3, r4);
    }

    private void vG(qh r2, Ju.icD r3, Ju.pvs r4) {
        if (this.NB != null) goto L5;
        this.NB = icD();
    L5:
        this.NB.pvs(r2);
        this.NB.pvs(r3);
        this.NB.pvs(r4);
        JSONObject r5 = r2.vG();
        if (r5 != null) goto L8;
        return;
    L8:
        new EventChainAction.Builder(r5.optString("type")).setChainData(this.Jd).setEventChainLifeCycleListener(new AnonymousClass1(this)).build().run();
    }

    public void icD(boolean r1) {
        this.sUS = r1;
    }

    @Override // com.bytedance.adsdk.ugeno.core.Ju
    public void pvs(qh r2, Ju.icD r3, Ju.pvs r4) {
        if (pvs() == false) goto L6;
        vG(r2, r3, r4);
        return;
    L6:
        icD(r2, r3, r4);
    }

    public void pvs(String r1) {
        this.icD = r1;
    }

    public void pvs(JSONObject r1) {
        this.Jd = r1;
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }

    public boolean pvs() {
        if (this.vG == false) goto L12;
        String r0 = this.icD;
        if (r0 != null) goto L7;
        return false;
    L7:
        if ("3".compareTo(r0) <= 0) goto L9;
        return false;
    L9:
        if (this.Jd == null) goto L16;
        return true;
    L16:
        return false;
    L12:
        return false;
    }
}
