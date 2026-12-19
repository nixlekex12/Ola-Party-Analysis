package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC3400Jq extends AsyncTask<RW, Void, RJ> implements RT {
    public static byte[] A04;
    public RL A00;
    public C3391Jh A01;
    public Exception A02;
    public Executor A03;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final RJ A00(RW... r11) {
        if (KL.A02(this) == false) goto L28;
        return null;
    L28:
        if (r11 == null) goto L18;
    L19:
        e = move-exception;
        this.A02 = e;     // Catch: Throwable -> L25
        if (this.A01.A0K().A04() == false) goto L23;
        String.format(Locale.US, A01(64, 23, 98), new Object[]{e.getMessage()});     // Catch: Throwable -> L25
    L23:
        cancel(true);     // Catch: Throwable -> L25
        return null;
    L8:
        if (r11.length <= 0) goto L18;
        RJ r7 = this.A01.A0J(r11[0]);     // Catch: Exception -> L19 Throwable -> L25
        if (this.A01.A0K().A04() == false) goto L12;
        if (r7 == null) goto L12;
        String.format(Locale.US, A01(108, 21, 6), new Object[]{Integer.valueOf(r7.A83()), r7.getUrl(), r7.A69()});     // Catch: Exception -> L19 Throwable -> L25
    L12:
        if (r7 == null) goto L16;
        return r7;
    L16:
        throw new IllegalStateException(A01(87, 21, 119));     // Catch: Exception -> L19 Throwable -> L25
    L18:
        throw new IllegalArgumentException(A01(0, 64, 69));     // Catch: Exception -> L19 Throwable -> L25
    L25:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A04, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 101);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A04 = new byte[]{-18, 25, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, -2, 11, 29, 21, -54, 30, 11, 21, 15, 29, -54, 15, 34, 11, 13, 30, 22, 35, -54, 25, 24, 15, -54, 11, 28, 17, 31, 23, 15, 24, 30, -54, 25, 16, -54, 30, 35, 26, 15, -54, -14, 30, 30, 26, -4, 15, 27, 31, 15, 29, 30, 15, 27, 27, 23, -25, 57, 44, 56, 60, 44, 58, 59, -25, 45, 40, 48, 51, 44, 43, 1, -25, -20, 58, 36, 80, 80, 76, -4, 78, 65, 79, 76, 75, 74, 79, 65, -4, 69, 79, -4, 74, 81, 72, 72, -67, -48, -34, -37, -38, -39, -34, -48, -91, -117, -112, -49, -117, -109, -112, -34, -108, -91, 117, -112, -34};
    }

    public AsyncTaskC3400Jq(C3391Jh r1, RL r2, Executor r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A03 = r3;
    }

    private final void A03(RJ result) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.AB9(result);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }

    public final void A04(RW r4) {
        super.executeOnExecutor(this.A03, new RW[]{r4});
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ RJ doInBackground(RW[] r4) {
        if (KL.A02(this) == false) goto L11;
        return null;
    L11:
        return A00(r4);
    L8:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final void onCancelled() {
        this.A00.ABS(this.A02);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(RJ r3) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        A03(r3);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }
}
