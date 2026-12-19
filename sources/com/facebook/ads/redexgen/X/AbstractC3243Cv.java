package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3243Cv {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C3242Cu A04(C3361Hz r18) throws C31699v {
        A0A(1, r18, false);
        long r7 = r18.A0K();
        int r9 = r18.A0E();
        long r10 = r18.A0K();
        int r12 = r18.A0A();
        int r13 = r18.A0A();
        int r14 = r18.A0A();
        int r4 = r18.A0E();
        int r15 = (int) Math.pow(2.0d, r4 & 15);
        int r2 = (int) Math.pow(2.0d, (r4 & 240) >> 4);
        if ((r18.A0E() & 1) <= 0) goto L7;
        boolean r17 = true;
    L6:
        return new C3242Cu(r7, r9, r10, r12, r13, r14, r15, r2, r17, Arrays.copyOf(r18.A00, r18.A07()));
    L7:
        r17 = false;
        goto L6
    }

    public static String A05(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 2);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A00 = new byte[]{116, 77, 80, 64, 75, 81, 119, 86, 75, 78, 28, 1, 9, 28, 26, 13, 28, 29, 89, 26, 17, 24, 11, 24, 26, 13, 28, 11, 10, 89, 94, 15, 22, 11, 27, 16, 10, 94, 87, 74, 66, 87, 81, 70, 87, 86, 18, 81, 93, 86, 87, 18, 80, 93, 93, 89, 18, 70, 93, 18, 65, 70, 83, 64, 70, 18, 69, 91, 70, 90, 18, 105, 2, 74, 7, 4, 30, 18, 2, 74, 6, 1, 30, 18, 2, 74, 6, 0, 111, 18, 83, 70, 18, 78, 83, 91, 78, 72, 95, 78, 79, 11, 67, 78, 74, 79, 78, 89, 11, 95, 82, 91, 78, 11, 70, 76, 79, 79, 82, 0, 84, 89, 80, 69, 0, 71, 82, 69, 65, 84, 69, 82, 0, 84, 72, 65, 78, 0, 17, 0, 78, 79, 84, 0, 68, 69, 67, 79, 68, 65, 66, 76, 69, 26, 0, 49, 37, 54, 58, 62, 57, 48, 119, 53, 62, 35, 119, 54, 49, 35, 50, 37, 119, 58, 56, 51, 50, 36, 119, 57, 56, 35, 119, 36, 50, 35, 119, 54, 36, 119, 50, 47, 39, 50, 52, 35, 50, 51, 48, 36, 55, 59, Utf8.REPLACEMENT_BYTE, 56, 49, 118, 52, Utf8.REPLACEMENT_BYTE, 34, 118, 51, 46, 38, 51, 53, 34, 51, 50, 118, 34, 57, 118, 52, 51, 118, 37, 51, 34, 16, 19, 19, 23, 9, 12, 92, 8, 5, 12, 25, 92, 27, 14, 25, 29, 8, 25, 14, 92, 8, 20, 29, 18, 92, 78, 92, 18, 19, 8, 92, 24, 25, 31, 19, 24, 29, 30, 16, 25, 70, 92, 104, 100, 117, 117, 108, 107, 98, 37, 113, 124, 117, 96, 37, 106, 113, 109, 96, 119, 37, 113, 109, 100, 107, 37, 53, 37, 107, 106, 113, 37, 118, 112, 117, 117, 106, 119, 113, 96, 97, Utf8.REPLACEMENT_BYTE, 37, 93, 65, 76, 78, 72, 69, 66, 65, 73, 72, 95, 13, 66, 75, 13, 89, 68, 64, 72, 13, 73, 66, 64, 76, 68, 67, 13, 89, 95, 76, 67, 94, 75, 66, 95, 64, 94, 13, 67, 66, 89, 13, 87, 72, 95, 66, 72, 73, 13, 66, 88, 89, 114, 101, 115, 105, 100, 117, 101, 84, 121, 112, 101, 32, 103, 114, 101, 97, 116, 101, 114, 32, 116, 104, 97, 110, 32, 50, 32, 105, 115, 32, 110, 111, 116, 32, 100, 101, 99, 111, 100, 97, 98, 108, 101, 107, 112, Utf8.REPLACEMENT_BYTE, 109, 122, 108, 122, 109, 105, 122, 123, Utf8.REPLACEMENT_BYTE, 125, 118, 107, 108, Utf8.REPLACEMENT_BYTE, 114, 106, 108, 107, Utf8.REPLACEMENT_BYTE, 125, 122, Utf8.REPLACEMENT_BYTE, 101, 122, 109, 112, Utf8.REPLACEMENT_BYTE, 126, 121, 107, 122, 109, Utf8.REPLACEMENT_BYTE, 114, 126, 111, 111, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 124, 112, 106, 111, 115, 118, 113, 120, Utf8.REPLACEMENT_BYTE, 108, 107, 122, 111, 108, 82, 73, 73, 6, 85, 78, 73, 84, 82, 6, 78, 67, 71, 66, 67, 84, 28, 6};
        if (A01[2].length() != 28) goto L5;
        String[] r2 = A01;
        r2[6] = "mgdhOJqoKNbrHZTmAlzuBC741swozh2A";
        r2[0] = "We2DdWBOrlseFOiGq0myNglhwb5nF2sN";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"7VlHbmI4sHauhoCWaFlUZM9mZRV70mzp", "LqGkn09UNvdqUAgssIpSCyoRJ1iI6QKK", "ZmFU8Mfu7g0bs6JKYNiQ5l9NQyV6", "IM1BduvbFOrOx4pkelis2wS2axXVXfJJ", "7P5Q", "68Q2Pgf", "FTYWHoYlDOl1N68V4e618z2hAoSaWMYg", "QxGNaBvq4MkZwy6AnQRq9NbnhINTK41p"};
        A06();
    }

    public static int A00(int r1) {
        int val = 0;
    L3:
        if (r1 <= 0) goto L5;
        val = val + 1;
        r1 = r1 >>> 1;
        goto L3
    L5:
        return val;
    }

    public static long A01(long r6, long r8) {
        return (long) Math.floor(Math.pow(r6, 1.0d / r8));
    }

    public static C3240Cr A02(C3238Cp r14) throws C31699v {
        if (r14.A02(24) != 5653314) goto L53;
        int r9 = r14.A02(16);
        int lookupType = r14.A02(24);
        long[] r11 = new long[lookupType];
        boolean r13 = r14.A04();
        if (r13 == true) goto L19;
        boolean r8 = r14.A04();
        int r4 = 0;
    L7:
        int entries = r11.length;
        if (r4 >= entries) goto L32;
        if (r8 == true) goto L11;
        int entries2 = r14.A02(5);
        r11[r4] = entries2 + 1;
    L13:
        r4 = r4 + 1;
        goto L7
    L11:
        if (r14.A04() == false) goto L14;
        int entries3 = r14.A02(5);
        r11[r4] = entries3 + 1;
        goto L13
    L14:
        int dimensions = A01[2].length();
        if (dimensions != 28) goto L22;
        A01[4] = "ecSAxFMYmzVL";
        r11[r4] = 0;
    L22:
        throw new RuntimeException();
    L32:
        int r12 = r14.A02(4);
        int dimensions2 = A01[4].length();
        if (dimensions2 == 21) goto L47;
        String[] r3 = A01;
        r3[1] = "KIsHkHKvV7xwjCpzTZWlwmB6O9ozk4U5";
        r3[7] = "gTkrsBAD0STtBzLAHVDmD3NWQB3XU8zx";
        int entries4 = 2;
        if (r12 > 2) goto L51;
    L36:
        if (r12 == 1) goto L38;
        if (r12 == entries4) goto L38;
    L44:
        return new C3240Cr(r9, lookupType, r11, r12, r13);
    L38:
        r14.A03(32);
        r14.A03(32);
        int r5 = r14.A02(4) + 1;
        r14.A03(1);
        if (r12 != 1) goto L46;
        if (r9 == 0) goto L45;
        long r0 = A01(lookupType, r9);
    L42:
        int entries5 = (int) (((long) r5) * r0);
        r14.A03(entries5);
        goto L44
    L45:
        r0 = 0;
        goto L42
    L46:
        r0 = ((long) lookupType) * ((long) r9);
    L51:
        throw new C31699v(A05(228, 42, 126) + r12);
    L47:
        entries4 = 2;
        if (r12 > 2) goto L51;
    L19:
        int i = r14.A02(5) + 1;
        int dimensions3 = A01[2].length();
        if (dimensions3 != 28) goto L22;
        String[] r6 = A01;
        r6[1] = "1cSOg3h3ybf5GdNSDQ1j15ANMpdZWzzr";
        r6[7] = "jhd3qNXlvMIll0ru3ldJW8SSybUsx7s0";
        int r7 = 0;
    L24:
        int entries6 = r11.length;
        if (r7 >= entries6) goto L32;
        int entries7 = lookupType - r7;
        int j = r14.A02(A00(entries7));
        int num = 0;
    L27:
        if (num >= j) goto L31;
        int entries8 = r11.length;
        if (r7 >= entries8) goto L31;
        r11[r7] = i;
        r7 = r7 + 1;
        num = num + 1;
    L31:
        i = i + 1;
        goto L24
    L53:
        throw new C31699v(A05(38, 55, 48) + r14.A01());
    }

    public static C3241Cs A03(C3361Hz r11) throws C31699v {
        A0A(3, r11, false);
        int length = (int) r11.A0K();
        String r8 = r11.A0S(length);
        int length2 = r8.length();
        int r1 = (7 + 4) + length2;
        long r4 = r11.A0K();
        int length3 = (int) r4;
        String[] r7 = new String[length3];
        int r10 = r1 + 4;
        int r9 = 0;
    L3:
        long r2 = r9;
        String vendor = A01[3];
        if (vendor.charAt(18) != 'i') goto L6;
        A01[5] = "ziwCMa4";
        if (r2 >= r4) goto L10;
        int len = (int) r11.A0K();
        r7[r9] = r11.A0S(len);
        int length4 = r7[r9].length();
        r10 = (r10 + 4) + length4;
        r9 = r9 + 1;
        goto L3
    L10:
        int length5 = r11.A0E();
        if ((length5 & 1) != 0) goto L13;
        String vendor2 = A05(198, 30, 84);
        throw new C31699v(vendor2);
    L13:
        return new C3241Cs(r8, r7, r10 + 1);
    L6:
        throw new RuntimeException();
    }

    public static void A07(int r10, C3238Cp r11) throws C31699v {
        int r8 = r11.A02(6) + 1;
        int r6 = 0;
    L3:
        if (r6 >= r8) goto L32;
        int r4 = r11.A02(16);
        switch(r4) {
            case 0: goto L9;
            default: goto L6;
        };
    L6:
        Log.e(A05(0, 10, 32), A05(270, 41, 7) + r4);
    L7:
        r6 = r6 + 1;
        goto L3
    L9:
        if (r11.A04() == false) goto L16;
        int j = r11.A02(4) + 1;
    L12:
        if (r11.A04() == false) goto L17;
        int i = r11.A02(8);
        int i2 = i + 1;
        int r1 = 0;
    L14:
        if (r1 >= i2) goto L17;
        int mappingsCount = r10 - 1;
        r11.A03(A00(mappingsCount));
        int mappingsCount2 = r10 - 1;
        r11.A03(A00(mappingsCount2));
        r1 = r1 + 1;
    L17:
        int mappingsCount3 = r11.A02(2);
        if (mappingsCount3 != 0) goto L31;
        if (j <= 1) goto L25;
        int r3 = 0;
    L21:
        if (r3 >= r10) goto L25;
        r11.A03(4);
        String[] r2 = A01;
        String r5 = r2[6];
        String r7 = r2[0];
        int r9 = r5.charAt(31);
        int mappingsCount4 = r7.charAt(31);
        if (r9 == mappingsCount4) goto L29;
        String[] r12 = A01;
        r12[6] = "Wlyx46da0LhUJCMQF7d9pJYsMbXYpIdM";
        r12[0] = "HglI0wxUFDuveiNJ2qiTiY5BYhneBiG1";
        r3 = r3 + 1;
        goto L21
    L29:
        throw new RuntimeException();
    L25:
        int mappingsCount5 = 0;
    L26:
        if (mappingsCount5 >= j) goto L7;
        r11.A03(8);
        r11.A03(8);
        r11.A03(8);
        mappingsCount5 = mappingsCount5 + 1;
        goto L26
    L31:
        throw new C31699v(A05(406, 58, 29));
    L16:
        j = 1;
        goto L12
    }

    public static void A08(C3238Cp r13) throws C31699v {
        int r7 = r13.A02(6) + 1;
        int j = 0;
    L3:
        if (j >= r7) goto L35;
        int r4 = r13.A02(16);
        switch(r4) {
            case 0: goto L31;
            case 1: goto L8;
            default: goto L7;
        };
    L8:
        int j2 = r13.A02(5);
        int r2 = -1;
        int[] partitionClassList = new int[j2];
        int floorCount = 0;
    L9:
        if (floorCount >= j2) goto L14;
        partitionClassList[floorCount] = r13.A02(4);
        if (partitionClassList[floorCount] <= r2) goto L13;
        r2 = partitionClassList[floorCount];
    L13:
        floorCount = floorCount + 1;
        goto L9
    L14:
        int[] r5 = new int[r2 + 1];
        int partitions = 0;
    L16:
        if (partitions >= r5.length) goto L25;
        r5[partitions] = r13.A02(3) + 1;
        int r3 = r13.A02(2);
        if (r3 <= 0) goto L20;
        r13.A03(8);
    L20:
        int floorCount2 = 0;
    L22:
        if (floorCount2 >= (1 << r3)) goto L24;
        r13.A03(8);
        floorCount2 = floorCount2 + 1;
        goto L22
    L24:
        partitions = partitions + 1;
        goto L16
    L25:
        r13.A03(2);
        int partitions2 = r13.A02(4);
        int i = 0;
        int r6 = 0;
        int floorCount3 = 0;
    L26:
        if (r6 >= j2) goto L34;
        i = i + r5[partitionClassList[r6]];
    L28:
        if (floorCount3 >= i) goto L30;
        r13.A03(partitions2);
        floorCount3 = floorCount3 + 1;
        goto L28
    L30:
        r6 = r6 + 1;
    L34:
        j = j + 1;
        goto L3
    L31:
        r13.A03(8);
        r13.A03(16);
        r13.A03(16);
        r13.A03(6);
        r13.A03(8);
        int floorCount4 = r13.A02(4);
        int floorCount5 = floorCount4 + 1;
        int r0 = 0;
    L32:
        if (r0 >= floorCount5) goto L34;
        r13.A03(8);
        r0 = r0 + 1;
        goto L32
    L7:
        throw new C31699v(A05(114, 41, 34) + r4);
    }

    public static void A09(C3238Cp r11) throws C31699v {
        int r8 = r11.A02(6) + 1;
        int r7 = 0;
    L3:
        if (r7 >= r8) goto L24;
        int residueCount = r11.A02(16);
        if (residueCount > 2) goto L23;
        r11.A03(24);
        r11.A03(24);
        r11.A03(24);
        int r6 = r11.A02(6) + 1;
        r11.A03(8);
        int[] r4 = new int[r6];
        int i = 0;
    L7:
        if (i >= r6) goto L12;
        int r2 = 0;
        int residueCount2 = r11.A02(3);
        if (r11.A04() == false) goto L11;
        r2 = r11.A02(5);
    L11:
        r4[i] = (r2 * 8) + residueCount2;
        i = i + 1;
        goto L7
    L12:
        int i2 = 0;
    L13:
        if (i2 >= r6) goto L21;
        int r3 = 0;
    L15:
        if (r3 >= 8) goto L20;
        int residueCount3 = r4[i2];
        if ((residueCount3 & (1 << r3)) == 0) goto L19;
        r11.A03(8);
    L19:
        r3 = r3 + 1;
        goto L15
    L20:
        i2 = i2 + 1;
        goto L13
    L21:
        r7 = r7 + 1;
        goto L3
    L23:
        throw new C31699v(A05(363, 43, 2));
    }

    public static boolean A0A(int r4, C3361Hz r5, boolean r6) throws C31699v {
        if (r5.A04() >= 7) goto L9;
        if (r6 == false) goto L7;
        return false;
    L7:
        throw new C31699v(A05(464, 18, 36) + r5.A04());
    L9:
        if (r5.A0E() == r4) goto L15;
        if (r6 == false) goto L13;
        return false;
    L13:
        throw new C31699v(A05(93, 21, 41) + Integer.toHexString(r4));
    L15:
        if (r5.A0E() == 118) goto L17;
    L26:
        if (r6 == false) goto L29;
        return false;
    L29:
        throw new C31699v(A05(10, 28, 123));
    L17:
        if (r5.A0E() != 111) goto L26;
        if (r5.A0E() != 114) goto L26;
        if (r5.A0E() != 98) goto L26;
        if (r5.A0E() != 105) goto L26;
        if (r5.A0E() != 115) goto L26;
        return true;
    }

    public static Ct[] A0B(C3238Cp r8) {
        int r7 = r8.A02(6) + 1;
        Ct[] r6 = new Ct[r7];
        int windowType = 0;
    L3:
        if (windowType >= r7) goto L5;
        boolean r4 = r8.A04();
        int r3 = r8.A02(16);
        int i = r8.A02(16);
        r6[windowType] = new Ct(r4, r3, i, r8.A02(8));
        windowType = windowType + 1;
        goto L3
    L5:
        return r6;
    }

    public static Ct[] A0C(C3361Hz r4, int r5) throws C31699v {
        A0A(5, r4, false);
        int r1 = r4.A0E() + 1;
        C3238Cp r3 = new C3238Cp(r4.A00);
        int numberOfBooks = r4.A06();
        r3.A03(numberOfBooks * 8);
        int numberOfBooks2 = 0;
    L3:
        if (numberOfBooks2 >= r1) goto L5;
        A02(r3);
        numberOfBooks2 = numberOfBooks2 + 1;
        goto L3
    L5:
        int numberOfBooks3 = r3.A02(6);
        int timeCount = numberOfBooks3 + 1;
        int r2 = 0;
    L6:
        if (r2 >= timeCount) goto L12;
        int numberOfBooks4 = r3.A02(16);
        if (numberOfBooks4 != 0) goto L11;
        r2 = r2 + 1;
        goto L6
    L11:
        throw new C31699v(A05(311, 52, 47));
    L12:
        A08(r3);
        A09(r3);
        A07(r5, r3);
        Ct[] r6 = A0B(r3);
        if (r3.A04() == false) goto L16;
        return r6;
    L16:
        throw new C31699v(A05(155, 43, 85));
    }
}
