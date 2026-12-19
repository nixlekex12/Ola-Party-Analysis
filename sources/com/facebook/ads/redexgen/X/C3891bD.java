package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3891bD implements InterfaceC29400k {
    public static byte[] A08;
    public static String[] A09;
    public final EnumC29390j A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final Collection<String> A06;
    public final Map<String, String> A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C3891bD A00(EQ r13, JSONObject r14) {
        String r6 = r14.optString(A01(33, 6, 95));
        String r7 = r14.optString(A01(0, 18, 13));
        String r11 = r14.optString(A01(47, 10, 34));
        String r12 = LJ.A02(r14, A01(18, 2, 2));
        EnumC29390j r8 = AbstractC29410l.A00(r14);
        Collection<String> r9 = AbstractC29410l.A03(r13, r14);
        JSONObject r3 = r14.optJSONObject(A01(39, 8, 57));
        HashMap r10 = new HashMap();
        if (r3 == null) goto L13;
        Iterator<String> r5 = r3.keys();
    L5:
        boolean r4 = r5.hasNext();
        if (A09[7].charAt(3) == 'o') goto L11;
        String[] r2 = A09;
        r2[3] = "3pk8Rtt7";
        r2[1] = "M9VcdiL4tfZ71WotJMHbX4yrU";
        if (r4 == false) goto L13;
        String r1 = r5.next();
        r10.put(r1, r3.optString(r1));
        goto L5
    L11:
        throw new RuntimeException();
    L13:
        return new C3891bD(r6, r7, r8, r9, r10, r11, r12, LJ.A02(r14, A01(20, 13, 58)));
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A08 = new byte[]{9, 11, 28, 1, 30, 9, 28, 1, 7, 6, 55, 11, 7, 5, 5, 9, 6, 12, 4, 19, 58, 49, 60, 45, 38, 47, 43, 58, 59, 0, 60, 47, 50, 87, 91, 72, 81, 79, 74, 49, 57, 40, 61, 56, 61, 40, 61, 53, 34, 54, 50, 34, 52, 51, 24, 46, 35};
    }

    static {
        A09 = new String[]{"a8CS69kVNecuN9Nm4E1lChlBM", "ag8ss2YsLKCBvL1N8ZsAQ7i2G", "9IBuBVemd2S2dbE3BWmY83r4APvNrK7d", "ZoqrROBX", "uf7sNUy4ZjnbrmNcJuZuOOSXLwo6bRiZ", "LuNKGusWtlIWkNNSsxJCgMD8UDEcDleP", "s1ncMgVhGbgxvH35X0QQBiYqSsxlrK3j", "2ghFrXKxVbUZFk6auJt6qCgV8pKBUCZ9"};
        A02();
    }

    public C3891bD(String r1, String r2, EnumC29390j r3, Collection<String> detectionStrings, Map<String, String> metadata, String r6, String r7, String r8) {
        this.A04 = r1;
        this.A01 = r2;
        this.A00 = r3;
        this.A06 = detectionStrings;
        this.A07 = metadata;
        this.A05 = r6;
        this.A02 = r7;
        this.A03 = r8;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A04;
    }

    public final String A05() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final String A6T() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final Collection<String> A6n() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29400k
    public final EnumC29390j A7E() {
        return this.A00;
    }
}
