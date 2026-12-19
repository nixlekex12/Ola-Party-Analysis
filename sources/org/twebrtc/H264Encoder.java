package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class H264Encoder extends WrappedNativeVideoEncoder {
    public H264Encoder() {
    }

    public static native long nativeCreateEncoder();

    public static native boolean nativeIsSupported();

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public long createNativeVideoEncoder() {
        long r0 = nativeCreateEncoder();
        VideoEncoder.EncoderObserver r2 = this.encoderObserver;
        if (r2 != null) goto L5;
    L9:
        return r0;
    L5:
        if (r0 == 0) goto L7;
        VideoCodecStatus r3 = VideoCodecStatus.OK;
    L8:
        r2.onInitResult(false, r3);
        goto L9
    L7:
        r3 = VideoCodecStatus.ERROR;
        goto L8
    }

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public boolean isHardwareEncoder() {
        return false;
    }
}
