package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class HQ {
    public static String[] A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x009e: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gu) STATIC call: com.facebook.ads.redexgen.X.IF.A0W(com.facebook.ads.redexgen.X.Gu):void A[MD:(com.facebook.ads.redexgen.X.Gu):void (m)], block:B:37:0x009e */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00ae: INVOKE (r3 I:com.facebook.ads.redexgen.X.Gu) STATIC call: com.facebook.ads.redexgen.X.IF.A0W(com.facebook.ads.redexgen.X.Gu):void A[MD:(com.facebook.ads.redexgen.X.Gu):void (m)], block:B:43:0x00ae */
    public static long A00(C3335Gy r14, long r15, long r17, InterfaceC3331Gu r19, byte[] r20, I3 r21, int r22, HP r23) throws IOException, InterruptedException {
    L4:
        if (r21 == null) goto L45;
        r21.A01(r22);
    L45:
    L37:
        IF.A0W(r3);
    L42:
        th = move-exception;
        IF.A0W(r3);
        throw th;
    L7:
        if (Thread.interrupted() == true) goto L36;
        C3335Gy r4 = new C3335Gy(r14.A04, r14.A06, r15, (r14.A03 + r15) - r14.A01, -1, r14.A05, r14.A00 | 2);     // Catch: I2 -> L37 Throwable -> L42
        long r7 = r19.ADl(r4);     // Catch: I2 -> L37 Throwable -> L42
        if (r23.A01 == (-1)) goto L11;
    L13:
        long r8 = 0;
    L15:
        if (r8 == r17) goto L40;
        if (Thread.interrupted() == true) goto L34;
        if (r17 == (-1)) goto L21;
        int r1 = (int) Math.min(r20.length, r17 - r8);     // Catch: I2 -> L37 Throwable -> L42
    L22:
        int r9 = r19.read(r20, 0, r1);     // Catch: I2 -> L37 Throwable -> L42
        if (A00[3].length() != 15) goto L39;
        A00[1] = "Mr4dmhY4u";
        if (r9 == (-1)) goto L31;
        r8 = r8 + ((long) r9);     // Catch: I2 -> L37 Throwable -> L42
        r23.A02 += (long) r9;     // Catch: I2 -> L37 Throwable -> L42
        goto L15
    L31:
        if (r23.A01 != (-1)) goto L40;
        r23.A01 = r4.A01 + r8;     // Catch: I2 -> L37 Throwable -> L42
        goto L40
    L39:
        throw new RuntimeException();
    L21:
        r1 = r20.length;     // Catch: I2 -> L37 Throwable -> L42
        goto L22
    L34:
        throw new InterruptedException();     // Catch: I2 -> L37 Throwable -> L42
    L40:
        IF.A0W(r19);
        return r8;
    L11:
        if (r7 == (-1)) goto L13;
        r23.A01 = r4.A01 + r7;     // Catch: I2 -> L37 Throwable -> L42
        goto L13
    L36:
        throw new InterruptedException();     // Catch: I2 -> L37 Throwable -> L42
    }

    static {
        A00 = new String[]{"QVkvGuTrNYCOXAoNAePTggpZ9p9y8rjH", "Ru98bprrD7b3UUfLrlKs", "", "dJgVNsDePsDRNqW", "8CeCwhAARX5BeZctdCHITAez339E1kKv", "TdcchyCe9I3Btqth6iKX4VQ7acLjRTHE", "dxVA2OdEqxN0v6bZFx4Cf7LzvY6ZoBAr", "aJerxmZYtdmBHI5cIDnwKt2ezc6XXR2j"};
    }

    public static String A01(Uri r0) {
        return r0.toString();
    }

    public static String A02(C3335Gy r3) {
        if (r3.A05 != null) goto L5;
        Uri r4 = r3.A04;
        if (A00[0].charAt(11) != 'O') goto L9;
        String[] r2 = A00;
        r2[5] = "cu8QQJDviMrw4mI2sOy5Vu7yKrvbPHoQ";
        r2[7] = "0ihZqD29ZbZOvC3sCo5KdBScvHoXIGQ7";
        return A01(r4);
    L9:
        throw new RuntimeException();
    L5:
        return r3.A05;
    }

    public static void A03(C3335Gy r23, HK r24, C3702Vk r25, byte[] r26, I3 r27, int r28, HP r29, AtomicBoolean r30, boolean r31) throws IOException, InterruptedException {
        HP r4 = r29;
        AbstractC3336Ha.A01(r25);
        AbstractC3336Ha.A01(r26);
        if (r4 == null) goto L30;
        A04(r23, r24, r4);
    L5:
        String r5 = A02(r23);
        long r15 = r23.A01;
        long start = r23.A02;
        if (start == (-1)) goto L29;
        long start2 = r23.A02;
    L8:
        long r10 = 0;
        if (start2 == 0) goto L42;
        if (r30 == null) goto L14;
        if (r30.get() == false) goto L14;
        throw new InterruptedException();
    L14:
        if (start2 == (-1)) goto L22;
        long r210 = start2;
    L16:
        long r2 = r24.A6G(r5, r15, r210);
        if (r2 <= 0) goto L23;
    L18:
        r15 = r15 + r2;
        if (start2 == (-1)) goto L20;
        r10 = r2;
    L20:
        start2 = start2 - r10;
        goto L8
    L23:
        long r7 = -r2;
        r2 = r7;
        if (A00(r23, r15, r7, r25, r26, r27, r28, r4) >= r2) goto L18;
        if (r31 == true) goto L27;
        return;
    L27:
        if (start2 != (-1)) goto L34;
        return;
    L34:
        throw new EOFException();
    L22:
        r210 = Long.MAX_VALUE;
        goto L16
    L42:
        return;
    L29:
        start2 = r24.A6W(r5);
        goto L8
    L30:
        r4 = new HP();
        goto L5
    }

    public static void A04(C3335Gy r16, HK r17, HP r18) {
        String r14 = A02(r16);
        long r15 = r16.A01;
        if (r16.A02 == (-1)) goto L22;
        long left = r16.A02;
    L5:
        r18.A01 = left;
        r18.A00 = 0;
        r18.A02 = 0;
    L7:
        if (left == 0) goto L23;
        if (left == (-1)) goto L21;
        long r19 = left;
    L11:
        long r0 = r17.A6G(r14, r15, r19);
        if (r0 <= 0) goto L18;
        r18.A00 += r0;
    L14:
        r15 = r15 + r0;
        if (left != (-1)) goto L17;
        r0 = 0;
    L17:
        left = left - r0;
        goto L7
    L18:
        r0 = -r0;
        if (r0 != Long.MAX_VALUE) goto L14;
        return;
    L21:
        r19 = Long.MAX_VALUE;
        goto L11
    L23:
        return;
    L22:
        left = r17.A6W(r14);
        goto L5
    }

    public static void A05(HK r2, String r3) {
        Iterator<HO> r1 = r2.A6H(r3).iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r2.AF9(r1.next());     // Catch: HI -> L8
        goto L4
    }
}
