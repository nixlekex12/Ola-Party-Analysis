package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class W7 implements InterfaceC3317Gg {
    public static String[] A06;
    public int A00;
    public final long[] A01;
    public final Format[] A02;
    public final int A03;
    public final TrackGroup A04;
    public final int[] A05;

    static {
        A06 = new String[]{"EBmdqLWecJMvF32HHOtKZq3CgXIvE452", "BdAZUE9bv2aYbX", "p2jaFpqqtq7wiSmM9WukcsLyXw4b4dtx", "1X", "vopxokSVw1ySmQXekO1RjBQd7v2xLqd9", "VPvZphdKETm07yfZNyzcurZ6EUXJ9z1S", "", "4goZxeGj3kqt5M"};
    }

    public W7(TrackGroup r4, int... r5) {
        if (r5.length <= 0) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        this.A04 = (TrackGroup) AbstractC3336Ha.A01(r4);
        int r1 = r5.length;
        this.A03 = r1;
        this.A02 = new Format[r1];
        int r2 = 0;
    L7:
        if (r2 >= r5.length) goto L10;
        this.A02[r2] = r4.A01(r5[r2]);
        r2 = r2 + 1;
        goto L7
    L10:
        Arrays.sort(this.A02, new GU(null));
        this.A05 = new int[this.A03];
        int r3 = 0;
    L11:
        int i = this.A03;
        if (r3 >= i) goto L14;
        this.A05[r3] = r4.A00(this.A02[r3]);
        r3 = r3 + 1;
        goto L11
    L14:
        this.A01 = new long[i];
        return;
    L9:
        r0 = false;
        goto L5
    }

    public final boolean A00(int r4, long r5) {
        if (this.A01[r4] <= r5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public void A5U() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final Format A76(int r2) {
        return this.A02[r2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final int A7C(int r2) {
        return this.A05[r2];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final Format A7u() {
        return this.A02[A7v()];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final TrackGroup A8A() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public void ACc(float r1) {
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L11;
        Class<?> r4 = getClass();
        Class<?> r3 = r8.getClass();
        if (A06[0].charAt(2) == '6') goto L19;
        A06[5] = "DltTTItYFp9j4gBSYKna0NySMwUM0opE";
        if (r4 != r3) goto L11;
        W7 r9 = (W7) r8;
        if (this.A04 == r9.A04) goto L15;
    L17:
        return false;
    L15:
        if (Arrays.equals(this.A05, r9.A05) == false) goto L17;
        return true;
    L19:
        throw new RuntimeException();
    L11:
        return false;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L5;
        this.A00 = (System.identityHashCode(this.A04) * 31) + Arrays.hashCode(this.A05);
    L5:
        int r3 = this.A00;
        if (A06[3].length() == 1) goto L10;
        A06[2] = "bVwK8O26HvXVwTm7sFYRRd9zYTspDJxL";
        return r3;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3317Gg
    public final int length() {
        return this.A05.length;
    }
}
