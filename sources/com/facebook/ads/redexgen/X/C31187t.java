package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7t, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C31187t {
    public static Pattern A04;
    public static byte[] A05;
    public static String[] A06;
    public final Integer A00;
    public final Integer A01;
    public final String A02;
    public final Set<String> A03;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A05 = new byte[]{-93, 14, -14, -68, 10, -60, -68, -5, -60, -68, -5, -12, -28, -82, -4, -26, -43, -44, -95, -44, -41, -90, -43, -42, -42, -92, -94, -95, -72, -77, -90, -95, -43, -35, -92, -94, -90, -95, -43, -35, -92, -94, -94, -72, -42, -20};
    }

    static {
        A06 = new String[]{"pAae9rjDjut", "tkOSIHX8Zxgz2rZYxn8viKSgU7ZUgPoL", "1N", "2VeddHnoq1PdFvEHeLIEgk846BKmCK6O", "LTbK", "Z0pa1Fkg3kxxdvs7wsAZFUzX7FqiKd0T", "C5WWkuKXZZ", "LwQP7"};
        A04();
    }

    public C31187t(Set<String> options, Integer r3, Integer r4, String r5) {
        this.A03 = options;
        options.remove(null);
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
    }

    public C31187t(String[] r3, Integer r4, Integer r5) {
        if (r3 != null) goto L5;
        r3 = new String[0];
    L5:
        LinkedHashSet r1 = new LinkedHashSet();
        this.A03 = r1;
        r1.addAll(Arrays.asList(r3));
        r1.remove(null);
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = A01();
    }

    public static C31187t A00(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        LinkedHashSet r6 = new LinkedHashSet();
        Integer r5 = null;
        Integer r4 = null;
        Matcher matcher = A03().matcher(r7);
    L7:
        if (matcher.find() == false) goto L13;
        r6.add(matcher.group(1));
        String r2 = matcher.group(2);
        String r1 = matcher.group(3);
        if (r2 == null) goto L7;
        if (r1 == null) goto L7;
        r5 = Integer.valueOf(Integer.parseInt(r2));
        r4 = Integer.valueOf(Integer.parseInt(r1));
        goto L7
    L13:
        return new C31187t(r6, r5, r4, r7);
    }

    private String A01() {
        StringBuilder r6 = new StringBuilder();
        Iterator<String> r7 = this.A03.iterator();
    L4:
        if (r7.hasNext() == false) goto L17;
        String r5 = r7.next();
        Locale r4 = Locale.US;
        if (this.A00 == null) goto L12;
        if (this.A01 == null) goto L12;
        String r3 = A02(2, 10, 50);
    L10:
        r6.append(String.format(r4, r3, new Object[]{r5.toUpperCase(), this.A00, this.A01}));
    L12:
        if (A06[0].length() != 11) goto L14;
        String[] r2 = A06;
        r2[3] = "stwUo5SqMlMCevvnzS9Ivu5YLcfkOLDd";
        r2[5] = "Jjxe8gs2e3QRovgCJLhIxlujBEulNGa6";
        r3 = A02(12, 4, 36);
        goto L10
    L14:
        throw new RuntimeException();
    L17:
        return r6.toString();
    }

    public static Pattern A03() {
        if (A04 != null) goto L8;
        String[] r2 = A06;
        String r1 = r2[7];
        String r0 = r2[2];
        if (r1.length() == r0.length()) goto L10;
        String[] r3 = A06;
        r3[4] = "NLwo";
        r3[6] = "S7Le7uzzm1";
        A04 = Pattern.compile(A02(16, 29, 20));
        goto L8
    L10:
        throw new RuntimeException();
    L8:
        return A04;
    }

    public final Integer A05() {
        return this.A00;
    }

    public final Integer A06() {
        return this.A01;
    }

    public final String A07() {
        return this.A02;
    }

    public final String A08() {
        Iterator<String> r6 = this.A03.iterator();
        StringBuilder r3 = new StringBuilder().append(A02(1, 1, 78));
    L4:
        if (r6.hasNext() == false) goto L16;
        String r4 = r6.next();
        if (A06[0].length() != 11) goto L8;
        String[] r2 = A06;
        r2[7] = "k7iHL";
        r2[2] = "M5";
        r3.append(r4);
        if (r6.hasNext() == false) goto L4;
        String[] r5 = A06;
        String r1 = r5[3];
        String r7 = r5[5];
        if (r1.charAt(13) != r7.charAt(13)) goto L14;
        String[] r8 = A06;
        r8[7] = "AO7Nq";
        r8[2] = "hv";
        r3.append(A02(0, 1, 18));
        goto L4
    L14:
        throw new RuntimeException();
    L8:
        throw new RuntimeException();
    L16:
        r3.append(A02(45, 1, 42));
        return r3.toString();
    }

    public final boolean equals(Object r6) {
        if ((r6 instanceof C31187t) == true) goto L5;
        return false;
    L5:
        C31187t r7 = (C31187t) r6;
        Integer r3 = this.A00;
        String[] r2 = A06;
        String r1 = r2[3];
        String r4 = r2[5];
        if (r1.charAt(13) != r4.charAt(13)) goto L8;
        A06[0] = "YHhc40Na8nm";
        Integer r0 = r7.A00;
        if (r3 == r0) goto L14;
        if (r3 != null) goto L13;
        return false;
    L13:
        if (r3.equals(r0) == true) goto L14;
        return false;
    L14:
        Integer r5 = this.A01;
        Integer r8 = r7.A01;
        if (r5 == r8) goto L20;
        if (r5 != null) goto L18;
        return false;
    L18:
        if (r5.equals(r8) == true) goto L20;
        return false;
    L20:
        if (this.A03.equals(r7.A03) == false) goto L27;
        return true;
    L27:
        return false;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r2 = this.A03.hashCode() * 131;
        Integer r0 = this.A00;
        int r1 = -1;
        if (r0 != null) goto L10;
        int r3 = -1;
    L5:
        int r4 = r2 + (r3 * 137);
        Integer r5 = this.A01;
        if (r5 == null) goto L8;
        r1 = r5.intValue();
    L8:
        return r4 + (r1 * 139);
    L10:
        r3 = r0.intValue();
        goto L5
    }
}
