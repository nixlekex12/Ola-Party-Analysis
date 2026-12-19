package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public abstract class WrappedNativeVideoEncoder implements VideoEncoder {
    public VideoEncoder.EncoderObserver encoderObserver;

    public WrappedNativeVideoEncoder() {
    }

    @Override // org.twebrtc.VideoEncoder
    public abstract long createNativeVideoEncoder();

    @Override // org.twebrtc.VideoEncoder
    public final VideoCodecStatus encode(VideoFrame r1, VideoEncoder.EncodeInfo r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ VideoEncoder.EncoderInfo getEncoderInfo() {
        return y.b(this);
    }

    @Override // org.twebrtc.VideoEncoder
    public final String getImplementationName() {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ VideoEncoder.ResolutionBitrateLimits[] getResolutionBitrateLimits() {
        return y.c(this);
    }

    @Override // org.twebrtc.VideoEncoder
    public final VideoEncoder.ScalingSettings getScalingSettings() {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public final VideoCodecStatus initEncode(VideoEncoder.Settings r1, VideoEncoder.Callback r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public abstract boolean isHardwareEncoder();

    @Override // org.twebrtc.VideoEncoder
    public final VideoCodecStatus release() {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public void setEncoderObserver(VideoEncoder.EncoderObserver r1) {
        this.encoderObserver = r1;
    }

    @Override // org.twebrtc.VideoEncoder
    public final VideoCodecStatus setRateAllocation(VideoEncoder.BitrateAllocation r1, int r2) {
        throw new UnsupportedOperationException("Not implemented.");
    }

    @Override // org.twebrtc.VideoEncoder
    public /* synthetic */ VideoCodecStatus setRates(VideoEncoder.RateControlParameters r1) {
        return y.e(this, r1);
    }
}
