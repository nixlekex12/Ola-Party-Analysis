package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SZ {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;

    @Nullable
    public String A05;
    public final int A06;

    public SZ(@Nullable String r3, long r4, long r6, long r8) {
        this.A06 = 100;
        this.A05 = r3;
        this.A03 = r4 * 100;
        this.A01 = r6 * 100;
        this.A02 = 100 * r8;
        this.A00 = -1;
        this.A04 = -1;
    }

    public final long A00() {
        return this.A00;
    }

    public final long A01() {
        return this.A01;
    }

    public final long A02() {
        return this.A02;
    }

    public final long A03() {
        return this.A03;
    }

    public final long A04() {
        return this.A04;
    }

    public final List<String> A05() {
        return Arrays.asList(new String[]{Long.toString(this.A03), Long.toString(this.A01), Long.toString(this.A02)});
    }

    public final void A06(long r1) {
        this.A00 = r1;
    }

    public final void A07(long r1) {
        this.A01 = r1;
    }

    public final void A08(long r1) {
        this.A02 = r1;
    }

    public final void A09(long r1) {
        this.A03 = r1;
    }

    public final void A0A(long r3) {
        this.A04 = 100 * r3;
    }
}
