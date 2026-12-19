package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.Iterator;
import java.util.Map;
import org.twebrtc.AudioTrack;

/* JADX INFO: loaded from: classes4.dex */
public class o implements Runnable {
    public final /* synthetic */ Map a;
    public final /* synthetic */ l b;

    public o(l r1, Map r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.b;
        Map r1 = this.a;
        if (r0.s == false) goto L5;
        com.tencent.component.utils.d.l("PeerConnectionClient", "enableRemoteAudioTrackInner() mHasStop");
        return;
    L5:
        Iterator r2 = r1.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L19;
        Map.Entry r3 = (Map.Entry) r2.next();
        String r4 = (String) r3.getKey();
        Map.Entry r5 = com.tencent.tcr.sdk.plugin.utils.d.a(r0.q, new p(r0, r4));
        if (r5 == null) goto L10;
        boolean r6 = ((Boolean) r3.getValue()).booleanValue();
        ((AudioTrack) r5.getValue()).setEnabled(r6);
        com.tencent.component.utils.d.g("PeerConnectionClient", "enableRemoteAudioTrackInner() userId=" + r4 + " enable=" + r6 + " trackId=" + ((String) r5.getKey()));
        goto L7
    L10:
        com.tencent.component.utils.d.l("PeerConnectionClient", "enableRemoteAudioTrackInner() userId=" + r4 + " track not found");
        goto L7
    }
}
