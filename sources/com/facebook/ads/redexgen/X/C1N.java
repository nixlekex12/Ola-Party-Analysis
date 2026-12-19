package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1N implements Serializable {
    public static final long serialVersionUID = 5306126965868117466L;
    public final C1L A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public C1N(C1M r2) {
        this.A08 = C1M.A01(r2);
        this.A07 = C1M.A02(r2);
        this.A02 = C1M.A03(r2);
        this.A05 = C1M.A04(r2);
        this.A04 = C1M.A05(r2);
        this.A01 = C1M.A06(r2);
        this.A03 = C1M.A07(r2);
        this.A06 = C1M.A08(r2);
        this.A00 = C1M.A00(r2);
    }

    public /* synthetic */ C1N(C1M r1, C1K r2) {
        this(r1);
    }

    public final C1L A00() {
        return this.A00;
    }

    public final String A01() {
        return this.A02;
    }

    public final String A02() {
        return this.A04;
    }

    public final String A03() {
        return this.A05;
    }

    public final String A04() {
        return this.A06;
    }

    public final String A05() {
        return this.A07;
    }

    public final String A06() {
        return this.A08;
    }
}
