package com.bytedance.sdk.openadsdk.core.NB;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.qh;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.zM;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class pvs {
    private volatile boolean Jd;
    private volatile boolean icD;
    private PglSSManager pvs;
    private volatile boolean vG;

    public pvs() {
        this.vG = true;
        pvs();
    }

    private void Jd(final String r3) {
        if (this.Jd == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        com.bytedance.sdk.openadsdk.Wyp.icD r0 = new AnonymousClass3(this, r3);
        mnm.NB().pvs(r0, false);
        this.Jd = true;
        return;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Class Mxy() {
        this.vG = true;     // Catch: Throwable -> L9
    L8:
        return PglSSManager.class;
    L7:
        this.vG = false;
        goto L8
    }

    static /* synthetic */ PglSSManager pvs(pvs r0) {
        return r0.pvs;
    }

    private void so() {
        if (this.pvs != null) goto L6;
        this.pvs = PglSSManager.getInstance();
        return;
    }

    private boolean yiw() {
        if (this.icD == true) goto L8;
        if (this.vG == false) goto L8;
        pvs();
    L8:
        return this.icD;
    }

    public String Jd() {
        if (yiw() == true) goto L5;
        return "";
    L5:
        so();
        PglSSManager r0 = this.pvs;
        if (r0 != null) goto L8;
        return "";
    L8:
        return r0.getToken();
    }

    public String NB() {
        if (yiw() == true) goto L5;
        return "";
    L5:
        so();
        PglSSManager r0 = this.pvs;
        if (r0 != null) goto L8;
        return "";
    L8:
        return r0.getSofChara();
    }

    public void icD(final String r3) {
        if (yiw() == true) goto L5;
        return;
    L5:
        so();
        if (this.pvs != null) goto L8;
        return;
    L8:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L11;
        final String r1 = "updateDid";
        ae.icD(new AnonymousClass2(this, r1, r3));
        return;
    L11:
        this.pvs.setDeviceId(r3);
    }

    public boolean icD() {
        return this.icD;
    }

    public Map<String, String> pvs(String r2, byte[] r3) {
        if (yiw() == false) goto L8;
        Map<String, String> r4 = this.pvs.getFeatureHash(r2, r3);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return new HashMap();
    }

    public synchronized void pvs() {
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L4:
        if (this.icD == false) goto L29;
    L23:
        monitor-exit(this);
        return;
    L29:
        Context r1 = mnm.pvs();     // Catch: Throwable -> L15
        String r2 = so.icD().Jd();     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r2 = so.pvs(HiAnalyticsConstant.BI_KEY_APP_ID, Long.MAX_VALUE);     // Catch: Throwable -> L15
    L10:
        if (TextUtils.isEmpty(r2) == false) goto L13;
        monitor-exit(this);
        return;
    L13:
        String r5 = qh.pvs(r1);     // Catch: Throwable -> L15
        String r6 = com.com.bytedance.overseas.sdk.icD.pvs.pvs().icD();     // Catch: Throwable -> L15
        PglSSManager.init(r1, PglSSConfig.builder().setAppId(r2).setOVRegionType(0).setAdsdkVersionCode(BuildConfig.VERSION_CODE).build(), null, null, r5, r6);     // Catch: Throwable -> L15
        so();     // Catch: Throwable -> L15
        this.icD = true;     // Catch: Throwable -> L15
    L31:
    L21:
        th = move-exception;
        zM.icD("mssdk", th.getMessage());     // Catch: Throwable -> L25
        goto L23
    L17:
        if (this.vG == false) goto L19;
        Jd(PglSSManager.getLoadError());     // Catch: Throwable -> L21
    L19:
        monitor-exit(this);
        return;
    L15:
        Mxy();     // Catch: Throwable -> L25
        this.icD = false;     // Catch: Throwable -> L25
        goto L31
    }

    public void pvs(MotionEvent r2) {
        if (icD() == true) goto L5;
        return;
    L5:
        so();
        PglSSManager r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.checkEventVirtual(r2);
        return;
    }

    public void pvs(String r2) {
        if (yiw() == true) goto L5;
        return;
    L5:
        so();
        PglSSManager r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.setGaid(r2);
        return;
    }

    public int sUS() {
        if (this.vG == true) goto L5;
        return 5;
    L5:
        return PglSSManager.getInitStatus();
    }

    public void vG() {
        if (yiw() == true) goto L5;
        return;
    L5:
        so();
        if (this.pvs == null) goto L9;
        Ju.icD().post(new AnonymousClass1(this));
        return;
    }

    public void vG(String r2) {
        if (yiw() == true) goto L5;
        return;
    L5:
        so();
        PglSSManager r0 = this.pvs;
        if (r0 == null) goto L9;
        r0.reportNow(r2);
        return;
    }
}
