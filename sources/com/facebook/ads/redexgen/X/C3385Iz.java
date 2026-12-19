package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3385Iz {
    public static byte[] A07;
    public static String[] A08;
    public final double A00;
    public final double A01;
    public final J4 A02;
    public final J5 A03;
    public final String A04;
    public final String A05;
    public final Map<String, String> A06;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A08;
        String r1 = r2[4];
        String r0 = r2[0];
        if (r1.length() != r0.length()) goto L6;
        String[] r9 = A08;
        r9[7] = "vmrJ4a9vgt2Kh5jnKLFXcgPaai5qbtv5";
        r9[3] = "Xi4zcaKQ0kTUusAVwfois8CGtwAhjWs7";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 63);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Map<String, String> A01(Map<String, String> r4) {
        HashMap r3 = new HashMap();
        Iterator<Map.Entry<String, String>> r2 = r4.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Map.Entry<String, String> r0 = r2.next();
        String r1 = r0.getKey();
        String r5 = r0.getValue();
        if (r5 == null) goto L4;
        r3.put(r1, r5);
        goto L4
    L8:
        return r3;
    }

    public static void A02() {
        A07 = new byte[]{97, 110, 97, 108, 111, 103, 109, 112, 107, 101, 107, 108, 99, 110, 93, 97, 110, 107, 103, 108, 118, 93, 118, 109, 105, 103, 108, 110, 117, 114, 104, 113, 121, 66, 116, 115, 126, 113, 104, 121, 120, 66, 116, 115, 66, 123, 104, 115, 115, 120, 113};
    }

    static {
        A08 = new String[]{"LYvtYpjh3A8vQy5q2R4RxEae0rP", "jA7v2s", "LzEc2Zjd8NVDeWOm9tYj7O2gb", "Qr4hCar3IUJK7IjuLaxeJKR14jvwbtqN", "uluEIDHou1vA3RshZYJ1CVooXlj", "7Mv6zZGpvnHTc", "8W43Le7bwqTNh", "1W0jBamhj3r3Yg4zpKy5fnBuSdv5NYDW"};
        A02();
    }

    public C3385Iz(C31087f r6, String r7, double r8, String r10, Map<String, String> r11, J4 r12, J5 r13, boolean r14) {
        this.A05 = r7;
        this.A01 = System.currentTimeMillis() / 1000.0d;
        this.A00 = r8;
        this.A04 = r10;
        this.A02 = r12;
        this.A03 = r13;
        HashMap r4 = new HashMap();
        if (r11 != null) goto L5;
    L7:
        if (r14 == false) goto L9;
        r4.put(A00(27, 24, 34), String.valueOf(r14));
    L9:
        String r3 = JC.A01(r7);
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r14 == false) goto L13;
    L14:
        r4.put(A00(6, 21, 61), r3);
        goto L16
    L13:
        if (r13 == J5.A0C) goto L14;
    L16:
        if (A0B() == false) goto L18;
        Map<String, String> extraData = r6.A03().A61();
        r4.put(A00(0, 6, 63), LJ.A01(extraData));
    L18:
        Map<String, String> extraData2 = A01(r4);
        this.A06 = extraData2;
        return;
    L5:
        if (r11.isEmpty() == true) goto L7;
        r4.putAll(r11);
        goto L7
    }

    public final double A03() {
        return this.A00;
    }

    public final double A04() {
        return this.A01;
    }

    public final J4 A05() {
        return this.A02;
    }

    public final J5 A06() {
        return this.A03;
    }

    public final String A07() {
        return this.A04;
    }

    public final String A08() {
        return this.A05;
    }

    public final Map<String, String> A09() {
        return this.A06;
    }

    public final boolean A0A() {
        return !TextUtils.isEmpty(this.A05);
    }

    public final boolean A0B() {
        if (this.A02 != J4.A05) goto L6;
        return true;
    L6:
        return false;
    }
}
