package com.tencent.tcr.sdk.plugin.webrtc;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.twebrtc.CandidatePairChangeEvent;
import org.twebrtc.DataChannel;
import org.twebrtc.IceCandidate;
import org.twebrtc.IceCandidateErrorEvent;
import org.twebrtc.MediaStream;
import org.twebrtc.MediaStreamTrack;
import org.twebrtc.PeerConnection;
import org.twebrtc.RtpReceiver;
import org.twebrtc.RtpTransceiver;

/* JADX INFO: loaded from: classes4.dex */
public class r implements PeerConnection.Observer {
    public r() {
    }

    public static String a(List<? extends MediaStreamTrack> r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("size:");
        r0.append(r7.size());
        int r2 = 0;
    L4:
        if (r2 >= r7.size()) goto L7;
        r0.append(",");
        MediaStreamTrack r3 = r7.get(r2);
        r0.append(String.format(Locale.ENGLISH, "[id:%s kind:%s]", new Object[]{r3.id(), r3.kind()}));
        r2 = r2 + 1;
        goto L4
    L7:
        return r0.toString();
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onAddStream(@NonNull MediaStream r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onAddStream() " + r3.videoTracks + " " + r3.audioTracks);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onAddTrack(@NonNull RtpReceiver r4, @NonNull MediaStream[] r5) {
        MediaStreamTrack r0 = r4.track();
        if (r0 == null) goto L5;
        String r1 = " track.kind:" + r0.kind() + " track.id:" + r0.id();
    L6:
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onAddTrack() receiver.id:" + r4.id() + " streams.size:" + r5.length + r1);
        return;
    L5:
        r1 = "";
        goto L6
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onConnectionChange(PeerConnection.PeerConnectionState r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onConnectionChange() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onDataChannel(DataChannel r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onDataChannel() label:" + r3.label());
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onIceCandidate(IceCandidate r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onIceCandidate() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public /* synthetic */ void onIceCandidateError(IceCandidateErrorEvent r1) {
        org.twebrtc.k.c(this, r1);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onIceCandidatesRemoved(IceCandidate[] r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onIceCandidatesRemoved() " + Arrays.toString(r3));
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onIceConnectionChange(PeerConnection.IceConnectionState r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onIceConnectionChange() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onIceConnectionReceivingChange(boolean r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onIceConnectionReceivingChange() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onIceGatheringChange(PeerConnection.IceGatheringState r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onIceGatheringChange() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onRemoveStream(MediaStream r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onRemoveStream()video " + a(r3.videoTracks) + "audio " + a(r3.audioTracks));
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public /* synthetic */ void onRemoveTrack(RtpReceiver r1) {
        org.twebrtc.k.d(this, r1);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onRenegotiationNeeded() {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onRenegotiationNeeded");
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public /* synthetic */ void onSelectedCandidatePairChanged(CandidatePairChangeEvent r1) {
        org.twebrtc.k.e(this, r1);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onSignalingChange(PeerConnection.SignalingState r3) {
        com.tencent.component.utils.d.a("PeerConnectionObserver", "onSignalingChange() " + r3);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public /* synthetic */ void onStandardizedIceConnectionChange(PeerConnection.IceConnectionState r1) {
        org.twebrtc.k.f(this, r1);
    }

    @Override // org.twebrtc.PeerConnection.Observer
    public void onTrack(@NonNull RtpTransceiver r4) {
        MediaStreamTrack r0 = r4.getReceiver().track();
        StringBuilder r1 = new StringBuilder();
        r1.append("onTrack() transceiver.getMid:");
        r1.append(r4.getMid());
        r1.append(" receiver.id:");
        r1.append(r4.getReceiver().id());
        r1.append(" track:");
        if (r0 != null) goto L5;
        String r5 = "null";
    L6:
        r1.append(r5);
        com.tencent.component.utils.d.a("PeerConnectionObserver", r1.toString());
        return;
    L5:
        r5 = r0.kind() + " id:" + r0.id();
        goto L6
    }
}
