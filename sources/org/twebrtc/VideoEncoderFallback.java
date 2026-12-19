package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class VideoEncoderFallback extends WrappedNativeVideoEncoder {
    public final VideoEncoder fallback;
    public final VideoEncoder primary;

    public VideoEncoderFallback(VideoEncoder r1, VideoEncoder r2) {
        this.fallback = r1;
        this.primary = r2;
    }

    public static native long nativeCreateEncoder(VideoEncoder r0, VideoEncoder r1);

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public long createNativeVideoEncoder() {
        return nativeCreateEncoder(this.fallback, this.primary);
    }

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public boolean isHardwareEncoder() {
        return this.primary.isHardwareEncoder();
    }
}
