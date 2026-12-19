package com.tencent.tcr.sdk.plugin.webrtc;

import java.util.Iterator;
import java.util.Map;
import org.twebrtc.AudioSource;
import org.twebrtc.DataChannel;
import org.twebrtc.SurfaceTextureHelper;
import org.twebrtc.VideoCapturer;
import org.twebrtc.VideoSource;
import org.twebrtc.audio.JavaAudioDeviceModule;

/* JADX INFO: loaded from: classes4.dex */
public class i implements Runnable {
    public final /* synthetic */ l a;

    public i(l r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.a;
        if (r0.s == true) goto L39;
        r0.s = true;
        com.tencent.component.utils.d.g("PeerConnectionClient", "stopInner()");
        Iterator<Map.Entry<String, DataChannel>> r1 = r0.f.entrySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        Map.Entry<String, DataChannel> r2 = r1.next();
        r2.getValue().unregisterObserver();
        r2.getValue().dispose();
        goto L7
    L9:
        r0.f.clear();
        VideoCapturer r3 = r0.h;
        if (r3 != null) goto L36;
    L16:
        SurfaceTextureHelper r4 = r0.j;
        if (r4 == null) goto L19;
        r4.dispose();
        r0.j = null;
    L19:
        VideoSource r5 = r0.i;
        if (r5 == null) goto L22;
        r5.dispose();
        r0.i = null;
    L22:
        AudioSource r6 = r0.n;
        if (r6 == null) goto L25;
        r6.dispose();
        r0.n = null;
    L25:
        JavaAudioDeviceModule r7 = r0.u;
        monitor-enter(r7);
        r0.u.release();     // Catch: Throwable -> L31
        monitor-exit(r7);     // Catch: Throwable -> L31
        r0.b.dispose();
        r0.b = null;
        r0.a.dispose();
        r0.a = null;
        r0.o = null;
        r0.d = null;
        r0.e = null;
        r0.k.release();
        return;
    L31:
        th = move-exception;
        throw th;
    L36:
        r3.stopCapture();     // Catch: InterruptedException -> L13
    L15:
        r0.h.dispose();
        r0.h = null;
    L13:
        e = move-exception;
        com.tencent.component.utils.d.b("PeerConnectionClient", "stop Capture failed. " + e.getMessage());
        goto L15
    }
}
