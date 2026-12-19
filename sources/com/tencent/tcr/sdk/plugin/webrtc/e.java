package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.Map;
import org.twebrtc.AudioTrack;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Runnable {
    public final /* synthetic */ com.tencent.tcr.sdk.plugin.utils.d.a a;
    public final /* synthetic */ float b;
    public final /* synthetic */ l c;

    public e(l r1, com.tencent.tcr.sdk.plugin.utils.d.a r2, float r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.c;
        com.tencent.tcr.sdk.plugin.utils.d.a r1 = this.a;
        float r2 = this.b;
        if (r0.s == false) goto L6;
        String r3 = "setRemoteAudioPlayVolumeInner() mHasStop";
    L5:
        com.tencent.component.utils.d.l("PeerConnectionClient", r3);
        return;
    L6:
        Map.Entry r4 = com.tencent.tcr.sdk.plugin.utils.d.a(r0.q, r1);
        if (r4 != null) goto L9;
        r3 = "setRemoteAudioPlayVolumeInner() entry not found";
        goto L5
    L9:
        com.tencent.component.utils.d.a("PeerConnectionClient", "setRemoteAudioPlayVolumeInner() trackId=" + ((String) r4.getKey()) + " volume=" + r2);
        ((AudioTrack) r4.getValue()).setVolume((double) r2);
    }
}
