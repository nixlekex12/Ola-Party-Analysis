package com.thunder.livesdk.helper;

import com.thunder.livesdk.log.ThunderLog;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class d implements c {
    public ByteBuffer a;
    public b b;

    public d(int r1, b r2) {
        this.b = r2;
        if (r2 != null) goto L5;
        ByteBuffer r3 = ByteBuffer.allocate(r1);
        this.a = r3;
        r3.order(ByteOrder.LITTLE_ENDIAN);
        return;
    L5:
        this.a = r2.b(r1);
    }

    @Override // com.thunder.livesdk.helper.c
    public int a(int r5) {
        int r0 = this.a.capacity();
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = r0 * 2;
        if (r5 <= r0) goto L8;
        r2 = r0 + r5;
    L8:
        b r6 = this.b;
        if (r6 != null) goto L11;
        ByteBuffer r7 = ByteBuffer.allocate(r2);
        r7.order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer r1 = this.a;
        r1.limit(r1.position());
        this.a.position(0);
        r7.put(this.a);
        this.a = r7;
    L14:
        return r2;
    L11:
        ByteBuffer r8 = r6.b(r2);
        ByteBuffer r3 = this.a;
        r3.limit(r3.position());
        this.a.position(0);
        r8.put(this.a);
        this.b.a(this.a);
        this.a = r8;
        if (ThunderLog.isInfoValid() == false) goto L14;
        ThunderLog.info("ysdk-Java", "===MshPoolBuffer, capactiy=" + this.a.capacity() + " postion=" + this.a.position());
        goto L14
    }

    @Override // com.thunder.livesdk.helper.c
    public ByteBuffer b() {
        return this.a;
    }

    public void c() {
        b r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(this.a);
        this.a = null;
        return;
    }
}
