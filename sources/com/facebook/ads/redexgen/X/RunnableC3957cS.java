package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC3957cS implements Runnable {
    public static String[] A03;
    public final /* synthetic */ int A00;
    public final /* synthetic */ C3956cR A01;
    public final /* synthetic */ Exception A02;

    static {
        A03 = new String[]{"dpzU5luUOUHn3PWLQSytUkpXF5uf76Gb", "OIXAlbgxv8lxL6Dw2D3vNQ6xborOE6Ab", "016lHYH9eT2TKwrcc2bnFjN8P1e", "T3DTHKpc", "xtrZuPGJxZVhMxMYehMPzz7RP9cUVZ", "GHqsJR2NBv7dmhvhUyJ2cgs96CqPd5ri", "JC4MWKMVQLy9m", "a7WpfUfSeSK3qdCMwJm40hXORQEICpVd"};
    }

    public RunnableC3957cS(C3956cR r1, int r2, Exception r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L20;
        return;
    L20:
    L10:
        e = move-exception;
        StackTraceElement[] innerTrace = e.getStackTrace();     // Catch: Throwable -> L13
        StackTraceElement[] r5 = this.A02.getStackTrace();     // Catch: Throwable -> L13
        StackTraceElement[] callerTrace = (StackTraceElement[]) Arrays.copyOf(innerTrace, innerTrace.length + r5.length);     // Catch: Throwable -> L13
        System.arraycopy(r5, 0, callerTrace, innerTrace.length, r5.length);     // Catch: Throwable -> L13
        e.setStackTrace(callerTrace);     // Catch: Throwable -> L13
        throw e;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        if (A03[4].length() == 16) goto L19;
        A03[3] = "b6O1Nd";
        KL.A00(th, this);
        return;
    L19:
        throw new RuntimeException();
    L7:
        if (C3956cR.A06(this.A01) == false) goto L23;
        C3956cR r2 = this.A01;     // Catch: Exception -> L10 Throwable -> L13
        C3956cR.A05(r2, C3956cR.A01(r2).AAY());     // Catch: Exception -> L10 Throwable -> L13
        C3956cR.A00(this.A01).postDelayed(C3956cR.A02(this.A01), this.A00);     // Catch: Exception -> L10 Throwable -> L13
        return;
    }
}
