package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C4R {
    public static byte[] A05;
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final /* synthetic */ C3806Zo A04;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{13, 1, 76, 98, 78, 78, 83, 69, 72, 79, 64, 85, 68, 28, 111, 99, 46, 15, 34, 58, 44, 54, 55, 5, 49, 44, 46, 6, 45, 39, 126, 91, 87, 26, 33, 22, 27, 30, 19, 74, 116, 91, 86, 93, 90, 71, 124, 91, 83, 90, 78, 88, 101, 90, 70, 92, 65, 92, 90, 91, 8};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A05(View r7) {
        int r2 = this.A04.A04.A05();
        if (r2 < 0) goto L6;
        A04(r7);
        return;
    L6:
        this.A01 = this.A04.A0p(r7);
        if (this.A02 == false) goto L14;
        int r3 = (this.A04.A04.A07() - r2) - this.A04.A04.A0C(r7);
        this.A00 = this.A04.A04.A07() - r3;
        if (r3 <= 0) goto L19;
        int r4 = this.A00 - this.A04.A04.A0D(r7);
        int r1 = this.A04.A04.A0A();
        int r5 = r4 - (Math.min(this.A04.A04.A0F(r7) - r1, 0) + r1);
        if (r5 >= 0) goto L20;
        this.A00 += Math.min(r3, -r5);
        return;
    L20:
        return;
    L19:
        return;
    L14:
        int r6 = this.A04.A04.A0F(r7);
        int r8 = r6 - this.A04.A04.A0A();
        this.A00 = r6;
        if (r8 <= 0) goto L21;
        int r9 = (this.A04.A04.A07() - Math.min(0, (this.A04.A04.A07() - r2) - this.A04.A04.A0C(r7))) - (this.A04.A04.A0D(r7) + r6);
        if (r9 >= 0) goto L22;
        this.A00 -= Math.min(r8, -r9);
        return;
    L22:
        return;
    }

    public C4R(C3806Zo r1) {
        this.A04 = r1;
        A03();
    }

    public final void A02() {
        if (this.A02 == false) goto L7;
        int r0 = this.A04.A04.A07();
    L5:
        this.A00 = r0;
        return;
    L7:
        r0 = this.A04.A04.A0A();
        goto L5
    }

    public final void A03() {
        this.A01 = -1;
        this.A00 = Integer.MIN_VALUE;
        this.A02 = false;
        this.A03 = false;
    }

    public final void A04(View r3) {
        if (this.A02 == false) goto L7;
        this.A00 = this.A04.A04.A0C(r3) + this.A04.A04.A05();
    L5:
        this.A01 = this.A04.A0p(r3);
        return;
    L7:
        this.A00 = this.A04.A04.A0F(r3);
        goto L5
    }

    public final boolean A06(View r3, AnonymousClass53 r4) {
        C30474p r1 = (C30474p) r3.getLayoutParams();
        if (r1.A02() == false) goto L5;
    L10:
        return false;
    L5:
        if (r1.A00() < 0) goto L10;
        if (r1.A00() >= r4.A03()) goto L10;
        return true;
    }

    public final String toString() {
        return A00(40, 21, 73) + this.A01 + A00(0, 14, 93) + this.A00 + A00(14, 17, 63) + this.A02 + A00(31, 9, 11) + this.A03 + '}';
    }
}
