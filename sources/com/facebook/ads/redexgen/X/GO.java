package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class GO {
    public static byte[] A0A;
    public static String[] A0B;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public Layout.Alignment A08;
    public SpannableStringBuilder A09;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 77);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0A = new byte[]{-24, 1, 5, -8, -10, 2, -6, 1, -4, 13, -8, -9, -77, -12, -1, -4, -6, 1, 0, -8, 1, 7, -51, -77, 19, 33, 30, 50, 48, 48, -1, 49, 33, -2, 49, 37, 40, 32, 33, 46};
    }

    static {
        A0B = new String[]{"Hprt8nz5MObb9HHRcJ3FgjC39pyTAkMZ", "YXvL2uxtzClfHFg6aAVmg", "8", "bmP4Y2GubreqcLziMdkO7o6qdrqKBqYT", "xlpbHyPtEfmAimLN7HKZ9Bono5vlwWgn", "LwCpz6scIEYomVha95M6oDYa7jl1evxR", "a2CW8B1wV2q0m", "yioJoIaiBMoPM1KevDFnpDPEbZrt8c"};
        A02();
    }

    public GO() {
        A0E();
    }

    private GO A00() {
        if (this.A08 != null) goto L6;
        this.A05 = Integer.MIN_VALUE;
    L5:
        return this;
    L6:
        int[] r4 = GN.A00;
        Layout.Alignment r3 = this.A08;
        String[] r2 = A0B;
        if (r2[6].length() == r2[7].length()) goto L15;
        String[] r5 = A0B;
        r5[3] = "bCWwshxvDhk0rmOpw86rGll2BB1o8fjY";
        r5[4] = "DFJ4JiMQubAonbmcG28FkdzFP9vzggDF";
        switch(r4[r3.ordinal()]) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            default: goto L10;
        };
    L10:
        Log.w(A01(24, 16, 111), A01(0, 24, 70) + this.A08);
        this.A05 = 0;
        goto L5
    L11:
        this.A05 = 2;
        goto L5
    L12:
        this.A05 = 1;
        goto L5
    L13:
        this.A05 = 0;
        goto L5
    L15:
        throw new RuntimeException();
    }

    public final GO A03(float r1) {
        this.A00 = r1;
        return this;
    }

    public final GO A04(float r1) {
        this.A01 = r1;
        return this;
    }

    public final GO A05(float r1) {
        this.A02 = r1;
        return this;
    }

    public final GO A06(int r1) {
        this.A03 = r1;
        return this;
    }

    public final GO A07(int r1) {
        this.A04 = r1;
        return this;
    }

    public final GO A08(int r1) {
        this.A05 = r1;
        return this;
    }

    public final GO A09(long r1) {
        this.A06 = r1;
        return this;
    }

    public final GO A0A(long r1) {
        this.A07 = r1;
        return this;
    }

    public final GO A0B(Layout.Alignment r1) {
        this.A08 = r1;
        return this;
    }

    public final GO A0C(SpannableStringBuilder r1) {
        this.A09 = r1;
        return this;
    }

    public final WA A0D() {
        if (this.A01 == Float.MIN_VALUE) goto L8;
        if (this.A05 != Integer.MIN_VALUE) goto L8;
        A00();
    L8:
        return new WA(this.A07, this.A06, this.A09, this.A08, this.A00, this.A04, this.A03, this.A01, this.A05, this.A02);
    }

    public final void A0E() {
        this.A07 = 0;
        this.A06 = 0;
        this.A09 = null;
        this.A08 = null;
        this.A00 = Float.MIN_VALUE;
        this.A04 = Integer.MIN_VALUE;
        this.A03 = Integer.MIN_VALUE;
        this.A01 = Float.MIN_VALUE;
        this.A05 = Integer.MIN_VALUE;
        this.A02 = Float.MIN_VALUE;
    }
}
