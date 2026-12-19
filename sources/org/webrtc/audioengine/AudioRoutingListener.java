package org.webrtc.audioengine;

/* JADX INFO: loaded from: classes12.dex */
public interface AudioRoutingListener {
    void onAudioRoutingChanged(int r1);

    void onBluetoothScoState(int r1);

    void onBluetoothState(int r1);

    void onHeadsetState(int r1);

    void onPhoneCallState(int r1);
}
