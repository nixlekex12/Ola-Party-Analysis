package com.tencent.tcr.sdk.plugin.webrtc;

import com.tencent.tcr.sdk.api.VideoFrameBufferCallback;
import org.twebrtc.EncodedImage;
import org.twebrtc.VideoCodecInfo;
import org.twebrtc.VideoCodecStatus;
import org.twebrtc.VideoDecoder;

/* JADX INFO: loaded from: classes4.dex */
public class a implements VideoDecoder {
    public final VideoFrameBufferCallback a;
    public final VideoCodecInfo b;
    public VideoDecoder.DecoderObserver c;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.plugin.webrtc.a$a, reason: collision with other inner class name */
    public static final enum EnumC0628a extends Enum<EnumC0628a> {
        public static final /* synthetic */ EnumC0628a[] b = null;
        public final String a;

        static {
            b = new EnumC0628a[]{new EnumC0628a("VP8", 0, "video/x-vnd.on2.vp8"), new EnumC0628a("VP9", 1, "video/x-vnd.on2.vp9"), new EnumC0628a("H264", 2, "video/avc"), new EnumC0628a("H265", 3, "video/hevc")};
        }

        public EnumC0628a(String r1, int r2, String r3) {
            super(r1, r2);
            this.a = r3;
        }

        public static EnumC0628a valueOf(String r1) {
            return (EnumC0628a) Enum.valueOf(EnumC0628a.class, r1);
        }

        public static EnumC0628a[] values() {
            return (EnumC0628a[]) b.clone();
        }
    }

    public a(VideoFrameBufferCallback r1, VideoCodecInfo r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // org.twebrtc.VideoDecoder
    public /* synthetic */ long createNativeVideoDecoder() {
        return org.twebrtc.v.a(this);
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus decode(EncodedImage r7, VideoDecoder.DecodeInfo r8) {
        this.a.onVideoBufferCallback(r7.buffer, r7.encodedWidth, r7.encodedHeight, r7.captureTimeNs);
        return VideoCodecStatus.OK;
    }

    @Override // org.twebrtc.VideoDecoder
    public String getImplementationName() {
        return "FakeVideoDecoder";
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus initDecode(VideoDecoder.Settings r3, VideoDecoder.Callback r4) {
        EnumC0628a r5 = EnumC0628a.valueOf(this.b.name);
        this.a.onMediaCodecFormat(r5.a, r3.width, r3.height);
        return VideoCodecStatus.OK;
    }

    @Override // org.twebrtc.VideoDecoder
    public void onDecodeError(VideoCodecStatus r3) {
        this.c.onDecodeError(true, r3);
    }

    @Override // org.twebrtc.VideoDecoder
    public VideoCodecStatus release() {
        return VideoCodecStatus.OK;
    }

    @Override // org.twebrtc.VideoDecoder
    public void setDecoderObserver(VideoDecoder.DecoderObserver r1) {
        this.c = r1;
    }
}
