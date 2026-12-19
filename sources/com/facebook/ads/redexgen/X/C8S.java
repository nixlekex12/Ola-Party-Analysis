package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8S {
    public static byte[] A07;
    public int A00;
    public C8T A01;
    public String A02;
    public String A03;
    public String A04;
    public List<C8Q> A05;
    public JSONObject A06;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 109);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{79, 88};
    }

    public C8S(C8T r2, String r3, String r4, String r5) {
        this.A00 = 0;
        this.A05 = new ArrayList();
        this.A01 = r2;
        this.A04 = r3;
        this.A02 = r4;
        this.A03 = r5;
    }

    public final int A02() {
        return this.A05.size();
    }

    public final long A03() {
        C8T r0 = this.A01;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.A0C() + ((long) this.A01.A03());
    }

    public final C8Q A04() {
        if (this.A00 >= this.A05.size()) goto L6;
        int r0 = this.A00 + 1;
        this.A00 = r0;
        return this.A05.get(r0 - 1);
    L6:
        return null;
    }

    public final C8T A05() {
        return this.A01;
    }

    public final String A06() {
        return this.A02;
    }

    public final String A07() {
        int r1 = this.A00;
        if (r1 > 0) goto L5;
        return null;
    L5:
        if (r1 <= this.A05.size()) goto L7;
        return null;
    L7:
        return this.A05.get(this.A00 - 1).A04().optString(A00(0, 2, 65));
    }

    public final String A08() {
        return this.A04;
    }

    public final JSONObject A09() {
        return this.A06;
    }

    public final void A0A(C8Q r2) {
        this.A05.add(r2);
    }

    public final void A0B(JSONObject r1) {
        this.A06 = r1;
    }

    public final boolean A0C() {
        if (this.A01 != null) goto L5;
    L6:
        return true;
    L5:
        if (C3438Lf.A00() > (this.A01.A0C() + ((long) this.A01.A03()))) goto L6;
        return false;
    }
}
