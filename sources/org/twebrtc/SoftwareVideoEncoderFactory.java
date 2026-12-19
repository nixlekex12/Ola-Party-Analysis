package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class SoftwareVideoEncoderFactory implements VideoEncoderFactory {
    public final long nativeFactory;

    public SoftwareVideoEncoderFactory() {
        this.nativeFactory = nativeCreateFactory();
    }

    public static native long nativeCreateEncoder(long r0, VideoCodecInfo r2);

    public static native long nativeCreateFactory();

    public static native List<VideoCodecInfo> nativeGetSupportedCodecs(long r0);

    @Override // org.twebrtc.VideoEncoderFactory
    @Nullable
    public VideoEncoder createEncoder(VideoCodecInfo r6) {
        final long r0 = nativeCreateEncoder(this.nativeFactory, r6);
        if (r0 != 0) goto L7;
        Logging.w("SoftwareVideoEncoderFactory", "Trying to create encoder for unsupported format. " + r6);
        return null;
    L7:
        return new AnonymousClass1(this, r0);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public /* synthetic */ VideoEncoderFactory.VideoEncoderSelector getEncoderSelector() {
        return z.a(this);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public /* synthetic */ VideoCodecInfo[] getImplementations() {
        return z.b(this);
    }

    @Override // org.twebrtc.VideoEncoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        return (VideoCodecInfo[]) nativeGetSupportedCodecs(this.nativeFactory).toArray(new VideoCodecInfo[0]);
    }
}
