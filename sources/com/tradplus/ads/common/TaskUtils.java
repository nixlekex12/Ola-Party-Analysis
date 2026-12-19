package com.tradplus.ads.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class TaskUtils {
    public TaskUtils() {
    }

    public static void runOnUiThread(Runnable r2) {
        runOnUiThread(r2, 0);
    }

    public static void runOnUiThread(Runnable r4, long r5) {
        Handler r0 = new Handler(Looper.getMainLooper());
        if (r5 <= 0) goto L5;
        r0.postDelayed(r4, r5);
        return;
    L5:
        r0.post(r4);
    }
}
