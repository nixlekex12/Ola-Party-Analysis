package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class H265Decoder extends WrappedNativeVideoDecoder {
    public H265Decoder() {
    }

    public static native long nativeCreateDecoder();

    public static native boolean nativeIsSupported();

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        return nativeCreateDecoder();
    }
}
