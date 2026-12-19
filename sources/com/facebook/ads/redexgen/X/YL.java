package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YL implements InterfaceC31097h {
    public static YL A07;
    public static byte[] A08;
    public static String[] A09;
    public C0W A00;
    public InterfaceC30896g A01;
    public C7g A02;
    public InterfaceC31207w A03;
    public C31268c A04;
    public JE A05;
    public InterfaceC3345Hj A06;

    public static String A06(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A08, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A09;
        if (r2[6].length() != r2[7].length()) goto L6;
        String[] r9 = A09;
        r9[6] = "Hv2WK1fJh7GnXaP";
        r9[7] = "jwUFRNkRPBL5IaL";
        if (r7 >= r8) goto L14;
        int r10 = r3[r7] - r6;
        String[] r11 = A09;
        if (r11[4].charAt(26) != r11[0].charAt(26)) goto L6;
        String[] r12 = A09;
        r12[2] = "3jbuj6iR6sIerVLqEJ9xAsC0KuP7QrbG";
        r12[3] = "qsuffxm3RCjhy50iWQEl04Txy4tWGAPw";
        r3[r7] = (byte) (r10 - 98);
        r7 = r7 + 1;
        goto L3
    L14:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A07() {
        A08 = new byte[]{-62, -11, -55, -10, -13, -62, -63, -62, -16, 2, 16, 16, 6, 12, 11, -67, 1, -2, 17, -2, -67, 6, 11, 6, 17, 6, -2, 9, 6, 23, 2, 1, 33, 20, 31, 30, 33, 35, 2, 20, 34, 34, 24, 30, 29, -13, 16, 35, 16, -8, 29, 24, 35, 24, 16, 27, 24, 41, 20, 19};
        if (A09[1].length() == 32) goto L7;
        String[] r2 = A09;
        r2[2] = "XQj6tBQR93KUWcmqG7acynHpkyXbPHo4";
        r2[3] = "0fPU7ngiro1m2vFzwgFa3cBnolZ3o5pA";
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C3779Ym r3) {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A06 == null) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.A03 = A01(r3);     // Catch: Throwable -> L12
        RK r1 = A03(r3);     // Catch: Throwable -> L12
        InterfaceC3345Hj r0 = A05(r3, this.A03, r1);     // Catch: Throwable -> L12
        this.A06 = r0;     // Catch: Throwable -> L12
        A09(r3, A00(r3, r0));     // Catch: Throwable -> L12
        A0A(r3, this.A06);     // Catch: Throwable -> L12
        A0B(r3, this.A06);     // Catch: Throwable -> L12
        InterfaceC3345Hj r2 = this.A06;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.A5m();     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
    }

    static {
        A09 = new String[]{"kZNWMB05A80rolZkZr5gINRkemJedumA", "PGnlsDLswmZGHAGkHnqyou4j", "CQczeQcoxNMNqPeDO5UPH4delPie3CF6", "Ozs7AQnIuhnl4TF488yhCLnc3lqg3Tqv", "QUMQF15y8F49TOv2Mbtf3pi6YRJU7tsl", "iRM3Hx3PCEqf", "8yEJzjy1AvS4vnL", "zEXAgd0MZ6iopjt"};
        A07();
    }

    public YL() {
    }

    public static AnonymousClass66 A00(C3779Ym r0, InterfaceC3345Hj r1) {
        if (C3369Ih.A1P(r0) == false) goto L5;
        if (r1 != null) goto L8;
        return null;
    L8:
        return AnonymousClass67.A00().A00(r1);
    L5:
        return null;
    }

    public static InterfaceC31207w A01(C3779Ym r2) {
        return AbstractC31217x.A00().A00(r2, new YS());
    }

    public static synchronized YL A02() {
        monitor-enter(YL.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (A07 != null) goto L7;
        A07 = new YL();     // Catch: Throwable -> L10
    L7:
        YL r0 = A07;     // Catch: Throwable -> L10
        monitor-exit(YL.class);
        return r0;
    }

    public static RK A03(C3779Ym r1) {
        if (C3369Ih.A1L(r1) == true) goto L7;
        return null;
    L7:
        return C3591Rc.A01(r1);
    }

    private final synchronized InterfaceC3345Hj A04() {
        monitor-enter(this);
        InterfaceC3345Hj r0 = this.A06;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public static InterfaceC3345Hj A05(C3779Ym r15, InterfaceC31207w r16, RK r17) {
        if (C3369Ih.A2E(r15) == true) goto L5;
        return null;
    L5:
        if (r17 != null) goto L7;
        return null;
    L7:
        if (ProcessUtils.isRemoteRenderingProcess() == true) goto L13;
        K1 r3 = new K1(r15, A06(0, 0, 122), null, EnumC3390Jg.A07, 0, new C3395Jl(), LW.A01(C3369Ih.A0J(r15)), null, null, new C3851aZ());
        return AbstractC3614Rz.A00().A00(r15, r16, r17, K9.A04(r15), new YM(r3, r15), C3612Rx.A00().A00());
    L13:
        return null;
    }

    public static void A08() {
        String r5 = A06(8, 24, 59);
        if (A09[5].length() == 20) goto L7;
        A09[5] = "4ii3kc4oT9MJsiDOLfNQb5ib2";
        String r3 = A06(0, 8, 46);
        AbstractC3399Jp.A05(A06(32, 28, 77), r5, r3);
        return;
    L7:
        throw new RuntimeException();
    }

    public static void A09(C3779Ym r1, AnonymousClass66 r2) {
        if (C3369Ih.A1P(r1) == false) goto L5;
        if (r2 == null) goto L8;
        AnonymousClass64.A00().A00(r2, r1);
        return;
    L8:
        return;
    }

    public static void A0A(C3779Ym r3, InterfaceC3345Hj r4) {
        if (C3369Ih.A0h(r3) == false) goto L5;
        if (r4 == null) goto L8;
        new C6R(r3, r4, new C6S(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
        return;
    L8:
        return;
    }

    public static void A0B(C3779Ym r0, InterfaceC3345Hj r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        AbstractC3372Il.A00(r0, r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final J2 A5u(C3779Ym r2) {
        return VQ.A01(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized C7g A6A(C31087f r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A02 != null) goto L6;
        this.A02 = new YN(this);     // Catch: Throwable -> L9
    L6:
        C7g r0 = this.A02;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized InterfaceC30896g A6L() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 != null) goto L6;
        this.A01 = new C3781Yo();     // Catch: Throwable -> L9
    L6:
        InterfaceC30896g r0 = this.A01;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized InterfaceC31207w A6j(C31087f r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A03 != null) goto L6;
        this.A03 = A01(r2.A01());     // Catch: Throwable -> L9
    L6:
        InterfaceC31207w r0 = this.A03;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized AnonymousClass89 A6l(C31087f r2) {
        monitor-enter(this);
        C3768Yb r0 = new C3768Yb(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized InterfaceC31107i A6v(C31087f r2) {
        monitor-enter(this);
        EO r0 = new EO(this, r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized C0W A77(C31087f r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (C3369Ih.A0v(r3) == true) goto L9;
        monitor-exit(this);
        return null;
    L9:
        if (this.A00 != null) goto L11;
        this.A00 = C0X.A00().A00(new YQ(r3));     // Catch: Throwable -> L14
    L11:
        C0W r0 = this.A00;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized C7k A7q(C31087f r2) {
        monitor-enter(this);
        YO r0 = new YO(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final C3779Ym A7r(Context r2) {
        C3779Ym sdkContext = AbstractC31077e.A00();
        if (sdkContext != null) goto L6;
        C3779Ym sdkContext2 = new C3779Ym(r2, this);
        AbstractC31077e.A01(sdkContext2);
        return sdkContext2;
    L6:
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized JE A7s(C3779Ym r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A05 != null) goto L6;
        this.A05 = new VY(r2);     // Catch: Throwable -> L9
    L6:
        JE r0 = this.A05;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final synchronized C31268c A7y() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A04 != null) goto L6;
        this.A04 = new C31268c();     // Catch: Throwable -> L9
        A08();     // Catch: Throwable -> L9
    L6:
        C31268c r0 = this.A04;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31097h
    public final /* bridge */ /* synthetic */ InterfaceC31127l A86() {
        return A04();
    }
}
