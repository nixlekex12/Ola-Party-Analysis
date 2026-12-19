package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class LibaomAv1Encoder extends WrappedNativeVideoEncoder {
    public LibaomAv1Encoder() {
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
