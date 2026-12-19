package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RP {
    public RS A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04;

    public RP(RS r1, boolean r2, Set<String> pinnedPublicKeys, Set<String> pinnedCertificates, boolean r5) {
        this.A00 = r1;
        this.A04 = r2;
        this.A02 = pinnedPublicKeys;
        this.A01 = pinnedCertificates;
        this.A03 = r5;
    }

    public /* synthetic */ RP(RS r1, boolean r2, Set r3, Set r4, boolean r5, RN r6) {
        this(r1, r2, r3, r4, r5);
    }

    public final RS A00() {
        return this.A00;
    }

    public final Set<String> A01() {
        return this.A01;
    }

    public final Set<String> A02() {
        return this.A02;
    }

    public final boolean A03() {
        return this.A04;
    }

    public final boolean A04() {
        return this.A03;
    }
}
