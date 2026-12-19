package com.facebook.ads.redexgen.X;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IE implements ThreadFactory {
    public final /* synthetic */ String A00;

    public IE(String r1) {
        this.A00 = r1;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r3) {
        return new Thread(r3, this.A00);
    }
}
