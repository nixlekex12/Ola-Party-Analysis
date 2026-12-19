package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v7 extends ak {
    public v7() {
    }

    public u7 a(yg r10) {
        return new u7((String) a1.a(r10.t()), (String) a1.a(r10.t()), r10.s(), r10.s(), Arrays.copyOfRange(r10.c(), r10.d(), r10.e()));
    }

    @Override // com.applovin.impl.ak
    protected we a(ze r3, ByteBuffer r4) {
        return new we(new we.b[]{a(new yg(r4.array(), r4.limit()))});
    }
}
