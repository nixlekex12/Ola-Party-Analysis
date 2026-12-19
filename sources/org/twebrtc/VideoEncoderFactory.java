package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public interface VideoEncoderFactory {

    public interface VideoEncoderSelector {
        @Nullable
        @CalledByNative("VideoEncoderSelector")
        VideoCodecInfo onAvailableBitrate(int r1);

        @CalledByNative("VideoEncoderSelector")
        void onCurrentEncoder(VideoCodecInfo r1);

        @Nullable
        @CalledByNative("VideoEncoderSelector")
        VideoCodecInfo onEncoderBroken();

        @Nullable
        @CalledByNative("VideoEncoderSelector")
        VideoCodecInfo onResolutionChange(int r1, int r2);
    }

    @Nullable
    @CalledByNative
    VideoEncoder createEncoder(VideoCodecInfo r1);

    @CalledByNative
    VideoEncoderSelector getEncoderSelector();

    @CalledByNative
    VideoCodecInfo[] getImplementations();

    @CalledByNative
    VideoCodecInfo[] getSupportedCodecs();
}
