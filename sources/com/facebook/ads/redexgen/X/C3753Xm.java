package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Constructor;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3753Xm implements InterfaceC3221Bv {
    public static byte[] A06;
    public static final Constructor<? extends InterfaceC3218Bs> A07 = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 120);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A06 = new byte[]{38, 83, 83, 80, 83, 1, 74, 79, 84, 85, 66, 79, 85, 74, 66, 85, 74, 79, 72, 1, 39, 45, 34, 36, 1, 70, 89, 85, 70, 79, 84, 74, 80, 79, 42, 67, 58, 77, 69, 58, 56, 73, 58, 57, -11, 58, 71, 71, 68, 71, -11, 56, 71, 58, 54, 73, 62, 67, 60, -11, 27, 33, 22, 24, -11, 58, 77, 73, 71, 54, 56, 73, 68, 71, 24, 36, 34, -29, 27, 22, 24, 26, 23, 36, 36, 32, -29, 22, 25, 40, -29, 30, 35, 41, 26, 39, 35, 22, 33, -29, 26, 45, 36, 37, 33, 22, 46, 26, 39, -25, -29, 26, 45, 41, -29, 27, 33, 22, 24, -29, -5, 33, 22, 24, -6, 45, 41, 39, 22, 24, 41, 36, 39};
    }

    static {
        A01();
        Constructor<? extends InterfaceC3218Bs> r1 = null;
        r1 = Class.forName(A00(74, 59, 61)).asSubclass(InterfaceC3218Bs.class).getConstructor(new Class[0]);     // Catch: Exception -> L4 ClassNotFoundException -> L9
    L4:
        e = move-exception;
        throw new RuntimeException(A00(0, 34, LocationRequest.PRIORITY_NO_POWER), e);
    L7:
        A07 = r1;
    }

    public C3753Xm() {
        this.A05 = 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3221Bv
    public final synchronized InterfaceC3218Bs[] A4b() {
        monitor-enter(this);
        Constructor<? extends InterfaceC3218Bs> r3 = A07;     // Catch: Throwable -> L15
        if (r3 != null) goto L6;
        int r0 = 12;
    L7:
        InterfaceC3218Bs[] extractors = new InterfaceC3218Bs[r0];     // Catch: Throwable -> L15
        extractors[0] = new XX(this.A01);     // Catch: Throwable -> L15
        extractors[1] = new XN(this.A00);     // Catch: Throwable -> L15
        extractors[2] = new XL(this.A03);     // Catch: Throwable -> L15
        extractors[3] = new XU(this.A02);     // Catch: Throwable -> L15
        extractors[4] = new X7();     // Catch: Throwable -> L15
        extractors[5] = new XA();     // Catch: Throwable -> L15
        extractors[6] = new C3729Wo(this.A05, this.A04);     // Catch: Throwable -> L15
        extractors[7] = new C3745Xe();     // Catch: Throwable -> L15
        extractors[8] = new XF();     // Catch: Throwable -> L15
        extractors[9] = new C3735Wu();     // Catch: Throwable -> L15
        extractors[10] = new C3727Wm();     // Catch: Throwable -> L15
        extractors[11] = new C3748Xh();     // Catch: Throwable -> L15
        if (r3 != null) goto L19;
    L13:
        monitor-exit(this);
        return extractors;
    L19:
        extractors[12] = r3.newInstance(new Object[0]);     // Catch: Exception -> L10 Throwable -> L15
    L10:
        e = move-exception;
        throw new IllegalStateException(A00(34, 40, 93), e);     // Catch: Throwable -> L15
    L6:
        r0 = 13;
    L15:
        th = move-exception;
        throw th;
    }
}
