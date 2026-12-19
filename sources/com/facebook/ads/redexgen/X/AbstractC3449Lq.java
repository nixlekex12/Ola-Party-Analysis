package com.facebook.ads.redexgen.X;

import android.os.AsyncTask;
import android.os.Build;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3449Lq {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 118);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{-9, 4, -6, 8, 5, -1, -6, -60, 5, 9, -60, -41, 9, 15, 4, -7, -22, -9, 9, 1};
    }

    public static <P, PR, R> AsyncTask<P, PR, R> A00(Executor r2, AsyncTask<P, PR, R> task, P... params) {
        if (Build.VERSION.SDK_INT < 11) goto L6;
        task.executeOnExecutor(r2, params);
    L5:
        return task;
    L6:
        task.execute(params);
        goto L5
    }

    public static void A02() {
        Class.forName(A01(0, 20, 32));     // Catch: Throwable -> L4
        return;
    }
}
