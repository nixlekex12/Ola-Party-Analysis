package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class a9 extends y1 {
    private static final int i = 0;

    static {
        i = Float.floatToIntBits(Float.NaN);
    }

    a9() {
    }

    private static void a(int r4, ByteBuffer r5) {
        int r6 = Float.floatToIntBits((float) (((double) r4) * 4.656612875245797E-10d));
        if (r6 != i) goto L5;
        r6 = Float.floatToIntBits(0.0f);
    L5:
        r5.putInt(r6);
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r6) {
        int r0 = r6.position();
        int r1 = r6.limit();
        int r2 = r1 - r0;
        int r3 = this.b.c;
        if (r3 != 536870912) goto L5;
        ByteBuffer r4 = a((r2 / 3) * 4);
    L12:
        if (r0 >= r1) goto L14;
        a((((r6.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r6.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r6.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 3;
    L14:
        r6.position(r6.limit());
        r4.flip();
        return;
    L5:
        if (r3 != 805306368) goto L10;
        r4 = a(r2);
    L7:
        if (r0 >= r1) goto L14;
        a((((r6.get(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r6.get(r0 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r6.get(r0 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r6.get(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), r4);
        r0 = r0 + 4;
        goto L7
    L10:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.y1
    public o1.a b(o1.a r4) {
        int r0 = r4.c;
        if (yp.f(r0) == false) goto L10;
        if (r0 == 4) goto L8;
        return new o1.a(r4.a, r4.b, 4);
    L8:
        return o1.a.e;
    L10:
        throw new o1.b(r4);
    }
}
