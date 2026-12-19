package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
class l extends c {
    l(Context r2, b r3, d r4) {
        super(CrashType.NATIVE, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(int r2, com.apm.insight.entity.a r3) {
        com.apm.insight.entity.a r4 = super.a(r2, r3);
        if (r2 != 0) goto L5;
        Header r5 = Header.a(this.b);
        r5.c();
        r4.a(r5);
        s.a(r4, r5, this.a);
    L12:
        return r4;
    L5:
        if (r2 != 1) goto L7;
        Header r6 = r4.i();
        r6.d();
        r6.e();
        goto L12
    L7:
        if (r2 != 2) goto L12;
        Header.a(r4.i());
        goto L12
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean a() {
        return false;
    }

    @Override // com.apm.insight.runtime.a.c
    public int b() {
        return com.apm.insight.nativecrash.b.a();
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean d() {
        return false;
    }

    @Override // com.apm.insight.runtime.a.c
    protected void h(com.apm.insight.entity.a r1) {
    }
}
