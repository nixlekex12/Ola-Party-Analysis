package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GP {
    public static byte[] A04;
    public static String[] A05;
    public static final String[] A06 = null;
    public final int A00;
    public final String A01;
    public final String A02;
    public final String[] A03;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 39);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A04 = new byte[]{-102, -51, -97};
    }

    static {
        A05 = new String[]{"tfY6MbCXKCMIEBFaz5DTNSwQjeQlsdhW", "1UTUottnLG4Bc2erVSXZ5CquC0lsHmD9", "WRMBQ6uqQ67Iv9A4m1bVrpx6x8KF8zD0", "GdVDnzSaJp111GE95ChA", "h9KCnpbAgc3gR8", "h9vqZVyAxwthOkAWolCZS7P8JeHRRya", "xZHasxsAmMNy85vBb9toR", "aWQTkv"};
        A03();
        A06 = new String[0];
    }

    public GP(String r1, int r2, String r3, String[] r4) {
        this.A00 = r2;
        this.A01 = r1;
        this.A02 = r3;
        this.A03 = r4;
    }

    public static GP A00() {
        String r1 = A02(0, 0, 73);
        return new GP(r1, 0, r1, new String[0]);
    }

    public static GP A01(String r5, int r6) {
        String r3 = r5.trim();
        if (r3.isEmpty() == false) goto L11;
        if (A05[5].length() != 31) goto L7;
        String[] r2 = A05;
        r2[4] = "p9dgK4HsNp7ZHS";
        r2[3] = "rCFBFYq0pHxXM20TKPTK";
        return null;
    L7:
        throw new RuntimeException();
    L11:
        if (A05[1].charAt(25) != '0') goto L13;
        String[] r4 = A05;
        r4[4] = "ihPGMeIk0rsbhx";
        r4[3] = "BIjif2bQ9kjhGmUX3ymE";
        int r7 = r3.indexOf(A02(0, 1, 83));
        if (r7 != (-1)) goto L23;
        String r8 = A02(0, 0, 73);
    L17:
        String voice = A02(1, 2, 74);
        String[] nameAndClasses = IF.A0l(r3, voice);
        String name = nameAndClasses[0];
        int voiceStartIndex = nameAndClasses.length;
        if (voiceStartIndex <= 1) goto L22;
        int voiceStartIndex2 = nameAndClasses.length;
        String[] r1 = (String[]) Arrays.copyOfRange(nameAndClasses, 1, voiceStartIndex2);
    L21:
        return new GP(name, r6, r8, r1);
    L22:
        r1 = A06;
        goto L21
    L23:
        String voice2 = r3.substring(r7);
        r8 = voice2.trim();
        r3 = r3.substring(0, r7);
        goto L17
    L13:
        throw new RuntimeException();
    }
}
