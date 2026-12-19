package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public abstract class WrappedNativeVideoDecoder implements VideoDecoder {
    public VideoDecoder.DecoderObserver decoderObserver;
    public VideoObserver observer;

    public WrappedNativeVideoDecoder() {
    }

    @Override // org.twebrtc.VideoDecoder
    public abstract long createNativeVideoDecoder();

    @Override // org.twebrtc.VideoDecoder
    public final VideoCodecStatus decode(EncodedImage r1, VideoDecoder.DecodeInfo r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoDecoder
    public final String getImplementationName() {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoDecoder
    public final VideoCodecStatus initDecode(VideoDecoder.Settings r1, VideoDecoder.Callback r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoDecoder
    @CalledByNative
    public void onDecodeError(VideoCodecStatus r3) {
        VideoDecoder.DecoderObserver r0 = this.decoderObserver;
        if (r0 == null) goto L6;
        r0.onDecodeError(false, r3);
        return;
    }

    @Override // org.twebrtc.VideoDecoder
    public final VideoCodecStatus release() {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoDecoder
    public void setDecoderObserver(VideoDecoder.DecoderObserver r1) {
        this.decoderObserver = r1;
    }

    public void setObserver(VideoObserver r1) {
        this.observer = r1;
    }
}
