package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultVideoEncoderFactory implements VideoEncoderFactory {
    public final VideoEncoderFactory hardwareVideoEncoderFactory;
    public String selectedVideoCodecName;
    public final VideoEncoderFactory softwareVideoEncoderFactory;

    public DefaultVideoEncoderFactory(EglBase.Context r2, boolean r3, boolean r4) {
        this(r2, r3, r4, null);
    }

    public DefaultVideoEncoderFactory(EglBase.Context r2, boolean r3, boolean r4, String r5) {
        this.softwareVideoEncoderFactory = new SoftwareVideoEncoderFactory();
        this.hardwareVideoEncoderFactory = new HardwareVideoEncoderFactory(r2, r3, r4);
        this.selectedVideoCodecName = r5;
    }

    public DefaultVideoEncoderFactory(VideoEncoderFactory r2) {
        this.softwareVideoEncoderFactory = new SoftwareVideoEncoderFactory();
        this.hardwareVideoEncoderFactory = r2;
    }

    @Override // org.twebrtc.VideoEncoderFactory
    @Nullable
    public VideoEncoder createEncoder(VideoCodecInfo r3) {
        VideoEncoder r0 = this.softwareVideoEncoderFactory.createEncoder(r3);
        VideoEncoder r4 = this.hardwareVideoEncoderFactory.createEncoder(r3);
        if (r4 == null) goto L7;
        if (r0 == null) goto L7;
        return new VideoEncoderFallback(r0, r4);
    L7:
        if (r4 != null) goto L9;
        return r0;
    L9:
        return r4;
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
        r0.addAll(Arrays.asList(this.softwareVideoEncoderFactory.getSupportedCodecs()));
        r0.addAll(Arrays.asList(this.hardwareVideoEncoderFactory.getSupportedCodecs()));
        if (this.selectedVideoCodecName == null) goto L12;
        Iterator r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L12;
        VideoCodecInfo r2 = (VideoCodecInfo) r1.next();
        if (r2.name.equals(this.selectedVideoCodecName) == false) goto L6;
        return new VideoCodecInfo[]{r2};
    L12:
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }
}
