package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AF {
    public static String[] A06;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public long A04;
    public FP A05;

    static {
        A06 = new String[]{"WwB4b7", "9U9mb9jKte7kllJhP3clLvI5b73", "TDqEL0AoY", "4IvfGYKFDovhkqqhRuF", "llxeZdB1AGHDFzy1eOGJjj7vjbGoDyRo", "wyDFlV", "VELYNO0Lyu3d7b6TF4mD3ooMbXgWeIiM", "iuggwru9v4rPlYsWAIf5ZcemLGs"};
    }

    public AF() {
    }

    public final int A00() {
        return this.A05.A00;
    }

    public final int A01(int r2) {
        return this.A05.A04[r2].A00;
    }

    public final int A02(int r2) {
        return this.A05.A04[r2].A00();
    }

    public final int A03(int r2, int r3) {
        return this.A05.A04[r2].A01(r3);
    }

    public final int A04(long r2) {
        return this.A05.A00(r2);
    }

    public final int A05(long r2) {
        return this.A05.A01(r2);
    }

    public final long A06() {
        return this.A05.A01;
    }

    public final long A07() {
        return this.A01;
    }

    public final long A08() {
        return C9W.A01(this.A04);
    }

    public final long A09(int r3) {
        return this.A05.A03[r3];
    }

    public final long A0A(int r5, int r6) {
        FN r2 = this.A05.A04[r5];
        if (r2.A00 == (-1)) goto L8;
        long[] r3 = r2.A02;
        if (A06[2].length() != 9) goto L7;
        A06[2] = "IGBMGqW3m";
        return r3[r6];
    L7:
        throw new RuntimeException();
    L8:
        return -9223372036854775807L;
    }

    public final AF A0B(Object r10, Object r11, int r12, long r13, long r15) {
        return A0C(r10, r11, r12, r13, r15, FP.A06);
    }

    public final AF A0C(Object r1, Object r2, int r3, long r4, long r6, FP r8) {
        this.A02 = r1;
        this.A03 = r2;
        this.A00 = r3;
        this.A01 = r4;
        this.A04 = r6;
        this.A05 = r8;
        return this;
    }

    public final boolean A0D(int r2) {
        return !this.A05.A04[r2].A02();
    }

    public final boolean A0E(int r4, int r5) {
        FN r2 = this.A05.A04[r4];
        if (r2.A00 != (-1)) goto L5;
    L8:
        return false;
    L5:
        if (r2.A01[r5] == 0) goto L8;
        return true;
    }
}
