package com.huawei.hms.base.log;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class e implements b {
    public b a;

    public e() {
    }

    @Override // com.huawei.hms.base.log.b
    public void a(Context r2, String r3) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(b r1) {
        this.a = r1;
    }

    @Override // com.huawei.hms.base.log.b
    public void a(String r2, int r3, String r4, String r5) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2, r3, r4, r5);
        return;
    }
}
