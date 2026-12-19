package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class LibvpxVp9Decoder extends WrappedNativeVideoDecoder {
    public LibvpxVp9Decoder() {
    }

    public static native long nativeCreateDecoder();

    public static native boolean nativeIsSupported();

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        return nativeCreateDecoder();
    }
}
