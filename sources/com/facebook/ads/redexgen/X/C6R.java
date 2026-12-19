package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C6R {
    public static boolean A04;
    public static byte[] A05;
    public static final String A06 = null;
    public final C6S A00;
    public final C6T A01;
    public final C3779Ym A02;
    public final InterfaceC3598Rj A03;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 114);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A05 = new byte[]{46, 56, 19, 41, 52, 56, 62, 45, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A01();
        A06 = C6R.class.getSimpleName();
    }

    public C6R(C3779Ym r3, InterfaceC3345Hj r4, C6S r5, C6T r6) {
        this.A02 = r3;
        InterfaceC3598Rj r1 = r4.A4i(EnumC3599Rk.A06);
        this.A03 = r1;
        this.A00 = r5;
        this.A01 = r6;
        r1.A3R(new C3788Yv(this));
        A02();
    }

    private synchronized void A02() {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (KL.A02(this) == false) goto L29;
        monitor-exit(this);
        return;
    L29:
    L22:
        th = move-exception;
        KL.A00(th, this);     // Catch: Throwable -> L26
        return;
    L9:
        if (this.A03.A9C() == true) goto L13;
        this.A02.A04().A8z();     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L13:
        String btExtras = this.A03.A6h().optString(A00(0, 9, 62));     // Catch: Throwable -> L22
        if (TextUtils.isEmpty(btExtras) == true) goto L20;
        this.A00.A04(this.A02, btExtras);     // Catch: Throwable -> L22
        if (A04 == true) goto L18;
    L19:
        A04 = true;     // Catch: Throwable -> L22
        this.A01.A07();     // Catch: Throwable -> L22
        goto L20
    L18:
        if (C3369Ih.A0f(this.A02) == true) goto L19;
    L20:
        monitor-exit(this);
    }

    public static /* synthetic */ void A03(C6R r0) {
        r0.A02();
    }
}
