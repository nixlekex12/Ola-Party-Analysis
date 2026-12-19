package com.facebook.ads.redexgen.X;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8B extends Exception {
    public int A00;
    public int A01;
    public int A02;
    public JSONObject A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public C8B(String r3) {
        super(r3);
        this.A01 = 0;
        this.A06 = true;
        this.A05 = true;
        this.A04 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public C8B(String r3, String r4) {
        super(r3 + '\n' + r4);
        this.A01 = 0;
        this.A06 = true;
        this.A05 = true;
        this.A04 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public C8B(Throwable r3) {
        super(r3);
        this.A01 = 0;
        this.A06 = true;
        this.A05 = true;
        this.A04 = false;
        this.A00 = 0;
        this.A02 = -1;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final JSONObject A03() {
        return this.A03;
    }

    public final void A04(int r1) {
        this.A00 = r1;
    }

    public final void A05(int r1) {
        this.A01 = r1;
    }

    public final void A06(int r1) {
        this.A02 = r1;
    }

    public final void A07(JSONObject r1) {
        this.A03 = r1;
    }

    public final void A08(boolean r1) {
        this.A05 = r1;
    }

    public final void A09(boolean r1) {
        this.A04 = r1;
    }

    public final void A0A(boolean r1) {
        this.A06 = r1;
    }

    public final boolean A0B() {
        return this.A05;
    }

    public final boolean A0C() {
        return this.A04;
    }

    public final boolean A0D() {
        return this.A06;
    }
}
