package org.twebrtc;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public interface VideoCapturer {
    void changeCaptureFormat(int r1, int r2, int r3);

    void dispose();

    void initialize(SurfaceTextureHelper r1, Context r2, CapturerObserver r3);

    boolean isScreencast();

    void startCapture(int r1, int r2, int r3);

    void stopCapture() throws InterruptedException;
}
