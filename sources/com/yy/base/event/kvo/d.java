package com.yy.base.event.kvo;

import com.yy.base.event.core.g;
import com.yy.base.event.core.h;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class d extends h {
    private final e d;

    d(com.yy.base.event.core.a r1, e r2) {
        super(r1);
        this.d = r2;
    }

    @Override // com.yy.base.event.core.h
    protected void d(g r5) {
        com.yy.base.event.kvo.helper.b.a r0 = this.d.declaredKvoField((String) this.b.b());
        if (r0 != null) goto L10;
        return;
    L10:
        Object r1 = r0.a.get(this.d);     // Catch: IllegalAccessException -> L7
        b r2 = b.m(this.d, r0.b.name(), true);     // Catch: IllegalAccessException -> L7
        r2.s(r1);     // Catch: IllegalAccessException -> L7
        r2.r(r1);     // Catch: IllegalAccessException -> L7
        b(r2, r5);     // Catch: IllegalAccessException -> L7
        return;
    L7:
        e = move-exception;
        m.d("KvoEvent", "get field value failed : " + e.toString(), new Object[0]);
    }
}
