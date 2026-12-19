package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
class m extends Thread {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public m(Context r1, String r2) {
        this.a = r1;
        this.b = r2;
        super("\u200bcom.huawei.hms.opendevice.m");
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (p.b() == true) goto L7;
        HMSLog.d("ReportAaidToken", "Not HW Phone.");
        return;
    L7:
        if (n.a(this.a) == false) goto L9;
        return;
    L9:
        String r0 = o.a(this.a);
        if (TextUtils.isEmpty(r0) == false) goto L14;
        HMSLog.w("ReportAaidToken", "AAID is empty.");
        return;
    L14:
        if (n.a(this.a, r0, this.b) == true) goto L17;
        HMSLog.d("ReportAaidToken", "This time need not report.");
        return;
    L17:
        String r2 = AGConnectServicesConfig.fromContext(this.a).getString("region");
        if (TextUtils.isEmpty(r2) == false) goto L21;
        HMSLog.i("ReportAaidToken", "The data storage region is empty.");
        return;
    L21:
        String r1 = e.a(this.a, "com.huawei.hms.opendevicesdk", "ROOT", null, r2);
        if (TextUtils.isEmpty(r1) == false) goto L24;
        return;
    L24:
        String r3 = n.b(this.a, r0, this.b);
        n.a(this.a, d.a(this.a, r1 + "/rest/appdata/v1/aaid/report", r3, null), r0, this.b);
    }
}
