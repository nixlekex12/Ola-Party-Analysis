package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class LibvpxVp8Encoder extends WrappedNativeVideoEncoder {
    public LibvpxVp8Encoder() {
    }

    public static native long nativeCreateEncoder();

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public long createNativeVideoEncoder() {
        return nativeCreateEncoder();
    }

    @Override // org.twebrtc.WrappedNativeVideoEncoder, org.twebrtc.VideoEncoder
    public boolean isHardwareEncoder() {
        return false;
    }
}
