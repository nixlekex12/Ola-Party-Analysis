package com.facebook.ads.redexgen.X;

import android.os.Process;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.80, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass80 implements Thread.UncaughtExceptionHandler {
    public static byte[] A04;
    public final C3779Ym A00;
    public final AnonymousClass87 A01;
    public final Thread.UncaughtExceptionHandler A02;
    public final Map<String, String> A03;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 65);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A04 = new byte[]{42, 28, 94, 122, 96, 96, 122, 125, 116, 51, 80, 124, 125, 103, 118, 107, 103, 11, 7, 5, 70, 14, 9, 11, 13, 10, 7, 7, 3, 70, 9, 12, 27, 71, 86, 69, 87, 76, 20, 18, 5, 19, 30, 23, 2, 80, 86, 65, 87, 90, 83, 70, 124, 64, 76, 71, 70};
    }

    public AnonymousClass80(Thread.UncaughtExceptionHandler r2, C3779Ym r3, InterfaceC31237z r4) {
        this(r2, r3, r4, AnonymousClass88.A00());
    }

    public AnonymousClass80(Thread.UncaughtExceptionHandler r4, C3779Ym r5, InterfaceC31237z r6, AnonymousClass87 r7) {
        this.A02 = r4;
        if (r5 == null) goto L7;
        this.A00 = r5;
        this.A03 = r6.A7z(r5);
        this.A01 = r7;
        return;
    L7:
        throw new IllegalArgumentException(A00(2, 15, 82));
    }

    public static void A02() {
        Process.killProcess(Process.myPid());     // Catch: Throwable -> L6
    L10:
        System.exit(10);     // Catch: Throwable -> L7
        return;
    }

    private void A03(Thread r2, Throwable r3) {
        Thread.UncaughtExceptionHandler r0 = this.A02;
        if (r0 == null) goto L6;
        r0.uncaughtException(r2, r3);
        return;
    L6:
        A02();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread r7, Throwable r8) {
        String r3 = LW.A03(this.A00, r8);     // Catch: Exception -> L16
        if (TextUtils.isEmpty(r3) == true) goto L14;
        String stackTraceString = A00(17, 16, 41);     // Catch: Exception -> L16
        if (r3.contains(stackTraceString) == false) goto L14;
        Map<String, String> r4 = new C31227y(r3, this.A03).A02();     // Catch: Exception -> L16
        String r1 = A00(38, 7, 38);     // Catch: Exception -> L16
        String stackTraceString2 = A00(33, 5, 101);     // Catch: Exception -> L16
        r4.put(r1, stackTraceString2);     // Catch: Exception -> L16
        Throwable r5 = KG.A00();     // Catch: Exception -> L16
        String r6 = A00(45, 12, 98);
        if (r5 != r8) goto L10;
        String stackTraceString3 = A00(1, 1, 108);     // Catch: Exception -> L16
        r4.put(r6, stackTraceString3);     // Catch: Exception -> L16
    L11:
        C8E r0 = new C8E(this.A00.A08().A01(), this.A00.A08().A02(), r4);     // Catch: Exception -> L16
        this.A01.AHF(r0, this.A00);     // Catch: Exception -> L16
        if (C3369Ih.A1h(this.A00) == false) goto L14;
        C3369Ih.A0a(this.A00);     // Catch: Exception -> L16
        goto L14
    L10:
        String stackTraceString4 = A00(0, 1, 91);     // Catch: Exception -> L16
        r4.put(r6, stackTraceString4);     // Catch: Exception -> L16
    L14:
        A03(r7, r8);
    }
}
