package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3226Cc {
    public static byte[] A00;
    public static String[] A01;
    public static final int[] A02 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        if (r2[0].length() != r2[5].length()) goto L6;
        A01[3] = "MWn";
        if (r7 >= r8) goto L15;
        r3[r7] = (byte) ((r3[r7] - r6) - 122);
        if (A01[7].length() == 12) goto L13;
        A01[7] = "KMAr4";
        r7 = r7 + 1;
        goto L3
    L13:
        throw new RuntimeException();
    L15:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-44, 8, -45, 2, 25, 77, 24, 72, -8, 44, 42, -5, 22, 74, 74, 25, -49, 3, 12, -20, 32, 43, -17, 14, 66, 78, 17, -42, -67, -54, -87, Utf8.REPLACEMENT_BYTE, 38, 72, 18, Utf8.REPLACEMENT_BYTE, 38, 72, 66, -41, -35, -40, -32, 4, 25, 6, -44, 19, -31, 35, -51, 27, 24, 41, -28, 12, 26, 7, -43, 23, 33, 29, -32, 55, 65, 61, 1, 62, 72, 68, 9, -9, 1, -3, -61, 9, 19, 15, -42, 40, 50, 46, 44, 14, 7, 7, 12, 24, 27, -33, -36, 97, 100, 40, 38, -10, -7, -91, -91};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A05(InterfaceC3219Bt r16, boolean r17) throws IOException, InterruptedException {
        long r3 = r16.A7I();
        long r1 = 4096;
        long r15 = -1;
        if (r3 != (-1)) goto L5;
    L6:
        int r12 = (int) r1;
        C3361Hz r9 = new C3361Hz(64);
        int r8 = 0;
        boolean r14 = false;
        boolean r11 = false;
    L8:
        if (r8 >= r12) goto L72;
        int r7 = 8;
        r9.A0W(8);
        r16.ADv(r9.A00, 0, 8);
        long r4 = r9.A0M();
        int r6 = r9.A08();
        if (r4 != 1) goto L61;
        r7 = 16;
        r16.ADv(r9.A00, 8, 8);
        if (A01[3].length() == 21) goto L71;
        A01[3] = "x";
        r9.A0X(16);
        r4 = r9.A0N();
    L15:
        if (r4 < r7) goto L17;
        r8 = r8 + r7;
        if (r6 == CJ.A0k) goto L22;
        if (r6 == CJ.A0j) goto L29;
        if (r6 == CJ.A0n) goto L27;
        if (((((long) r8) + r4) - ((long) r7)) >= r12) goto L32;
        int r2 = (int) (r4 - ((long) r7));
        r8 = r8 + r2;
        if (r6 == CJ.A0V) goto L36;
        if (r2 == 0) goto L59;
        r16.A3W(r2);
    L59:
        r15 = -1;
        goto L8
    L36:
        if (r2 < 8) goto L37;
        r9.A0W(r2);
        r16.ADv(r9.A00, 0, r2);
        int r5 = r2 / 4;
        int r10 = 0;
    L40:
        if (r10 >= r5) goto L54;
        if (A01[3].length() == 21) goto L49;
        String[] r13 = A01;
        r13[2] = "gohG7oAKJXd788dq";
        r13[4] = "s0tItg43zYN2kAKL8Ko7hXkhv";
        if (r10 != 1) goto L52;
    L46:
        if (A01[7].length() == 12) goto L69;
        A01[7] = "X5YHVW4uSpKOduvkf9RISQBbBxib";
        r9.A0Z(4);
    L48:
        r10 = r10 + 1;
        goto L40
    L69:
        throw new RuntimeException();
    L52:
        if (A02(r9.A08()) == false) goto L48;
        r14 = true;
        goto L54
    L49:
        if (r10 != 1) goto L52;
    L54:
        if (r14 == true) goto L59;
        return false;
    L37:
        return false;
    L32:
        boolean r0 = false;
    L73:
        if (r14 == true) goto L75;
        return r0;
    L75:
        if (r17 != r11) goto L97;
        return true;
    L97:
        return r0;
    L27:
        r0 = false;
    L28:
        r11 = true;
        goto L73
    L29:
        r0 = false;
        goto L28
    L22:
        r15 = -1;
        goto L8
    L17:
        if (A01[6].length() == 14) goto L66;
        A01[6] = "xNdZT7PF3cfE5U51qI7qEUy5Bn2I1n4";
        return false;
    L66:
        A01[6] = "uC";
        return false;
    L71:
        throw new RuntimeException();
    L61:
        if (r4 != 0) goto L15;
        long r18 = r16.A7I();
        if (r18 == r15) goto L15;
        r4 = (r18 - r16.A7i()) + ((long) 8);
        goto L15
    L72:
        r0 = false;
        goto L73
    L5:
        if (r3 > 4096) goto L6;
        r1 = r3;
        goto L6
    }

    static {
        A01 = new String[]{"bdaFL9zMZ", "I63pCoSBBbO7fDlHhIa7BrZ6Ava1cIF3", "x5nJfB3W8HSDeHix", "yyLZDQNtNFC811gZWNvs8tiPSoT", "kE4kWLsRx96QKHczqOKboI9lp", "rJUZcTDeN", "z735Hr0viTdtcy9jRTmcNapxWooAX9zU", "rl5X7GmnpjWHRCYLou0FtooQfFV"};
        A01();
        A02 = new int[]{IF.A08(A00(79, 4, 69)), IF.A08(A00(59, 4, 52)), IF.A08(A00(63, 4, 84)), IF.A08(A00(67, 4, 91)), IF.A08(A00(71, 4, 20)), IF.A08(A00(75, 4, 38)), IF.A08(A00(43, 4, 41)), IF.A08(A00(55, 4, 42)), IF.A08(A00(51, 4, 57)), IF.A08(A00(87, 4, 49)), IF.A08(A00(91, 4, 122)), IF.A08(A00(0, 4, 39)), IF.A08(A00(4, 4, 108)), IF.A08(A00(19, 4, 63)), IF.A08(A00(23, 4, 97)), IF.A08(A00(8, 4, 75)), IF.A08(A00(12, 4, LocationRequest.PRIORITY_NO_POWER)), IF.A08(A00(31, 4, 120)), IF.A08(A00(27, 4, 15)), IF.A08(A00(47, 4, 51)), IF.A08(A00(83, 4, 41)), IF.A08(A00(35, 4, 120)), IF.A08(A00(95, 4, 11)), IF.A08(A00(39, 4, 16))};
    }

    public static boolean A02(int r6) {
        if ((r6 >>> 8) != IF.A08(A00(16, 3, 34))) goto L5;
        return true;
    L5:
        int[] r4 = A02;
        int r3 = r4.length;
        int r1 = 0;
    L6:
        if (r1 >= r3) goto L11;
        if (r4[r1] == r6) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L11:
        return false;
    }

    public static boolean A03(InterfaceC3219Bt r1) throws IOException, InterruptedException {
        return A05(r1, true);
    }

    public static boolean A04(InterfaceC3219Bt r1) throws IOException, InterruptedException {
        return A05(r1, false);
    }
}
