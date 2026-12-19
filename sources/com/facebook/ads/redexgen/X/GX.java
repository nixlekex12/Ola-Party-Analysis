package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.trackselection.DefaultTrackSelector$Parameters;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GX implements Comparable<GX> {
    public static String[] A07;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final DefaultTrackSelector$Parameters A06;

    static {
        A07 = new String[]{"eb8CGYK3prt3t", "dQfQVH0VaiNJA", "r8fXA", "r3rHNRtipUDB7ufPa7P3AvdqyjlNLgla", "2m", "YPC8s", "obzEXxZAmH6P4FrObF", "ImIsZWaiqjX9J"};
    }

    public GX(Format r4, DefaultTrackSelector$Parameters r5, int r6) {
        this.A06 = r5;
        int r2 = 0;
        this.A05 = C3214Bo.A0H(r6, false) ? 1 : 0;
        this.A03 = C3214Bo.A0K(r4, r5.A07) ? 1 : 0;
        if ((r4.A0D & 1) == 0) goto L5;
        r2 = 1;
    L5:
        this.A02 = r2;
        this.A01 = r4.A05;
        this.A04 = r4.A0C;
        this.A00 = r4.A04;
    }

    public final int A00(GX r5) {
        int r1 = this.A05;
        int r0 = r5.A05;
        if (r1 != r0) goto L5;
        int r2 = this.A03;
        int r3 = r5.A03;
        if (r2 != r3) goto L9;
        int r4 = this.A02;
        int r6 = r5.A02;
        if (r4 == r6) goto L15;
        return C3214Bo.A02(r4, r6);
    L15:
        if (this.A06.A0D == true) goto L17;
        int r7 = 1;
        if (this.A05 != 1) goto L26;
    L20:
        int r8 = this.A01;
        int resultSign = r5.A01;
        if (r8 == resultSign) goto L29;
        int r9 = C3214Bo.A02(r8, resultSign) * r7;
        String[] r10 = A07;
        String r11 = r10[4];
        String r12 = r10[6];
        if (r11.length() == r12.length()) goto L28;
        String[] r13 = A07;
        r13[7] = "P8pKjaXeFiun6";
        r13[0] = "9cxjYqXmdfp1O";
        return r9;
    L28:
        throw new RuntimeException();
    L29:
        int r14 = this.A04;
        int resultSign2 = r5.A04;
        if (r14 == resultSign2) goto L34;
        return C3214Bo.A02(r14, resultSign2) * r7;
    L34:
        return C3214Bo.A02(this.A00, r5.A00) * r7;
    L26:
        r7 = -1;
        goto L20
    L17:
        return C3214Bo.A02(r5.A00, this.A00);
    L9:
        return C3214Bo.A02(r2, r3);
    L5:
        return C3214Bo.A02(r1, r0);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(GX r2) {
        return A00(r2);
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r6.getClass()) goto L9;
        GX r7 = (GX) r6;
        if (this.A05 == r7.A05) goto L13;
    L22:
        return false;
    L13:
        if (this.A03 != r7.A03) goto L22;
        if (this.A02 != r7.A02) goto L22;
        if (this.A01 != r7.A01) goto L22;
        int r3 = this.A04;
        if (A07[3].charAt(10) != 'D') goto L21;
        String[] r2 = A07;
        r2[5] = "D3QBn";
        r2[2] = "QopBq";
        if (r3 != r7.A04) goto L22;
        if (this.A00 != r7.A00) goto L22;
        return true;
    L21:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A05;
        int r1 = result * 31;
        int result2 = this.A03;
        int result3 = (((r1 + result2) * 31) + this.A02) * 31;
        int result4 = this.A01;
        int result5 = (((result3 + result4) * 31) + this.A04) * 31;
        int result6 = this.A00;
        return result5 + result6;
    }
}
