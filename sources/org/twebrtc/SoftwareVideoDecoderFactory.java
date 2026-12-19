package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class SoftwareVideoDecoderFactory extends VideoDecoderFactoryBase {
    public final long nativeFactory;

    public SoftwareVideoDecoderFactory() {
        this.nativeFactory = nativeCreateFactory();
    }

    public static native long nativeCreateDecoder(long r0, VideoCodecInfo r2);

    public static native long nativeCreateFactory();

    public static native List<VideoCodecInfo> nativeGetSupportedCodecs(long r0);

    @Override // org.twebrtc.VideoDecoderFactory
    @Nullable
    public VideoDecoder createDecoder(VideoCodecInfo r6) {
        final long r0 = nativeCreateDecoder(this.nativeFactory, r6);
        if (r0 != 0) goto L9;
        Logging.w("SoftwareVideoDecoderFactory", "Trying to create decoder for unsupported format. " + r6);
        VideoDecoder.DecoderObserver r7 = this.decoderObserver;
        if (r7 == null) goto L14;
        r7.onCreateFailed();
        return null;
    L14:
        return null;
    L9:
        VideoDecoder.DecoderObserver r8 = this.decoderObserver;
        if (r8 == null) goto L12;
        r8.onCreateSuccess(false);
    L12:
        WrappedNativeVideoDecoder r9 = new AnonymousClass1(this, r0);
        r9.setDecoderObserver(this.decoderObserver);
        r9.setObserver(this.videoObserver);
        return r9;
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        return (VideoCodecInfo[]) nativeGetSupportedCodecs(this.nativeFactory).toArray(new VideoCodecInfo[0]);
    }
}
