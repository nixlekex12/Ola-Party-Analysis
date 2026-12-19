package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e6 implements hc {
    private final int a;

    public e6() {
        this(-1);
    }

    public e6(int r1) {
        this.a = r1;
    }

    @Override // com.applovin.impl.hc
    public int a(int r3) {
        int r0 = this.a;
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        if (r3 != 7) goto L7;
        return 6;
    L7:
        return 3;
    }

    @Override // com.applovin.impl.hc
    public long a(hc.a r3) {
        IOException r0 = r3.c;
        if ((r0 instanceof ah) == false) goto L5;
    L14:
        return -9223372036854775807L;
    L5:
        if ((r0 instanceof FileNotFoundException) == true) goto L14;
        if ((r0 instanceof ma.a) == true) goto L14;
        if ((r0 instanceof jc.h) == true) goto L14;
        if (h5.a(r0) == true) goto L14;
        return Math.min((r3.d - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    }

    @Override // com.applovin.impl.hc
    public /* synthetic */ void a(long r1) {
        ey.a(this, r1);
    }
}
