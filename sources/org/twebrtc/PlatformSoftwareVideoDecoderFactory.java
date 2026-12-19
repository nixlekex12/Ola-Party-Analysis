package org.twebrtc;

import android.media.MediaCodecInfo;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class PlatformSoftwareVideoDecoderFactory extends MediaCodecVideoDecoderFactory {
    public static final Predicate<MediaCodecInfo> defaultAllowedPredicate = null;

    static {
        defaultAllowedPredicate = new AnonymousClass1();
    }

    public PlatformSoftwareVideoDecoderFactory(@Nullable EglBase.Context r2) {
        super(r2, defaultAllowedPredicate);
    }

    @Override // org.twebrtc.MediaCodecVideoDecoderFactory, org.twebrtc.VideoDecoderFactory
    @Nullable
    public /* bridge */ /* synthetic */ VideoDecoder createDecoder(VideoCodecInfo r1) {
        return super.createDecoder(r1);
    }

    @Override // org.twebrtc.MediaCodecVideoDecoderFactory, org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public /* bridge */ /* synthetic */ VideoCodecInfo[] getSupportedCodecs() {
        return super.getSupportedCodecs();
    }
}
