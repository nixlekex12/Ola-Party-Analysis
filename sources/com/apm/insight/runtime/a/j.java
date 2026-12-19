package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
class j extends c {
    j(Context r2, b r3, d r4) {
        super(CrashType.JAVA, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(int r2, com.apm.insight.entity.a r3) {
        com.apm.insight.entity.a r4 = super.a(r2, r3);
        if (r2 == 0) goto L13;
        if (r2 != 1) goto L6;
        Header r5 = r4.i();
        r5.d();
        r5.e();
    L14:
        return r4;
    L6:
        if (r2 != 2) goto L8;
        Header.a(r4.i());
        goto L14
    L8:
        if (r2 != 5) goto L14;
        Header.b(r4.i());
        goto L14
    L13:
        r4.a("app_count", 1);
        r4.a("magic_tag", "ss_app_log");
        g(r4);
        Header r6 = Header.a(this.b);
        r6.c();
        r4.a(r6);
        s.a(r4, r6, this.a);
        goto L14
    }
}
