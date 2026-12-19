package com.facebook.ads.redexgen.X;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C5G extends Thread {
    public static byte[] A07;
    public static String[] A08;
    public static final String A09 = null;
    public final int A00;
    public final Handler A01;
    public final C5I A02;
    public final C3780Yn A03;
    public final Runnable A04;
    public volatile long A05;
    public volatile boolean A06;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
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
        A07 = new byte[]{97, 101, 10, 102, 105, 117, 10, 99, 66, 83, 66, 68, 83, 72, 85, 103, 101, 110, 101, 114, 105, 99};
    }

    static {
        A08 = new String[]{"22scehDHoaCOvZMprlsBZA8XDImDmfKB", "weKghC0VptQmI5ngiGaEXX", "Hf9H6", "FJiPG4ANJnN6", "MZm2fX9OE1lWAQp9g7i9e16yKVjr6LaO", "qv5p39sFFmKE2Upe5HhwzyNbLjT31UC6", "BSHanWyHkNGNXcGKwO9o06mFf", "6OihQTIk4xH7HyNYKpu4LMiaEL1fh7ec"};
        A02();
        A09 = C5G.class.getName();
    }

    public C5G(C3780Yn r2, C5I r3) {
        this(r2, r3, C3369Ih.A07(r2));
    }

    public C5G(C3780Yn r4, C5I r5, int r6) {
        this.A01 = new Handler(Looper.getMainLooper());
        this.A04 = new C5F(this);
        this.A05 = 0;
        this.A06 = false;
        setName(A01(0, 15, 83));
        this.A00 = r6;
        this.A03 = r4;
        this.A02 = r5;
    }

    public static /* synthetic */ long A00(C5G r0, long r1) {
        r0.A05 = r1;
        return r1;
    }

    public static /* synthetic */ boolean A03(C5G r0, boolean r1) {
        r0.A06 = r1;
        return r1;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L39;
        return;
    L39:
        long r5 = this.A00;     // Catch: Throwable -> L36
    L8:
        if (isInterrupted() == true) goto L35;
        long r3 = this.A05;     // Catch: Throwable -> L36
        String[] r2 = A08;
        if (r2[1].length() == r2[2].length()) goto L34;
        String[] r4 = A08;
        r4[3] = "QDJRY7exkP3l";
        r4[6] = "zyOVtGNErBmKt3HrtbWcAlOC0";
        if (r3 != 0) goto L15;
        boolean r0 = true;
    L16:
        this.A05 = r5;     // Catch: Throwable -> L36
        if (r0 == false) goto L41;
        this.A01.post(this.A04);     // Catch: Throwable -> L36
    L41:
        Thread.sleep(r5);     // Catch: InterruptedException -> L31 Throwable -> L36
    L21:
        if (this.A05 == 0) goto L8;
        if (this.A06 == true) goto L8;
        if (Debug.isDebuggerConnected() == true) goto L8;
        if (this.A02.A05() == false) goto L30;
        this.A03.A07().A9a(A01(15, 7, 116), C8A.A1D, new C8B(this.A02.A04()));     // Catch: Throwable -> L36
    L30:
        this.A06 = true;     // Catch: Throwable -> L36
    L31:
        BuildConfigApi.isDebug();     // Catch: Throwable -> L36
        return;
    L15:
        r0 = false;
        goto L16
    L34:
        throw new RuntimeException();
    L35:
        return;
    L36:
        th = move-exception;
        KL.A00(th, this);
    }
}
