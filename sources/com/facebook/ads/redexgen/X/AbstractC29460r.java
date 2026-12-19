package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29460r {
    public static byte[] A04;
    public static String[] A05;
    public boolean A00;
    public final C3780Yn A01;
    public final AbstractC29470s A02;
    public final RE A03;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 37);
        String[] r2 = A05;
        if (r2[7].charAt(19) == r2[3].charAt(19)) goto L9;
        String[] r8 = A05;
        r8[5] = "ralyQsFIfJjHchT6ijaCYOn7xcrh9SYP";
        r8[0] = "lf1tsTh5P7IODA8hmkOKCVUdKtrYifbk";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{-126, -90, -87, -85, -98, -84, -84, -94, -88, -89, 89, -91, -88, -96, -96, -98, -99};
    }

    public abstract void A06(Map<String, String> r1);

    static {
        A05 = new String[]{"OqcLT37Xtir4oyEfNmT1h4Rk4YkQZZDY", "Uwe5RI", "pL0dXLjcEL0YvPTfwlaTsWSX1DbaAkE5", "xtw7OOYBvYdKgcW8WzcZrKA0PDZy4bwg", "f918FI", "0rYE8aKdqB5alUcDRGHr7byWf0zxjLED", "HJdrWZ0hD1uhwEG", "W2AWehjS6wPr2mpVEIqcODXDVwSDQEbA"};
        A01();
    }

    public AbstractC29460r(C3780Yn r1, AbstractC29470s r2, RE r3) {
        this.A01 = r1;
        this.A02 = r2;
        this.A03 = r3;
    }

    public final void A02() {
        if (this.A00 == false) goto L5;
        return;
    L5:
        AbstractC29470s r0 = this.A02;
        if (r0 == null) goto L8;
        r0.A00();
    L8:
        Map<String, String> extraData = new C3493Ni().A03(this.A03).A05();
        A06(extraData);
        this.A00 = true;
        L4.A02(this.A01, A00(0, 17, 20));
        AbstractC29470s r1 = this.A02;
    }
}
