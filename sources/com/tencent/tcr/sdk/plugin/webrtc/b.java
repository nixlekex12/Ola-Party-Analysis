package com.tencent.tcr.sdk.plugin.webrtc;

import androidx.annotation.Nullable;
import com.tencent.tcr.sdk.api.VideoFrameBufferCallback;
import java.util.ArrayList;
import java.util.HashMap;
import org.twebrtc.H264Utils;
import org.twebrtc.VideoCodecInfo;
import org.twebrtc.VideoDecoder;
import org.twebrtc.VideoDecoderFactoryBase;

/* JADX INFO: loaded from: classes4.dex */
public class b extends VideoDecoderFactoryBase {
    public final VideoFrameBufferCallback a;

    public b(VideoFrameBufferCallback r1) {
        this.a = r1;
    }

    @Override // org.twebrtc.VideoDecoderFactory
    @Nullable
    public VideoDecoder createDecoder(VideoCodecInfo r3) {
        a r0 = new a(this.a, r3);
        VideoDecoder.DecoderObserver r4 = this.decoderObserver;
        r0.c = r4;
        if (r4 == null) goto L5;
        r4.onCreateSuccess(false);
    L5:
        return r0;
    }

    @Override // org.twebrtc.VideoDecoderFactoryBase, org.twebrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList r0 = new ArrayList();
        r0.add(new VideoCodecInfo("H264", H264Utils.getDefaultH264Params(true)));
        HashMap r1 = new HashMap();
        if (H264Utils.isBFrameEnabled() == false) goto L5;
        r1.put("bframe-enabled", "1");
    L5:
        r1.put("packetization-mode", "1");
        r0.add(new VideoCodecInfo("H265", r1));
        return (VideoCodecInfo[]) r0.toArray(new VideoCodecInfo[r0.size()]);
    }
}
