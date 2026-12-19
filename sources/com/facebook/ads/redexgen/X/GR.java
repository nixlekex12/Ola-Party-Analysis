package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GR {
    public static byte[] A01;
    public static String[] A02;
    public static final Pattern A03 = null;
    public static final Pattern A04 = null;
    public final StringBuilder A00;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 77);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A01 = new byte[]{39, 124, 71, 101, 17, 30, 102, 114, 100, 119, 101, 17, 30, 102, 100, 100, 94, 66, 56, 31, 7, 16, 29, 24, 21, 81, 16, 29, 24, 22, 31, 28, 20, 31, 5, 81, 7, 16, 29, 4, 20, 75, 81, 25, 62, 38, 49, 60, 57, 52, 112, 49, 62, 51, 56, Utf8.REPLACEMENT_BYTE, 34, 112, 38, 49, 60, 37, 53, 106, 112, 81, 105, 107, 114, 114, 107, 108, 101, 34, 96, 99, 102, 34, 97, 119, 103, 34, 113, 103, 118, 118, 107, 108, 101, 56, 34, 105, 81, 83, 74, 74, 83, 84, 93, 26, 89, 79, 95, 26, 77, 83, 78, 82, 26, 88, 91, 94, 26, 82, 95, 91, 94, 95, 72, 0, 26, 15, 52, 49, 52, 53, 45, 52, 122, 57, 47, Utf8.REPLACEMENT_BYTE, 122, 41, Utf8.REPLACEMENT_BYTE, 46, 46, 51, 52, 61, 122, 21, 39, 32, 52, 54, 54, 1, 55, 39, 18, 35, 48, 49, 39, 48, 58, 65, 61, 79, 60, 88, 46, 90, 85, 45, 47, 90, 117, 45, 43, 43, 56, 90, 117, 45, 46, 90, 85, 45, 47, 46, 40, 44, 47, 57, 34, 106, 103, 98, 108, 101, 48, 60, 33, 109, 36, 76, 74, 65, 91, 74, 93, 24, 19, 25, 20, 7, 66, 99, 109, 100, 101, 120, 99, 100, 109, 42, 127, 100, 121, 127, 122, 122, 101, 120, 126, 111, 110, 42, 111, 100, 126, 99, 126, 115, 48, 42, 45, 44, 53, 56, 55, 62, 9, 0, 3, 17, 114, 119, 112, 123, 84, 76, 24, 28, 17, 17, 25, 16, 87, 91, 74, 73, 79, 80, 76, 86, 75, 86, 80, 81, 34, 57, 55, 56, 36, 58, 32, 51, 44, 29, 26, 15, 28, 26, 111, 74};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A0C(String r10, String r11, GO r12, List<GM> r13) {
        SpannableStringBuilder r4 = new SpannableStringBuilder();
        ArrayDeque r5 = new ArrayDeque();
        ArrayList r3 = new ArrayList();
        int r7 = 0;
    L4:
        if (r7 >= r11.length()) goto L55;
        char r2 = r11.charAt(r7);
        switch(r2) {
            case 38: goto L40;
            case 60: goto L11;
            default: goto L7;
        };
    L11:
        if ((r7 + 1) >= r11.length()) goto L12;
        int r9 = r7;
        boolean r8 = false;
        int r1 = 1;
        if (r11.charAt(r9 + 1) != '/') goto L30;
        boolean r6 = true;
    L16:
        r7 = A01(r11, r9 + 1);
        if (r11.charAt(r7 - 2) != '/') goto L19;
        r8 = true;
    L19:
        if (r6 == false) goto L21;
        r1 = 2;
    L21:
        int r14 = r1 + r9;
        if (r8 == false) goto L29;
        int r0 = r7 - 2;
    L24:
        String r15 = r11.substring(r14, r0);
        String r16 = A04(r15);
        if (r16 == null) goto L4;
        if (A0E(r16) == false) goto L4;
        if (r6 == true) goto L33;
        if (r8 == true) goto L4;
        r5.push(GP.A01(r15, r4.length()));
    L33:
        if (r5.isEmpty() == true) goto L4;
        GP r17 = (GP) r5.pop();
        A0B(r10, r17, r4, r13, r3);
        if (r17.A01.equals(r16) == false) goto L33;
    L29:
        r0 = r7 - 1;
        goto L24
    L30:
        r6 = false;
        goto L16
    L12:
        r7 = r7 + 1;
        goto L4
    L40:
        int r18 = r11.indexOf(59, r7 + 1);
        int r19 = r11.indexOf(32, r7 + 1);
        if (r18 != (-1)) goto L48;
        r18 = r19;
    L43:
        if (r18 != (-1)) goto L44;
        r4.append(r2);
        r7 = r7 + 1;
        goto L4
    L44:
        A07(r11.substring(r7 + 1, r18), r4);
        if (r18 != r19) goto L47;
        r4.append(A03(1, 1, 17));
    L47:
        r7 = r18 + 1;
        goto L4
    L48:
        if (r19 == (-1)) goto L43;
        r18 = Math.min(r18, r19);
        goto L43
    L7:
        r4.append(r2);
        if (A02[6].charAt(12) == 'U') goto L53;
        String[] r20 = A02;
        r20[0] = "1EgemSjEd6OX6IjZrpNfGkrOscE7SpVJ";
        r20[5] = "BPkE8PNmcvUgQGAm1QCgLjutlWPlJ3J2";
        r7 = r7 + 1;
        goto L4
    L53:
        throw new RuntimeException();
    L55:
        if (r5.isEmpty() == true) goto L57;
        A0B(r10, (GP) r5.pop(), r4, r13, r3);
        goto L55
    L57:
        A0B(r10, GP.A00(), r4, r13, r3);
        r12.A0C(r4);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final boolean A0G(C3361Hz r12, GO r13, List<GM> r14) {
        String r3 = r12.A0P();
        if (r3 != null) goto L5;
        return false;
    L5:
        Pattern r1 = A03;
        Matcher r6 = r1.matcher(r3);
        if (r6.matches() == true) goto L8;
        String r0 = r12.A0P();
        if (r0 != null) goto L12;
        return false;
    L12:
        Matcher r7 = r1.matcher(r0);
        if (r7.matches() == true) goto L15;
        return false;
    L15:
        return A0F(r3.trim(), r7, r12, r13, this.A00, r14);
    L8:
        return A0F(null, r6, r12, r13, this.A00, r14);
    }

    static {
        A02 = new String[]{"JYYG6mQudNNGYNEgDR02nAMcKzDjIK4P", "2FeNcZ4AMvklOu4dQ", "gTW6toOfk8MVsyPSs", "RutE2HgswW2Ba8ERBuDpKSxIcN55U9", "rp2dSjsGIei", "VbvhM5GUqSDZ5Gwz8nmiFAQ41xb0JLlL", "3r4p5hSJjLrlxa79edZPjpayqJig4NbN", "nYAJe"};
        A05();
        A03 = Pattern.compile(A03(161, 26, 75));
        A04 = Pattern.compile(A03(3, 12, 0));
    }

    public GR() {
        this.A00 = new StringBuilder();
    }

    public static int A00(String r7) {
        switch(r7.hashCode()) {
            case -1364013995: goto L19;
            case -1074341483: goto L17;
            case 100571: goto L12;
            case 109757538: goto L9;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L29;
            case 1: goto L28;
            case 2: goto L28;
            case 3: goto L27;
            default: goto L6;
        };
    L6:
        Log.w(A03(141, 15, 15), A03(43, 22, 29) + r7);
        return Integer.MIN_VALUE;
    L27:
        return 2;
    L28:
        return 1;
    L29:
        return 0;
    L19:
        boolean r3 = r7.equals(A03(197, 6, 98));
        if (A02[7].length() == 5) goto L24;
        A02[4] = "DMfdGkOFUxynodxW9z1tlml8oHZW88";
        if (r3 == false) goto L4;
    L23:
        r0 = 1;
        goto L5
    L24:
        String[] r2 = A02;
        r2[2] = "ZWUMzT4FbwhCC9zvg";
        r2[1] = "lQdDUKdfIZs4MkB9q";
        if (r3 == false) goto L4;
    L9:
        if (r7.equals(A03(281, 5, 35)) == false) goto L4;
        r0 = 0;
        goto L5
    L12:
        if (A02[6].charAt(12) == 'U') goto L31;
        A02[4] = "1rUDZc1zpmKXAlK5wqzuXN7L1n8yuk";
        if (r7.equals(A03(203, 3, 48)) == false) goto L4;
        r0 = 3;
        goto L5
    L31:
        throw new RuntimeException();
    L17:
        if (r7.equals(A03(254, 6, 56)) == false) goto L4;
        r0 = 2;
        goto L5
    }

    public static int A01(String r2, int r3) {
        int r1 = r2.indexOf(62, r3);
        if (r1 != (-1)) goto L6;
        int index = r2.length();
        return index;
    L6:
        int index2 = r1 + 1;
        return index2;
    }

    public static Layout.Alignment A02(String r4) {
        switch(r4.hashCode()) {
            case -1364013995: goto L24;
            case -1074341483: goto L21;
            case 100571: goto L18;
            case 3317767: goto L15;
            case 108511772: goto L12;
            case 109757538: goto L9;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L31;
            case 1: goto L31;
            case 2: goto L29;
            case 3: goto L29;
            case 4: goto L27;
            case 5: goto L27;
            default: goto L6;
        };
    L6:
        Log.w(A03(141, 15, 15), A03(18, 25, 60) + r4);
        return null;
    L27:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L29:
        return Layout.Alignment.ALIGN_CENTER;
    L31:
        return Layout.Alignment.ALIGN_NORMAL;
    L9:
        if (r4.equals(A03(281, 5, 35)) == false) goto L4;
        r0 = 0;
        goto L5
    L12:
        if (r4.equals(A03(272, 5, 29)) == false) goto L4;
        r0 = 5;
        goto L5
    L15:
        if (r4.equals(A03(244, 4, 40)) == false) goto L4;
        r0 = 1;
        goto L5
    L18:
        if (r4.equals(A03(203, 3, 48)) == false) goto L4;
        r0 = 4;
        goto L5
    L21:
        if (r4.equals(A03(254, 6, 56)) == false) goto L4;
        r0 = 3;
        goto L5
    L24:
        if (r4.equals(A03(197, 6, 98)) == false) goto L4;
        r0 = 2;
        goto L5
    }

    public static String A04(String r3) {
        String r4 = r3.trim();
        if (r4.isEmpty() == false) goto L11;
        if (A02[4].length() == 19) goto L9;
        A02[3] = "n2qP40ip31gyFkT4bwxWbWgEBn8x5R";
        return null;
    L9:
        throw new RuntimeException();
    L11:
        return IF.A0m(r4, A03(156, 5, 44))[0];
    }

    public static void A06(SpannableStringBuilder r5, GM r6, int r7, int r8) {
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.A08() == (-1)) goto L8;
        r5.setSpan(new StyleSpan(r6.A08()), r7, r8, 33);
    L8:
        if (r6.A0O() == false) goto L11;
        r5.setSpan(new StrikethroughSpan(), r7, r8, 33);
    L11:
        if (r6.A0P() == false) goto L14;
        r5.setSpan(new UnderlineSpan(), r7, r8, 33);
    L14:
        if (r6.A0N() == false) goto L17;
        r5.setSpan(new ForegroundColorSpan(r6.A06()), r7, r8, 33);
    L17:
        if (r6.A0M() == false) goto L19;
        r5.setSpan(new BackgroundColorSpan(r6.A05()), r7, r8, 33);
    L19:
        String r4 = r6.A0H();
        if (A02[6].charAt(12) == 'U') goto L34;
        A02[6] = "tzfwj6Yb5L7snAfsv0bj9UNvpNFUfxvv";
        if (r4 == null) goto L25;
        r5.setSpan(new TypefaceSpan(r6.A0H()), r7, r8, 33);
    L25:
        if (r6.A0A() == null) goto L28;
        r5.setSpan(new AlignmentSpan.Standard(r6.A0A()), r7, r8, 33);
    L28:
        switch(r6.A07()) {
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            default: goto L29;
        };
    L29:
        return;
    L30:
        r5.setSpan(new RelativeSizeSpan(r6.A04() / 100.0f), r7, r8, 33);
        return;
    L31:
        r5.setSpan(new RelativeSizeSpan(r6.A04()), r7, r8, 33);
        return;
    L32:
        r5.setSpan(new AbsoluteSizeSpan((int) r6.A04(), true), r7, r8, 33);
        return;
    L34:
        throw new RuntimeException();
    }

    public static void A07(String r4, SpannableStringBuilder r5) {
        switch(r4.hashCode()) {
            case 3309: goto L26;
            case 3464: goto L23;
            case 96708: goto L20;
            case 3374865: goto L17;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L9;
            default: goto L6;
        };
    L6:
        Log.w(A03(141, 15, 15), A03(209, 31, 71) + r4 + A03(16, 2, 40));
        return;
    L13:
        r5.append(' ');
        return;
    L14:
        r5.append('>');
        return;
    L15:
        r5.append('<');
        return;
    L9:
        if (A02[7].length() != 5) goto L11;
        A02[7] = "j55CB";
        r5.append('&');
        return;
    L11:
        throw new RuntimeException();
    L17:
        if (r4.equals(A03(260, 4, 116)) == false) goto L4;
        r0 = 2;
        goto L5
    L20:
        if (r4.equals(A03(192, 3, 28)) == false) goto L4;
        r0 = 3;
        goto L5
    L23:
        if (r4.equals(A03(252, 2, 117)) == false) goto L4;
        r0 = 0;
        goto L5
    L26:
        if (r4.equals(A03(206, 2, 62)) == false) goto L4;
        r0 = 1;
        goto L5
    }

    public static void A08(String r7, GO r8) {
        String value = A03(141, 15, 15);
        Matcher r4 = A04.matcher(r7);
    L3:
        boolean r5 = r4.find();
        if (A02[7].length() != 5) goto L6;
        A02[7] = "ISZNO";
        if (r5 == false) goto L24;
        String r9 = r4.group(1);
        String r6 = r4.group(2);
        if (A03(248, 4, 83).equals(r9) == true) goto L12;
        if (A03(187, 5, 70).equals(r9) == true) goto L15;
        if (A03(264, 8, 114).equals(r9) == true) goto L18;
        if (A03(277, 4, 4).equals(r9) == true) goto L21;
        Log.w(value, A03(121, 20, 23) + r9 + A03(15, 1, 19) + r6);     // Catch: NumberFormatException -> L23
        goto L3
    L21:
        r8.A05(GS.A00(r6));     // Catch: NumberFormatException -> L23
        goto L3
    L18:
        A0A(r6, r8);     // Catch: NumberFormatException -> L23
        goto L3
    L15:
        r8.A0B(A02(r6));     // Catch: NumberFormatException -> L23
        goto L3
    L12:
        A09(r6, r8);     // Catch: NumberFormatException -> L23
    L23:
        Log.w(value, A03(65, 26, 79) + r4.group());
        goto L3
    L24:
        return;
    L6:
        throw new RuntimeException();
    }

    public static void A09(String r4, GO r5) throws NumberFormatException {
        int r1 = r4.indexOf(44);
        if (r1 == (-1)) goto L13;
        r5.A06(A00(r4.substring(r1 + 1)));
        r4 = r4.substring(0, r1);
    L6:
        if (r4.endsWith(A03(2, 1, 47)) == false) goto L9;
        r5.A03(GS.A00(r4)).A07(0);
        return;
    L9:
        int commaIndex = Integer.parseInt(r4);
        if (commaIndex >= 0) goto L12;
        commaIndex = commaIndex - 1;
    L12:
        r5.A03(commaIndex).A07(1);
        return;
    L13:
        r5.A06(Integer.MIN_VALUE);
        goto L6
    }

    public static void A0A(String r2, GO r3) throws NumberFormatException {
        int r1 = r2.indexOf(44);
        if (r1 == (-1)) goto L7;
        int commaIndex = r1 + 1;
        int commaIndex2 = A00(r2.substring(commaIndex));
        r3.A08(commaIndex2);
        r2 = r2.substring(0, r1);
    L5:
        r3.A04(GS.A00(r2));
        return;
    L7:
        r3.A08(Integer.MIN_VALUE);
        goto L5
    }

    public static void A0B(String r9, GP r10, SpannableStringBuilder r11, List<GM> r12, List<GQ> r13) {
        int r4 = r10.A00;
        int i = r11.length();
        String r7 = r10.A01;
        int start = r7.hashCode();
        switch(start) {
            case 0: goto L28;
            case 98: goto L25;
            case 99: goto L22;
            case 105: goto L19;
            case 117: goto L16;
            case 118: goto L13;
            case 3314158: goto L10;
            default: goto L4;
        };
    L4:
        byte r8 = -1;
    L5:
        String[] r2 = A02;
        String r1 = r2[2];
        String r0 = r2[1];
        int end = r1.length();
        int start2 = r0.length();
        if (end != start2) goto L8;
        A02[4] = "fbk5bLqQNEDh8uMBzoI0ZNvOUZBwB";
        switch(r8) {
            case 0: goto L35;
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L36;
            case 4: goto L36;
            case 5: goto L36;
            case 6: goto L36;
            default: goto L32;
        };
    L32:
        return;
    L33:
        r11.setSpan(new UnderlineSpan(), r4, i, 33);
        goto L36
    L34:
        r11.setSpan(new StyleSpan(2), r4, i, 33);
        goto L36
    L35:
        r11.setSpan(new StyleSpan(1), r4, i, 33);
    L36:
        r13.clear();
        A0D(r12, r9, r10, r13);
        int styleMatchesCount = r13.size();
        int end2 = 0;
    L37:
        if (end2 >= styleMatchesCount) goto L39;
        A06(r11, r13.get(end2).A01, r4, i);
        end2 = end2 + 1;
        goto L37
    L39:
        return;
    L8:
        throw new RuntimeException();
    L10:
        if (r7.equals(A03(240, 4, 20)) == false) goto L4;
        r8 = 4;
        goto L5
    L13:
        if (r7.equals(A03(287, 1, 113)) == false) goto L4;
        r8 = 5;
        goto L5
    L16:
        if (r7.equals(A03(286, 1, 87)) == false) goto L4;
        r8 = 2;
        goto L5
    L19:
        if (r7.equals(A03(208, 1, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L4;
        r8 = 1;
        goto L5
    L22:
        if (r7.equals(A03(196, 1, 10)) == false) goto L4;
        r8 = 3;
        goto L5
    L25:
        if (r7.equals(A03(195, 1, 66)) == false) goto L4;
        r8 = 0;
        goto L5
    L28:
        if (r7.equals(A03(0, 0, 94)) == false) goto L4;
        r8 = 6;
        goto L5
    }

    public static void A0D(List<GM> r9, String r10, GP r11, List<GQ> r12) {
        int r6 = r9.size();
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L12;
        GM r4 = r9.get(r5);
        String r8 = r11.A01;
        String[] r7 = r11.A03;
        String r3 = r11.A02;
        int i = A02[3].length();
        if (i == 7) goto L11;
        String[] r2 = A02;
        r2[0] = "AMyBO4NnCnMpgJ1A04yWFmVBrU3uxkkG";
        r2[5] = "4pWDMPx0mcGHcptb8cUlFxOOK6mkNbT4";
        int styleCount = r4.A09(r10, r8, r7, r3);
        if (styleCount <= 0) goto L9;
        r12.add(new GQ(styleCount, r4));
    L9:
        r5 = r5 + 1;
        goto L3
    L11:
        throw new RuntimeException();
    L12:
        Collections.sort(r12);
    }

    public static boolean A0E(String r5) {
        switch(r5.hashCode()) {
            case 98: goto L23;
            case 99: goto L20;
            case 105: goto L17;
            case 117: goto L14;
            case 118: goto L11;
            case 3314158: goto L8;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L25;
            case 1: goto L25;
            case 2: goto L25;
            case 3: goto L25;
            case 4: goto L25;
            case 5: goto L25;
            default: goto L6;
        };
    L6:
        return false;
    L25:
        return true;
    L8:
        if (r5.equals(A03(240, 4, 20)) == false) goto L4;
        r0 = 3;
        goto L5
    L11:
        if (r5.equals(A03(287, 1, 113)) == false) goto L4;
        r0 = 5;
        goto L5
    L14:
        if (r5.equals(A03(286, 1, 87)) == false) goto L4;
        r0 = 4;
        goto L5
    L17:
        if (r5.equals(A03(208, 1, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)) == false) goto L4;
        r0 = 2;
        goto L5
    L20:
        if (r5.equals(A03(196, 1, 10)) == false) goto L4;
        r0 = 1;
        goto L5
    L23:
        if (r5.equals(A03(195, 1, 66)) == false) goto L4;
        r0 = 0;
        goto L5
    }

    public static boolean A0F(String r5, Matcher r6, C3361Hz r7, GO r8, StringBuilder r9, List<GM> r10) {
        r8.A0A(GS.A01(r6.group(1))).A09(GS.A01(r6.group(2)));     // Catch: NumberFormatException -> L13
        A08(r6.group(3), r8);
        r9.setLength(0);
    L5:
        String r4 = r7.A0P();
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (r9.length() <= 0) goto L10;
        r9.append(A03(0, 1, 96));
    L10:
        r9.append(r4.trim());
        goto L5
    L11:
        A0C(r5, r9.toString(), r8, r10);
        return true;
    L13:
        Log.w(A03(141, 15, 15), A03(91, 30, 119) + r6.group());
        return false;
    }
}
