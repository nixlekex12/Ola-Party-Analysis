package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderPreviewConfig extends ThunderVideoCaptureConfig {
    public int cameraPosition;
    public int captureOrientation;
    public int playType;
    public int previewMode;

    public ThunderPreviewConfig() {
        this.previewMode = -1;
    }

    @Deprecated
    public ThunderPreviewConfig(int r4) {
        if (r4 != 0) goto L5;
        this.captureResolutionWidth = 480;
        int r2 = 640;
    L6:
        this.captureResolutionHeight = r2;
        this.captureFrameRate = 24;
        this.captureOrientation = 0;
        this.playType = 0;
        this.previewMode = r4;
        return;
    L5:
        this.captureResolutionWidth = 720;
        r2 = 1280;
        goto L6
    }

    public String toString() {
        return "{captureResolutionWidth:" + this.captureResolutionWidth + " captureResolutionHeight:" + this.captureResolutionHeight + " captureFrameRate:" + this.captureFrameRate + " captureOrientation:" + this.captureOrientation + " cameraPosition:" + this.cameraPosition + " playType:" + this.playType + " previewMode:" + this.previewMode + "}";
    }
}
