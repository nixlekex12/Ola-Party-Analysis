package com.thunder.livesdk;

import android.view.MotionEvent;
import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderDefaultCamera extends ThunderVideoCapture {
    private a mCameraDataCallback;
    private ThunderPreviewConfig mCaptureConfig;

    public interface a {
        int onTextureCallback(int r1, int r2, int r3);
    }

    ThunderDefaultCamera() {
        this.mCaptureConfig = new ThunderPreviewConfig(0);
        this.mCameraDataCallback = null;
    }

    public a getCameraDataCallback() {
        monitor-enter(this);
        a r0 = this.mCameraDataCallback;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public float getCameraMaxZoom() {
        return b.c().b();
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public ThunderVideoCaptureConfig getCaptureConfig() {
        return this.mCaptureConfig;
    }

    public void handleFocusMetering(MotionEvent r2) {
        b.c().d(r2);
    }

    public boolean isCameraZoomSupport() {
        return b.c().e();
    }

    public void setCameraDataCallback(a r1) {
        monitor-enter(this);
        this.mCameraDataCallback = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public float setCameraZoom(int r2) {
        return b.c().g(r2);
    }

    public void setCaptureConfig(ThunderPreviewConfig r4) {
        if (r4 != null) goto L5;
        r4 = new ThunderPreviewConfig(0);
    L5:
        ThunderLog.release("ycall-Java", "setCaptureConfig config:%s", new Object[]{r4.toString()});
        this.mCaptureConfig = r4;
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public void startCapture(ThunderPublisher.b r1) {
    }

    @Override // com.thunder.livesdk.ThunderVideoCapture
    public void stopCapture() {
    }
}
