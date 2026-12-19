package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public abstract class VideoDecoderFactoryBase implements VideoDecoderFactory {
    public VideoDecoder.DecoderObserver decoderObserver;
    public VideoObserver videoObserver;

    public VideoDecoderFactoryBase() {
    }

    @Override // org.twebrtc.VideoDecoderFactory
    public /* synthetic */ VideoCodecInfo[] getSupportedCodecs() {
        return w.a(this);
    }

    public void setDecoderObserver(VideoDecoder.DecoderObserver r1) {
        this.decoderObserver = r1;
    }

    public void setVideoObserver(VideoObserver r1) {
        this.videoObserver = r1;
    }
}
