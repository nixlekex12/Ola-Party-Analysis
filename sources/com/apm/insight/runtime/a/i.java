package com.apm.insight.runtime.a;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.l.s;

/* JADX INFO: loaded from: classes.dex */
public class i extends c {
    i(Context r2, b r3, d r4) {
        super(CrashType.ENSURE, r2, r3, r4);
    }

    @Override // com.apm.insight.runtime.a.c
    public com.apm.insight.entity.a a(com.apm.insight.entity.a r3) {
        com.apm.insight.entity.a r4 = super.a(r3);
        g(r4);
        s.a(r4, null, this.a);
        return r4;
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean a() {
        return false;
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean c() {
        return false;
    }

    @Override // com.apm.insight.runtime.a.c
    protected boolean d() {
        return false;
    }
}
