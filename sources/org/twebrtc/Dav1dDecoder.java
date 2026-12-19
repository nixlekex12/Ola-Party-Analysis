package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class Dav1dDecoder extends WrappedNativeVideoDecoder {
    public Dav1dDecoder() {
    }

    public static native long nativeCreateDecoder();

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        return nativeCreateDecoder();
    }
}
