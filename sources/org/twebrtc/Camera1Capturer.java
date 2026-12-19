package org.twebrtc;

import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public class Camera1Capturer extends CameraCapturer {
    public final boolean captureToTexture;

    public Camera1Capturer(String r2, CameraVideoCapturer.CameraEventsHandler r3, boolean r4) {
        super(r2, r3, new Camera1Enumerator(r4));
        this.captureToTexture = r4;
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void changeCaptureFormat(int r1, int r2, int r3) {
        super.changeCaptureFormat(r1, r2, r3);
    }

    @Override // org.twebrtc.CameraCapturer
    public void createCameraSession(CameraSession.CreateSessionCallback r11, CameraSession.Events r12, Context r13, SurfaceTextureHelper r14, String r15, int r16, int r17, int r18) {
        Camera1Session.create(r11, r12, this.captureToTexture, r13, r14, r15, r16, r17, r18);
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void dispose() {
        super.dispose();
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void initialize(SurfaceTextureHelper r1, Context r2, CapturerObserver r3) {
        super.initialize(r1, r2, r3);
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ boolean isScreencast() {
        return super.isScreencast();
    }

    @Override // org.twebrtc.CameraCapturer
    public /* bridge */ /* synthetic */ void printStackTrace() {
        super.printStackTrace();
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void startCapture(int r1, int r2, int r3) {
        super.startCapture(r1, r2, r3);
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void stopCapture() {
        super.stopCapture();
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.CameraVideoCapturer
    public /* bridge */ /* synthetic */ void switchCamera(CameraVideoCapturer.CameraSwitchHandler r1) {
        super.switchCamera(r1);
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.CameraVideoCapturer
    public /* bridge */ /* synthetic */ void switchCamera(CameraVideoCapturer.CameraSwitchHandler r1, String r2) {
        super.switchCamera(r1, r2);
    }
}
