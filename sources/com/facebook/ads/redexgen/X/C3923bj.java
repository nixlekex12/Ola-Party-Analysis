package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3923bj {
    public static byte[] A03;
    public File A00;
    public RandomAccessFile A01;
    public final C0B A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-99, -34, -16, -99, -31, -26, -16, -32, -99, -32, -34, -32, -27, -30, 101, -85, -76, -73, 101, -88, -76, -78, -75, -79, -86, -71, -82, -76, -77, 102, -65, 8, 18, -65, 2, 14, 12, 15, 11, 4, 19, 4, 3, -64, -59, 25, 20, -59, 102, -100, -89, -81, -90, -92, -89, -103, -100, 114, -112, -99, 86, -93, 79, -110, -101, -108, -112, -99, 79, -107, -104, -101, -108, -94, -49, -49, -52, -49, 125, -66, -51, -51, -62, -53, -63, 125, -64, -66, -64, -59, -62, -105, 125, -64, -66, -64, -59, -62, 125, -61, -58, -55, -62, 125, -47, -2, -2, -5, -2, -84, -17, -8, -5, -1, -11, -6, -13, -84, -14, -11, -8, -15, -84, -22, 23, 23, 20, 23, -59, 20, 21, 10, 19, 14, 19, 12, -59, -65, -20, -20, -23, -20, -102, -20, -33, -37, -34, -29, -24, -31, -102, -26, -33, -24, -31, -18, -30, -102, -23, -32, -102, -32, -29, -26, -33, -102, -106, -61, -61, -64, -61, 113, -61, -74, -65, -78, -66, -70, -65, -72, 113, -73, -70, -67, -74, 113, -20, 25, 25, 22, 25, -57, 28, 26, 16, 21, 14, -57, 13, 16, 19, 12, -57, -41, 4, 4, 1, 4, -78, 9, 4, -5, 6, -5, 0, -7, -78, -73, -10, -78, -12, 11, 6, -9, 5, -78, 6, 1, -78, -73, 5, -78, -8, 4, 1, -1, -78, -12, 7, -8, -8, -9, 4, -78, 9, -5, 6, -6, -78, 5, -5, 12, -9, -78, -73, -10, -34, 18, 23};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final synchronized void A07() throws C3921bh {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (A09() == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        A06();     // Catch: Throwable -> L18
        File r1 = new File(this.A00.getParentFile(), this.A00.getName().substring(0, this.A00.getName().length() - A00(48, 9, 15).length()));     // Catch: Throwable -> L18
        if (this.A00.renameTo(r1) == false) goto L17;
        this.A00 = r1;     // Catch: Throwable -> L18
        this.A01 = new RandomAccessFile(this.A00, A00(256, 1, 67));     // Catch: IOException -> L13 Throwable -> L18
        monitor-exit(this);
        return;
    L13:
        e = move-exception;
        throw new C3921bh(A00(123, 14, 124) + this.A00 + A00(0, 14, 84), e);     // Catch: Throwable -> L18
    L17:
        throw new C3921bh(A00(166, 20, 40) + this.A00 + A00(44, 4, 124) + r1 + A00(14, 16, 28));     // Catch: Throwable -> L18
    }

    public C3923bj(File r7, C0B r8) throws C3921bh {
        if (r8 == null) goto L15;
        this.A02 = r8;     // Catch: IOException -> L16
        File directory = r7.getParentFile();     // Catch: IOException -> L16
        C0E.A06(directory);     // Catch: IOException -> L16
        boolean r5 = r7.exists();     // Catch: IOException -> L16
        if (r5 == false) goto L7;
        File r1 = r7;
    L8:
        this.A00 = r1;     // Catch: IOException -> L16
        File r3 = this.A00;     // Catch: IOException -> L16
        if (r5 == false) goto L12;
        String r0 = A00(256, 1, 67);     // Catch: IOException -> L16
    L11:
        this.A01 = new RandomAccessFile(r3, r0);     // Catch: IOException -> L16
        return;
    L12:
        r0 = A00(257, 2, 119);     // Catch: IOException -> L16
        goto L11
    L7:
        r1 = new File(r7.getParentFile(), r7.getName() + A00(48, 9, 15));     // Catch: IOException -> L16
        goto L8
    L15:
        throw new NullPointerException();     // Catch: IOException -> L16
    L16:
        e = move-exception;
        throw new C3921bh(A00(186, 17, 126) + r7 + A00(0, 14, 84), e);
    }

    private boolean A02(File r5) {
        return r5.getName().endsWith(A00(48, 9, 15));
    }

    public final synchronized int A03() throws C3921bh {
        monitor-enter(this);
        int r0 = (int) this.A01.length();
        monitor-exit(this);
        return r0;
    L7:
        e = move-exception;
        throw new C3921bh(A00(137, 29, 81) + this.A00, e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public final File A04() {
        return this.A00;
    }

    public final synchronized void A05() throws C3921bh {
        monitor-enter(this);
        this.A01.setLength(0);     // Catch: IOException -> L6 Throwable -> L9
        monitor-exit(this);
        return;
    L6:
        e = move-exception;
        throw new C3921bh(A00(57, 16, 6), e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void A06() throws C3921bh {
        monitor-enter(this);
        this.A01.close();     // Catch: IOException -> L6 Throwable -> L9
        this.A02.AGh(this.A00);     // Catch: IOException -> L6 Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    L6:
        e = move-exception;
        throw new C3921bh(A00(LocationRequest.PRIORITY_LOW_POWER, 19, 99) + this.A00, e);     // Catch: Throwable -> L9
    }

    public final synchronized void A08(byte[] r8, int r9) throws C3921bh {
        monitor-enter(this);
    L11:
        e = move-exception;
        throw new C3921bh(String.format(Locale.US, A00(203, 53, LocationRequest.PRIORITY_NO_POWER), new Object[]{Integer.valueOf(r9), this.A01, Integer.valueOf(r8.length)}), e);     // Catch: Throwable -> L14
    L5:
        if (A09() == true) goto L10;
        this.A01.seek(A03());     // Catch: IOException -> L11 Throwable -> L14
        this.A01.write(r8, 0, r9);     // Catch: IOException -> L11 Throwable -> L14
        monitor-exit(this);
        return;
    L10:
        throw new C3921bh(A00(73, 31, 52) + this.A00 + A00(30, 14, 118));     // Catch: IOException -> L11 Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean A09() {
        monitor-enter(this);
        boolean r0 = !A02(this.A00);
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }
}
