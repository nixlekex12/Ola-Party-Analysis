package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ri extends y1 {
    ri() {
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r10) {
        int r0 = r10.position();
        int r1 = r10.limit();
        int r2 = r1 - r0;
        int r3 = this.b.c;
        if (r3 == 3) goto L13;
        if (r3 == 4) goto L12;
        if (r3 == 268435456) goto L14;
        if (r3 == 536870912) goto L11;
        if (r3 == 805306368) goto L12;
        throw new IllegalStateException();
    L11:
        r2 = r2 / 3;
    L14:
        ByteBuffer r4 = a(r2);
        int r5 = this.b.c;
        if (r5 == 3) goto L30;
        if (r5 == 4) goto L28;
        if (r5 == 268435456) goto L26;
        if (r5 == 536870912) goto L24;
        if (r5 != 805306368) goto L23;
    L20:
        if (r0 >= r1) goto L32;
        r4.put(r10.get(r0 + 2));
        r4.put(r10.get(r0 + 3));
        r0 = r0 + 4;
    L32:
        r10.position(r10.limit());
        r4.flip();
        return;
    L23:
        throw new IllegalStateException();
    L24:
        if (r0 >= r1) goto L32;
        r4.put(r10.get(r0 + 1));
        r4.put(r10.get(r0 + 2));
        r0 = r0 + 3;
    L26:
        if (r0 >= r1) goto L32;
        r4.put(r10.get(r0 + 1));
        r4.put(r10.get(r0));
        r0 = r0 + 2;
    L28:
        if (r0 >= r1) goto L32;
        short r6 = (short) (yp.a(r10.getFloat(r0), -1.0f, 1.0f) * 32767.0f);
        r4.put((byte) (r6 & 255));
        r4.put((byte) ((r6 >> 8) & 255));
        r0 = r0 + 4;
    L30:
        if (r0 >= r1) goto L32;
        r4.put((byte) 0);
        r4.put((byte) ((r10.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 128));
        r0 = r0 + 1;
    L12:
        r2 = r2 / 2;
    L13:
        r2 = r2 * 2;
        goto L14
    }

    @Override // com.applovin.impl.y1
    public o1.a b(o1.a r4) {
        int r0 = r4.c;
        if (r0 == 3) goto L16;
        if (r0 == 2) goto L16;
        if (r0 == 268435456) goto L16;
        if (r0 == 536870912) goto L16;
        if (r0 == 805306368) goto L16;
        if (r0 == 4) goto L16;
        throw new o1.b(r4);
    L16:
        if (r0 == 2) goto L19;
        return new o1.a(r4.a, r4.b, 2);
    L19:
        return o1.a.e;
    }
}
