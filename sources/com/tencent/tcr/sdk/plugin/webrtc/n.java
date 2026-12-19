package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.DataChannel;

/* JADX INFO: loaded from: classes4.dex */
public class n implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ l b;

    public n(l r1, String r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.b;
        String r1 = this.a;
        if (r0.s == false) goto L5;
        com.tencent.component.utils.d.l("PeerConnectionClient", "closeDataChannelInner() mHasStop");
        return;
    L5:
        DataChannel r2 = r0.f.get(r1);
        if (r2 != null) goto L8;
        com.tencent.component.utils.d.a("PeerConnectionClient", "closeDataChannelInner() dataChannel=null label=" + r1);
        return;
    L8:
        com.tencent.component.utils.d.g("PeerConnectionClient", "closeDataChannelInner() label=" + r1);
        r2.unregisterObserver();
        r2.dispose();
        r0.f.remove(r1);
    }
}
