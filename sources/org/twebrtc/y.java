package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class y {
    @CalledByNative
    public static long a(VideoEncoder r2) {
        return 0;
    }

    @CalledByNative
    public static VideoEncoder.EncoderInfo b(VideoEncoder r2) {
        return new VideoEncoder.EncoderInfo(1, false);
    }

    @CalledByNative
    public static VideoEncoder.ResolutionBitrateLimits[] c(VideoEncoder r0) {
        return new VideoEncoder.ResolutionBitrateLimits[0];
    }

    @CalledByNative
    public static boolean d(VideoEncoder r0) {
        return true;
    }

    @CalledByNative
    public static VideoCodecStatus e(VideoEncoder r2, VideoEncoder.RateControlParameters r3) {
        int r0 = (int) Math.ceil(r3.framerateFps);
        return r2.setRateAllocation(r3.bitrate, r0);
    }
}
