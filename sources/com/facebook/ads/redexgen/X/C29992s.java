package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29992s<E> implements Cloneable {
    public static byte[] A04;
    public static final Object A05 = null;
    public int A00;
    public boolean A01;
    public long[] A02;
    public Object[] A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final E A02(long r3, E r5) {
        int r1 = AbstractC29982r.A03(this.A02, this.A00, r3);
        if (r1 < 0) goto L6;
        E r2 = (E) this.A03[r1];
        if (r2 == A05) goto L6;
        return r2;
    L6:
        return r5;
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 54);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A04 = new byte[]{19, 79, 83, 82, 72, 27, 118, 90, 75, 18, 91, 87, 51, 53};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A0B(long r7, E r9) {
        int r1 = AbstractC29982r.A03(this.A02, this.A00, r7);
        if (r1 < 0) goto L6;
        this.A03[r1] = r9;
        return;
    L6:
        int r3 = r1 ^ (-1);
        int r4 = this.A00;
        if (r3 >= r4) goto L13;
        Object[] r2 = this.A03;
        if (r2[r3] != A05) goto L13;
        this.A02[r3] = r7;
        r2[r3] = r9;
        return;
    L13:
        if (this.A01 == true) goto L15;
    L17:
        int r5 = this.A00;
        if (r5 < this.A02.length) goto L20;
        int r0 = AbstractC29982r.A00(r5 + 1);
        long[] r6 = new long[r0];
        Object[] r8 = new Object[r0];
        long[] r10 = this.A02;
        System.arraycopy(r10, 0, r6, 0, r10.length);
        Object[] r11 = this.A03;
        System.arraycopy(r11, 0, r8, 0, r11.length);
        this.A02 = r6;
        this.A03 = r8;
    L20:
        int r12 = this.A00;
        if ((r12 - r3) == 0) goto L23;
        long[] r13 = this.A02;
        System.arraycopy(r13, r3, r13, r3 + 1, r12 - r3);
        Object[] r14 = this.A03;
        System.arraycopy(r14, r3, r14, r3 + 1, this.A00 - r3);
    L23:
        this.A02[r3] = r7;
        this.A03[r3] = r9;
        this.A00++;
        return;
    L15:
        if (r4 < this.A02.length) goto L17;
        A04();
        r3 = AbstractC29982r.A03(this.A02, this.A00, r7) ^ (-1);
        goto L17
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final String toString() {
        if (A06() <= 0) goto L5;
        StringBuilder r3 = new StringBuilder(this.A00 * 28);
        r3.append('{');
        int r4 = 0;
    L8:
        if (r4 >= this.A00) goto L16;
        if (r4 <= 0) goto L11;
        r3.append(A03(10, 2, 65));
    L11:
        r3.append(A00(r4));
        r3.append('=');
        E r0 = A07(r4);
        if (r0 == this) goto L15;
        r3.append(r0);
    L14:
        r4 = r4 + 1;
        goto L8
    L15:
        r3.append(A03(0, 10, 13));
        goto L14
    L16:
        r3.append('}');
        return r3.toString();
    L5:
        return A03(12, 2, 126);
    }

    static {
        A05();
        A05 = new Object();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C29992s() {
        this(10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public C29992s(int r4) {
        this.A01 = false;
        if (r4 != 0) goto L7;
        this.A02 = AbstractC29982r.A01;
        this.A03 = AbstractC29982r.A02;
    L5:
        this.A00 = 0;
        return;
    L7:
        int r1 = AbstractC29982r.A00(r4);
        this.A02 = new long[r1];
        this.A03 = new Object[r1];
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private final long A00(int r3) {
        if (this.A01 == false) goto L6;
        A04();
    L6:
        return this.A02[r3];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private final C29992s<E> A01() {
        C29992s<E> r1 = null;
        r1 = (C29992s) super.clone();     // Catch: CloneNotSupportedException -> L5
        r1.A02 = (long[]) this.A02.clone();     // Catch: CloneNotSupportedException -> L5
        r1.A03 = (Object[]) this.A03.clone();     // Catch: CloneNotSupportedException -> L5
        return r1;
    L8:
        return r1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    private void A04() {
        int r7 = this.A00;
        int r6 = 0;
        long[] r5 = this.A02;
        Object[] r4 = this.A03;
        int r3 = 0;
    L3:
        if (r3 >= r7) goto L10;
        Object r2 = r4[r3];
        if (r2 == A05) goto L9;
        if (r3 == r6) goto L8;
        r5[r6] = r5[r3];
        r4[r6] = r2;
        r4[r3] = null;
    L8:
        r6 = r6 + 1;
    L9:
        r3 = r3 + 1;
        goto L3
    L10:
        this.A01 = false;
        this.A00 = r6;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final int A06() {
        if (this.A01 == false) goto L6;
        A04();
    L6:
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A07(int r2) {
        if (this.A01 == false) goto L6;
        A04();
    L6:
        return (E) this.A03[r2];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final E A08(long r2) {
        return A02(r2, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A09() {
        int r3 = this.A00;
        Object[] r2 = this.A03;
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r2[r1] = null;
        r1 = r1 + 1;
        goto L3
    L5:
        this.A00 = 0;
        this.A01 = false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final void A0A(int r4) {
        Object[] r2 = this.A03;
        Object r1 = r2[r4];
        Object r0 = A05;
        if (r1 == r0) goto L6;
        r2[r4] = r0;
        this.A01 = true;
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2s != com.facebook.ads.internal.androidx.support.v4.util.LongSparseArray<E> */
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return A01();
    }
}
