package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3707Vp implements InterfaceC3331Gu {
    public final int A00;
    public final InterfaceC3331Gu A01;
    public final I3 A02;

    public C3707Vp(InterfaceC3331Gu r2, I3 r3, int r4) {
        this.A01 = (InterfaceC3331Gu) AbstractC3336Ha.A01(r2);
        this.A02 = (I3) AbstractC3336Ha.A01(r3);
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        return this.A01.A8E();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r3) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.ADl(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws IOException {
        this.A01.close();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r3, int r4, int r5) throws IOException {
        this.A02.A02(this.A00);
        return this.A01.read(r3, r4, r5);
    }
}
