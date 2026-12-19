package org.twebrtc;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public interface VideoDecoderFactory {
    @Nullable
    @CalledByNative
    VideoDecoder createDecoder(VideoCodecInfo r1);

    @CalledByNative
    VideoCodecInfo[] getSupportedCodecs();
}
