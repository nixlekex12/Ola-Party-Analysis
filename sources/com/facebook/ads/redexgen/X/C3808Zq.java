package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3808Zq implements C4W {
    public static byte[] A07;
    public int A00;
    public InterfaceC30062z<AnonymousClass49> A01;
    public final AnonymousClass48 A02;
    public final C4X A03;
    public final ArrayList<AnonymousClass49> A04;
    public final ArrayList<AnonymousClass49> A05;
    public final boolean A06;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 66);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A07 = new byte[]{-86, -76, -85, -43, -58, -34, -47, -44, -58, -55};
    }

    public C3808Zq(AnonymousClass48 r2) {
        this(r2, false);
    }

    public C3808Zq(AnonymousClass48 r3, boolean r4) {
        this.A01 = new C3820a4(30);
        this.A04 = new ArrayList();
        this.A05 = new ArrayList();
        this.A00 = 0;
        this.A02 = r3;
        this.A06 = r4;
        this.A03 = new C4X(this);
    }

    private final int A00(int r4, int r5) {
        int count = this.A05.size();
        if (r5 >= count) goto L6;
        this.A05.get(r5);
        throw new NullPointerException(A01(0, 3, 5));
    L6:
        return r4;
    }

    private final void A03(List<AnonymousClass49> r4) {
        int r2 = r4.size();
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        r4.get(i);
        A0A(null);
        i = i + 1;
        goto L3
    L5:
        r4.clear();
    }

    public final int A04(int r2) {
        return A00(r2, 0);
    }

    public final int A05(int r4) {
        int size = this.A04.size();
        if (0 >= size) goto L6;
        this.A04.get(0);
        throw new NullPointerException(A01(0, 3, 5));
    L6:
        return r4;
    }

    public final void A06() {
        int count = this.A05.size();
        if (0 >= count) goto L6;
        AnonymousClass48 r1 = this.A02;
        this.A05.get(0);
        r1.ABK(null);
        throw null;
    L6:
        A03(this.A05);
        this.A00 = 0;
    }

    public final void A07() {
        A06();
        int count = this.A04.size();
        if (0 >= count) goto L6;
        this.A04.get(0);
        throw new NullPointerException(A01(0, 3, 5));
    L6:
        A03(this.A04);
        this.A00 = 0;
    }

    public final void A08() {
        this.A03.A04(this.A04);
        int count = this.A04.size();
        if (0 >= count) goto L6;
        this.A04.get(0);
        throw new NullPointerException(A01(0, 3, 5));
    L6:
        this.A04.clear();
    }

    public final void A09() {
        A03(this.A04);
        A03(this.A05);
        this.A00 = 0;
    }

    public final void A0A(AnonymousClass49 r4) {
        if (this.A06 == false) goto L5;
        return;
    L5:
        throw new NullPointerException(A01(3, 7, 35));
    }

    public final boolean A0B() {
        if (this.A04.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0C() {
        if (this.A05.isEmpty() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A04.isEmpty() == true) goto L8;
        return true;
    }

    public final boolean A0D(int r2) {
        if ((this.A00 & r2) == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
