package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class E7 implements Runnable {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ EG A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] ^ r6) ^ 26;
        if (A02[0].charAt(19) == 't') goto L9;
        A02[6] = "Wfj4XOUJd4uRzIFmDg2tyEJWBqTNOatQ";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A01 = new byte[]{76, 110, 121, 100, 98, 99, 45, 107, 100, 97, 104, 45, 97, 98, 108, 105, 100, 99, 106, 45, 107, 108, 100, 97, 104, 105, 35, 12, 39, Utf8.REPLACEMENT_BYTE, 38, 36, 39, 41, 44, 5, 41, 38, 41, 47, 45, 58};
    }

    static {
        A02 = new String[]{"trtHxdWfI8aUUasJnLCFOWNhTEgT5SfR", "ildDLLQ3Py5XZqRSamTTI6YoT50zpskF", "dVw5UxmZMKob3SUb3uvB6OES0lFAFJfM", "IR8fXYoB6j0jxnrkbU78JZ5o5XE94BNQ", "b3RCFjVWO3b8eRQaxF9", "jCTIeE11ZTJ65IoFy1xYkV7ELZ3vCqIN", "TgSfnKfrSSedvNLmmcoIbwvrw3BnVtDY", "eNW8IuS2yi6nO7dU30TIFIzk8f1M77f"};
        A01();
    }

    public E7(EG r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (KL.A02(this) == false) goto L14;
        return;
    L14:
        DownloadAction[] actions = EG.A01(this.A00).A03(EG.A0N(this.A00));     // Catch: Throwable -> L7
    L9:
        EG.A00(this.A00).post(new E6(this, actions));     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        th = move-exception;
        Log.e(A00(27, 15, 82), A00(0, 27, 23), th);     // Catch: Throwable -> L11
        actions = new DownloadAction[0];     // Catch: Throwable -> L11
        goto L9
    }
}
