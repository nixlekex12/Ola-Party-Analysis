package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class ak implements xe {
    public ak() {
    }

    @Override // com.applovin.impl.xe
    public final we a(ze r3) {
        ByteBuffer r0 = (ByteBuffer) a1.a(r3.c);
        if (r0.position() == 0) goto L5;
    L9:
        boolean r1 = false;
    L10:
        a1.a(r1);
        if (r3.d() == false) goto L14;
        return null;
    L14:
        return a(r3, r0);
    L5:
        if (r0.hasArray() == false) goto L9;
        if (r0.arrayOffset() != 0) goto L9;
        r1 = true;
        goto L10
    }

    protected abstract we a(ze r1, ByteBuffer r2);
}
