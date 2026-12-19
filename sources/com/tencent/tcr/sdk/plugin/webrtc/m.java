package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes4.dex */
public class m implements JavaAudioDeviceModule.AudioTrackStateCallback {
    public final /* synthetic */ l a;

    public m(l r1) {
        this.a = r1;
    }

    @Override // org.twebrtc.audio.JavaAudioDeviceModule.AudioTrackStateCallback
    public void onWebRtcAudioTrackStart() {
        JavaAudioDeviceModule r0 = this.a.u;
        monitor-enter(r0);
        l r1 = this.a;     // Catch: Throwable -> L9
        if (r1.s == true) goto L7;
        r1.t.a(r1.u);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.audio.JavaAudioDeviceModule.AudioTrackStateCallback
    public void onWebRtcAudioTrackStop() {
    }
}
