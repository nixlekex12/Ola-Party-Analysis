package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class g extends c {
    g(Context r2, b r3, d r4) {
        super(CrashType.CUSTOM_JAVA, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(com.apm.insight.entity.a r2) {
        com.apm.insight.entity.a r3 = super.a(r2);
        Header r0 = Header.a(this.b);
        Header.a(r0);
        Header.b(r0);
        r0.c();
        r0.d();
        r0.e();
        r3.a(r0);
        return r3;
    }
}
