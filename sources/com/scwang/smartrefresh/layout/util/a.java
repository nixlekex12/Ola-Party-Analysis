package com.scwang.smartrefresh.layout.util;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {
    public long a;
    private Runnable b;

    public a(Runnable r1, long r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable r0 = this.b;     // Catch: Throwable -> L6
        if (r0 == null) goto L11;
        r0.run();     // Catch: Throwable -> L6
        this.b = null;     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        boolean r1 = th instanceof NoClassDefFoundError;
    }
}
