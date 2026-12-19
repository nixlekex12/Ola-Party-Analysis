package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public abstract class e extends Marshallable {
    public e() {
    }

    public abstract int g();

    public byte[] h() {
        ByteBuffer r0 = ByteBuffer.allocate(g());
        this.a = r0;
        r0.order(ByteOrder.LITTLE_ENDIAN);
        b(this.a);
        i();
        return this.a.array();
    }

    public abstract void i();
}
