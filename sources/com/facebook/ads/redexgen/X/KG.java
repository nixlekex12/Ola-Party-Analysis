package com.facebook.ads.redexgen.X;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class KG implements Runnable {
    public static final AtomicReference<Throwable> A00 = null;

    public abstract void A01();

    static {
        A00 = new AtomicReference();
    }

    public KG() {
    }

    public static Throwable A00() {
        return A00.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        A01();     // Catch: Throwable -> L3
        return;
    L3:
        th = move-exception;
        A00.set(th);
        throw th;
    }
}
