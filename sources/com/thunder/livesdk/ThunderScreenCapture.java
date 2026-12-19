package com.thunder.livesdk;

import android.media.projection.MediaProjection;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderScreenCapture extends ThunderDefaultCamera {
    private boolean islandScape;
    private MediaProjection mediaProjection;

    public ThunderScreenCapture(MediaProjection r1, boolean r2) {
        this.mediaProjection = r1;
        this.islandScape = r2;
    }

    public void changeScreenLiveMode(boolean r4, Object r5) {
        if (ThunderLog.isInfoValid() == false) goto L5;
        ThunderLog.info("ycall-Java", "changeScreenLiveMode %b", new Object[]{Boolean.valueOf(r4)});
    L5:
        ThunderNative.changeScreenLiveMode(r4, r5);
    }

    @Override // com.thunder.livesdk.ThunderDefaultCamera, com.thunder.livesdk.ThunderVideoCapture
    public ThunderVideoCaptureConfig getCaptureConfig() {
        return super.getCaptureConfig();
    }

    public MediaProjection getMediaProjection() {
        return this.mediaProjection;
    }

    public boolean isLandscap() {
        return this.islandScape;
    }

    public void setIslandScape(boolean r1) {
        this.islandScape = r1;
    }

    @Override // com.thunder.livesdk.ThunderDefaultCamera, com.thunder.livesdk.ThunderVideoCapture
    public void startCapture(ThunderPublisher.b r1) {
        super.startCapture(r1);
    }

    @Override // com.thunder.livesdk.ThunderDefaultCamera, com.thunder.livesdk.ThunderVideoCapture
    public void stopCapture() {
        super.stopCapture();
    }
}
