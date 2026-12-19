package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IL extends HandlerThread implements Handler.Callback {
    public static byte[] A05;
    public Handler A00;
    public RunnableC3346Hk A01;
    public DummySurface A02;
    public Error A03;
    public RuntimeException A04;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 57);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{-34, 15, 7, 7, 19, -19, 15, 12, 0, -5, -3, -1, -70, -43, -35, -32, -39, -40, -108, -24, -29, -108, -35, -30, -35, -24, -35, -43, -32, -35, -18, -39, -108, -40, -23, -31, -31, -19, -108, -25, -23, -26, -38, -43, -41, -39, -121, -94, -86, -83, -90, -91, 97, -75, -80, 97, -77, -90, -83, -90, -94, -76, -90, 97, -91, -74, -82, -82, -70, 97, -76, -74, -77, -89, -94, -92, -90, -35, -18, -26, -26, -14, -52, -18, -21, -33, -38, -36, -34};
    }

    public IL() {
        super(A00(77, 12, 64));
    }

    private void A01() {
        AbstractC3336Ha.A01(this.A01);
        this.A01.A08();
    }

    private void A03(int r5) {
        AbstractC3336Ha.A01(this.A01);
        this.A01.A09(r5);
        SurfaceTexture r3 = this.A01.A07();
        if (r5 == 0) goto L7;
        boolean r2 = true;
    L5:
        this.A02 = new DummySurface(this, r3, r2, null);
        return;
    L7:
        r2 = false;
        goto L5
    }

    public final DummySurface A04(int r5) {
        start();
        this.A00 = new Handler(getLooper(), this);
        this.A01 = new RunnableC3346Hk(this.A00);
        boolean r3 = false;
        monitor-enter(this);
        this.A00.obtainMessage(1, r5, 0).sendToTarget();     // Catch: Throwable -> L24
    L6:
        if (this.A02 != null) goto L13;
        if (this.A04 != null) goto L13;
        if (this.A03 != null) goto L13;
        wait();     // Catch: InterruptedException -> L12 Throwable -> L24
    L12:
        r3 = true;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L24
        if (r3 == false) goto L16;
        Thread.currentThread().interrupt();
    L16:
        RuntimeException r0 = this.A04;
        if (r0 != null) goto L23;
        Error r1 = this.A03;
        if (r1 == null) goto L21;
        throw r1;
    L21:
        return (DummySurface) AbstractC3336Ha.A01(this.A02);
    L23:
        throw r0;
    L24:
        th = move-exception;
        throw th;
    }

    public final void A05() {
        AbstractC3336Ha.A01(this.A00);
        this.A00.sendEmptyMessage(2);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r7) {
        switch(r7.what) {
            case 1: goto L62;
            case 2: goto L57;
            default: goto L4;
        };
    L4:
        return true;
    L57:
        A01();     // Catch: Throwable -> L6
    L8:
        quit();
        return true;
    L6:
        th = move-exception;
        Log.e(A00(0, 12, 97), A00(46, 31, 8), th);     // Catch: Throwable -> L10
    L10:
        e = move-exception;
        quit();
        throw e;
    L62:
        A03(r7.arg1);     // Catch: Error -> L21 RuntimeException -> L30 Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
    L59:
        return true;
    L18:
        e = move-exception;
        throw e;
    L21:
        e = move-exception;
        Log.e(A00(0, 12, 97), A00(12, 34, 59), e);     // Catch: Throwable -> L39
        this.A03 = e;     // Catch: Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L30:
        e = move-exception;
        Log.e(A00(0, 12, 97), A00(12, 34, 59), e);     // Catch: Throwable -> L39
        this.A04 = e;     // Catch: Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    L39:
        th = move-exception;
        monitor-enter(this);
        notify();     // Catch: Throwable -> L44
        throw th;
    L44:
        th = move-exception;
        throw th;
    }
}
