package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3830aE {
    public static byte[] A06;
    public static String[] A07;
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final C2P A03;
    public final C2R A04;
    public final C2R A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 7);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A06 = new byte[]{43, 39, 37, 56, 36, 45, 60, 45, 84, 95, 85, 84, 85, 21, 4, 22, 22, 0, 1, 100, 117, 99, 100, 67, 100, 113, 100, 99, 111, 112, 124, 110, 120, 123, 117, 124, 74, 109, 120, 109, 106};
    }

    static {
        A07 = new String[]{"SAMNpPFpITUhS5O2wArhouwTSBZGJm", "j9883o", "ez1Iu7S0g9Y3okmD0rAeLGMZx9C5J", "cx0ufmmqihH41YoN2BIvmgQC03N5OWKz", "xpotzx92kYS", "WaPg1x3uwEHiu", "28liF7Ug1fq7LT93Jkda", "DJaApxMs4P8Fw5vQM3hjBZIJlCayXT4o"};
        A04();
    }

    public C3830aE(C2P r4) {
        this.A01 = false;
        this.A02 = false;
        this.A00 = false;
        this.A03 = r4;
        this.A04 = new C2R(r4.A01);
        this.A05 = new C2R(r4.A01);
    }

    public C3830aE(C2P r4, Bundle r5) {
        this.A01 = false;
        this.A02 = false;
        this.A00 = false;
        this.A03 = r4;
        this.A04 = (C2R) LR.A00(r5.getByteArray(A00(19, 9, 23)));
        this.A05 = (C2R) LR.A00(r5.getByteArray(A00(28, 13, 30)));
        this.A01 = r5.getBoolean(A00(8, 5, 54));
        this.A02 = r5.getBoolean(A00(13, 6, 98));
        this.A00 = r5.getBoolean(A00(0, 8, 79));
    }

    private void A01() {
        this.A00 = true;
        A02();
    }

    private void A02() {
        this.A01 = true;
        boolean r3 = this.A02;
        if (r3 == false) goto L7;
        C2R r2 = this.A05;
    L5:
        this.A03.A00(this.A00, r3, r2);
        return;
    L7:
        r2 = this.A04;
        goto L5
    }

    private void A03() {
        this.A02 = true;
        A01();
    }

    public final Bundle A05() {
        Bundle r3 = new Bundle();
        byte[] r4 = LR.A01(this.A05);
        r3.putByteArray(A00(28, 13, 30), r4);
        byte[] r5 = LR.A01(this.A04);
        r3.putByteArray(A00(19, 9, 23), r5);
        r3.putBoolean(A00(8, 5, 54), this.A01);
        r3.putBoolean(A00(13, 6, 98), this.A02);
        r3.putBoolean(A00(0, 8, 79), this.A00);
        return r3;
    }

    public final void A06() {
        if (this.A01 == true) goto L6;
        this.A05.A03();
        return;
    }

    public final void A07(double r10, double r12) {
        if (this.A01 == false) goto L5;
        return;
    L5:
        C2R r3 = this.A04;
        if (A07[5].length() != 13) goto L8;
        A07[4] = "MN6YiANN1x8";
        r3.A04(r10, r12);
        this.A05.A04(r10, r12);
        if (this.A03.A03 == false) goto L20;
        double r7 = this.A05.A00().A03();
    L13:
        if (this.A03.A00 < 0.0d) goto L22;
        if (this.A04.A00().A04() <= this.A03.A00) goto L22;
        if (r7 != 0.0d) goto L22;
        A01();
        return;
    L22:
        if (r7 < this.A03.A02) goto L25;
        A03();
        return;
    L25:
        return;
    L20:
        r7 = this.A05.A00().A01();
        goto L13
    L8:
        throw new RuntimeException();
    }
}
