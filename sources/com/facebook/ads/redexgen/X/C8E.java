package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8E, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8E {
    public double A00;
    public double A01;
    public String A02;
    public Map<String, String> A03;

    public C8E(double r5, String r7, Map<String, String> mData) {
        this.A00 = r5;
        this.A02 = r7;
        this.A03 = mData;
        this.A01 = System.currentTimeMillis() / 1000.0d;
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final String A03() {
        return J5.A0A.toString();
    }

    public final Map<String, String> A04() {
        return this.A03;
    }
}
