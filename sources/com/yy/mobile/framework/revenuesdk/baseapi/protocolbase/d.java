package com.yy.mobile.framework.revenuesdk.baseapi.protocolbase;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    protected ByteBuffer a;

    public d() {
    }

    public void a(int r3) throws Exception {
        ByteBuffer r0 = this.a;
        if (r0 == null) goto L10;
        if ((r0.capacity() - this.a.position()) < r3) goto L8;
        return;
    L8:
        throw new Exception("cause stack overflow exception when unmarshall the pack");
    L10:
        throw new Exception("call supper unmarshall before pop data");
    }

    public void b(ByteBuffer r1) {
    }

    public void c(ByteBuffer r1) {
    }

    public void d(byte[] r2) {
        ByteBuffer r3 = ByteBuffer.wrap(r2);
        this.a = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
        c(this.a);
    }
}
