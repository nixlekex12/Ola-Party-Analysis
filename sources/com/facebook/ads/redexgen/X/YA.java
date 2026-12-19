package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YA<T> implements AnonymousClass97<T> {
    public static byte[] A06;
    public C31488z A00;
    public C31488z A01;
    public List<YA<T>.RecordFileBasedFetch> A02;
    public boolean A03;
    public final C31478y A04;
    public final C9E A05;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 98);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A06 = new byte[]{-28, 2, 15, -63, 16, 15, 13, 26, -63, 5, 6, 13, 6, 21, 6, -63, 4, 22, 19, 20, 16, 19, 20, -63, 17, 16, 10, 15, 21, 10, 15, 8, -63, 2, 21, -63, 21, 9, 6, -63, 5, 2, 21, 2, 3, 2, 20, 6, -63, 20, 21, 2, 19, 21, -38, 12, 9, 10, 6, 9, -73, 7, 6, 10, 0, 11, 0, 6, 5, -73, 0, 10, -73, -8, 11, -73, -65, -68, -5, -61, -68, -5, -64, -61, -73, -8, 5, -5, -73, 9, -4, -6, 6, 9, -5, -73, -3, 0, 3, -4, -73, 10, -4, 8, 12, -4, 5, -6, -4, -73, 10, 11, -8, 9, 11, 10, -73, -8, 11, -73, -65, -68, -5, -61, -68, -5, -64, -47, -73, -5, -8, 11, -8, -73, -1, -8, 10, -73, 7, 9, 6, -7, -8, -7, 3, 16, -73, -7, -4, -4, 5, -73, 3, 6, 10, 11, -78, -28, -31, -30, -34, -31, -113, -33, -34, -30, -40, -29, -40, -34, -35, -113, -40, -30, -113, -48, -29, -113, -105, -108, -45, -101, -108, -45, -104, -101, -113, -47, -28, -29, -113, -31, -44, -46, -34, -31, -45, -113, -43, -40, -37, -44, -113, -30, -44, -32, -28, -44, -35, -46, -44, -113, -34, -35, -37, -24, -113, -41, -48, -30, -113, -43, -40, -37, -44, -113, -108, -45, -87, -113, -45, -48, -29, -48, -113, -41, -48, -30, -113, -33, -31, -34, -47, -48, -47, -37, -24, -113, -47, -44, -44, -35, -113, -37, -34, -30, -29, -27, 0, 8, 11, 4, 3, -65, 19, 14, -65, 0, 3, 3, -65, 3, 0, 19, 0, -65, 19, 14, -65, 11, 14, 6, -72, -45, -37, -34, -41, -42, -110, -26, -31, -110, -43, -34, -41, -45, -28, -110, -42, -45, -26, -45, -44, -45, -27, -41, -9, 18, 26, 29, 22, 21, -47, 37, 32, -47, 23, 22, 37, 20, 25, -47, 21, 18, 37, 18, -47, 23, 35, 32, 30, -47, 29, 32, 24, 34, 61, 69, 72, 65, 64, -4, 80, 75, -4, 67, 65, 80, -4, 78, 65, Utf8.REPLACEMENT_BYTE, 75, 78, 64, -4, Utf8.REPLACEMENT_BYTE, 75, 81, 74, 80, 5, 32, 40, 43, 36, 35, -33, 51, 46, -33, 52, 47, 35, 32, 51, 36, -33, 37, 40, 43, 36, -33, 50, 36, 48, 52, 36, 45, 34, 36, 43, 62, 60, 72, 75, 61, 31, 66, 69, 62, 27, 58, 76, 62, 61, 43, 62, 60, 72, 75, 61, 29, 58, 77, 58, 59, 58, 76, 62, -7, 60, 69, 72, 76, 62, 61, -8, 11, 9, 21, 24, 10, -20, 15, 18, 11, -24, 7, 25, 11, 10, -8, 11, 9, 21, 24, 10, -22, 7, 26, 7, 8, 7, 25, 11, -58, 15, 25, -58, 9, 18, 21, 25, 11, 10, -24, 1, -2, 1, 2, 10, 1, -77, -27, -8, -10, 2, 5, -9, -39, -4, -1, -8, -43, -12, 6, -8, -9, -27, -8, -10, 2, 5, -9, -41, -12, 7, -12, -11, -12, 6, -8, -77, -7, -8, 7, -10, -5, 11, 29, 26, 27, 23, 26, 5, 2, 21, 2};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/YA<TT;>.RecordFileBasedFetch;)Z */
    private synchronized boolean A06(YB r3) {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.A02.remove(r3) == true) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (r3.A5g() > 0) goto L11;
    L13:
        monitor-exit(this);
        return true;
    L11:
        if (r3.A01().A02.A05(r3.A01().A01).equals(this.A01) == false) goto L13;
        this.A01 = r3.A00().A02;     // Catch: Throwable -> L16
        goto L13
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    public YA(AnonymousClass94 r5, C9C r6) throws IOException {
        this.A05 = new C9E(r5.A04(A00(515, 4, 63)), r6);
        C31478y r0 = new C31478y(new File(r5.A05(), A00(509, 6, 70)));
        this.A04 = r0;
        this.A00 = r0.A03();
        this.A02 = new ArrayList();
        A05(r6);
        this.A01 = this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A02(int r3, int r4) throws IOException {
        C31488z r1 = new C31488z(r3, r4);
        this.A00 = r1;
        this.A04.A04(r1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YB != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    /* JADX WARN: Incorrect inner types in method signature: (Lcom/facebook/ads/redexgen/X/YA<TT;>.RecordFileBasedFetch;)V */
    private synchronized void A03(YB r5) throws C9G {
        monitor-enter(this);
    L36:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L35;
        if (A06(r5) == false) goto L33;
        if (r5.A5g() != 0) goto L12;
        monitor-exit(this);
        return;
    L12:
        if (this.A00.A04(r5.A00().A02) != 0) goto L31;
        Iterator<C9B> r2 = r5.A00.iterator();     // Catch: IOException -> L27 Throwable -> L36
    L15:
        if (r2.hasNext() == false) goto L23;
        if (r2.next().A00 != this.A05.A07()) goto L21;
        if (this.A05.A0D() == false) goto L21;
        A02(this.A05.A06(), 0);     // Catch: IOException -> L27 Throwable -> L36
    L21:
        A02(this.A05.A06(), r5.A00().A00);     // Catch: IOException -> L27 Throwable -> L36
    L23:
        if (this.A01.A04(this.A00) >= 0) goto L25;
        this.A01 = this.A00;     // Catch: IOException -> L27 Throwable -> L36
    L25:
        monitor-exit(this);
        return;
    L27:
        e = move-exception;
        throw new C9G(A00(361, 30, 93), e);     // Catch: Throwable -> L36
    L31:
        throw new C9G(A00(0, 54, 63));     // Catch: Throwable -> L36
    L33:
        throw new C9G(A00(466, 43, 49));     // Catch: Throwable -> L36
    L35:
        throw new C9G(A00(427, 39, 68));     // Catch: Throwable -> L36
    }

    public static /* synthetic */ void A04(YA r0, YB r1) throws C9G {
        r0.A03(r1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    private void A05(C9C r11) throws IOException {
        C31488z r3 = new C31488z(this.A05.A06(), 0);
        C31488z recordSequenceStart = this.A00;
        if (r3.A04(recordSequenceStart) <= 0) goto L6;
        Locale r7 = Locale.US;
        C31488z recordSequenceStart2 = this.A00;
        C31488z recordSequenceStart3 = this.A00;
        r11.AFF(String.format(r7, A00(54, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 53), new Object[]{Integer.valueOf(recordSequenceStart2.A02()), Integer.valueOf(recordSequenceStart3.A03()), Integer.valueOf(r3.A02()), Integer.valueOf(r3.A03())}));
        this.A00 = r3;
        return;
    L6:
        int r1 = r3.A02();
        C31488z recordSequenceStart4 = this.A00;
        if (r1 >= recordSequenceStart4.A02()) goto L18;
        if (this.A05.A0D() == true) goto L10;
        Locale r8 = Locale.US;
        C31488z recordSequenceStart5 = this.A00;
        C31488z recordSequenceStart6 = this.A00;
        r11.AFF(String.format(r8, A00(156, 101, 13), new Object[]{Integer.valueOf(recordSequenceStart5.A02()), Integer.valueOf(recordSequenceStart6.A03()), Integer.valueOf(r3.A02())}));
        C31488z r2 = new C31488z(this.A05.A06(), this.A05.A07());
        this.A00 = r2;
        this.A04.A04(r2);
        goto L6
    L10:
        r3 = new C31488z(this.A05.A06(), 0);
        goto L6
    }

    public static /* synthetic */ boolean A07(YA r0, YB r1) {
        return r0.A06(r1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YB != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T>$RecordFileBasedFetch */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass97
    public final synchronized AnonymousClass96 A5f(byte[] r13, int[] r14) throws C9G {
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L28;
        int r9 = 0;
        int r11 = 0;
        ArrayList r4 = new ArrayList();     // Catch: IOException -> L24 Throwable -> L29
        boolean mayHaveMoreData = true;
    L7:
        AnonymousClass92 r5 = this.A05.A0A(this.A01.A02(), this.A01.A03(), r13, r9, r14, r11);     // Catch: IOException -> L24 Throwable -> L29
        int r2 = r5.A01().A00();     // Catch: IOException -> L24 Throwable -> L29
        int storageOffset = r5.A01().A01();     // Catch: IOException -> L24 Throwable -> L29
        int r3 = r2 - storageOffset;     // Catch: IOException -> L24 Throwable -> L29
        int storageOffset2 = r5.A01().A02();     // Catch: IOException -> L24 Throwable -> L29
        r9 = r9 + storageOffset2;     // Catch: IOException -> L24 Throwable -> L29
        r11 = r11 + r3;     // Catch: IOException -> L24 Throwable -> L29
        if (r5.A01().A03() != AnonymousClass90.A02) goto L11;
        r4.add(r5);     // Catch: IOException -> L24 Throwable -> L29
    L11:
        if (r5.A01().A03() == AnonymousClass90.A03) goto L12;
        if (r5.A01().A03() == AnonymousClass90.A04) goto L17;
        this.A01 = this.A01.A05(r3);     // Catch: IOException -> L24 Throwable -> L29
        goto L7
    L17:
        int countsOffset = this.A05.A06();     // Catch: IOException -> L24 Throwable -> L29
        int storageOffset3 = this.A05.A08();     // Catch: IOException -> L24 Throwable -> L29
        int countsOffset2 = countsOffset + storageOffset3;     // Catch: IOException -> L24 Throwable -> L29
        int storageOffset4 = this.A01.A02();     // Catch: IOException -> L24 Throwable -> L29
        if (countsOffset2 == (storageOffset4 + 1)) goto L19;
        int storageOffset5 = this.A01.A02();     // Catch: IOException -> L24 Throwable -> L29
        this.A01 = new C31488z(storageOffset5 + 1, 0);     // Catch: IOException -> L24 Throwable -> L29
        goto L7
    L19:
        mayHaveMoreData = false;
    L12:
        YA<T>.RecordFileBasedFetch r6 = new YB(this, r4, mayHaveMoreData);     // Catch: IOException -> L24 Throwable -> L29
        this.A02.add(r6);     // Catch: IOException -> L24 Throwable -> L29
        if (r4.isEmpty() == true) goto L22;
        C31488z r1 = r6.A01().A02;     // Catch: IOException -> L24 Throwable -> L29
        int storageOffset6 = r6.A01().A01;     // Catch: IOException -> L24 Throwable -> L29
        this.A01 = r1.A05(storageOffset6);     // Catch: IOException -> L24 Throwable -> L29
    L22:
        monitor-exit(this);
        return r6;
    L24:
        e = move-exception;
        throw new C9G(A00(306, 29, 79), e);     // Catch: Throwable -> L29
    L28:
        throw new C9G(A00(391, 36, 119));     // Catch: Throwable -> L29
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass97
    public final synchronized int A7n() throws C9G {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L14;
        int r2 = this.A05.A09();     // Catch: IOException -> L10 Throwable -> L15
        int r1 = this.A00.A02();     // Catch: IOException -> L10 Throwable -> L15
        int count = this.A05.A06();     // Catch: IOException -> L10 Throwable -> L15
        if (r1 != count) goto L8;
        int count2 = this.A00.A03();     // Catch: IOException -> L10 Throwable -> L15
        r2 = r2 - count2;     // Catch: IOException -> L10 Throwable -> L15
    L8:
        monitor-exit(this);
        return r2;
    L10:
        e = move-exception;
        throw new C9G(A00(335, 26, 122), e);     // Catch: Throwable -> L15
    L14:
        throw new C9G(A00(427, 39, 68));     // Catch: Throwable -> L15
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass97
    public final synchronized void AGb(byte[] r5) throws C9G {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == true) goto L12;
        this.A05.A0C(r5);     // Catch: IOException -> L8 Throwable -> L13
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        throw new C9G(A00(257, 25, 61), e);     // Catch: Throwable -> L13
    L12:
        throw new C9G(A00(427, 39, 68));     // Catch: Throwable -> L13
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass97
    public final synchronized void clear() throws C9G {
        monitor-enter(this);
        this.A05.A0B();     // Catch: IOException -> L6 Throwable -> L9
        A02(this.A05.A06(), 0);     // Catch: IOException -> L6 Throwable -> L9
        this.A02.clear();     // Catch: IOException -> L6 Throwable -> L9
        monitor-exit(this);
        return;
    L6:
        e = move-exception;
        throw new C9G(A00(282, 24, 16), e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.YA != com.facebook.ads.internal.eventstorage.record.RecordFileBasedRecordDatabase<T> */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.A03 = true;     // Catch: Throwable -> L11
        this.A02.clear();     // Catch: Throwable -> L11
        this.A04.close();     // Catch: Throwable -> L11
        this.A05.close();     // Catch: Throwable -> L11
        monitor-exit(this);
    }
}
