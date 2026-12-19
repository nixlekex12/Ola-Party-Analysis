package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class VideoDecoderFallback extends WrappedNativeVideoDecoder {
    public final VideoDecoder fallback;
    public final VideoDecoder primary;

    public VideoDecoderFallback(VideoDecoder r1, VideoDecoder r2) {
        this.fallback = r1;
        this.primary = r2;
    }

    public static native long nativeCreateDecoder(VideoDecoder r0, VideoDecoder r1);

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        return nativeCreateDecoder(this.fallback, this.primary);
    }
}
