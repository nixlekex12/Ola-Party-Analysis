package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
class k extends c {
    k(Context r2, b r3, d r4) {
        super(CrashType.LAUNCH, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(int r3, com.apm.insight.entity.a r4) {
        com.apm.insight.entity.a r5 = super.a(r3, r4);
        if (r3 != 0) goto L5;
        Header r6 = Header.a(this.b);
        r6.c();
        r5.a(r6);
        s.a(r5, r6, this.a);
    L17:
        return r5;
    L5:
        if (r3 != 1) goto L7;
        Header r7 = r5.i();
        r7.d();
        r7.e();
        goto L17
    L7:
        if (r3 != 2) goto L9;
        Header.a(r5.i());
        r5.i().f().put("launch_did", com.apm.insight.i.a.a(this.b));     // Catch: Throwable -> L18
        goto L17
    L9:
        if (r3 != 5) goto L17;
        Header.b(r5.i());
        goto L17
    }
}
