package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoAutoplayBehavior;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum JU extends Enum<JU> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ JU[] A02 = null;
    public static final JU A03 = null;
    public static final JU A04 = null;
    public static final JU A05 = null;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{-57, -56, -55, -60, -40, -49, -41, -11, -20, -20, 22, 21};
    }

    static {
        A01 = new String[]{"Gjwy6cOcQ9K2s9TECvKSb1UBI6p92tWs", "MkJKTqDYMAzsSL3ogCclj8aQMOEn3Zaf", "eTpSOjZOB", "ux", "6lFNHDDwy35cZQ5ctUwn46ZPa5FkYtAF", "2ZxEJa2ax0wS4G", "Utm", "f4eG1TG9uZ10lRPR3hza"};
        A02();
        JU r5 = new JU(A01(0, 7, 15), 0);
        A03 = r5;
        JU r3 = new JU(A01(10, 2, 83), 1);
        A05 = r3;
        JU r1 = new JU(A01(7, 3, 50), 2);
        A04 = r1;
        A02 = new JU[]{r5, r3, r1};
    }

    public JU(String r1, int r2) {
        super(r1, r2);
    }

    public static VideoAutoplayBehavior A00(JU r3) {
        if (r3 != null) goto L6;
        return VideoAutoplayBehavior.DEFAULT;
    L6:
        switch(JT.A00[r3.ordinal()]) {
            case 1: goto L22;
            case 2: goto L15;
            case 3: goto L14;
            default: goto L7;
        };
    L7:
        VideoAutoplayBehavior r4 = VideoAutoplayBehavior.DEFAULT;
        if (A01[1].charAt(9) == 'M') goto L12;
        A01[5] = "KWBYg9gUO";
        return r4;
    L12:
        throw new RuntimeException();
    L15:
        VideoAutoplayBehavior r5 = VideoAutoplayBehavior.ON;
        String[] r2 = A01;
        String r1 = r2[0];
        String r6 = r2[4];
        if (r1.charAt(5) == r6.charAt(5)) goto L19;
        String[] r7 = A01;
        r7[0] = "jNXTJSXFaHaCK7i5lqJo4GmnkgAhCocQ";
        r7[4] = "apiAoBnIaWOp8nG5E1dZaMbzfZqR1u59";
        return r5;
    L19:
        A01[2] = "D4DDJWMfk";
        return r5;
    L14:
        return VideoAutoplayBehavior.OFF;
    L22:
        return VideoAutoplayBehavior.DEFAULT;
    }

    public static JU valueOf(String r1) {
        return (JU) Enum.valueOf(JU.class, r1);
    }

    public static JU[] values() {
        JU[] r3 = A02;
        if (A01[1].charAt(9) == 'M') goto L7;
        String[] r2 = A01;
        r2[6] = "qrA";
        r2[3] = "mB";
        return (JU[]) r3.clone();
    L7:
        throw new RuntimeException();
    }
}
