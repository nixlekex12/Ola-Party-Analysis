package com.facebook.ads.redexgen.X;

import java.io.File;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class HO implements Comparable<HO> {
    public static String[] A06;
    public final long A00;
    public final long A01;
    public final long A02;
    public final File A03;
    public final String A04;
    public final boolean A05;

    static {
        A06 = new String[]{"tyIMHYj4E3EgW4mShNYTh30KqADxMnXY", "o4JUlXa2QWu1MieYLvsMRT696KEqR", "les1EbCUxP4xgOdfeUltBKAu87PDHxqp", "SxfWhIkSVBET5IPf", "bPkhSE8L0qTQU8qqVG5cBeS4akAeFCpX", "MYrQWqVSdZJmtqUt3HjVFVZZ1A2nkQzV", "YLTzIQmg1iEN7fTeYL0Ebb05kPDCmFqk", "L0nZjQMyNIt0WlCmUM7oX7gpc1lDkDOo"};
    }

    public HO(String r2, long r3, long r5, long r7, File r9) {
        this.A04 = r2;
        this.A02 = r3;
        this.A01 = r5;
        if (r9 == null) goto L7;
        boolean r0 = true;
    L5:
        this.A05 = r0;
        this.A03 = r9;
        this.A00 = r7;
        return;
    L7:
        r0 = false;
        goto L5
    }

    public final int A00(HO r8) {
        if (this.A04.equals(r8.A04) == false) goto L5;
        long r2 = this.A02 - r8.A02;
        String[] r4 = A06;
        String r1 = r4[0];
        String r5 = r4[6];
        if (r1.charAt(26) != r5.charAt(26)) goto L9;
        String[] r6 = A06;
        r6[0] = "iYRssdXy9CB99yO9PwMxA9WvOrDQskNV";
        r6[6] = "6rGRVoRQr925zwi8UOEHhi5JTPDCThCe";
        if (r2 != 0) goto L15;
        return 0;
    L15:
        if (r2 >= 0) goto L17;
        return -1;
    L17:
        return 1;
    L9:
        throw new RuntimeException();
    L5:
        return this.A04.compareTo(r8.A04);
    }

    public final boolean A01() {
        return !this.A05;
    }

    public final boolean A02() {
        if (this.A01 != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(HO r2) {
        return A00(r2);
    }
}
