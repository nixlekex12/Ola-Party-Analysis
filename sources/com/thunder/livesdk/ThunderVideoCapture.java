package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ThunderVideoCapture {
    public ThunderVideoCapture() {
    }

    public abstract ThunderVideoCaptureConfig getCaptureConfig();

    public abstract void startCapture(ThunderPublisher.b r1);

    public abstract void stopCapture();
}
