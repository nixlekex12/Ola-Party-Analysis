package com.tencent.monet.e;

import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static boolean a(@NonNull a r2, @NonNull Runnable r3) {
    L8:
        e = move-exception;
        b.c("MonetUtils", "init failed. ex=" + e.toString());
        return false;
    L3:
        if (Looper.myLooper() != r2.getLooper()) goto L5;
        r3.run();     // Catch: IllegalStateException -> L8
        return true;
    L5:
        r2.b(r3);     // Catch: IllegalStateException -> L8
        return true;
    }
}
