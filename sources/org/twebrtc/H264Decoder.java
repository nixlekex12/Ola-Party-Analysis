package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class H264Decoder extends WrappedNativeVideoDecoder {
    public H264Decoder() {
    }

    public static native long nativeCreateDecoder();

    public static native boolean nativeIsSupported();

    @Override // org.twebrtc.WrappedNativeVideoDecoder, org.twebrtc.VideoDecoder
    public long createNativeVideoDecoder() {
        long r0 = nativeCreateDecoder();
        VideoDecoder.DecoderObserver r2 = this.decoderObserver;
        if (r2 != null) goto L5;
    L9:
        return r0;
    L5:
        if (r0 == 0) goto L7;
        VideoCodecStatus r3 = VideoCodecStatus.OK;
    L8:
        r2.onInitResult(false, r3);
        goto L9
    L7:
        r3 = VideoCodecStatus.ERROR;
        goto L8
    }
}
