package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public interface CapturerObserver {
    void onCapturerStarted(boolean r1);

    void onCapturerStopped();

    void onFrameCaptured(VideoFrame r1);
}
