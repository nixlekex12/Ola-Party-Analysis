package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.ads.redexgen.X.H8;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class H7<T extends H8> extends Handler implements Runnable {
    public static byte[] A0A;
    public int A00;
    public H6<T> A01;
    public IOException A02;
    public final int A03;
    public final long A04;
    public final T A05;
    public volatile Thread A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public final /* synthetic */ C3708Vq A09;

    static {
        A04();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 25);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A0A = new byte[]{-124, 119, -85, -76, -69, -122, -70, -35, -49, -46, -62, -49, -31, -39, -80, -42, -43, -80, -57, -82, -58, -50, -48, -45, -38, -127, -58, -45, -45, -48, -45, -127, -51, -48, -62, -59, -54, -49, -56, -127, -44, -43, -45, -58, -62, -50, -29, -4, -13, 6, -2, -13, -15, 2, -13, -14, -82, -13, 0, 0, -3, 0, -82, -6, -3, -17, -14, -9, -4, -11, -82, 1, 2, 0, -13, -17, -5, 118, -113, -122, -103, -111, -122, -124, -107, -122, -123, 65, -122, -103, -124, -122, -111, -107, -118, -112, -113, 65, -119, -126, -113, -123, -115, -118, -113, -120, 65, -115, -112, -126, -123, 65, -124, -112, -114, -111, -115, -122, -107, -122, -123, 120, -111, -120, -101, -109, -120, -122, -105, -120, -121, 67, -120, -101, -122, -120, -109, -105, -116, -110, -111, 67, -113, -110, -124, -121, -116, -111, -118, 67, -106, -105, -107, -120, -124, -112, -4, -1, -15, -12, -54, -52, -13, -4, 3, -50};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.os.Handler
    public final void handleMessage(Message r9) {
        if (KL.A02(this) == false) goto L44;
        return;
    L44:
    L39:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (this.A08 == false) goto L10;
        return;
    L10:
        if (r9.what != 0) goto L14;
        A02();     // Catch: Throwable -> L39
        return;
    L14:
        if (r9.what == 4) goto L38;
        A03();     // Catch: Throwable -> L39
        long r3 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L39
        long r5 = r3 - this.A04;     // Catch: Throwable -> L39
        if (this.A07 == false) goto L20;
        this.A01.ABz(this.A05, r3, r5, false);     // Catch: Throwable -> L39
        return;
    L20:
        switch(r9.what) {
            case 1: goto L32;
            case 2: goto L42;
            case 3: goto L22;
            default: goto L45;
        };     // Catch: Throwable -> L39
    L22:
        IOException r7 = (IOException) r9.obj;     // Catch: Throwable -> L39
        this.A02 = r7;     // Catch: Throwable -> L39
        int r4 = this.A01.AC2(this.A05, r3, r5, r7);     // Catch: Throwable -> L39
        if (r4 != 3) goto L26;
        C3708Vq.A02(this.A09, this.A02);     // Catch: Throwable -> L39
        return;
    L26:
        if (r4 == 2) goto L47;
        int r2 = 1;
        if (r4 == 1) goto L31;
        r2 = 1 + this.A00;     // Catch: Throwable -> L39
    L31:
        this.A00 = r2;     // Catch: Throwable -> L39
        A06(A00());     // Catch: Throwable -> L39
        return;
    L47:
        return;
    L32:
        this.A01.ABz(this.A05, r3, r5, false);     // Catch: Throwable -> L39
        return;
    L42:
        this.A01.AC1(this.A05, r3, r5);     // Catch: RuntimeException -> L34 Throwable -> L39
    L50:
        return;
    L34:
        e = move-exception;
        Log.e(A01(6, 8, 85), A01(77, 44, 8), e);     // Catch: Throwable -> L39
        C3708Vq.A02(this.A09, new HC(e));     // Catch: Throwable -> L39
        return;
    L45:
        return;
    L38:
        throw ((Error) r9.obj);     // Catch: Throwable -> L39
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H6 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.H8> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    public H7(C3708Vq r1, Looper r2, T loadable, H6<T> r4, int r5, long r6) {
        this.A09 = r1;
        super(r2);
        this.A05 = loadable;
        this.A01 = r4;
        this.A03 = r5;
        this.A04 = r6;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    private long A00() {
        return Math.min((this.A00 - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    private void A02() {
        this.A02 = null;
        C3708Vq.A03(this.A09).execute(C3708Vq.A00(this.A09));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    private void A03() {
        C3708Vq.A01(this.A09, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    public final void A05(int r3) throws IOException {
        IOException r1 = this.A02;
        if (r1 != null) goto L5;
        return;
    L5:
        if (this.A00 <= r3) goto L8;
        throw r1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    public final void A06(long r5) {
        if (C3708Vq.A00(this.A09) != null) goto L10;
        boolean r0 = true;
    L5:
        AbstractC3336Ha.A04(r0);
        C3708Vq.A01(this.A09, this);
        if (r5 <= 0) goto L9;
        sendEmptyMessageDelayed(0, r5);
        return;
    L9:
        A02();
        return;
    L10:
        r0 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    public final void A07(boolean r11) {
        this.A08 = r11;
        this.A02 = null;
        if (hasMessages(0) == false) goto L10;
        removeMessages(0);
        if (r11 == true) goto L7;
        sendEmptyMessage(1);
    L7:
        if (r11 == false) goto L13;
        A03();
        long r5 = SystemClock.elapsedRealtime();
        this.A01.ABz(this.A05, r5, r5 - this.A04, true);
        this.A01 = null;
        return;
    L13:
        return;
    L10:
        this.A07 = true;
        this.A05.A4A();
        if (this.A06 == null) goto L7;
        this.A06.interrupt();
        goto L7
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.H7 != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.H8> */
    @Override // java.lang.Runnable
    public final void run() {
        String r6 = A01(6, 8, 85);
        if (KL.A02(this) == false) goto L43;
        return;
    L43:
        this.A06 = Thread.currentThread();     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
        if (this.A07 == true) goto L15;
        IC.A02(A01(156, 10, 119) + this.A05.getClass().getSimpleName() + A01(0, 6, 47));     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
        this.A05.A9P();     // Catch: Throwable -> L10
        IC.A00();     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
    L10:
        th = move-exception;
        IC.A00();     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
        throw th;     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
    L15:
        if (this.A08 == true) goto L44;
        sendEmptyMessage(2);     // Catch: Error -> L17 OutOfMemoryError -> L22 Exception -> L26 InterruptedException -> L30 IOException -> L33 Throwable -> L38
        return;
    L44:
        return;
    L38:
        th = move-exception;
        KL.A00(th, this);
        return;
    L33:
        e = move-exception;
        if (this.A08 == true) goto L52;
        obtainMessage(3, e).sendToTarget();     // Catch: Throwable -> L38
        return;
    L52:
        return;
    L22:
        e = move-exception;
        Log.e(r6, A01(14, 32, 72), e);     // Catch: Throwable -> L38
        if (this.A08 == true) goto L46;
        obtainMessage(3, new HC(e)).sendToTarget();     // Catch: Throwable -> L38
        return;
    L46:
        return;
    L26:
        e = move-exception;
        Log.e(r6, A01(121, 35, 10), e);     // Catch: Throwable -> L38
        if (this.A08 == true) goto L48;
        obtainMessage(3, new HC(e)).sendToTarget();     // Catch: Throwable -> L38
        return;
    L48:
        return;
    L17:
        e = move-exception;
        Log.e(r6, A01(46, 31, 117), e);     // Catch: Throwable -> L38
        if (this.A08 == true) goto L21;
        obtainMessage(4, e).sendToTarget();     // Catch: Throwable -> L38
    L21:
        throw e;     // Catch: Throwable -> L38
    L30:
        AbstractC3336Ha.A04(this.A07);     // Catch: Throwable -> L38
        if (this.A08 == true) goto L50;
        sendEmptyMessage(2);     // Catch: Throwable -> L38
        return;
    }
}
