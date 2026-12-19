package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC29731s {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        if (r2[6].charAt(12) != r2[5].charAt(12)) goto L6;
        A01[2] = "wyIfRhN1EoOdsBbK5VRzuRP5Lc7uqmgb";
        if (r7 >= r8) goto L13;
        byte r9 = (byte) ((r3[r7] - r6) - 100);
        if (A01[0].length() == 15) goto L6;
        String[] r10 = A01;
        r10[3] = "fUzr4JaNgjTtoWHz8k6HkVts9HpSP1Qi";
        r10[1] = "zuQx1GaumRIGoFj6MrcQJkCLkICnzrhi";
        r3[r7] = r9;
        r7 = r7 + 1;
        goto L3
    L13:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{-88, -30, -18, -25, -26};
    }

    static {
        A01 = new String[]{"kdNZsDbIr2FjUgQ6", "G4tbE8YXKkBHtbRzjHgF1iVs8BhQX3ki", "rgsd1nh14jUfY0oEDkCzVbJlkUwrdBXO", "6d8i19T6TQ9xRiUYh6SOmARBfT83lkdi", "2FsjHYpAfMpiihTdUse", "xtyrzkpFCSmXtl0pVvZtRxgukiiALNOU", "PnjWz3Ubzat8tEiN6RTB47L4MZQANY1H", "IONaBzwOxfylvpW8Ch"};
        A01();
    }

    public static void A02(C3780Yn r11, AbstractC3883b5 r12, boolean r13, InterfaceC29711q r14) {
        if (C3369Ih.A1k(r11) == false) goto L6;
        r14.ACa();
        return;
    L6:
        C30856c r9 = new C30856c(r11);
        C29571c r10 = r12.A0x().A0D().A06();
        r9.A0d(new JA(r12.A12(), r11.A09()));
        if (r10 != null) goto L11;
        r14.ACZ(AdError.CACHE_ERROR);
        return;
    L11:
        if (r10.A0J() == false) goto L18;
        r14.ACa();
        if (A01[2].charAt(7) != '1') goto L15;
        A01[0] = "84TqyqDRqUmJCVM8";
        return;
    L15:
        throw new RuntimeException();
    L18:
        C6Y r3 = new C6Y(r10.A0E(), r12.A0S(), r12.A0P());
        r3.A04 = true;
        if (C3369Ih.A1Z(r11) == false) goto L22;
        r3.A03 = A00(0, 5, 22);
    L22:
        switch(C29701p.A00[r10.A09().ordinal()]) {
            case 1: goto L25;
            case 2: goto L25;
            default: goto L23;
        };
    L23:
        r9.A0b(new C30836a(r12.A10().A01(), -1, -1, r12.A0S(), r12.A0P()));
        r9.A0b(new C30836a(r10.A0D(), -1, -1, r12.A0S(), r12.A0P()));
        r9.A0W(new C3870as(r11, r14, r9, r10, r13), new C6V(r12.A0S(), r12.A0P()));
        return;
    L25:
        r9.A0X(r3);
        goto L23
    }
}
