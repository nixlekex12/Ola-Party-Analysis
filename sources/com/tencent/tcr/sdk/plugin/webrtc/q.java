package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.MediaStreamTrack;
import org.twebrtc.RtpReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class q implements RtpReceiver.Observer {

    public class a implements Runnable {
        public final /* synthetic */ MediaStreamTrack.MediaType a;

        public a(q r1, MediaStreamTrack.MediaType r2) {
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.tencent.component.utils.d.a("PeerConnectionClient", "onTrackInner() onFirstPacketReceived() mediaType=" + this.a);
            if (this.a != MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO) goto L9;
            com.tencent.tcr.sdk.plugin.impl.q r0 = com.tencent.tcr.sdk.plugin.impl.q.a.a;
            if (r0.c == false) goto L7;
            com.tencent.component.utils.d.a("TimeCost", "onFirstAudioPacketReceived() mFirstAudioPacketReceived=true");
            goto L9
        L7:
            long r4 = System.currentTimeMillis() - r0.a;
            com.tencent.component.utils.d.g("TimeCost", "First Audio Packet Received: " + r4);
            int r1 = t.h;
            t.a.a.b.b = r4;
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a("1st_audio_pkt_received", Long.valueOf(r4));
            r0.c = true;
        L9:
            if (this.a != MediaStreamTrack.MediaType.MEDIA_TYPE_VIDEO) goto L15;
            com.tencent.tcr.sdk.plugin.impl.q r2 = com.tencent.tcr.sdk.plugin.impl.q.a.a;
            if (r2.d == false) goto L13;
            com.tencent.component.utils.d.a("TimeCost", "onFirstVideoPacketReceived() mFirstVideoPacketReceived=true");
            return;
        L13:
            long r5 = System.currentTimeMillis() - r2.a;
            com.tencent.component.utils.d.g("TimeCost", "First Video Packet Received: " + r5);
            int r3 = t.h;
            t.a.a.b.c = r5;
            com.tencent.tcr.sdk.plugin.manager.g.e.a.a("1st_video_pkt_received", Long.valueOf(r5));
            r2.d = true;
            return;
        }
    }

    public q(l.h r1) {
    }

    @Override // org.twebrtc.RtpReceiver.Observer
    public void onFirstPacketReceived(MediaStreamTrack.MediaType r3) {
        l.v.execute(new a(this, r3));
    }
}
