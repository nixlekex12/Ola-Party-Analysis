package com.tencent.tcr.sdk.plugin.webrtc;

import android.content.Context;
import com.tencent.tcr.sdk.plugin.bean.VideoProfile;
import org.twebrtc.Camera1Enumerator;
import org.twebrtc.Camera2Enumerator;
import org.twebrtc.MediaStreamTrack;
import org.twebrtc.RtpParameters;
import org.twebrtc.SurfaceTextureHelper;
import org.twebrtc.VideoCapturer;
import org.twebrtc.VideoSource;

/* JADX INFO: loaded from: classes4.dex */
public class g implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ l c;

    public g(l r1, boolean r2, boolean r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.component.utils.d.g("PeerConnectionClient", "setEnableLocalVideo() enable=" + this.a);
        MediaStreamTrack r0 = this.c.g.getSender().track();
        if (this.a == true) goto L5;
        if (r0 == null) goto L37;
        r0.setEnabled(false);
        return;
    L37:
        return;
    L5:
        if (r0 == null) goto L7;
        r0.setEnabled(true);
        return;
    L7:
        if (this.b == false) goto L32;
        l r1 = this.c;
        if (r1.s == false) goto L13;
        String r2 = "initLocalVideoTrackInner() mHasStop";
    L11:
        com.tencent.component.utils.d.l("PeerConnectionClient", r2);
        return;
    L13:
        if (r1.h == null) goto L16;
        r2 = "initLocalVideoTrackInner() already exist";
        goto L11
    L16:
        if (com.tencent.tcr.sdk.hide.utils.b.a(com.tencent.tcr.sdk.hide.h.a, "android.permission.CAMERA") == true) goto L19;
        String r3 = "initLocalVideoTrackInner() no permission.CAMERA.";
    L18:
        com.tencent.component.utils.d.b("PeerConnectionClient", r3);
        return;
    L19:
        Context r4 = com.tencent.tcr.sdk.hide.h.a;
        boolean r5 = r1.l.isFrontCamera;
        if (Camera2Enumerator.isSupported(r4) == false) goto L22;
        VideoCapturer r6 = l.a(new Camera2Enumerator(r4), r5);
    L23:
        r1.h = r6;
        if (r6 != null) goto L26;
        r3 = "initLocalVideoTrackInner() mLocalVideoCapture=null";
        goto L18
    L26:
        com.tencent.component.utils.d.g("PeerConnectionClient", "initLocalVideoTrackInner()");
        VideoSource r7 = r1.a.createVideoSource(r1.h.isScreencast());
        r1.i = r7;
        r1.g.getSender().setTrack(r1.a.createVideoTrack("ARDAMSv0", r7), true);
        r1.g.getSender().getParameters().degradationPreference = RtpParameters.DegradationPreference.MAINTAIN_RESOLUTION;
        SurfaceTextureHelper r8 = SurfaceTextureHelper.create("CaptureThread", r1.k.getEglBaseContext());
        r1.j = r8;
        r1.h.initialize(r8, com.tencent.tcr.sdk.hide.h.a, r1.i.getCapturerObserver());
        VideoCapturer r9 = r1.h;
        VideoProfile r10 = r1.l;
        r9.startCapture(r10.width, r10.height, r10.fps);
        return;
    L22:
        r6 = l.a(new Camera1Enumerator(true), r5);
        goto L23
    }
}
