package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.StatsObserver;

/* JADX INFO: loaded from: classes4.dex */
public class k implements Runnable {
    public final /* synthetic */ StatsObserver a;
    public final /* synthetic */ l b;

    public k(l r1, StatsObserver r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.b;
        if (r0.s == true) goto L6;
        r0.b.getStats(this.a, null);
        return;
    }
}
