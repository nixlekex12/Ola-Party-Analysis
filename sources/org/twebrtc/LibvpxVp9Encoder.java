package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class LibvpxVp9Encoder extends WrappedNativeVideoEncoder {
    public LibvpxVp9Encoder() {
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
