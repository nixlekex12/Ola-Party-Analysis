package com.facebook.ads.redexgen.X;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9A {
    public static int A03;
    public static byte[] A04;
    public AnonymousClass99 A00;
    public boolean A01;
    public final File A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{27, 54, 62, 65, 58, 57, -11, 73, 68, -11, 57, 58, 65, 58, 73, 58, -11, 59, 62, 65, 58, -11, -4, -6, 72, -63, -28, -25, -32, -101, -94, -96, -18, -94, -101, -28, -18, -101, -23, -22, -17, -101, -36, -101, -19, -32, -36, -33, -36, -35, -25, -32, -101, -31, -28, -25, -32, 24, 61, 69, 48, 59, 56, 51, -17, 53, 52, 67, 50, 55, -17, 66, 67, 48, 65, 67, -17, 56, 61, 51, 52, 71, 9, -17, -12, 51, -66, -47, -49, -37, -34, -48, -116, -46, -43, -40, -47, -116, -51, -40, -34, -47, -51, -48, -27, -116, -48, -43, -33, -36, -37, -33, -47, -48};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized int A05() throws IOException {
        monitor-enter(this);
        int r0 = A00().A00;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized AnonymousClass91 A06(int r18, byte[] r19, int r20, int[] r21, int r22) throws IOException {
        monitor-enter(this);
        AnonymousClass99 r9 = A00();     // Catch: Throwable -> L37
        int r4 = 1;
        if (r18 < 0) goto L36;
        int r8 = r18;
        int r7 = 0;
        long r1 = -1;
        boolean r16 = false;
    L7:
        if (r8 >= r9.A00) goto L25;
        if (((r8 - r18) + r22) >= r21.length) goto L23;
        long r14 = r9.A03[r8];     // Catch: Throwable -> L37
        if (r8 != (r9.A00 - r4)) goto L15;
        long r3 = r9.A01;     // Catch: Throwable -> L37
    L16:
        long r5 = r3 - r14;     // Catch: Throwable -> L37
        if (r1 != (-1)) goto L20;
        r1 = r14;
    L20:
        if (((((int) r5) + r7) + r20) > r19.length) goto L24;
        r7 = r7 + ((int) r5);     // Catch: Throwable -> L37
        r21[(r8 - r18) + r22] = (int) r5;     // Catch: Throwable -> L37
        r8 = r8 + 1;     // Catch: Throwable -> L37
        r4 = 1;
        goto L7
    L24:
        r16 = true;
        goto L25
    L15:
        r3 = r9.A03[r8 + 1];     // Catch: Throwable -> L37
        goto L16
    L23:
        r16 = true;
    L25:
        if (r8 <= r18) goto L29;
        r9.A02.seek(r1);     // Catch: Throwable -> L37
        r9.A02.read(r19, r20, r7);     // Catch: Throwable -> L37
        AnonymousClass91 r0 = new AnonymousClass91(AnonymousClass90.A02, r18, r8, r7);     // Catch: Throwable -> L37
        monitor-exit(this);
        return r0;
    L29:
        if (r16 == false) goto L31;
        AnonymousClass90 r2 = AnonymousClass90.A03;     // Catch: Throwable -> L37
    L32:
        AnonymousClass91 r6 = new AnonymousClass91(r2, r18, r18, 0);     // Catch: Throwable -> L37
        monitor-exit(this);
        return r6;
    L31:
        r2 = AnonymousClass90.A04;     // Catch: Throwable -> L37
        goto L32
    L36:
        throw new IOException(String.format(Locale.US, A01(57, 29, 114), new Object[]{Integer.valueOf(r18)}));     // Catch: Throwable -> L37
    L37:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized boolean A09(byte[] r7) throws IOException {
        monitor-enter(this);
        AnonymousClass99 r5 = A00();     // Catch: Throwable -> L11
        if (A05() != A03) goto L8;
        monitor-exit(this);
        return false;
    L8:
        A03(r5.A00, r5.A01);     // Catch: Throwable -> L11
        A04(r5.A01, r7);     // Catch: Throwable -> L11
        r5.A02.getFD().sync();     // Catch: Throwable -> L11
        r5.A00++;     // Catch: Throwable -> L11
        r5.A01 += (long) r7.length;     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L11:
        th = move-exception;
        throw th;
    }

    static {
        A02();
        A03 = 1000;
    }

    public C9A(File r6) throws IOException {
        this.A02 = r6;
        if (r6.exists() == true) goto L7;
        this.A00 = AnonymousClass99.A03(r6);
        return;
    L7:
        if (r6.isFile() == false) goto L10;
        return;
    L10:
        throw new IOException(String.format(Locale.US, A01(25, 32, 30), new Object[]{r6.getCanonicalPath()}));
    }

    private AnonymousClass99 A00() throws IOException {
        if (this.A01 == true) goto L10;
        if (this.A00 != null) goto L8;
        this.A00 = AnonymousClass99.A04(this.A02);
    L8:
        return this.A00;
    L10:
        throw new IOException(A01(86, 28, 15));
    }

    private void A03(int r4, long r5) throws IOException {
        this.A00.A03[r4] = r5;
        this.A00.A02.seek(AnonymousClass99.A02(r4));
        this.A00.A02.writeLong(r5);
    }

    private void A04(long r2, byte[] r4) throws IOException {
        this.A00.A02.seek(r2);
        this.A00.A02.write(r4);
    }

    public final synchronized void A07() throws IOException {
        monitor-enter(this);
        this.A01 = true;     // Catch: Throwable -> L11
        AnonymousClass99 r0 = this.A00;     // Catch: Throwable -> L11
        if (r0 != null) goto L8;
        monitor-exit(this);
        return;
    L8:
        RandomAccessFile r1 = r0.A02;     // Catch: Throwable -> L11
        this.A00 = null;     // Catch: Throwable -> L11
        r1.close();     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void A08() throws IOException {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L12;
        A07();     // Catch: Throwable -> L13
        if (this.A02.delete() == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        throw new IOException(String.format(Locale.US, A01(0, 25, 120), new Object[]{this.A02.getCanonicalPath()}));     // Catch: Throwable -> L13
    L12:
        throw new IOException(A01(86, 28, 15));     // Catch: Throwable -> L13
    }
}
