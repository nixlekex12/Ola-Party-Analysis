package com.tencent.tcr.sdk.plugin.webrtc;

import com.tencent.tcr.sdk.plugin.bean.VideoProfile;
import java.util.List;
import okio.Segment;
import org.twebrtc.RtpParameters;
import org.twebrtc.RtpSender;
import org.twebrtc.VideoCapturer;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Runnable {
    public final /* synthetic */ VideoProfile a;
    public final /* synthetic */ l b;

    public f(l r1, VideoProfile r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        l r0 = this.b;
        VideoProfile r1 = this.a;
        r0.getClass();
        com.tencent.component.utils.d.g("PeerConnectionClient", "setLocalVideoProfile: " + r1);
        r0.l = r1;
        VideoCapturer r2 = r0.h;
        if (r2 == null) goto L5;
        r2.changeCaptureFormat(r1.width, r1.height, r1.fps);
    L5:
        RtpSender r3 = r0.g.getSender();
        RtpParameters r4 = r3.getParameters();
        List<RtpParameters.Encoding> r5 = r4.encodings;
        if (r5 != null) goto L8;
    L13:
        com.tencent.component.utils.d.l("PeerConnectionClient", "setLocalVideoSendingProfileInner() encodings is empty.");
        return;
    L8:
        if (r5.isEmpty() == true) goto L13;
        r4.encodings.get(0).maxFramerate = Integer.valueOf(r1.fps);
        r4.encodings.get(0).minBitrateBps = Integer.valueOf(r1.minBitrate * Segment.SHARE_MINIMUM);
        r4.encodings.get(0).maxBitrateBps = Integer.valueOf(r1.maxBitrate * Segment.SHARE_MINIMUM);
        if (r3.setParameters(r4) == true) goto L15;
        com.tencent.component.utils.d.b("PeerConnectionClient", "setLocalVideoSendingProfileInner() set failed!");
        return;
    }
}
