package com.huawei.hms.base.log;

import android.content.Context;
import com.huawei.hms.support.log.HMSExtLogger;

/* JADX INFO: loaded from: classes4.dex */
public class d implements b {
    public final HMSExtLogger a;
    public b b;

    public d(HMSExtLogger r1) {
        this.a = r1;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(Context r2, String r3) {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(b r1) {
        this.b = r1;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(String r3, int r4, String r5, String r6) {
        HMSExtLogger r0 = this.a;
        if (r0 != null) goto L5;
    L14:
        b r1 = this.b;
        if (r1 == null) goto L18;
        r1.a(r3, r4, r5, r6);
        return;
    L18:
        return;
    L5:
        if (r4 != 3) goto L7;
        r0.d(r5, r6);
        goto L14
    L7:
        if (r4 != 4) goto L9;
        r0.i(r5, r6);
        goto L14
    L9:
        if (r4 == 5) goto L11;
        r0.e(r5, r6);
        goto L14
    L11:
        r0.w(r5, r6);
        goto L14
    }
}
