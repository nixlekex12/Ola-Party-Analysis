package org.twebrtc;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultVideoDecoderFactory extends VideoDecoderFactoryBase {
    public final VideoDecoderFactoryBase hardwareVideoDecoderFactory;

    @Nullable
    public final VideoDecoderFactoryBase platformSoftwareVideoDecoderFactory;
    public String selectedVideoCodecName;
    public final VideoDecoderFactoryBase softwareVideoDecoderFactory;

    public DefaultVideoDecoderFactory(@Nullable EglBase.Context r2) {
        this(r2, null);
    }

    public DefaultVideoDecoderFactory(@Nullable EglBase.Context r2, String r3) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = new HardwareVideoDecoderFactory(r2);
        this.platformSoftwareVideoDecoderFactory = new PlatformSoftwareVideoDecoderFactory(r2);
        this.selectedVideoCodecName = r3;
    }

    public DefaultVideoDecoderFactory(VideoDecoderFactoryBase r2) {
        this.softwareVideoDecoderFactory = new SoftwareVideoDecoderFactory();
        this.hardwareVideoDecoderFactory = r2;
        this.platformSoftwareVideoDecoderFactory = null;
    }

    @Override // org.twebrtc.VideoDecoderFactory
    @Nullable
    public VideoDecoder createDecoder(VideoCodecInfo r5) {
        VideoDecoder r0 = this.softwareVideoDecoderFactory.createDecoder(r5);
        VideoDecoder r1 = this.hardwareVideoDecoderFactory.createDecoder(r5);
        if (r0 == null) goto L5;
    L7:
        VideoDecoder.DecoderObserver r6 = this.decoderObserver;
        if (r6 == null) goto L15;
        if (r1 == null) goto L12;
        boolean r3 = true;
    L11:
        r6.onCreateSuccess(r3);
        goto L15
    L12:
        if (r0 == null) goto L14;
        r3 = false;
        goto L11
    L14:
        r6.onCreateFailed();
    L15:
        if (r1 == null) goto L19;
        if (r0 == null) goto L19;
        Logging.d("DefaultVideoDecoderFactory", "create VideoDecoderFallback");
        return new VideoDecoderFallback(r0, r1);
    L19:
        if (r1 == null) goto L22;
        return r1;
    L22:
        return r0;
    L5:
        if (this.platformSoftwareVideoDecoderFactory == null) goto L7;
        Logging.d("DefaultVideoDecoderFactory", "create platformSoftwareVideoDecoderFactory");
        r0 = this.platformSoftwareVideoDecoderFactory.createDecoder(r5);
        goto L7
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        LinkedHashSet r0 = new LinkedHashSet();
        r0.addAll(Arrays.asList(this.softwareVideoDecoderFactory.getSupportedCodecs()));
        r0.addAll(Arrays.asList(this.hardwareVideoDecoderFactory.getSupportedCodecs()));
        VideoDecoderFactoryBase r1 = this.platformSoftwareVideoDecoderFactory;
        if (r1 == null) goto L6;
        r0.addAll(Arrays.asList(r1.getSupportedCodecs()));
    L6:
        if (this.selectedVideoCodecName == null) goto L15;
        Iterator r2 = r0.iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        VideoCodecInfo r3 = (VideoCodecInfo) r2.next();
        if (r3.name.equals(this.selectedVideoCodecName) == false) goto L9;
        return new VideoCodecInfo[]{r3};
    L15:
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase
    public void setDecoderObserver(final VideoDecoder.DecoderObserver r2) {
        this.decoderObserver = r2;
        if (r2 == null) goto L5;
        r2 = new AnonymousClass1(this, r2);
    L5:
        this.softwareVideoDecoderFactory.setDecoderObserver(r2);
        VideoDecoderFactoryBase r0 = this.hardwareVideoDecoderFactory;
        if (r0 == null) goto L8;
        r0.setDecoderObserver(r2);
    L8:
        VideoDecoderFactoryBase r1 = this.platformSoftwareVideoDecoderFactory;
        if (r1 == null) goto L12;
        r1.setDecoderObserver(r2);
        return;
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase
    public void setVideoObserver(VideoObserver r2) {
        VideoDecoderFactoryBase r0 = this.hardwareVideoDecoderFactory;
        if (r0 == null) goto L5;
        r0.setVideoObserver(r2);
    L5:
        VideoDecoderFactoryBase r1 = this.platformSoftwareVideoDecoderFactory;
        if (r1 == null) goto L9;
        r1.setVideoObserver(r2);
        return;
    }
}
