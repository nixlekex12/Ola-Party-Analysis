package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class H265Encoder extends WrappedNativeVideoEncoder {
    public H265Encoder() {
    }

    public static native long nativeCreateEncoder();

    public static native boolean nativeIsSupported();

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public long createNativeVideoEncoder() {
        return nativeCreateEncoder();
    }

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public boolean isHardwareEncoder() {
        return false;
    }
}
