package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes4.dex */
public class u implements Runnable {
    public final /* synthetic */ CountDownLatch a;

    public u(v r1, CountDownLatch r2) {
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.countDown();
    }
}
