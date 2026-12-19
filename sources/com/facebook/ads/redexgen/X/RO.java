package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class RO {
    public RS A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04;

    public RO() {
        this.A04 = true;
    }

    public final RO A00(RS r1) {
        this.A00 = r1;
        return this;
    }

    public final RO A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final RO A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final RO A03(boolean r1) {
        this.A04 = r1;
        return this;
    }

    public final RO A04(boolean r1) {
        this.A03 = r1;
        return this;
    }

    public final RP A05() {
        return new RP(this.A00, this.A04, this.A02, this.A01, this.A03, null);
    }
}
