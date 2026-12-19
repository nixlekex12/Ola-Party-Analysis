package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h7 extends bk {
    private final i7 o;

    public h7(List r3) {
        super("DvbDecoder");
        yg r0 = new yg((byte[]) r3.get(0));
        this.o = new i7(r0.C(), r0.C());
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r2, int r3, boolean r4) {
        if (r4 == false) goto L5;
        this.o.d();
    L5:
        return new j7(this.o.a(r2, r3));
    }
}
