package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IA {
    public static String[] A07;
    public static final Comparator<I9> A08 = null;
    public static final Comparator<I9> A09 = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final ArrayList<I9> A05;
    public final I9[] A06;

    static {
        A07 = new String[]{"5DRquCQGg5fv0P6nja7IsOodPXBGhUeG", "CLJKgVN4XJask5diLy7MGSBxba0Pch5a", "wHftqcE0jDwIdOqBDBC3mNx0B5SBQznZ", "ol9v552kFRhJ1T6A32CtEuz", "A1CuUzQu9jwyUqSqJ17msfwDUTn6GREa", "TbNgrGyLzvQfDvkF0WCoqwQu2K", "lR0XC8VxWttqZJTwOmQs4gh4fjIE6f", "2mBuumTUpjmiSXNoBcdi8fBRoWPOanRf"};
        A08 = new I7();
        A09 = new I8();
    }

    public IA(int r2) {
        this.A04 = r2;
        this.A06 = new I9[5];
        this.A05 = new ArrayList();
        this.A00 = -1;
    }

    private void A00() {
        if (this.A00 == 1) goto L6;
        Collections.sort(this.A05, A08);
        this.A00 = 1;
        return;
    }

    private void A01() {
        if (this.A00 == 0) goto L6;
        Collections.sort(this.A05, A09);
        this.A00 = 0;
        return;
    }

    public final float A02(float r6) {
        A01();
        float r4 = this.A03 * r6;
        int r3 = 0;
        int i = 0;
    L4:
        if (i >= this.A05.size()) goto L11;
        I9 r1 = this.A05.get(i);
        r3 = r3 + r1.A02;
        float desiredWeight = r3;
        if (desiredWeight >= r4) goto L7;
        i = i + 1;
        goto L4
    L7:
        float desiredWeight2 = r1.A00;
        return desiredWeight2;
    L11:
        if (this.A05.isEmpty() == false) goto L14;
        return Float.NaN;
    L14:
        ArrayList<I9> r5 = this.A05;
        int r7 = r5.size();
        int accumulatedWeight = A07[3].length();
        if (accumulatedWeight == 12) goto L18;
        A07[3] = "XkLaJBoD11zWycQ";
        float desiredWeight3 = r5.get(r7 - 1).A00;
        return desiredWeight3;
    L18:
        throw new RuntimeException();
    }

    public final void A03(int r8, float r9) {
        A00();
        int r0 = this.A02;
        if (r0 <= 0) goto L18;
        I9[] r1 = this.A06;
        int r2 = r0 - 1;
        this.A02 = r2;
        I9 oldestSample = r1[r2];
    L5:
        int r3 = this.A01;
        this.A01 = r3 + 1;
        oldestSample.A01 = r3;
        oldestSample.A02 = r8;
        oldestSample.A00 = r9;
        this.A05.add(oldestSample);
        this.A03 += r8;
    L6:
        int r4 = this.A03;
        int r5 = this.A04;
        if (r4 <= r5) goto L19;
        int excessWeight = r4 - r5;
        I9 r6 = this.A05.get(0);
        if (r6.A02 <= excessWeight) goto L10;
        r6.A02 -= excessWeight;
        this.A03 -= excessWeight;
        goto L6
    L10:
        int r7 = this.A03;
        int r10 = r6.A02;
        if (A07[5].length() != 26) goto L13;
        A07[6] = "uvvU8EqEwFGMOcNu2z1EziqDegtCkn";
        this.A03 = r7 - r10;
        this.A05.remove(0);
        int excessWeight2 = this.A02;
        if (excessWeight2 >= 5) goto L6;
        I9[] r11 = this.A06;
        this.A02 = excessWeight2 + 1;
        r11[excessWeight2] = r6;
        goto L6
    L13:
        throw new RuntimeException();
    L19:
        return;
    L18:
        oldestSample = new I9(null);
        goto L5
    }
}
