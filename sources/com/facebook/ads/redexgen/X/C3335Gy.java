package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3335Gy {
    public static byte[] A07;
    public final int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Uri A04;
    public final String A05;
    public final byte[] A06;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 21);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{-125, 119, 105, -122, -103, -122, 120, -107, -118, -120, -128, -50};
    }

    public C3335Gy(Uri r12, long r13, long r15, long r17, String r19, int r20) {
        this(r12, null, r13, r15, r17, r19, r20);
    }

    public C3335Gy(Uri r11, long r12, long r14, String r16) {
        this(r11, r12, r12, r14, r16, 0);
    }

    public C3335Gy(Uri r11, long r12, long r14, String r16, int r17) {
        this(r11, r12, r12, r14, r16, r17);
    }

    public C3335Gy(Uri r5, byte[] r6, long r7, long r9, long r11, String r13, int r14) {
        boolean r3 = true;
        if (r7 < 0) goto L16;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A03(r0);
        if (r9 < 0) goto L15;
        boolean r1 = true;
    L8:
        AbstractC3336Ha.A03(r1);
        if (r11 <= 0) goto L11;
    L12:
        AbstractC3336Ha.A03(r3);
        this.A04 = r5;
        this.A06 = r6;
        this.A01 = r7;
        this.A03 = r9;
        this.A02 = r11;
        this.A05 = r13;
        this.A00 = r14;
        return;
    L11:
        if (r11 == (-1)) goto L12;
        r3 = false;
        goto L12
    L15:
        r1 = false;
        goto L8
    L16:
        r0 = false;
        goto L5
    }

    public final boolean A02(int r2) {
        if ((this.A00 & r2) != r2) goto L6;
        return true;
    L6:
        return false;
    }

    public final String toString() {
        StringBuilder r4 = new StringBuilder().append(A00(2, 9, 16)).append(this.A04);
        String r3 = A00(0, 2, 66);
        return r4.append(r3).append(Arrays.toString(this.A06)).append(r3).append(this.A01).append(r3).append(this.A03).append(r3).append(this.A02).append(r3).append(this.A05).append(r3).append(this.A00).append(A00(11, 1, 92)).toString();
    }
}
