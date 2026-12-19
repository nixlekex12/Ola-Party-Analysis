package com.facebook.ads.redexgen.X;

import java.io.ByteArrayInputStream;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3925bl implements C0K {
    public ByteArrayInputStream A00;
    public final byte[] A01;

    public C3925bl(byte[] r1) {
        this.A01 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void ADm(int r4) throws C3924bk {
        ByteArrayInputStream r2 = new ByteArrayInputStream(this.A01);
        this.A00 = r2;
        r2.skip(r4);
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final void close() throws C3924bk {
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final int length() throws C3924bk {
        return this.A01.length;
    }

    @Override // com.facebook.ads.redexgen.X.C0K
    public final int read(byte[] r4) throws C3924bk {
        return this.A00.read(r4, 0, r4.length);
    }
}
