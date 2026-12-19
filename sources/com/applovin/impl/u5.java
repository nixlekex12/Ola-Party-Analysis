package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class u5 implements g5.a {
    private final Context a;
    private final yo b;
    private final g5.a c;

    public u5(Context r1, yo r2, g5.a r3) {
        this.a = r1.getApplicationContext();
        this.b = r2;
        this.c = r3;
    }

    public u5(Context r2, String r3) {
        this(r2, r3, null);
    }

    public u5(Context r2, String r3, yo r4) {
        this(r2, r4, new b6.b().a(r3));
    }

    @Override // com.applovin.impl.g5.a
    public /* bridge */ /* synthetic */ g5 a() {
        return b();
    }

    public t5 b() {
        t5 r0 = new t5(this.a, this.c.a());
        yo r1 = this.b;
        if (r1 == null) goto L5;
        r0.a(r1);
    L5:
        return r0;
    }
}
