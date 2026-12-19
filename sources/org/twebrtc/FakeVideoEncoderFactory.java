package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes12.dex */
public class FakeVideoEncoderFactory implements VideoEncoderFactory {

    @Nullable
    public final VideoDecoderFactory defaultVideoDecoderFactory;

    public FakeVideoEncoderFactory(VideoDecoderFactory r1) {
        this.defaultVideoDecoderFactory = r1;
    }

    @Override // org.twebrtc.VideoEncoderFactory
    @Nullable
    public VideoEncoder createEncoder(VideoCodecInfo r1) {
        return null;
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
        LinkedHashSet r0 = new LinkedHashSet();
        VideoDecoderFactory r1 = this.defaultVideoDecoderFactory;
        if (r1 == null) goto L6;
        r0.addAll(Arrays.asList(r1.getSupportedCodecs()));
    L6:
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }
}
