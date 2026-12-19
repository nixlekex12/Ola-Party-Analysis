package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface RTCStatsCollectorCallback {
    @CalledByNative
    void onStatsDelivered(RTCStatsReport r1);
}
