package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
class a extends c {
    a(Context r2, b r3, d r4) {
        super(CrashType.ANR, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(com.apm.insight.entity.a r4) {
        com.apm.insight.entity.a r5 = super.a(r4);
        Header r0 = Header.a(this.b);
        Header.a(r0);
        Header.b(r0);
        r0.c();
        r0.d();
        r0.e();
        r5.a(r0);
        r5.a("process_name", com.apm.insight.l.a.c(this.b));
        s.a(r5, r0, this.a);
        return r5;
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean a() {
        return true;
    }
}
