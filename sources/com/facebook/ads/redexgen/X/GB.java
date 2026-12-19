package com.facebook.ads.redexgen.X;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class GB {
    public static byte[] A0B;
    public static String[] A0C;
    public List<GB> A00;
    public final long A01;
    public final long A02;
    public final GH A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final HashMap<String, Integer> A08;
    public final HashMap<String, Integer> A09;
    public final String[] A0A;

    public static String A06(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0B, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 49);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0B = new byte[]{52, 36, 48, 56, 41, 60, 57, 60, 41, 60, 93};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private void A08(long r6, Map<String, GH> r8, Map<String, SpannableStringBuilder> r9) {
        if (A0C(r6) == true) goto L5;
        return;
    L5:
        Iterator<Map.Entry<String, Integer>> r4 = this.A08.entrySet().iterator();
    L7:
        if (r4.hasNext() == false) goto L15;
        Map.Entry<String, Integer> r1 = r4.next();
        String r3 = r1.getKey();
        if (this.A09.containsKey(r3) == false) goto L14;
        int r2 = this.A09.get(r3).intValue();
    L11:
        int r5 = r1.getValue().intValue();
        if (r2 == r5) goto L7;
        A0A(r8, r9.get(r3), r2, r5);
        goto L7
    L14:
        r2 = 0;
        goto L11
    L15:
        int r7 = 0;
    L17:
        if (r7 >= A00()) goto L19;
        A03(r7).A08(r6, r8, r9);
        r7 = r7 + 1;
        goto L17
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final List<C3299Fn> A0D(long r19, Map<String, GH> r21, Map<String, GC> r22) {
        TreeMap r7 = new TreeMap();
        A09(r19, false, this.A04, r7);
        A08(r19, r21, r7);
        ArrayList r4 = new ArrayList();
        Iterator r6 = r7.entrySet().iterator();
    L3:
        boolean r5 = r6.hasNext();
        if (A0C[5].charAt(20) != 'L') goto L6;
        A0C[0] = "Y7XV0FXPovcWGO3cFNRk8a";
        if (r5 == false) goto L10;
        Map.Entry r3 = (Map.Entry) r6.next();
        GC r2 = r22.get(r3.getKey());
        r4.add(new C3299Fn(A01((SpannableStringBuilder) r3.getValue()), null, r2.A00, r2.A05, r2.A04, r2.A01, Integer.MIN_VALUE, r2.A03, r2.A06, r2.A02));
        goto L3
    L10:
        return r4;
    L6:
        throw new RuntimeException();
    }

    static {
        A0C = new String[]{"Hmn5H7dKMosREh7xDGtPQt", "MVFk1kMfS5SlcrGDFoR78llsa87kBULK", "h0eABJsxuPyKyti7S1", "4r", "Rhyi3ngCGHQeUf1AOTuidE5Gtet8RupN", "ehbUKYCtrZOQmz5rtd9aLf3tehAVerO2", "Bs", "nZrAaS4dU3xOh9dXHIvavDKiiL"};
        A07();
    }

    public GB(String r2, String r3, long r4, long r6, GH r8, String[] r9, String r10) {
        this.A05 = r2;
        this.A06 = r3;
        this.A03 = r8;
        this.A0A = r9;
        if (r3 == null) goto L7;
        boolean r0 = true;
    L5:
        this.A07 = r0;
        this.A02 = r4;
        this.A01 = r6;
        this.A04 = (String) AbstractC3336Ha.A01(r10);
        this.A09 = new HashMap();
        this.A08 = new HashMap();
        return;
    L7:
        r0 = false;
        goto L5
    }

    private final int A00() {
        List<GB> r0 = this.A00;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    private SpannableStringBuilder A01(SpannableStringBuilder r9) {
        int j = r9.length();
        int spacesToDelete = 0;
    L4:
        if (spacesToDelete >= j) goto L17;
        int builderLength = r9.charAt(spacesToDelete);
        if (builderLength != 32) goto L16;
        int i = spacesToDelete + 1;
    L8:
        int builderLength2 = r9.length();
        if (i >= builderLength2) goto L13;
        int builderLength3 = r9.charAt(i);
        if (builderLength3 != 32) goto L13;
        i = i + 1;
    L13:
        int builderLength4 = spacesToDelete + 1;
        int i2 = i - builderLength4;
        if (i2 <= 0) goto L16;
        int builderLength5 = spacesToDelete + i2;
        r9.delete(spacesToDelete, builderLength5);
        j = j - i2;
    L16:
        spacesToDelete = spacesToDelete + 1;
        goto L4
    L17:
        if (j <= 0) goto L21;
        int builderLength6 = r9.charAt(0);
        if (builderLength6 != 32) goto L21;
        r9.delete(0, 1);
        j = j - 1;
    L21:
        int r2 = 0;
    L22:
        int builderLength7 = j - 1;
        if (r2 >= builderLength7) goto L30;
        int builderLength8 = r9.charAt(r2);
        if (builderLength8 != 10) goto L29;
        int builderLength9 = r2 + 1;
        if (r9.charAt(builderLength9) != 32) goto L29;
        int i3 = r2 + 1;
        int builderLength10 = r2 + 2;
        r9.delete(i3, builderLength10);
        j = j - 1;
    L29:
        r2 = r2 + 1;
        goto L22
    L30:
        if (j <= 0) goto L34;
        int builderLength11 = j - 1;
        if (r9.charAt(builderLength11) != 32) goto L34;
        int builderLength12 = j - 1;
        r9.delete(builderLength12, j);
        j = j - 1;
    L34:
        int r5 = 0;
    L35:
        int builderLength13 = j - 1;
        if (r5 >= builderLength13) goto L47;
        int builderLength14 = r9.charAt(r5);
        if (builderLength14 != 32) goto L46;
        int r7 = r5 + 1;
        String[] r3 = A0C;
        String r1 = r3[3];
        String r0 = r3[6];
        int i4 = r1.length();
        int builderLength15 = r0.length();
        if (i4 != builderLength15) goto L42;
        A0C[2] = "m4xyST6fTPwcFIAJdQ5";
        int builderLength16 = r9.charAt(r7);
        if (builderLength16 != 10) goto L46;
        int builderLength17 = r5 + 1;
        r9.delete(r5, builderLength17);
        j = j - 1;
        goto L46
    L42:
        throw new RuntimeException();
    L46:
        r5 = r5 + 1;
        goto L35
    L47:
        if (j <= 0) goto L51;
        int builderLength18 = j - 1;
        if (r9.charAt(builderLength18) != 10) goto L51;
        int builderLength19 = j - 1;
        r9.delete(builderLength19, j);
    L51:
        return r9;
    }

    public static SpannableStringBuilder A02(String r1, Map<String, SpannableStringBuilder> regionOutputs) {
        if (regionOutputs.containsKey(r1) == true) goto L6;
        regionOutputs.put(r1, new SpannableStringBuilder());
    L6:
        return regionOutputs.get(r1);
    }

    private final GB A03(int r2) {
        List<GB> r0 = this.A00;
        if (r0 == null) goto L7;
        return r0.get(r2);
    L7:
        throw new IndexOutOfBoundsException();
    }

    public static GB A04(String r12) {
        return new GB(null, GD.A02(r12), -9223372036854775807L, -9223372036854775807L, null, null, A06(0, 0, 53));
    }

    public static GB A05(String r4, long r5, long r7, GH r9, String[] r10, String r11) {
        return new GB(r4, null, r5, r7, r9, r10, r11);
    }

    private void A09(long r10, boolean r12, String r13, Map<String, SpannableStringBuilder> regionOutputs) {
        String r7 = r13;
        this.A09.clear();
        this.A08.clear();
        if (A06(2, 8, 108).equals(this.A05) == false) goto L6;
        return;
    L6:
        if (A06(0, 0, 53).equals(this.A04) == true) goto L8;
        r7 = this.A04;
    L8:
        if (this.A07 == false) goto L12;
        if (r12 == false) goto L12;
        SpannableStringBuilder r1 = A02(r7, regionOutputs);
        String resolvedRegionId = this.A06;
        r1.append(resolvedRegionId);
        return;
    L12:
        String r2 = A06(0, 2, 103);
        String resolvedRegionId2 = this.A05;
        if (r2.equals(resolvedRegionId2) == false) goto L17;
        if (r12 == false) goto L17;
        A02(r7, regionOutputs).append('\n');
        return;
    L17:
        if (A0C(r10) == false) goto L44;
        Iterator<Map.Entry<String, SpannableStringBuilder>> r3 = regionOutputs.entrySet().iterator();
    L20:
        if (r3.hasNext() == false) goto L22;
        Map.Entry<String, SpannableStringBuilder> r0 = r3.next();
        this.A09.put(r0.getKey(), Integer.valueOf(r0.getValue().length()));
        goto L20
    L22:
        String r4 = A06(10, 1, 28);
        String resolvedRegionId3 = this.A05;
        boolean r5 = r4.equals(resolvedRegionId3);
        int r6 = 0;
    L24:
        if (r6 >= A00()) goto L31;
        GB r8 = A03(r6);
        if (r12 == true) goto L28;
        if (r5 == true) goto L28;
        boolean r9 = false;
    L29:
        r8.A09(r10, r9, r7, regionOutputs);
        r6 = r6 + 1;
    L28:
        r9 = true;
        goto L29
    L31:
        if (r5 == false) goto L33;
        GD.A04(A02(r7, regionOutputs));
    L33:
        Iterator<Map.Entry<String, SpannableStringBuilder>> r11 = regionOutputs.entrySet().iterator();
    L35:
        if (r11.hasNext() == false) goto L45;
        Map.Entry<String, SpannableStringBuilder> r14 = r11.next();
        this.A08.put(r14.getKey(), Integer.valueOf(r14.getValue().length()));
        goto L35
    L45:
        return;
    }

    private void A0A(Map<String, GH> r3, SpannableStringBuilder r4, int r5, int r6) {
        GH resolvedStyle = GD.A00(this.A03, this.A0A, r3);
        if (resolvedStyle == null) goto L6;
        GD.A05(r4, r5, r6, resolvedStyle);
        return;
    }

    private void A0B(TreeSet<Long> out, boolean r8) {
        boolean r5 = A06(10, 1, 28).equals(this.A05);
        if (r8 == true) goto L5;
        if (r5 == true) goto L5;
    L12:
        if (this.A00 != null) goto L14;
        return;
    L14:
        int r3 = 0;
    L15:
        List<GB> r4 = this.A00;
        int i = A0C[7].length();
        if (i != 26) goto L18;
        A0C[5] = "6yeVGp3kLPk4WI3MPF9gLyaIhJRFIlFb";
        if (r3 >= r4.size()) goto L27;
        GB r1 = this.A00.get(r3);
        if (r8 == true) goto L24;
        if (r5 == true) goto L24;
        boolean isPNode = false;
    L25:
        r1.A0B(out, isPNode);
        r3 = r3 + 1;
    L24:
        isPNode = true;
        goto L25
    L27:
        return;
    L18:
        throw new RuntimeException();
    L5:
        long r2 = this.A02;
        if (r2 == (-9223372036854775807L)) goto L8;
        out.add(Long.valueOf(r2));
    L8:
        long r6 = this.A01;
        if (r6 == (-9223372036854775807L)) goto L12;
        out.add(Long.valueOf(r6));
        goto L12
    }

    private final boolean A0C(long r8) {
        long r3 = this.A02;
        if (r3 != (-9223372036854775807L)) goto L7;
        if (this.A01 != (-9223372036854775807L)) goto L7;
    L18:
        return true;
    L7:
        if (r3 > r8) goto L11;
        if (this.A01 == (-9223372036854775807L)) goto L18;
    L11:
        if (r3 != (-9223372036854775807L)) goto L15;
        if (r8 < this.A01) goto L18;
    L15:
        if (r3 <= r8) goto L17;
    L20:
        return false;
    L17:
        if (r8 >= this.A01) goto L20;
        goto L18
    }

    public final void A0E(GB r2) {
        if (this.A00 != null) goto L5;
        this.A00 = new ArrayList();
    L5:
        this.A00.add(r2);
    }

    public final long[] A0F() {
        TreeSet<Long> r1 = new TreeSet();
        A0B(r1, false);
        long[] r5 = new long[r1.size()];
        int r4 = 0;
        Iterator<Long> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        long r2 = r3.next().longValue();
        r5[r4] = r2;
        r4 = r4 + 1;
        goto L4
    L6:
        return r5;
    }
}
