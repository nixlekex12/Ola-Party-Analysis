package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class s implements Runnable {
    public final /* synthetic */ l a;
    public final /* synthetic */ t b;

    public s(t r1, l r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.a;
        t r1 = this.b;
        r0.getClass();
        Executor r2 = l.v;
        r2.execute(new k(r0, r1));
        l r3 = this.a;
        t r4 = this.b;
        r3.getClass();
        r2.execute(new j(r3, r4));
    }
}
