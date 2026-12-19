package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class kn extends xl {
    private final Runnable h;

    public kn(com.applovin.impl.sdk.k r2, String r3, Runnable r4) {
        this(r2, false, r3, r4);
    }

    public kn(com.applovin.impl.sdk.k r3, boolean r4, String r5, Runnable r6) {
        super("TaskRunnable:" + r5, r3, r4);
        this.h = r6;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.h.run();
    }
}
