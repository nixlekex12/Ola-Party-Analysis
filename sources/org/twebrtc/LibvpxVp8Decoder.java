package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class LibvpxVp8Decoder extends WrappedNativeVideoDecoder {
    public LibvpxVp8Decoder() {
    }

    public static native long nativeCreateDecoder();

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        return nativeCreateDecoder();
    }
}
