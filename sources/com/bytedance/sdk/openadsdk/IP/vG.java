package com.bytedance.sdk.openadsdk.IP;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private pvs Jd;
    private int NB;
    private icD icD;
    private final String pvs;
    private Runnable sUS;
    private Jd vG;

    public vG(Jd r3) {
        this.pvs = "StrategyCenter";
        this.sUS = new AnonymousClass2(this);
        NB r0 = new NB(r3);
        this.vG = r0;
        String r4 = r0.vG();
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L7:
        this.icD = new icD(this.vG.icD(), r4);
        return;
    L5:
        if (r4.startsWith("pag") == true) goto L7;
        r4 = "pag_".concat(r4);
        goto L7
    }

    static /* synthetic */ icD Jd(vG r0) {
        return r0.icD;
    }

    static /* synthetic */ void NB(vG r0) {
        r0.icD();
    }

    static /* synthetic */ pvs icD(vG r0) {
        return r0.Jd;
    }

    private void icD() {
        Jd r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.NB() != null) goto L7;
        return;
    L7:
        if (this.vG.sUS() == null) goto L13;
        this.vG.pvs().execute(new AnonymousClass1(this));
        return;
    }

    static /* synthetic */ int pvs(vG r0) {
        return r0.NB;
    }

    static /* synthetic */ int pvs(vG r0, int r1) {
        r0.NB = r1;
        return r1;
    }

    static /* synthetic */ Jd vG(vG r0) {
        return r0.vG;
    }

    public void pvs() {
        if (this.vG == null) goto L20;
        int r2 = 3600000;
        int r0 = this.icD.pvs("req_interval", 3600000);
        long r4 = 0;
        long r6 = this.icD.icD("local_last_update_time", 0);
        if (r0 >= 600000) goto L7;
    L10:
        long r1 = System.currentTimeMillis() - r6;
        Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(r1)));
        if (r1 < 0) goto L15;
        long r3 = r2;
        if (r1 > r3) goto L15;
        r4 = r3 - r1;
    L15:
        Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(r4)));
        this.vG.Jd().removeCallbacks(this.sUS);
        if (this.NB <= 24) goto L18;
        return;
    L18:
        this.vG.Jd().postDelayed(this.sUS, r4);
        return;
    L7:
        if (r0 > 86400000) goto L10;
        r2 = r0;
        goto L10
    }

    public void pvs(pvs r1) {
        this.Jd = r1;
    }
}
