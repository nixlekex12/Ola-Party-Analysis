package com.yy.mediaframework;

/* JADX INFO: loaded from: classes8.dex */
public class CameraPreviewConfig {
    public int mCameraPosition;
    public CameraInterface.CameraResolutionMode mCameraResolutionMode;
    public int mCaptureFrameRate;
    public int mCaptureOrientation;
    public int mCaptureResolutionHeight;
    public int mCaptureResolutionWidth;
    public boolean mIsTorchOn;
    public float mZoomFactor;

    public CameraPreviewConfig() {
        this.mZoomFactor = 1.0f;
        this.mCameraResolutionMode = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE;
        this.mCaptureResolutionWidth = 720;
        this.mCaptureResolutionHeight = 1280;
        this.mCaptureFrameRate = 24;
    }

    public CameraPreviewConfig(int r2) {
        this.mZoomFactor = 1.0f;
        this.mCameraResolutionMode = CameraInterface.CameraResolutionMode.CAMERA_RESOLUTION_RANGE_MODE;
        if (r2 != 0) goto L5;
        this.mCaptureResolutionWidth = 480;
        int r3 = 640;
    L6:
        this.mCaptureResolutionHeight = r3;
        this.mCaptureFrameRate = 24;
        return;
    L5:
        this.mCaptureResolutionWidth = 720;
        r3 = 1280;
        goto L6
    }

    public String toString() {
        return " mCaptureResolutionWidth:" + this.mCaptureResolutionWidth + " mCaptureResolutionHeight:" + this.mCaptureResolutionHeight + " mCaptureFrameRate:" + this.mCaptureFrameRate + " mCaptureOrientation:" + this.mCaptureOrientation + " mCameraPosition:" + this.mCameraPosition + " mCameraResolutionMode:" + this.mCameraResolutionMode;
    }
}
