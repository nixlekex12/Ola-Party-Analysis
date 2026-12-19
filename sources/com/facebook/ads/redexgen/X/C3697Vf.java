package com.facebook.ads.redexgen.X;

import java.io.File;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3697Vf extends HO {
    public static byte[] A00;
    public static final Pattern A01 = null;
    public static final Pattern A02 = null;
    public static final Pattern A03 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3697Vf A00(File r10, HS r11) {
        String r3 = r10.getName();
        if (r3.endsWith(A06(1, 7, 12)) == true) goto L8;
        r10 = A05(r10, r11);
        if (r10 != null) goto L7;
        return null;
    L7:
        r3 = r10.getName();
    L8:
        Matcher r1 = A03.matcher(r3);
        if (r1.matches() == true) goto L11;
        return null;
    L11:
        long r6 = r10.length();
        String r4 = r11.A0C(Integer.parseInt(r1.group(1)));
        if (r4 != null) goto L15;
        return null;
    L15:
        return new C3697Vf(r4, Long.parseLong(r1.group(2)), r6, Long.parseLong(r1.group(3)), r10);
    }

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 9);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A00 = new byte[]{64, 67, -117, 72, 67, 122, -115, -124, -96, 106, 112, 109, 107, -98, 112, 106, -98, -90, 109, 107, -98, 112, 106, -98, -90, 109, 107, -98, 112, -72, 115, -98, 112, -89, -70, -79, 102, -93, 109, 115, 112, 110, -95, 115, 109, -95, -87, 112, 110, -95, 115, 109, -95, -87, 112, 110, -95, 115, -69, 119, -95, 115, -86, -67, -76, 105, -107, 95, -109, -101, 98, 96, -109, 101, 95, -109, -101, 98, 96, -109, 101, 95, -109, -101, 98, 96, -109, 101, -83, 106, -109, 101, -100, -81, -90, 91};
    }

    static {
        A07();
        A01 = Pattern.compile(A06(8, 29, 57), 32);
        A02 = Pattern.compile(A06(37, 29, 60), 32);
        A03 = Pattern.compile(A06(66, 30, 46), 32);
    }

    public C3697Vf(String r1, long r2, long r4, long r6, File r8) {
        super(r1, r2, r4, r6, r8);
    }

    public static C3697Vf A01(String r9, long r10) {
        return new C3697Vf(r9, r10, -1, -9223372036854775807L, null);
    }

    public static C3697Vf A02(String r9, long r10) {
        return new C3697Vf(r9, r10, -1, -9223372036854775807L, null);
    }

    public static C3697Vf A03(String r9, long r10, long r12) {
        return new C3697Vf(r9, r10, r12, -9223372036854775807L, null);
    }

    public static File A04(File r4, int r5, long r6, long r8) {
        StringBuilder r3 = new StringBuilder().append(r5);
        String r1 = A06(0, 1, 9);
        return new File(r4, r3.append(r1).append(r6).append(r1).append(r8).append(A06(1, 7, 12)).toString());
    }

    public static File A05(File r10, HS r11) {
        String r4 = r10.getName();
        Matcher r3 = A02.matcher(r4);
        if (r3.matches() == false) goto L7;
        String filename = r3.group(1);
        String filename2 = IF.A0O(filename);
        if (filename2 != null) goto L11;
        return null;
    L11:
        File r5 = r10.getParentFile();
        int r6 = r11.A08(filename2);
        String filename3 = r3.group(2);
        long r7 = Long.parseLong(filename3);
        String filename4 = r3.group(3);
        File r1 = A04(r5, r6, r7, Long.parseLong(filename4));
        if (r10.renameTo(r1) == true) goto L14;
        return null;
    L14:
        return r1;
    L7:
        r3 = A01.matcher(r4);
        if (r3.matches() == true) goto L10;
        return null;
    L10:
        filename2 = r3.group(1);
        goto L11
    }

    public final C3697Vf A08(int r10) {
        AbstractC3336Ha.A04(this.A05);
        long r6 = System.currentTimeMillis();
        File r8 = A04(this.A03.getParentFile(), r10, this.A02, r6);
        return new C3697Vf(this.A04, this.A02, this.A01, r6, r8);
    }
}
