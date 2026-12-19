package org.twebrtc;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class Camera2Capturer extends CameraCapturer {

    @Nullable
    public final CameraManager cameraManager;
    public final Context context;

    public Camera2Capturer(Context r2, String r3, CameraVideoCapturer.CameraEventsHandler r4) {
        super(r3, r4, new Camera2Enumerator(r2));
        this.context = r2;
        this.cameraManager = (CameraManager) r2.getSystemService("camera");
    }

    @Override // org.twebrtc.CameraCapturer, org.twebrtc.VideoCapturer
    public /* bridge */ /* synthetic */ void changeCaptureFormat(int r1, int r2, int r3) {
        super.changeCaptureFormat(r1, r2, r3);
    }

    @Override // org.twebrtc.CameraCapturer
    public void createCameraSession(CameraSession.CreateSessionCallback r11, CameraSession.Events r12, Context r13, SurfaceTextureHelper r14, String r15, int r16, int r17, int r18) {
        Camera2Session.create(r11, r12, r13, this.cameraManager, r14, r15, r16, r17, r18);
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
