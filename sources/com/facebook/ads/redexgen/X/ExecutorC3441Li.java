package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ExecutorC3441Li implements Executor {
    public static final ExecutorC3441Li A01 = null;
    public final Handler A00;

    static {
        A01 = new ExecutorC3441Li();
    }

    public ExecutorC3441Li() {
        this.A00 = new Handler(Looper.getMainLooper());
    }

    public static void A00(Runnable r2) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        r2.run();
        return;
    L6:
        A01.execute(r2);
    }

    public final Handler A01() {
        return this.A00;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r2) {
        this.A00.post(r2);
    }
}
