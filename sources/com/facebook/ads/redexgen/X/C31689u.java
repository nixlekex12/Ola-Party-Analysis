package com.facebook.ads.redexgen.X;

import android.util.Pair;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31689u {
    public static String[] A0C;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C31669s A04;
    public C31669s A05;
    public C31669s A06;
    public AH A07;
    public Object A08;
    public boolean A09;
    public final AF A0A;
    public final AG A0B;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C31679t A02(int r17, long r18, long r20) {
        C3276Eo r5 = new C3276Eo(r17, r20);
        this.A07.A09(r5.A02, this.A0A);
        int r3 = this.A0A.A04(r18);
        if (r3 != (-1)) goto L11;
        long r8 = Long.MIN_VALUE;
    L5:
        boolean r14 = A0A(r5, r8);
        boolean r15 = A0B(r5, r14);
        if (r8 != Long.MIN_VALUE) goto L10;
        long r12 = this.A0A.A07();
    L9:
        return new C31679t(r5, r18, r8, -9223372036854775807L, r12, r14, r15);
    L10:
        r12 = r8;
        goto L9
    L11:
        r8 = this.A0A.A09(r3);
        goto L5
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C31679t A03(C31669s r15, long r16) {
        C31679t r3 = r15.A02;
        if (r3.A06 == false) goto L25;
        int r7 = this.A07.A03(r3.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
        if (r7 != (-1)) goto L7;
        return null;
    L7:
        int r9 = this.A07.A0A(r7, this.A0A, true).A00;
        Object r5 = this.A0A.A03;
        long r10 = r3.A04.A03;
        if (this.A07.A0B(r9, this.A0B).A00 != r7) goto L22;
        Pair<Integer, Long> r2 = this.A07.A08(this.A0B, this.A0A, r9, -9223372036854775807L, Math.max(0, (r15.A07() + r3.A01) - r16));
        if (r2 != null) goto L13;
        return null;
    L13:
        r7 = ((Integer) r2.first).intValue();
        long r8 = ((Long) r2.second).longValue();
        if (r15.A01 != null) goto L16;
    L21:
        r10 = this.A02;
        this.A02 = r10 + 1;
    L24:
        return A06(A07(r7, r8, r10), r8, r8);
    L16:
        if (r15.A01.A09.equals(r5) == false) goto L21;
        r10 = r15.A01.A02.A04.A03;
        String[] r4 = A0C;
        if (r4[5].length() != r4[7].length()) goto L62;
        String[] r6 = A0C;
        r6[4] = "1Mi";
        r6[1] = "4wM";
    L62:
        throw new RuntimeException();
    L22:
        r8 = 0;
        goto L24
    L25:
        C3276Eo r1 = r3.A04;
        this.A07.A09(r1.A02, this.A0A);
        if (r1.A01() == false) goto L40;
        int r11 = r1.A00;
        int r12 = this.A0A.A01(r11);
        if (r12 != (-1)) goto L31;
        return null;
    L31:
        int r13 = this.A0A.A03(r11, r1.A01);
        if (r13 >= r12) goto L39;
        if (this.A0A.A0E(r11, r13) == true) goto L85;
        return null;
    L85:
        return A01(r1.A02, r11, r13, r3.A00, r1.A03);
    L39:
        return A02(r1.A02, r3.A00, r1.A03);
    L40:
        long r14 = r3.A02;
        String[] r17 = A0C;
        if (r17[6].length() == r17[0].length()) goto L84;
        String[] r18 = A0C;
        r18[4] = "Mkh";
        r18[1] = "LRN";
        if (r14 == Long.MIN_VALUE) goto L53;
        int r19 = this.A0A.A05(r3.A02);
        if (r19 == (-1)) goto L47;
        int r20 = this.A0A.A02(r19);
        if (this.A0A.A0E(r19, r20) == true) goto L86;
        return null;
    L86:
        return A01(r1.A02, r19, r20, r3.A02, r1.A03);
    L47:
        return A02(r1.A02, r3.A02, r1.A03);
    L53:
        int r21 = this.A0A.A00();
        if (r21 != 0) goto L57;
        return null;
    L57:
        int r22 = r21 - 1;
        if (this.A0A.A09(r22) != Long.MIN_VALUE) goto L66;
        AF r23 = this.A0A;
        if (A0C[3].charAt(17) != 'q') goto L62;
        String[] r24 = A0C;
        r24[6] = "v4RqMCCMyohjhj";
        r24[0] = "VaJ";
        if (r23.A0D(r22) == true) goto L66;
        int r25 = this.A0A.A02(r22);
        if (this.A0A.A0E(r22, r25) == true) goto L77;
        String[] r26 = A0C;
        if (r26[6].length() == r26[0].length()) goto L76;
        A0C[2] = "nHRVyYi6CwR1mKhXGjDN4SEBRB6Sc1lP";
        return null;
    L76:
        return null;
    L77:
        long r27 = this.A0A.A07();
        int r28 = r1.A02;
        String[] r29 = A0C;
        if (r29[5].length() != r29[7].length()) goto L80;
        A0C[2] = "rKR9SUNE0wWlvttO7fw3rD4zdQIUaCm2";
        return A01(r28, r22, r25, r27, r1.A03);
    L80:
        throw new RuntimeException();
    L66:
        if (A0C[2].charAt(9) == 'w') goto L68;
        return null;
    L68:
        String[] r30 = A0C;
        r30[6] = "OaXxy4ZAPPYV9k";
        r30[0] = "tU4";
        return null;
    L84:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private C31679t A04(C31679t r17, C3276Eo r18) {
        long r6 = r17.A03;
        long r8 = r17.A02;
        boolean r14 = A0A(r18, r8);
        boolean r15 = A0B(r18, r14);
        this.A07.A09(r18.A02, this.A0A);
        if (r18.A01() == false) goto L8;
        long r12 = this.A0A.A0A(r18.A00, r18.A01);
    L6:
        return new C31679t(r18, r6, r8, r17.A00, r12, r14, r15);
    L8:
        if (r8 != Long.MIN_VALUE) goto L10;
        r12 = this.A0A.A07();
        goto L6
    L10:
        r12 = r8;
        goto L6
    }

    static {
        A0C = new String[]{"Lb1", "HAO", "yCHPPE9w0w81YCKuxFE6L9DmrxkJ2tU0", "DWgdxvM8Y7BV8jWWEqdgbbwmU3UKZQmt", "Bgm", "OOw1FrSehBTCipzYy8xUBx5", "Tcr4i3yvYCwS9F", "vvoyvovICPFY35FJOKkJE7b"};
    }

    public C31689u() {
        this.A0A = new AF();
        this.A0B = new AG();
    }

    private long A00(int r7) {
        Object r3 = this.A07.A0A(r7, this.A0A, true).A03;
        int holderWindowIndex = this.A0A.A00;
        Object r1 = this.A08;
        if (r1 == null) goto L10;
        int oldFrontPeriodIndex = this.A07.A04(r1);
        if (oldFrontPeriodIndex == (-1)) goto L10;
        if (this.A07.A09(oldFrontPeriodIndex, this.A0A).A00 != holderWindowIndex) goto L10;
        return this.A03;
    L10:
        C31669s r2 = A0E();
    L11:
        if (r2 == null) goto L17;
        Object periodUid = r2.A09;
        if (periodUid.equals(r3) == true) goto L15;
        r2 = r2.A01;
        goto L11
    L15:
        return r2.A02.A04.A03;
    L17:
        C31669s r4 = A0E();
    L18:
        if (r4 == null) goto L26;
        AH r5 = this.A07;
        Object periodUid2 = r4.A09;
        int r6 = r5.A04(periodUid2);
        if (r6 == (-1)) goto L25;
        if (this.A07.A09(r6, this.A0A).A00 != holderWindowIndex) goto L25;
        return r4.A02.A04.A03;
    L25:
        r4 = r4.A01;
        goto L18
    L26:
        long r8 = this.A02;
        this.A02 = 1 + r8;
        return r8;
    }

    private C31679t A01(int r18, int r19, int r20, long r21, long r23) {
        C3276Eo r6 = new C3276Eo(r18, r19, r20, r23);
        boolean r15 = A0A(r6, Long.MIN_VALUE);
        boolean r16 = A0B(r6, r15);
        long r13 = this.A07.A09(r6.A02, this.A0A).A0A(r6.A00, r6.A01);
        if (r20 != this.A0A.A02(r19)) goto L7;
        long r7 = this.A0A.A06();
    L6:
        return new C31679t(r6, r7, Long.MIN_VALUE, r21, r13, r15, r16);
    L7:
        r7 = 0;
        goto L6
    }

    private C31679t A05(C31709w r7) {
        return A06(r7.A04, r7.A01, r7.A02);
    }

    private C31679t A06(C3276Eo r9, long r10, long r12) {
        this.A07.A09(r9.A02, this.A0A);
        if (r9.A01() == false) goto L11;
        if (this.A0A.A0E(r9.A00, r9.A01) == true) goto L9;
        return null;
    L9:
        return A01(r9.A02, r9.A00, r9.A01, r10, r9.A03);
    L11:
        return A02(r9.A02, r12, r9.A03);
    }

    private C3276Eo A07(int r8, long r9, long r11) {
        this.A07.A09(r8, this.A0A);
        int r3 = this.A0A.A05(r9);
        if (r3 != (-1)) goto L7;
        return new C3276Eo(r8, r11);
    L7:
        return new C3276Eo(r8, r3, this.A0A.A02(r3), r11);
    }

    private boolean A08() {
        C31669s r3 = A0E();
        if (r3 != null) goto L5;
        return true;
    L5:
        int r5 = this.A07.A03(r3.A02.A04.A02, this.A0A, this.A0B, this.A01, this.A09);
    L6:
        C31669s lastValidPeriodHolder = r3.A01;
        if (lastValidPeriodHolder == null) goto L12;
        if (r3.A02.A06 == true) goto L12;
        r3 = r3.A01;
    L12:
        if (r5 == (-1)) goto L21;
        C31669s lastValidPeriodHolder2 = r3.A01;
        if (lastValidPeriodHolder2 == null) goto L21;
        C31669s lastValidPeriodHolder3 = r3.A01;
        int r4 = lastValidPeriodHolder3.A02.A04.A02;
        if (A0C[3].charAt(17) != 'q') goto L18;
        String[] r2 = A0C;
        r2[4] = "04e";
        r2[1] = "fTm";
        if (r4 != r5) goto L21;
        r3 = r3.A01;
        goto L5
    L18:
        throw new RuntimeException();
    L21:
        boolean readingPeriodRemoved = A0S(r3);
        r3.A02 = A04(r3.A02, r3.A02.A04);
        if (readingPeriodRemoved == true) goto L24;
        return true;
    L24:
        if (A0P() == false) goto L34;
        return false;
    L34:
        return true;
    }

    private boolean A09(C31669s r7, C31679t r8) {
        C31679t r5 = r7.A02;
        if (r5.A03 == r8.A03) goto L5;
    L10:
        return false;
    L5:
        if (r5.A02 != r8.A02) goto L10;
        if (r5.A04.equals(r8.A04) == false) goto L10;
        return true;
    }

    private boolean A0A(C3276Eo r10, long r11) {
        int adGroupCount = this.A07.A09(r10.A02, this.A0A).A00();
        if (adGroupCount != 0) goto L5;
        return true;
    L5:
        int r3 = adGroupCount - 1;
        boolean r7 = r10.A01();
        if (this.A0A.A09(r3) == Long.MIN_VALUE) goto L12;
        if (r7 == false) goto L9;
    L11:
        return false;
    L9:
        if (r11 != Long.MIN_VALUE) goto L11;
        return true;
    L12:
        int postrollAdCount = this.A0A.A01(r3);
        if (A0C[3].charAt(17) != 'q') goto L15;
        String[] r2 = A0C;
        r2[4] = "dZB";
        r2[1] = "bbK";
        if (postrollAdCount != (-1)) goto L19;
        return false;
    L19:
        if (r7 == true) goto L21;
    L31:
        int adGroupCount2 = 0;
    L25:
        if (adGroupCount2 != 0) goto L29;
        if (r7 == false) goto L28;
    L30:
        return false;
    L28:
        if (this.A0A.A02(r3) != postrollAdCount) goto L30;
        return true;
    L29:
        return true;
    L21:
        if (r10.A00 != r3) goto L31;
        if (r10.A01 != (postrollAdCount - 1)) goto L31;
        adGroupCount2 = 1;
        goto L25
    L15:
        throw new RuntimeException();
    }

    private boolean A0B(C3276Eo r7, boolean r8) {
        int r2 = this.A07.A09(r7.A02, this.A0A).A00;
        if (this.A07.A0B(r2, this.A0B).A08 == false) goto L5;
    L9:
        return false;
    L5:
        if (this.A07.A0F(r7.A02, this.A0A, this.A0B, this.A01, this.A09) == false) goto L9;
        if (r8 == false) goto L9;
        return true;
    }

    public final C31669s A0C() {
        C31669s r1 = this.A05;
        if (r1 != null) goto L5;
        C31669s r0 = this.A04;
        this.A05 = r0;
        this.A06 = r0;
    L17:
        return this.A05;
    L5:
        if (r1 != this.A06) goto L7;
        this.A06 = r1.A01;
    L7:
        this.A05.A0D();
        int r2 = this.A00 - 1;
        this.A00 = r2;
        if (r2 != 0) goto L10;
        this.A04 = null;
        this.A08 = this.A05.A09;
        this.A03 = this.A05.A02.A04.A03;
    L10:
        C31669s r3 = this.A05.A01;
        if (A0C[3].charAt(17) != 'q') goto L13;
        String[] r4 = A0C;
        r4[5] = "umGBE5C5CuHWhY73AVgogVf";
        r4[7] = "vM8t2ZsrAby17UFg4572Zd2";
        this.A05 = r3;
        goto L17
    L13:
        throw new RuntimeException();
    }

    public final C31669s A0D() {
        C31669s r0 = this.A06;
        if (r0 != null) goto L5;
    L9:
        boolean r1 = false;
    L7:
        AbstractC3336Ha.A04(r1);
        C31669s r2 = this.A06.A01;
        this.A06 = r2;
        return r2;
    L5:
        if (r0.A01 == null) goto L9;
        r1 = true;
        goto L7
    }

    public final C31669s A0E() {
        if (A0P() == false) goto L7;
        return this.A05;
    L7:
        return this.A04;
    }

    public final C31669s A0F() {
        return this.A04;
    }

    public final C31669s A0G() {
        return this.A05;
    }

    public final C31669s A0H() {
        return this.A06;
    }

    public final C31679t A0I(long r2, C31709w r4) {
        C31669s r0 = this.A04;
        if (r0 != null) goto L7;
        return A05(r4);
    L7:
        return A03(r0, r2);
    }

    public final C31679t A0J(C31679t r2, int r3) {
        return A04(r2, r2.A04.A00(r3));
    }

    public final WP A0K(AA[] r14, AbstractC3320Gj r15, InterfaceC3323Gm r16, InterfaceC3278Eq r17, Object r18, C31679t r19) {
        C31669s r0 = this.A04;
        if (r0 != null) goto L10;
        long r6 = r19.A03;
    L5:
        C31669s r4 = new C31669s(r14, r6, r15, r16, r17, r18, r19);
        if (this.A04 == null) goto L8;
        AbstractC3336Ha.A04(A0P());
        this.A04.A01 = r4;
    L8:
        this.A08 = null;
        this.A04 = r4;
        this.A00++;
        return r4.A08;
    L10:
        r6 = r0.A07() + this.A04.A02.A01;
        String[] r2 = A0C;
        if (r2[6].length() == r2[0].length()) goto L14;
        String[] r3 = A0C;
        r3[5] = "XFCrwzIN7SxWEMf0fznSlHt";
        r3[7] = "zDOSpelqL3O1zvPqWZMR4dG";
        goto L5
    L14:
        throw new RuntimeException();
    }

    public final C3276Eo A0L(int r7, long r8) {
        return A07(r7, r8, A00(r7));
    }

    public final void A0M(long r2) {
        C31669s r0 = this.A04;
        if (r0 == null) goto L6;
        r0.A0G(r2);
        return;
    }

    public final void A0N(AH r1) {
        this.A07 = r1;
    }

    public final void A0O(boolean r5) {
        C31669s r3 = A0E();
        if (r3 == null) goto L10;
        if (r5 == false) goto L9;
        Object r0 = r3.A09;
    L6:
        this.A08 = r0;
        this.A03 = r3.A02.A04.A03;
        r3.A0D();
        A0S(r3);
    L7:
        this.A05 = null;
        this.A04 = null;
        this.A06 = null;
        this.A00 = 0;
        return;
    L9:
        r0 = null;
        goto L6
    L10:
        if (r5 == true) goto L7;
        this.A08 = null;
        goto L7
    }

    public final boolean A0P() {
        if (this.A05 == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0Q() {
        C31669s r0 = this.A04;
        if (r0 != null) goto L5;
    L12:
        return true;
    L5:
        if (r0.A02.A05 == false) goto L7;
    L14:
        return false;
    L7:
        if (this.A04.A0H() == false) goto L14;
        if (this.A04.A02.A01 == (-9223372036854775807L)) goto L14;
        if (this.A00 >= 100) goto L14;
        goto L12
    }

    public final boolean A0R(int r2) {
        this.A01 = r2;
        return A08();
    }

    public final boolean A0S(C31669s r6) {
        if (r6 == null) goto L9;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        boolean r3 = false;
        String[] r2 = A0C;
        if (r2[4].length() != r2[1].length()) goto L8;
        String[] r4 = A0C;
        r4[4] = "VEc";
        r4[1] = "0t0";
        this.A04 = r6;
    L12:
        if (r6.A01 == null) goto L17;
        r6 = r6.A01;
        if (r6 != this.A06) goto L16;
        this.A06 = this.A05;
        r3 = true;
    L16:
        r6.A0D();
        this.A00--;
        goto L12
    L17:
        this.A04.A01 = null;
        return r3;
    L8:
        throw new RuntimeException();
    L9:
        r0 = false;
        goto L5
    }

    public final boolean A0T(WP r2) {
        C31669s r0 = this.A04;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.A08 != r2) goto L8;
        return true;
    }

    public final boolean A0U(C3276Eo r12, long r13) {
        int r6 = r12.A02;
        C31669s periodHolder = null;
        C31669s r3 = A0E();
    L4:
        if (r3 == null) goto L33;
        if (periodHolder != null) goto L11;
        C31679t periodInfo = r3.A02;
        if (A0C[3].charAt(17) != 'q') goto L9;
        String[] r2 = A0C;
        r2[6] = "pn8srZEQfSJzxw";
        r2[0] = "zNd";
        r3.A02 = A0J(periodInfo, r6);
    L28:
        if (r3.A02.A06 == false) goto L30;
        r6 = this.A07.A03(r6, this.A0A, this.A0B, this.A01, this.A09);
    L30:
        periodHolder = r3;
        r3 = r3.A01;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        if (r6 == (-1)) goto L15;
        if (r3.A09.equals(this.A07.A0A(r6, this.A0A, true).A03) == false) goto L15;
        C31679t r1 = A03(periodHolder, r13);
        if (r1 == null) goto L19;
        r3.A02 = A0J(r3.A02, r6);
        if (A09(r3, r1) == true) goto L28;
        boolean r4 = A0S(periodHolder);
        String[] r5 = A0C;
        String r7 = r5[4];
        String r0 = r5[1];
        int r8 = r7.length();
        int periodIndex = r0.length();
        if (r8 != periodIndex) goto L25;
        String[] r9 = A0C;
        r9[5] = "009NTdXku0rfOoGLKxDbxOM";
        r9[7] = "1WlPwvG5U3NzzyaZC20RJwC";
        return true ^ r4;
    L25:
        return true ^ r4;
    L19:
        return true ^ A0S(periodHolder);
    L15:
        return true ^ A0S(periodHolder);
    L33:
        return true;
    }

    public final boolean A0V(boolean r2) {
        this.A09 = r2;
        return A08();
    }
}
