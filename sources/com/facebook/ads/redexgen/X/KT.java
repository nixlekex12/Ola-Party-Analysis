package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class KT implements Runnable {
    public static byte[] A01;
    public static final AtomicBoolean A02 = null;
    public static final AtomicBoolean A03 = null;
    public static final AtomicReference<KJ> A04 = null;
    public final KH A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 116);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{124, 91, 64, 64, 79, 76, 66, 75, 14, 77, 92, 75, 79, 90, 75, 74, 0, 14, 122, 70, 92, 75, 79, 74, 20, 14};
    }

    public abstract void A06();

    static {
        A02();
        A02 = new AtomicBoolean();
        A03 = new AtomicBoolean(false);
        A04 = new AtomicReference();
    }

    public KT() {
        if (A03.get() == false) goto L6;
        this.A00 = KY.A01(new KX(A01(0, 26, 90) + Thread.currentThread().getName()));
        return;
    L6:
        this.A00 = null;
    }

    public static void A03(boolean r1) {
        A03.set(r1);
    }

    public static void A04(boolean r1, KJ r2) {
        A02.set(r1);
        A04.set(r2);
    }

    public final KH A05() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L24;
        return;
    L24:
    L21:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (A03.get() == false) goto L25;
        KY.A03(this);     // Catch: Throwable -> L21
    L25:
        A06();     // Catch: Throwable -> L10
    L17:
        if (A03.get() == false) goto L27;
        KY.A04(this);     // Catch: Throwable -> L21
        return;
    L27:
        return;
    L10:
        th = move-exception;
        if (A02.get() == false) goto L20;
        AbstractC3410Ka.A00().A9S(3301, th);     // Catch: Throwable -> L21
        KJ r0 = A04.get();     // Catch: Throwable -> L21
        if (r0 == null) goto L17;
        r0.AFC(th, this);     // Catch: Throwable -> L21
        goto L17
    L20:
        throw th;     // Catch: Throwable -> L21
    }
}
