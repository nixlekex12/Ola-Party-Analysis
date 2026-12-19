package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.RTCStatsCollectorCallback;

/* JADX INFO: loaded from: classes4.dex */
public class j implements Runnable {
    public final /* synthetic */ RTCStatsCollectorCallback a;
    public final /* synthetic */ l b;

    public j(l r1, RTCStatsCollectorCallback r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.b;
        if (r0.s == true) goto L6;
        r0.b.getStats(this.a);
        return;
    }
}
