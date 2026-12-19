package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;

/* JADX INFO: loaded from: classes.dex */
public class uh extends yb {
    private final y3.a n;
    private final Context o;
    private final boolean p;

    public uh(y3.a r2, boolean r3, Context r4) {
        super(yb.c.g);
        this.n = r2;
        this.o = r4;
        this.c = new SpannedString(r2.a());
        this.p = r3;
    }

    @Override // com.applovin.impl.yb
    public SpannedString f() {
        return new SpannedString(this.n.a(this.o));
    }

    @Override // com.applovin.impl.yb
    public boolean o() {
        return false;
    }

    @Override // com.applovin.impl.yb
    public boolean p() {
        Boolean r0 = this.n.b(this.o);
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.equals(Boolean.valueOf(this.p));
    }
}
