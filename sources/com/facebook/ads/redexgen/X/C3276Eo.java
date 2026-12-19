package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3276Eo {
    public static String[] A04;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;

    static {
        A04 = new String[]{"TJGXeByBmTHQPhxlQWaLs9WTuhAPsvDn", "cTyjqlp8UNOQyLJMZAg4XzmxFMTsV66P", "jpK43NGJIXClE5ie7D0g7Fa1Rpa7kANX", "QOLMQ2OzOpXdQRVqr", "8HaEwRmcLljD6jWZTmAaPx2QrUAiOCOo", "DwqRJ6bMYzXyiD2Eugn3dkRE0I23BFLv", "IP6wvLF5I09xjY7fYX", "9PCiAf0"};
    }

    public C3276Eo(int r3) {
        this(r3, -1);
    }

    public C3276Eo(int r1, int r2, int r3, long r4) {
        this.A02 = r1;
        this.A00 = r2;
        this.A01 = r3;
        this.A03 = r4;
    }

    public C3276Eo(int r7, long r8) {
        this(r7, -1, -1, r8);
    }

    public final C3276Eo A00(int r7) {
        if (this.A02 != r7) goto L7;
        return this;
    L7:
        return new C3276Eo(r7, this.A00, this.A01, this.A03);
    }

    public final boolean A01() {
        if (this.A00 == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        C3276Eo r8 = (C3276Eo) r7;
        int r4 = this.A02;
        int r3 = r8.A02;
        if (A04[5].charAt(6) == 'n') goto L28;
        A04[5] = "1RYqQKBI4tHo2l91LJlKc5yEyLaxvrL0";
        if (r4 == r3) goto L15;
    L26:
        return false;
    L15:
        if (this.A00 != r8.A00) goto L26;
        int r5 = this.A01;
        if (A04[6].length() == 3) goto L24;
        A04[3] = "Mb83VhRFw0YfLpvsGxQ6UEzyZMUp7";
        if (r5 != r8.A01) goto L26;
    L21:
        if (this.A03 != r8.A03) goto L26;
        return true;
    L24:
        if (r5 != r8.A01) goto L26;
    L28:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A00) * 31;
        int result3 = this.A01;
        return ((result2 + result3) * 31) + ((int) this.A03);
    }
}
