package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.AudioSource;
import org.twebrtc.MediaConstraints;
import org.twebrtc.MediaStreamTrack;

/* JADX INFO: loaded from: classes4.dex */
public class h implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l c;

    public h(l r1, boolean r2, boolean r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.component.utils.d.g("PeerConnectionClient", "setEnableLocalAudio() enable=" + this.a);
        MediaStreamTrack r0 = this.c.m.getSender().track();
        if (this.a == true) goto L5;
        if (r0 == null) goto L28;
        r0.setEnabled(false);
        return;
    L28:
        return;
    L5:
        if (r0 == null) goto L7;
        r0.setEnabled(true);
        return;
    L7:
        if (this.b == false) goto L24;
        l r1 = this.c;
        if (r1.s == false) goto L13;
        String r2 = "initLocalAudioTrackInner() mHasStop";
    L11:
        com.tencent.component.utils.d.l("PeerConnectionClient", r2);
        return;
    L13:
        if (r1.n == null) goto L16;
        r2 = "initLocalAudioTrackInner() already exist";
        goto L11
    L16:
        if (com.tencent.tcr.sdk.hide.utils.b.a(com.tencent.tcr.sdk.hide.h.a, "android.permission.RECORD_AUDIO") == true) goto L18;
        r2 = "initLocalVideoTrackInner() no permission.RECORD_AUDIO.";
        goto L11
    L18:
        MediaConstraints r3 = new MediaConstraints();
        r3.mandatory.add(new MediaConstraints.KeyValuePair("googEchoCancellation", "true"));
        r3.mandatory.add(new MediaConstraints.KeyValuePair("googAutoGainControl", "true"));
        r3.mandatory.add(new MediaConstraints.KeyValuePair("googHighpassFilter", "true"));
        r3.mandatory.add(new MediaConstraints.KeyValuePair("googNoiseSuppression", "true"));
        AudioSource r4 = r1.a.createAudioSource(r3);
        r1.n = r4;
        r1.m.getSender().setTrack(r1.a.createAudioTrack("ARDAMSa0", r4), true);
        return;
    }
}
