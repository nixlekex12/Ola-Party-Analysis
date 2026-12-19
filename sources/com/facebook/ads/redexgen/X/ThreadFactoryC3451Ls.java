package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ls, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ThreadFactoryC3451Ls implements ThreadFactory {
    public static byte[] A03;
    public final AtomicInteger A00;
    public final /* synthetic */ ExecutorC3452Lt A01;
    public final /* synthetic */ String A02;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{96, 103, 104, 28, 3, 85, 6, 5, 3, 66};
    }

    public ThreadFactoryC3451Ls(ExecutorC3452Lt r3, String r4) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r6) {
        return new Thread(r6, String.format(Locale.US, A00(0, 10, 15), new Object[]{this.A02, Integer.valueOf(this.A00.getAndIncrement())}));
    }
}
