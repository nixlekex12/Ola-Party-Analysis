package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ThreadFactoryC3450Lr implements ThreadFactory {
    public static byte[] A02;
    public int A00;
    public final AtomicLong A01;

    static {
        A02();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 103);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{94, 82, 80, 19, 91, 92, 94, 88, 95, 82, 82, 86, 19, 92, 89, 78, 29, 73, 85, 79, 88, 92, 89, 16, 24, 89, 29, 24, 73, 123, 29, 24, 1, 73, 105};
    }

    public ThreadFactoryC3450Lr() {
        this.A01 = new AtomicLong();
        this.A00 = Thread.currentThread().getPriority();
    }

    private final String A00() {
        return String.format(Locale.US, A01(0, 35, 90), new Object[]{Long.valueOf(this.A01.incrementAndGet()), Long.valueOf(System.currentTimeMillis())});
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r8) {
        Thread r1 = new Thread(null, r8, A00(), 0);
        r1.setPriority(this.A00);
        return r1;
    }
}
