package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4P implements Runnable {
    public static Comparator<C4O> A04;
    public static byte[] A05;
    public static String[] A06;
    public static final ThreadLocal<C4P> A07 = null;
    public long A00;
    public long A01;
    public ArrayList<C3263Eb> A02;
    public ArrayList<C4O> A03;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 8);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A05 = new byte[]{97, 101, 47, 93, 116, -126, -125, 116, 115, 47, 95, -127, 116, 117, 116, -125, 114, 119, 92, 96, 42, 90, 124, 111, 112, 111, 126, 109, 114};
    }

    static {
        A06 = new String[]{"C", "g", "thIgEQWd9nx", "UJ", "nKFIv9xSQBz", "WKzZJ6F0j2u08DpGCnjDR9E", "2Nt4JwZoKXCf4OpJNcF1oxTto7W5gJbD", "RW"};
        A03();
        A07 = new ThreadLocal();
        A04 = new C4N();
    }

    public C4P() {
        this.A02 = new ArrayList();
        this.A03 = new ArrayList();
    }

    private AnonymousClass56 A00(C3263Eb r5, int r6, long r7) {
        if (A08(r5, r6) == false) goto L6;
        return null;
    L6:
        C30534w r3 = r5.A0r;
        r5.A1K();     // Catch: Throwable -> L17
        AnonymousClass56 r1 = r3.A0I(r6, false, r7);     // Catch: Throwable -> L17
        if (r1 != null) goto L10;
    L15:
        r5.A1m(false);
        return r1;
    L10:
        if (r1.A0Y() == true) goto L12;
    L14:
        r3.A0Z(r1, false);     // Catch: Throwable -> L17
        goto L15
    L12:
        if (r1.A0Z() == true) goto L14;
        r3.A0T(r1.A0H);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r5.A1m(false);
        throw th;
    }

    private void A02() {
        int i = this.A02.size();
        int r5 = 0;
        int r3 = 0;
    L4:
        if (r3 >= i) goto L9;
        C3263Eb r1 = this.A02.get(r3);
        int viewCount = r1.getWindowVisibility();
        if (viewCount != 0) goto L8;
        r1.A02.A04(r1, false);
        int viewCount2 = r1.A02.A00;
        r5 = r5 + viewCount2;
    L8:
        r3 = r3 + 1;
        goto L4
    L9:
        this.A03.ensureCapacity(r5);
        int r4 = 0;
        String[] r2 = A06;
        String r6 = r2[3];
        String r0 = r2[7];
        int totalTaskCount = r6.length();
        int viewCount3 = r0.length();
        if (totalTaskCount != viewCount3) goto L12;
        String[] r7 = A06;
        r7[3] = "OH";
        r7[7] = "7S";
        int r8 = 0;
    L14:
        if (r8 >= i) goto L30;
        C3263Eb r9 = this.A02.get(r8);
        int viewCount4 = r9.getWindowVisibility();
        if (viewCount4 != 0) goto L17;
        C3807Zp r10 = r9.A02;
        int viewCount5 = r10.A01;
        int r11 = Math.abs(viewCount5);
        int viewCount6 = r10.A02;
        int r12 = r11 + Math.abs(viewCount6);
        int r13 = 0;
    L19:
        int viewCount7 = r10.A00;
        if (r13 >= (viewCount7 * 2)) goto L17;
        int viewCount8 = this.A03.size();
        if (r4 < viewCount8) goto L29;
        C4O r14 = new C4O();
        this.A03.add(r14);
    L24:
        int totalTaskCount2 = r13 + 1;
        int totalTaskIndex = r10.A03[totalTaskCount2];
        if (totalTaskIndex > r12) goto L28;
        boolean r15 = true;
    L27:
        r14.A04 = r15;
        r14.A02 = r12;
        r14.A00 = totalTaskIndex;
        r14.A03 = r9;
        int totalTaskCount3 = r10.A03[r13];
        r14.A01 = totalTaskCount3;
        r4 = r4 + 1;
        r13 = r13 + 2;
        goto L19
    L28:
        r15 = false;
        goto L27
    L29:
        r14 = this.A03.get(r4);
    L17:
        r8 = r8 + 1;
        goto L14
    L30:
        Collections.sort(this.A03, A04);
        return;
    L12:
        throw new RuntimeException();
    }

    private void A04(long r4) {
        int r2 = 0;
    L3:
        int i = this.A03.size();
        if (r2 >= i) goto L7;
        C4O task = this.A03.get(r2);
        if (task.A03 == null) goto L11;
        A06(task, r4);
        task.A00();
        r2 = r2 + 1;
        goto L3
    L11:
        return;
    }

    private final void A05(long r1) {
        A02();
        A04(r1);
    }

    private void A06(C4O r5, long r6) {
        if (r5.A04 == false) goto L15;
        long r1 = Long.MAX_VALUE;
    L5:
        AnonymousClass56 r2 = A00(r5.A03, r5.A01, r1);
        if (r2 != null) goto L8;
        return;
    L8:
        if (r2.A09 != null) goto L10;
        return;
    L10:
        if (r2.A0Y() == true) goto L12;
        return;
    L12:
        if (r2.A0Z() == true) goto L19;
        A07(r2.A09.get(), r6);
        return;
    L19:
        return;
    L15:
        r1 = r6;
        goto L5
    }

    private void A07(C3263Eb r7, long r8) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.A0C == false) goto L11;
        C4C r3 = r7.A01;
        if (A06[5].length() == 17) goto L26;
        A06[6] = "t2x0aSlbBonOFe0N5m1ttILNz4IaYpUW";
        if (r3.A06() == 0) goto L11;
        r7.A1N();
    L26:
        throw new RuntimeException();
    L11:
        C3807Zp r4 = r7.A02;
        r4.A04(r7, true);
        if (r4.A00 == 0) goto L32;
        AbstractC29972q.A01(A01(0, 18, 7));     // Catch: Throwable -> L20
        r7.A0s.A05(r7.A04);     // Catch: Throwable -> L20
        int r5 = 0;
    L15:
        int r6 = r4.A00 * 2;
        int i = A06[6].charAt(8);
        if (i == 73) goto L26;
        String[] r2 = A06;
        r2[3] = "nG";
        r2[7] = "TD";
        if (r5 >= r6) goto L23;
        A00(r7, r4.A03[r5], r8);     // Catch: Throwable -> L20
        r5 = r5 + 2;     // Catch: Throwable -> L20
        goto L15
    L23:
        AbstractC29972q.A00();
        return;
    L20:
        th = move-exception;
        AbstractC29972q.A00();
        throw th;
    }

    public static boolean A08(C3263Eb r4, int r5) {
        int r3 = r4.A01.A06();
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L11;
        AnonymousClass56 r1 = C3263Eb.A0F(r4.A01.A0A(r2));
        int childCount = r1.A03;
        if (childCount != r5) goto L10;
        if (r1.A0Z() == true) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }

    public final void A09(C3263Eb r2) {
        this.A02.add(r2);
    }

    public final void A0A(C3263Eb r2) {
        this.A02.remove(r2);
    }

    public final void A0B(C3263Eb r6, int r7, int r8) {
        if (r6.isAttachedToWindow() == true) goto L5;
    L7:
        r6.A02.A03(r7, r8);
        return;
    L5:
        if (this.A01 != 0) goto L7;
        this.A01 = r6.getNanoTime();
        r6.post(this);
        goto L7
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC29972q.A01(A01(18, 11, 2));     // Catch: Throwable -> L24
        if (this.A02.isEmpty() == false) goto L7;
        this.A01 = 0;
        AbstractC29972q.A00();
        return;
    L7:
        int r9 = this.A02.size();     // Catch: Throwable -> L24
        long r1 = 0;
        int r8 = 0;
    L8:
        if (r8 >= r9) goto L14;
        C3263Eb r3 = this.A02.get(r8);     // Catch: Throwable -> L24
        if (r3.getWindowVisibility() != 0) goto L12;
        r1 = Math.max(r3.getDrawingTime(), r1);     // Catch: Throwable -> L24
    L12:
        r8 = r8 + 1;     // Catch: Throwable -> L24
        goto L8
    L14:
        if (r1 != 0) goto L21;
        this.A01 = 0;
        if (A06[5].length() == 17) goto L20;
        A06[5] = "H4nD1dOrFb1";
        AbstractC29972q.A00();
        return;
    L20:
        throw new RuntimeException();
    L21:
        A05(TimeUnit.MILLISECONDS.toNanos(r1) + this.A00);     // Catch: Throwable -> L24
        this.A01 = 0;
        AbstractC29972q.A00();
        return;
    L24:
        th = move-exception;
        this.A01 = 0;
        AbstractC29972q.A00();
        throw th;
    }
}
