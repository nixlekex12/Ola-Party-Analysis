package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g0<Object> a;
    public final /* synthetic */ jb<Object> b;

    public c(g0<Object> r1, jb<Object> r2) {
        this.a = r1;
        this.b = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public Unit invoke() {
        Object r0 = this.a.a();     // Catch: Exception -> L7
        jb<Object> r1 = this.b;     // Catch: Exception -> L7
        if (r1 == null) goto L13;
        r1.a(r0);     // Catch: Exception -> L7
    L13:
        return Unit.a;
    L7:
        e = move-exception;
        jb<Object> r2 = this.b;
        if (r2 == null) goto L13;
        r2.a(e);
        goto L13
    }
}
