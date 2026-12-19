package org.twebrtc;

import android.media.MediaCodecInfo;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class HardwareVideoDecoderFactory extends MediaCodecVideoDecoderFactory {
    public static final Predicate<MediaCodecInfo> defaultAllowedPredicate = null;

    static {
        defaultAllowedPredicate = new AnonymousClass1();
    }

    @Deprecated
    public HardwareVideoDecoderFactory() {
        this(null);
    }

    public HardwareVideoDecoderFactory(@Nullable EglBase.Context r2) {
        this(r2, null);
    }

    public HardwareVideoDecoderFactory(@Nullable EglBase.Context r2, @Nullable Predicate<MediaCodecInfo> r3) {
        if (r3 != null) goto L4;
        Predicate<MediaCodecInfo> r4 = defaultAllowedPredicate;
    L5:
        super(r2, r4);
        return;
    L4:
        r4 = r3.and(defaultAllowedPredicate);
        goto L5
    }

    @Override // org.twebrtc.MediaCodecVideoDecoderFactory, org.twebrtc.VideoDecoderFactory
    @Nullable
    public VideoDecoder createDecoder(VideoCodecInfo r3) {
        VideoDecoder r4 = super.createDecoder(r3);
        VideoDecoder.DecoderObserver r0 = this.decoderObserver;
        if (r0 == null) goto L7;
        if (r4 == null) goto L6;
        r0.onCreateSuccess(true);
        r4.setDecoderObserver(this.decoderObserver);
        goto L7
    L6:
        r0.onCreateFailed();
    L7:
        return r4;
    }

    @Override // org.twebrtc.MediaCodecVideoDecoderFactory, org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public /* bridge */ /* synthetic */ VideoCodecInfo[] getSupportedCodecs() {
        return super.getSupportedCodecs();
    }
}
