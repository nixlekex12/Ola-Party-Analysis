package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
class h extends c {
    h(Context r2, b r3, d r4) {
        super(CrashType.DART, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(com.apm.insight.entity.a r3) {
        com.apm.insight.entity.a r4 = super.a(r3);
        Header r0 = Header.a(this.b);
        Header.a(r0);
        Header.b(r0);
        r0.c();
        r0.d();
        r0.e();
        r4.a(r0);
        s.a(r4, r0, this.a);
        return r4;
    }
}
