package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GI {
    public static byte[] A02;
    public static String[] A03;
    public static final Pattern A04 = null;
    public final C3361Hz A00;
    public final StringBuilder A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 6);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A02 = new byte[]{119, -114, -93, -114, -114, -73, -55, -71, 85, -81, -127, -36, -37, -10, -17, -23, -29, -27, -67, -94, -88, -37, -34, -94, -35, -86, -87, -94, -36, -35, -128, 127, -127, -119, -123, -112, -115, -109, -116, -126, 75, -127, -115, -118, -115, -112, -72, -59, -62, -70, -97, -85, -88, -85, -82, 123, -124, -125, -119, 66, 123, 118, -126, 126, -127, -114, -90, -81, -82, -76, 109, -77, -76, -71, -84, -91, -74, -65, -66, -60, 125, -57, -75, -71, -73, -72, -60, -36, -25, -44, -33, -36, -42, -33, -48, -29, -33, -104, -49, -48, -50, -38, -35, -52, -33, -44, -38, -39, -80, -87, -97, -96, -83, -89, -92, -87, -96, -103, -124};
    }

    static {
        A03 = new String[]{"o6dtQbEX6DUU2ZPrt5fMpvPTiwhNIFVw", "", "MFXGqw4wC6wJal5", "uC7LPUo8IknDiYQWYNCx", "R0uPVJBemfZgswV0fGveV9P1kI7oDQdd", "Ua883bT78DPlxnLPMdUDySsZEoLcqfDA", "dE9C57ZljM4PWQ1xUFFc", "KkKO0GZU5SD8UwtXdKEVEJnvfx0O6Fgr"};
        A07();
        A04 = Pattern.compile(A01(11, 19, 122));
    }

    public GI() {
        this.A00 = new C3361Hz();
        this.A01 = new StringBuilder();
    }

    public static char A00(C3361Hz r0, int r1) {
        return (char) r0.A00[r1];
    }

    public static String A02(C3361Hz r4) {
        int limit = r4.A06();
        int r3 = r4.A07();
        char c = 0;
    L3:
        if (limit >= r3) goto L10;
        if (c != 0) goto L10;
        int r2 = limit + 1;
        int position = r4.A00[limit];
        int limit2 = (char) position;
        if (limit2 != 41) goto L9;
        c = 1;
    L8:
        limit = r2;
        goto L3
    L9:
        c = 0;
    L10:
        int position2 = r4.A06();
        return r4.A0S((limit - 1) - position2).trim();
    }

    public static String A03(C3361Hz r5, StringBuilder r6) {
        r6.setLength(0);
        int r2 = r5.A06();
        int r3 = r5.A07();
        boolean r4 = false;
    L3:
        if (r2 >= r3) goto L27;
        if (r4 == true) goto L27;
        int position = r5.A00[r2];
        char r1 = (char) position;
        if (r1 < 'A') goto L10;
        if (r1 > 'Z') goto L10;
    L25:
        r2 = r2 + 1;
        r6.append(r1);
    L10:
        if (r1 < 'a') goto L14;
        if (r1 <= 'z') goto L25;
    L14:
        if (r1 < '0') goto L18;
        if (r1 <= '9') goto L25;
    L18:
        if (r1 == '#') goto L25;
        if (r1 == '-') goto L25;
        if (r1 == '.') goto L25;
        if (r1 == '_') goto L25;
        r4 = true;
    L27:
        int position2 = r5.A06();
        r5.A0Z(r2 - position2);
        return r6.toString();
    }

    public static String A04(C3361Hz r4, StringBuilder r5) {
        A0A(r4);
        if (r4.A04() != 0) goto L6;
        return null;
    L6:
        String r3 = A03(r4, r5);
        String r1 = A01(0, 0, 115);
        if (r1.equals(r3) == true) goto L9;
        return r3;
    L9:
        String identifier = r1 + ((char) r4.A0E());
        return identifier;
    }

    public static String A05(C3361Hz r7, StringBuilder r8) {
        StringBuilder r6 = new StringBuilder();
        boolean r5 = false;
    L3:
        if (r5 == true) goto L15;
        int r4 = r7.A06();
        String token = A04(r7, r8);
        if (token == null) goto L6;
        if (A01(118, 1, 1).equals(token) == true) goto L12;
        if (A01(8, 1, 20).equals(token) == true) goto L12;
        r6.append(token);
    L12:
        r7.A0Y(r4);
        r5 = true;
        goto L3
    L6:
        return null;
    L15:
        return r6.toString();
    }

    public static String A06(C3361Hz r6, StringBuilder r7) {
        A0A(r6);
        if (r6.A04() >= 5) goto L5;
        return null;
    L5:
        String r3 = r6.A0S(5);
        String cueSelector = A01(3, 5, 78);
        if (cueSelector.equals(r3) == true) goto L8;
        return null;
    L8:
        int r4 = r6.A06();
        String token = A04(r6, r7);
        if (token != null) goto L11;
        return null;
    L11:
        String cueSelector2 = A01(117, 1, 24);
        if (cueSelector2.equals(token) == false) goto L15;
        r6.A0Y(r4);
        String cueSelector3 = A01(0, 0, 115);
        return cueSelector3;
    L15:
        String target = null;
        String cueSelector4 = A01(0, 1, 73);
        if (cueSelector4.equals(token) == false) goto L18;
        target = A02(r6);
    L18:
        String token2 = A04(r6, r7);
        String cueSelector5 = A01(1, 1, 95);
        if (cueSelector5.equals(token2) == false) goto L21;
        if (token2 == null) goto L21;
        return target;
    L21:
        return null;
    }

    private void A08(GM r8, String r9) {
        if (A01(0, 0, 115).equals(r9) == false) goto L5;
        return;
    L5:
        int r3 = r9.indexOf(91);
        String[] r2 = A03;
        String r1 = r2[6];
        String r0 = r2[3];
        int r4 = r1.length();
        int voiceStartIndex = r0.length();
        if (r4 != voiceStartIndex) goto L8;
        A03[2] = "CW487BEDmC1UFYo";
        if (r3 == (-1)) goto L15;
        Matcher r5 = A04.matcher(r9.substring(r3));
        if (r5.matches() == false) goto L14;
        r8.A0K(r5.group(1));
    L14:
        r9 = r9.substring(0, r3);
    L15:
        String[] classDivision = IF.A0l(r9, A01(9, 2, 77));
        String r6 = classDivision[0];
        int r7 = r6.indexOf(35);
        if (r7 == (-1)) goto L22;
        r8.A0J(r6.substring(0, r7));
        r8.A0I(r6.substring(r7 + 1));
    L19:
        if (classDivision.length <= 1) goto L23;
        r8.A0L((String[]) Arrays.copyOfRange(classDivision, 1, classDivision.length));
        return;
    L23:
        return;
    L22:
        r8.A0J(r6);
        goto L19
    L8:
        throw new RuntimeException();
    }

    public static void A09(C3361Hz r1) {
    L2:
        String line = r1.A0P();
        if (TextUtils.isEmpty(line) == false) goto L2;
    }

    public static void A0A(C3361Hz r2) {
        boolean skipping = true;
    L4:
        if (r2.A04() <= 0) goto L12;
        if (skipping == false) goto L21;
        boolean skipping2 = A0D(r2);
        if (skipping2 == true) goto L10;
        boolean skipping3 = A0C(r2);
        if (skipping3 == true) goto L10;
        skipping = false;
    L10:
        skipping = true;
        goto L4
    L21:
        return;
    }

    public static void A0B(C3361Hz r8, GM r9, StringBuilder r10) {
        A0A(r8);
        String r4 = A03(r8, r10);
        String r5 = A01(0, 0, 115);
        if (r5.equals(r4) == false) goto L5;
        return;
    L5:
        String r1 = A01(2, 1, 99);
        String property = A04(r8, r10);
        if (r1.equals(property) == true) goto L8;
        return;
    L8:
        A0A(r8);
        String token = A05(r8, r10);
        if (token != null) goto L11;
        return;
    L11:
        if (r5.equals(token) == true) goto L55;
        int r2 = r8.A06();
        String r6 = A04(r8, r10);
        String[] r7 = A03;
        String r3 = r7[4];
        String r11 = r7[7];
        int position = r3.charAt(25);
        if (position == r11.charAt(25)) goto L37;
        A03[2] = "4K4C1V7x7MHXc7r";
        String property2 = A01(8, 1, 20);
        if (property2.equals(r6) == false) goto L24;
    L17:
        String property3 = A01(50, 5, 54);
        if (property3.equals(r4) == false) goto L21;
        r9.A0C(AbstractC3341Hf.A02(token));
        return;
    L21:
        String property4 = A01(30, 16, 24);
        if (property4.equals(r4) == false) goto L32;
        r9.A0B(AbstractC3341Hf.A02(token));
        return;
    L32:
        String property5 = A01(93, 15, 101);
        if (property5.equals(r4) == false) goto L41;
        String[] r12 = A03;
        String r13 = r12[6];
        String property6 = r12[3];
        int position2 = r13.length();
        if (position2 != property6.length()) goto L37;
        String[] r14 = A03;
        r14[6] = "4EBATBo3G3iJZ8CvpiMB";
        r14[3] = "oi6BgvCdqkOJFnhZ1QlM";
        String property7 = A01(108, 9, 53);
        if (property7.equals(token) == false) goto L57;
        r9.A0G(true);
        return;
    L57:
        return;
    L41:
        String property8 = A01(55, 11, 15);
        if (property8.equals(r4) == false) goto L44;
        r9.A0D(token);
        return;
    L44:
        String property9 = A01(76, 11, 74);
        if (property9.equals(r4) == false) goto L49;
        String property10 = A01(46, 4, 80);
        if (property10.equals(token) == false) goto L60;
        r9.A0E(true);
        return;
    L60:
        return;
    L49:
        String property11 = A01(66, 10, 58);
        if (property11.equals(r4) == false) goto L62;
        String property12 = A01(87, 6, 109);
        if (property12.equals(token) == false) goto L63;
        r9.A0F(true);
        return;
    L63:
        return;
    L62:
        return;
    L24:
        String property13 = A03[2];
        int position3 = property13.length();
        if (position3 == 15) goto L29;
        String property14 = A01(118, 1, 1);
        if (property14.equals(r6) == false) goto L54;
    L28:
        r8.A0Y(r2);
        goto L17
    L54:
        return;
    L29:
        A03[2] = "7FFtYIqbw4CKtyv";
        String property15 = A01(118, 1, 1);
        if (property15.equals(r6) == true) goto L28;
        return;
    L37:
        throw new RuntimeException();
    }

    public static boolean A0C(C3361Hz r7) {
        int position = r7.A06();
        int limit = r7.A07();
        byte[] r6 = r7.A00;
        if ((position + 2) > limit) goto L18;
        int r2 = position + 1;
        if (r6[position] != 47) goto L27;
        int r4 = r2 + 1;
        if (r6[r2] == 42) goto L9;
        return false;
    L9:
        if ((r4 + 1) >= limit) goto L16;
        int r3 = r4 + 1;
        char skippedChar = (char) r6[r4];
        if (skippedChar != '*') goto L15;
        char skippedChar2 = r6[r3];
        if (skippedChar2 != '/') goto L15;
        limit = r3 + 1;
        r4 = limit;
    L15:
        r4 = r3;
        goto L9
    L16:
        r7.A0Z(limit - r7.A06());
        return true;
    L27:
        return false;
    L18:
        return false;
    }

    public static boolean A0D(C3361Hz r1) {
        switch(A00(r1, r1.A06())) {
            case 9: goto L6;
            case 10: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 32: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        r1.A0Z(1);
        return true;
    }

    public final GM A0E(C3361Hz r11) {
        this.A01.setLength(0);
        int r3 = r11.A06();
        A09(r11);
        C3361Hz r2 = this.A00;
        byte[] r1 = r11.A00;
        int initialInputPosition = r11.A06();
        r2.A0b(r1, initialInputPosition);
        this.A00.A0Y(r3);
        String r5 = A06(this.A00, this.A01);
        if (r5 == null) goto L6;
        String r4 = A04(this.A00, this.A01);
        if (A01(117, 1, 24).equals(r4) == false) goto L6;
        GM style = new GM();
        A08(style, r5);
        String r6 = null;
        boolean r7 = false;
    L9:
        if (A03[2].length() != 15) goto L11;
        String[] r8 = A03;
        r8[0] = "u1M5SbGaD18kT3mlqswMZWeIcd6Kf1Bl";
        r8[5] = "tCvfJbvExhfaq7uM8GkpPqKnHxthSgb1";
        String r0 = A01(118, 1, 1);
        if (r7 == true) goto L23;
        int r9 = this.A00.A06();
        r6 = A04(this.A00, this.A01);
        if (r6 != null) goto L17;
    L18:
        r7 = true;
    L19:
        if (r7 == true) goto L9;
        this.A00.A0Y(r9);
        A0B(this.A00, style, this.A01);
        goto L9
    L17:
        if (r0.equals(r6) == true) goto L18;
        r7 = false;
        goto L19
    L23:
        if (r0.equals(r6) == true) goto L25;
        return null;
    L25:
        return style;
    L11:
        throw new RuntimeException();
    L6:
        return null;
    }
}
