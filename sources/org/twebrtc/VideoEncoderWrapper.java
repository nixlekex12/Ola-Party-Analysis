package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class VideoEncoderWrapper {
    public VideoEncoderWrapper() {
    }

    public static /* synthetic */ void a(long r0, EncodedImage r2, VideoEncoder.CodecSpecificInfo r3) {
        nativeOnEncodedFrame(r0, r2);
    }

    @CalledByNative
    public static VideoEncoder.Callback createEncoderCallback(final long r1) {
        return new b0(r1);
    }

    @Nullable
    @CalledByNative
    public static Integer getScalingSettingsHigh(VideoEncoder.ScalingSettings r0) {
        return r0.high;
    }

    @Nullable
    @CalledByNative
    public static Integer getScalingSettingsLow(VideoEncoder.ScalingSettings r0) {
        return r0.low;
    }

    @CalledByNative
    public static boolean getScalingSettingsOn(VideoEncoder.ScalingSettings r0) {
        return r0.on;
    }

    public static native void nativeOnEncodedFrame(long r0, EncodedImage r2);
}
