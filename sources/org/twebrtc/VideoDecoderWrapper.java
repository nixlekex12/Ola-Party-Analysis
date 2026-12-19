package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class VideoDecoderWrapper {
    public VideoDecoderWrapper() {
    }

    public static /* synthetic */ void a(long r0, VideoFrame r2, Integer r3, Integer r4) {
        nativeOnDecodedFrame(r0, r2, r3, r4);
    }

    @CalledByNative
    public static VideoDecoder.Callback createDecoderCallback(final long r1) {
        return new x(r1);
    }

    public static native void nativeOnDecodedFrame(long r0, VideoFrame r2, Integer r3, Integer r4);
}
