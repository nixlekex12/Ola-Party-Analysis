package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4X {
    public static byte[] A01;
    public static String[] A02;
    public final C4W A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private int A00(List<AnonymousClass49> r5) {
        int r0 = r5.size() - 1;
        if (r0 < 0) goto L7;
        r5.get(r0);
        throw new NullPointerException(A01(0, 3, 108));
    L7:
        if (A02[6].length() == 11) goto L11;
        A02[4] = "ocUvr42PokE9Vws5XIbVQy60mJnyU043";
        return -1;
    L11:
        throw new RuntimeException();
    }

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A02[6].length() == 11) goto L11;
        String[] r2 = A02;
        r2[1] = "RV5OfyweW4wBRjSXE96KsfJWHrB947mL";
        r2[5] = "jo6XK4IT7nYvaByB2JuHKkdYgu4o02Vy";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 89);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{86, 88, 81};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A03(List<AnonymousClass49> r4, int r5, int r6) {
        r4.get(r5);
        r4.get(r6);
        throw new NullPointerException(A01(0, 3, 108));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A04(List<AnonymousClass49> r3) {
        int r1 = A00(r3);
        if (r1 == (-1)) goto L6;
        A03(r3, r1, r1 + 1);
        throw null;
    }

    static {
        A02 = new String[]{"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
        A02();
    }

    public C4X(C4W r1) {
        this.A00 = r1;
    }
}
