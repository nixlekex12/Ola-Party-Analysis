package com.facebook.ads.redexgen.X;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2W implements Serializable {
    public static final long serialVersionUID = -3209129042070173126L;
    public C2W A00;
    public final int A01;
    public final String A02;
    public final String A03;
    public final List<C2W> A04;

    public C2W(int r2, String r3, String r4) {
        this.A04 = new ArrayList();
        this.A01 = r2;
        this.A03 = r3;
        this.A02 = r4;
    }

    public C2W(String r3) {
        this(0, null, r3);
    }

    private void A00(C2W r1) {
        this.A00 = r1;
    }

    public final int A01() {
        return this.A01;
    }

    public final C2W A02() {
        return this.A00;
    }

    public final String A03() {
        return this.A02;
    }

    public final String A04() {
        return this.A03;
    }

    public final List<C2W> A05() {
        return this.A04;
    }

    public final void A06(C2W r2) {
        r2.A00(this);
        this.A04.add(r2);
    }
}
