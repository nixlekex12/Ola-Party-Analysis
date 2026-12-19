package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class bNS implements com.bytedance.sdk.openadsdk.core.ugen.Jd.vG {
    private String Jd;
    private String NB;
    private long icD;
    private long pvs;
    private final AtomicBoolean sUS;
    private int vG;

    public bNS() {
        this.sUS = new AtomicBoolean(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugen.Jd.vG
    public void pvs() {
        this.pvs = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugen.Jd.vG
    public void pvs(int r1, String r2, String r3) {
        this.vG = r1;
        this.Jd = r2;
        this.NB = r3;
        this.icD = SystemClock.elapsedRealtime();
        this.sUS.set(false);
    }

    public void pvs(cR r23, String r24) {
        if (this.sUS.get() == false) goto L6;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r23, false, r24, "success", this.icD - this.pvs, this.NB, "ad", 0, null);
        return;
    L6:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r23, false, r24, "fail", this.icD - this.pvs, this.NB, "ad", this.vG, this.Jd);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugen.Jd.vG
    public void pvs(String r3) {
        this.NB = r3;
        this.icD = SystemClock.elapsedRealtime();
        this.sUS.set(true);
    }
}
