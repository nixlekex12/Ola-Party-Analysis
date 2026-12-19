package com.bytedance.sdk.openadsdk.icD;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class so {
    private final Map<Integer, String> Jd;
    private long Mxy;
    private int NB;
    private final Map<Integer, Long> icD;
    private final cR pvs;
    private int sUS;
    private String so;
    private final List<Integer> vG;
    private final WebView yiw;

    public so(cR r2, WebView r3) {
        this.so = "landingpage";
        this.icD = new HashMap();
        this.vG = new ArrayList();
        this.Jd = new HashMap();
        this.pvs = r2;
        this.yiw = r3;
    }

    private void icD(boolean r2) {
        WebBackForwardList r0 = this.yiw.copyBackForwardList();     // Catch: Throwable -> L9
        if (r0 == null) goto L13;
        if (r2 == false) goto L7;
        this.NB = r0.getCurrentIndex() + 1;     // Catch: Throwable -> L9
        return;
    L7:
        this.sUS = r0.getCurrentIndex() + 1;     // Catch: Throwable -> L9
        return;
    L13:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ArbitrageLandingLog", th.toString());
    }

    private boolean pvs(boolean r2) {
        if (r2 == false) goto L4;
        int r0 = this.NB;
    L5:
        icD(r2);
        if (r2 == false) goto L8;
        int r3 = this.NB;
    L9:
        if (r3 <= 0) goto L13;
        if (r3 == r0) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    L8:
        r3 = this.sUS;
        goto L9
    L4:
        r0 = this.sUS;
        goto L5
    }

    public void Jd(String r1) {
        this.so = r1;
    }

    public void icD(String r5) {
        if (pvs(false) == false) goto L6;
        vG.pvs(this.pvs, this.so, this.NB, r5, SystemClock.elapsedRealtime() - this.Mxy);
        return;
    }

    public void pvs(WebView r7, String r8) {
        cR r9 = this.pvs;
        if (r9 != null) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.component.widget.icD.pvs(r9.Wyp().pvs(), r8) == false) goto L12;
        String r10 = this.Jd.get(Integer.valueOf(this.NB));
        if (TextUtils.isEmpty(r10) == false) goto L9;
        r10 = "";
    L9:
        cR r0 = this.pvs;
        String r1 = this.so;
        int r2 = this.NB;
        vG.pvs(r0, r1, r2, r10, r8, 2);
        return;
    }

    public void pvs(String r4) {
        if (pvs(true) == false) goto L6;
        vG.pvs(this.pvs, this.so, this.NB, r4);
        this.Jd.put(Integer.valueOf(this.NB), r4);
        this.Mxy = SystemClock.elapsedRealtime();
        return;
    }

    public void vG(String r8) {
        String r0 = this.Jd.get(Integer.valueOf(this.NB));
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = "";
    L5:
        String r4 = r0;
        int r3 = this.NB;
        if (r3 <= 0) goto L9;
        vG.pvs(this.pvs, this.so, r3, r4, r8, 1);
        return;
    }
}
