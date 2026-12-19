package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class NativeCapturerObserver implements CapturerObserver {
    public final NativeAndroidVideoTrackSource nativeAndroidVideoTrackSource;

    @CalledByNative
    public NativeCapturerObserver(long r2) {
        this.nativeAndroidVideoTrackSource = new NativeAndroidVideoTrackSource(r2);
    }

    @Override // org.twebrtc.CapturerObserver
    public void onCapturerStarted(boolean r2) {
        this.nativeAndroidVideoTrackSource.setState(r2);
    }

    @Override // org.twebrtc.CapturerObserver
    public void onCapturerStopped() {
        this.nativeAndroidVideoTrackSource.setState(false);
    }

    @Override // org.twebrtc.CapturerObserver
    public void onFrameCaptured(VideoFrame r9) {
        VideoProcessor.FrameAdaptationParameters r0 = this.nativeAndroidVideoTrackSource.adaptFrame(r9);
        if (r0 != null) goto L5;
        return;
    L5:
        VideoFrame.Buffer r1 = r9.getBuffer().cropAndScale(r0.cropX, r0.cropY, r0.cropWidth, r0.cropHeight, r0.scaleWidth, r0.scaleHeight);
        this.nativeAndroidVideoTrackSource.onFrameCaptured(new VideoFrame(r1, r9.getRotation(), r0.timestampNs));
        r1.release();
    }
}
